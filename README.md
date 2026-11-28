# Moj IT Servis

## Opis

Moj IT Servis je mobilna Android aplikacija, izdelana v Android Studiu s programskim jezikom Java in XML. Projekt je nastal v okviru naloge pri predmetu Mobilne aplikacije. Namen projekta je izdelati aplikacijo za rezervacijo servisnega termina ter spoznati uporabo različnih gradnikov uporabniškega vmesnika v Android aplikacijah.

Aplikacija omogoča izbiro naprave, ki jo uporabnik želi poslati na servis, in sicer računalnika, telefona ali tiskalnika. Po izbiri naprave se odpre obrazec za rezervacijo, v katerem uporabnik vnese svoje kontaktne podatke, opiše težavo, izbere vrsto servisnega posega ter določi datum in uro obiska.

Pred oddajo zahtevka aplikacija preveri pravilnost vnesenih podatkov in prikaže povzetek rezervacije, ki ga uporabnik lahko potrdi ali prekliče.

## Funkcionalnosti

- **Izbira naprave** – omogoča izbiro med računalnikom, telefonom in tiskalnikom. Ob kliku na izbrano napravo se odpre obrazec za rezervacijo.
- **Prenos podatkov z Intent** – izbrana naprava se s pomočjo metode `putExtra()` prenese v drugo dejavnost (`RezervacijaActivity`).
- **Vnos kontaktnih podatkov** – uporabnik vnese ime in priimek, e-poštni naslov ter telefonsko številko.
- **Izbira vrste posega** – s pomočjo gradnika `Spinner` lahko uporabnik izbere diagnostiko, popravilo, nadgradnjo ali drugo vrsto posega.
- **Opis težave** – uporabnik lahko v večvrstično vnosno polje opiše težavo svoje naprave.
- **Izbira datuma** – z uporabo `DatePickerDialog` uporabnik izbere želeni datum servisnega termina. Izbira preteklih datumov ni dovoljena.
- **Izbira ure** – z uporabo `TimePickerDialog` uporabnik določi želeno uro obiska.
- **Način kontakta** – z uporabo gradnikov `RadioGroup` in `RadioButton` uporabnik izbere e-pošto, telefonski klic ali SMS.
- **Preverjanje podatkov** – aplikacija preveri obvezna vnosna polja, pravilnost e-poštnega naslova ter izbiro datuma, ure in načina kontakta.
- **Potrditev rezervacije** – z uporabo `AlertDialog` se prikaže povzetek rezervacije, ki ga uporabnik lahko potrdi ali prekliče.
- **Obvestila** – z uporabo `Toast` aplikacija prikazuje obvestila o napakah, izbranem načinu kontakta in uspešni potrditvi zahtevka.

## Uporabljene tehnologije

- Java
- XML
- Android Studio
- Android SDK
- Intent
- putExtra()
- getStringExtra()
- Spinner
- ArrayAdapter
- RadioGroup
- RadioButton
- EditText
- TextView
- Button
- ImageView
- DatePickerDialog
- TimePickerDialog
- AlertDialog
- Toast
- Calendar
- strings.xml
- colors.xml
- Drawable Resources

## Navodila za uporabo

1. Zaženi aplikacijo Moj IT Servis.
2. Na začetnem zaslonu izberi napravo, ki jo želiš poslati na servis (računalnik, telefon ali tiskalnik).
3. Po izbiri naprave se odpre obrazec za rezervacijo.
4. Vnesi ime in priimek.
5. Vnesi veljaven e-poštni naslov.
6. Vnesi telefonsko številko.
7. V spustnem seznamu izberi vrsto servisnega posega (Diagnostika, Popravilo, Nadgradnja ali Drugo).
8. V vnosno polje opiši težavo naprave.
9. Klikni gumb za izbiro datuma in izberi želeni datum servisnega termina.
10. Klikni gumb za izbiro ure in določi želeno uro obiska.
11. Izberi način kontakta (E-pošta, Telefonski klic ali SMS).
12. Klikni gumb **POTRDI REZERVACIJO**.
13. Prikaže se potrditveno okno s povzetkom vseh vnesenih podatkov.
14. Klikni **POTRDI** za potrditev zahtevka ali **PREKLIČI** za preklic.

## Izgled aplikacije

Spodaj so prikazani posnetki zaslona aplikacije in njenih posameznih funkcionalnosti.


## Izgled aplikacije

Spodaj so prikazani posnetki zaslona aplikacije in njenih posameznih funkcionalnosti.

<table>
  <tr>
    <td align="center" width="50%">
      <strong>Začetni zaslon</strong><br><br>
      <img src="https://github.com/user-attachments/assets/1bd7f890-0876-4e3d-ae8f-6943ceafbea0" width="250" alt="Začetni zaslon"/>
      <br>
      Glavni zaslon aplikacije Moj IT Servis in izbira naprave.
    </td>
    <td align="center" width="50%">
      <strong>Izgled Obrazca</strong><br><br>
      <img width="250" alt="Screenshot_20261128_173217" src="https://github.com/user-attachments/assets/58ea0658-be5b-4b4b-ad15-21c49641b23a" />
      <br>
      Prikazan 1.del obrazca
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>Izgled obrazca</strong><br><br>
      <img width="1080" height="2102" alt="Screenshot_20261128_173234" src="https://github.com/user-attachments/assets/c9612e76-0290-476b-9e18-f6e352d41d1d" />
      <br>
      Prikazan 2.del obrazca
    </td>
    <td align="center">
      <strong>Izbira vrste posega</strong><br><br>
      <img width="1080" height="2114" alt="Screenshot_20261128_173253" src="https://github.com/user-attachments/assets/7d7fbe2d-6007-4976-97d7-f7d058d6174b" />
      <br>
      Izbira servisnega posega s pomočjo Spinner.
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>Izbira datuma</strong><br><br>
     <img width="1080" height="2111" alt="Screenshot_20261128_173310" src="https://github.com/user-attachments/assets/cbf6db55-6a95-45cf-bc60-c69117a14ed3" />
      <br>
      Izbira termina s pomočjo DatePickerDialog.
    </td>
    <td align="center">
      <strong>Izbira ure</strong><br><br>
      <img width="1080" height="2107" alt="Screenshot_20261128_173320" src="https://github.com/user-attachments/assets/e9e7255d-1b00-4218-bd6a-d1fc8ee2c468" />
      <br>
      Izbira ure s pomočjo TimePickerDialog.
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>Potrditev rezervacije</strong><br><br>
      <img width="1080" height="2107" alt="Screenshot_20261128_173415" src="https://github.com/user-attachments/assets/da536301-2d36-47d3-a136-1a98f2c36b9a" />
      <br>
      Prikaz povzetka in potrditev zahtevka.
    </td>
    <td align="center">
      <strong>Uspešno oddana rezervacija</strong><br><br>
      <img width="1080" height="2105" alt="Screenshot_20261128_173435" src="https://github.com/user-attachments/assets/1affd602-9fc9-4cfe-8f2f-1804a147b78a" />
      <br>
      Obvestilo o uspešni potrditvi rezervacije.
    </td>
  </tr>
</table>


## Cilj naloge

Cilj naloge je bil izdelati mobilno Android aplikacijo za rezervacijo servisnega termina ter pri tem uporabiti različne gradnike uporabniškega vmesnika. Pri izdelavi sem uporabil gradnike `EditText`, `TextView`, `Button`, `Spinner`, `RadioGroup` in `RadioButton`. Za izbiro datuma in ure sem uporabil `DatePickerDialog` in `TimePickerDialog`, za prikaz povzetka in potrditev rezervacije pa `AlertDialog`.

Pri izdelavi sem uporabil tudi razred `Intent` za prenos izbrane naprave med dejavnostma. Pomemben del aplikacije je preverjanje vnesenih podatkov, ki preprečuje oddajo nepopolno ali nepravilno izpolnjenega obrazca.

## Kaj sem se naučil?

- Ustvarjati Android aplikacije v Android Studiu s programskim jezikom Java.
- Oblikovati uporabniške vmesnike z uporabo XML.
- Uporabljati gradnike `EditText`, `TextView`, `Button` in `ImageView`.
- Uporabljati `Spinner` in `ArrayAdapter` za prikaz in izbiro podatkov.
- Uporabljati `RadioGroup` in `RadioButton` za izbiro ene izmed več možnosti.
- Uporabljati `Intent` za prehod med dejavnostmi.
- Prenašati podatke med dejavnostmi z metodama `putExtra()` in `getStringExtra()`.
- Uporabljati `DatePickerDialog` za izbiro datuma.
- Uporabljati `TimePickerDialog` za izbiro ure.
- Uporabljati `AlertDialog` za prikaz povzetka in potrditev rezervacije.
- Uporabljati `Toast` za prikaz kratkih obvestil.
- Preverjati pravilnost in popolnost vnesenih podatkov.
- Shranjevati uporabniku vidna besedila v datoteki `strings.xml`.
- Uporabljati barve in grafične vire iz datotek `colors.xml` in `drawable`.

## Avtor

Luka Cundrič
