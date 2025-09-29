<h1>Ovaj repozitorijum sluzi da se prikaze <b>zasto je dobro da se u praksi koristi 'nextLine()' nakon unosa vrednosti koje nisu String<b></h1>

PROBLEM
Kada unesete broj preko recimo nextInt() i buffer se ne ocisti, sledeci unos Stringa moze biti preskocen, jer ce Scanner da procita samo preostali Enter iz buffera.

RESENJE
Resenje je lagano, potrebno je dopisati imeSkenera.nextLine() odmah posle unosa broja, Enter se uklanja iz buffera i sledeci nextLine() ce pravilno da procita unos.

<img width="505" height="186" alt="image" src="https://github.com/user-attachments/assets/9f438e35-9a87-4439-93e6-8fb771b9d095" />
