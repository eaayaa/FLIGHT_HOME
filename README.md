Flight Booking UI – Adaptive Android Layout

Android App UI utilisant Material Design, avec support complet pour tablettes (sw600dp) et mobiles.

📱 Description du Projet

L’application représente une interface de recherche et d’affichage de vols d’avion (Flight Booking UI).
Elle comporte :

Un panneau gauche contenant :

Boutons retour & partage

Information du vol (codes d’aéroport, durée, date…)

Filtres horizontaux

Liste des vols (RecyclerView)

Un panneau droit (Tablette uniquement) :

État vide : "Select a flight to view ticket details"

Ou affichage du ticket complet (avec include layout)

L’UI s’adapte automatiquement selon la taille de l’écran :

Appareil	Layout
Téléphone	Layout normal (res/layout/activity_main.xml)
Tablette (≥ 600dp)	Layout large (res/layout-sw600dp/activity_main.xml)


app/
 └── src/
      └── main/
           ├── java/... (logic)
           ├── res/
           │    ├── layout/
           │    │     └── activity_main.xml
           │    ├── layout-sw600dp/
           │    │     └── activity_main.xml
           │    ├── layout-land/
           │    │     └── activity_main.xml
           │    ├── layout/
           │    │     └── item_flight.xml
           │    ├── drawable/
           │    ├── values/
           │    └── values-night/

