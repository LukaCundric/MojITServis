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
      Glavni zaslon aplikacije Moj IT Servis.
    </td>
    <td align="center" width="50%">
      <strong>Izbira naprave</strong><br><br>
      <img src="https://github.com/user-attachments/assets/713542b0-3f38-4766-96db-6d26678b4119" width="250" alt="Izbira naprave"/>
      <br>
      Izbira računalnika, telefona ali tiskalnika.
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>Obrazec za rezervacijo</strong><br><br>
      <img src="https://github.com/user-attachments/assets/d4f2cd23-c6fd-462f-ba41-e8b5f7fe5f3c" width="250" alt="Obrazec za rezervacijo"/>
      <br>
      Vnos kontaktnih podatkov in opisa težave.
    </td>
    <td align="center">
      <strong>Izbira vrste posega</strong><br><br>
      <img src="https://github.com/user-attachments/assets/35d2d6cb-8660-4be5-bd9e-e2da537ab692" width="250" alt="Izbira vrste posega"/>
      <br>
      Izbira servisnega posega s pomočjo Spinner.
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>Izbira datuma</strong><br><br>
      <img src="https://github.com/user-attachments/assets/247a3943-7883-44a3-879a-ab567fbb6202" width="250" alt="Izbira datuma"/>
      <br>
      Izbira termina s pomočjo DatePickerDialog.
    </td>
    <td align="center">
      <strong>Izbira ure</strong><br><br>
      <img src="https://github.com/user-attachments/assets/94e41bda-5d03-4ec1-93bb-7e13ce3978a" width="250" alt="Izbira ure"/>
      <br>
      Izbira ure s pomočjo TimePickerDialog.
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>Potrditev rezervacije</strong><br><br>
      <img src="https://github.com/user-attachments/assets/ec1ca3e8-3727-4e5d-bf1e-70b588ddea34" width="250" alt="Potrditev rezervacije"/>
      <br>
      Prikaz povzetka in potrditev zahtevka.
    </td>
    <td align="center">
      <strong>Uspešno oddana rezervacija</strong><br><br>
      <img src="https://github.com/user-attachments/assets/936839ea-311a-44ac-8c9f-e73731ec573e" width="250" alt="Uspešna rezervacija"/>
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
