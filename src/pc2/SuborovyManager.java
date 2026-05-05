package pc2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class SuborovyManager {
    public void ulozVsetko(DatabazaZamestnancov databaza, String cesta) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(cesta));
        try {
            writer.write("NEXT_ID;" + databaza.getDalsieId());
            writer.newLine();

            for (Zamestnanec z : databaza.getZamestnanci()) {
                writer.write("EMP;" + z.getId() + ";" + z.getSkupina().name() + ";" + z.getMeno()
                        + ";" + z.getPriezvisko() + ";" + z.getRokNarodenia());
                writer.newLine();
            }

            for (Zamestnanec z : databaza.getZamestnanci()) {
                for (Map.Entry<Integer, UrovenSpoluprace> spolupraca : z.getSpolupracovnici().entrySet()) {
                    writer.write("COL;" + z.getId() + ";" + spolupraca.getKey() + ";" + spolupraca.getValue().name());
                    writer.newLine();
                }
            }
        } finally {
            writer.close();
        }
    }

    public DatabazaZamestnancov nacitajVsetko(String cesta) throws IOException {
        DatabazaZamestnancov databaza = new DatabazaZamestnancov();
        File subor = new File(cesta);
        if (!subor.exists()) {
            return databaza;
        }

        BufferedReader reader = new BufferedReader(new FileReader(subor));
        try {
            String riadok;
            while ((riadok = reader.readLine()) != null) {
                String[] casti = riadok.split(";");
                if (casti.length == 0) {
                    continue;
                }

                if ("NEXT_ID".equals(casti[0]) && casti.length >= 2) {
                    databaza.nastavDalsieId(Integer.parseInt(casti[1]));
                } else if ("EMP".equals(casti[0]) && casti.length >= 6) {
                    int id = Integer.parseInt(casti[1]);
                    Skupina skupina = Skupina.valueOf(casti[2]);
                    Zamestnanec z = databaza.vytvorZamestnanca(
                            id,
                            skupina,
                            casti[3],
                            casti[4],
                            Integer.parseInt(casti[5]));
                    databaza.pridajExistujuceho(z);
                } else if ("COL".equals(casti[0]) && casti.length >= 4) {
                    int idZamestnanca = Integer.parseInt(casti[1]);
                    int idKolegu = Integer.parseInt(casti[2]);
                    UrovenSpoluprace uroven = UrovenSpoluprace.valueOf(casti[3]);
                    databaza.pridajSpolupracu(idZamestnanca, idKolegu, uroven);
                }
            }
        } finally {
            reader.close();
        }
        return databaza;
    }

    public void ulozJednehoZamestnanca(Zamestnanec z, String cesta) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(cesta));
        try {
            writer.write("EMP;" + z.getId() + ";" + z.getSkupina().name() + ";" + z.getMeno()
                    + ";" + z.getPriezvisko() + ";" + z.getRokNarodenia());
            writer.newLine();
            for (Map.Entry<Integer, UrovenSpoluprace> spolupraca : z.getSpolupracovnici().entrySet()) {
                writer.write("COL;" + z.getId() + ";" + spolupraca.getKey() + ";" + spolupraca.getValue().name());
                writer.newLine();
            }
        } finally {
            writer.close();
        }
    }

    public Zamestnanec nacitajJednehoZamestnanca(DatabazaZamestnancov databaza, String cesta) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(cesta));
        Zamestnanec nacitany = null;
        try {
            String riadok;
            while ((riadok = reader.readLine()) != null) {
                String[] casti = riadok.split(";");
                if (casti.length == 0) {
                    continue;
                }

                if ("EMP".equals(casti[0]) && casti.length >= 6) {
                    int povodneId = Integer.parseInt(casti[1]);
                    Skupina skupina = Skupina.valueOf(casti[2]);
                    nacitany = databaza.pridajZamestnanca(
                            skupina,
                            casti[3],
                            casti[4],
                            Integer.parseInt(casti[5]));
                    System.out.println("Povodne ID v subore bolo " + povodneId
                            + ", nove ID je " + nacitany.getId() + ".");
                } else if ("COL".equals(casti[0]) && casti.length >= 4 && nacitany != null) {
                    int idKolegu = Integer.parseInt(casti[2]);
                    if (databaza.najdiPodlaId(idKolegu) != null) {
                        UrovenSpoluprace uroven = UrovenSpoluprace.valueOf(casti[3]);
                        databaza.pridajSpolupracu(nacitany.getId(), idKolegu, uroven);
                    }
                }
            }
        } finally {
            reader.close();
        }
        return nacitany;
    }
}
