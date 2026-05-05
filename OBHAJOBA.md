# Obhajoba projektu

## Tema

Projekt riesi jednoduchy databazovy system zamestnancov technologickej firmy. Program je konzolovy, pouzivatel pracuje cez textove menu.

## Hlavne triedy

- `Main` - spustenie programu, menu a komunikacia s pouzivatelom.
- `DatabazaZamestnancov` - uchovava zamestnancov a vykonava hlavne operacie.
- `Zamestnanec` - abstraktna trieda so spolocnymi atributmi.
- `DatovyAnalytik` - potomok triedy `Zamestnanec`, ma vlastnu dovednost.
- `BezpecnostnySpecialista` - potomok triedy `Zamestnanec`, pocita rizikove skore.
- `SuborovyManager` - ukladanie a nacitanie zo suboru.

## OOP principy

- Zapuzdrenie: atributy tried su `private`, pristup je cez metody.
- Dedenie: `DatovyAnalytik` a `BezpecnostnySpecialista` dedia z `Zamestnanec`.
- Abstrakcia: `Zamestnanec` je abstraktna trieda a definuje metodu `spustiDovednost`.
- Polymorfizmus: program vola `spustiDovednost` nad typom `Zamestnanec`, ale vykona sa verzia podla realnej skupiny.

## Dynamicke struktury

- `ArrayList<Zamestnanec>` uchovava zoznam zamestnancov.
- `HashMap<Integer, UrovenSpoluprace>` uchovava spolupracovnikov zamestnanca.

## Jednoduche vysvetlenie algoritmov

Datovy analytik porovna svoj zoznam spolupracovnikov so zoznamami ostatnych zamestnancov a najde toho, s kym ma najviac spolocnych spolupracovnikov.

Bezpecnostny specialista pocita rizikove skore podla poctu spolupracovnikov a priemernej kvality spoluprace. Horsia spolupraca zvysuje riziko.
