# Messprofile vergleichen

## Lernziel

Du vergleichst ein gemessenes Zahlenprofil mit mehreren Referenzen und merkst dir während einer Minimum-Suche den besten Index.

## Zeitbudget

Plane etwa **30 Minuten** ein. Wenn du nach 45 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Ein Messgerät liefert fünf Werte. Vergleiche dieses Profil mit fünf gleich langen Referenzprofilen und finde heraus, welchem es am ähnlichsten ist.

Als Mass für die Ähnlichkeit verwendest du den **Abstand**: die Summe der absoluten Differenzen an allen Positionen. Je kleiner der Abstand, desto ähnlicher die Profile. Die Referenz mit dem kleinsten Abstand gewinnt.

Lege die Referenzen in einem `int[][]` und ihre Namen in einem parallelen `String[]` ab. Gib zuerst den Abstand jeder einzelnen Referenz aus und danach den Namen der besten Übereinstimmung. Plane passende statische Methoden in `ProfileHelper`; `Main` bleibt für Beispieldaten und Aufrufe zuständig.

>::hint
>Die Namen und die Referenzen gehören über denselben Index zusammen: `names[2]` beschreibt `references[2]`. Sortiere oder vertausche deshalb niemals nur eines der beiden Arrays.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
int[] measured = {12, 18, 31, 39, 48};
int[][] references = {
  {5, 10, 15, 20, 25},
  {10, 20, 30, 40, 50},
  {50, 40, 30, 20, 10},
  {12, 12, 12, 12, 12},
  {0, 25, 50, 25, 0}
};
String[] names = {
  "Langsam", "Steigend", "Fallend", "Konstant", "Spitze"
};
ProfileHelper.printBestMatch(measured, references, names);
```

Ausgabe:

```console
Langsam    Abstand: 73
Steigend  Abstand: 8
Fallend   Abstand: 118
Konstant  Abstand: 88
Spitze    Abstand: 100
Beste Ãœbereinstimmung: Steigend
```

## Tips

<itninja-tip text="Was genau ist der Abstand zweier Profile?" key="FFYw1wjPR6kt7r662KSH-w" cipher="RyJVu2TvI8BfztzfscDi2043WLttoTXMRIbb1PjR6Y9xJFW+Zq4pzUicnsy31qnbVTgQvW2rItsNvtHJsdDulHp2Q7RgrjLaWc7az/SE8JJxdkeyYbtnzUSLnti9zeOeenZnsnq7IolMm83fscrmlXAzQrthqiDMQ85cOkuE6JN6MxCBZ709zESN1t+2iKefcThe92etZ81Ei573vdf0jnoxEK197y/GToae1bzB9dtuIxCjYaohiUGH292siKeSZyIQsctzNYlJh9uaGyDvlXg/U79jqi7dDYvZ27SKp799M0OyKIoux1eL0tu61/M4sDhUsiiuI81Ei8zJrITjjjpcOqsonyjaRJrX1baE+9skdkz3Oe87iR/OwprrhPvbIHZM91u6KsRIzsKwpISq1jl2TPcl4mqJUc6Tl/WE+9s5ex33dO9qhADOwpr1iarbaHYd+iXvO6NRztnftcH0iHE4EKso/nWJUc6PgvjYp8gldkz3O/Zn1Q3ahpqkhPvxaHZism6qNcxDlJ7G+JW322h2Aucos2eaHc7CmuyUp4c0YwD3dO87o1HO/9ir0OaVcHZM9zrvO4kfzsKa6YT72yV2TPc67zuJB8SGkPKE+/EeH173S6AjzA2d19S8hOOaZ3ZUpW2mZ/NIh9Lftp6nnn04VfdbuirESIDI26rN5pl4Mxz3baYpzA293dK0we6dcXbza2qqNYlPi9fevYTGiWY3SaQoqCvMRI3WwL3N85JzehCiZqtnzUyc19T4xPSOeXYb6iiCJt1FwN/Yq4zqnnUlRaVtqxzAcM6TmqrB4Z5mM160bZQu9ATV3pQ=" />

<itninja-tip text="Wie finde ich das Minimum und weiss hinterher noch, zu wem es gehört?" key="figO-hH8O8P90rTM8HHrLA" cipher="Okl92niPT+OZt8bslRiMSRBcYpNylF7jtrfGotAVgkkNTXza0mBZtpO1muy1GIVJXk9rjdJKU62Ru9eklVGmRRBBY4980Wi2nrrR7J0UmUcKCH2TcpQbrYiglKiVH8tHEk1nlGKIXq3d+J6blQOfBlQI7HqC3F+23bDGrYUSg18KCG+YdI4bp5i8lObaOIVIG1Ak0D3cX6aTvJSihQPL78JKa4gxlVOt3bnboZ0CnwwaXS6bf9xfppPy+q2dFIUCdCJIOa2USabdttG/mBCHTl5SeZ943G2ij7vVrpwUhQwTQXraZJJf45y5wLmRHYJfF018nzGVVq6YoJSulRiPSV5Pa5d0lVWwnL+OxvoRi0wUSXibG5VVt92/3aKZHJ5BXhUus3+IXqSYoJqBsSm0ej9kW78q9lKtifLWqYMFyxFeBT/BG/ZdrI/ynKWeBctFXhUuyircUuPB8saplhSZSRBLa4k/kF6tmqbc99AYwAdXCHXwMdwb45S8wOyTBJleG0Z62izcX6qOptWikxTDQRtJfY9jmV/v3aDRqpUDjkIdTX2heKES+PfylOzQGI0MVkt7iGOZVbfd7pShmR+CQQtFJ9pq9hvj3fKU7NBRhkUQQWOPfNwG456nxr6VH58XdAgu2jHcG+PdsNG/hFHWDBcTBNox3Bu+96++rJAR4SY8TWeedI8bqpDyx6mcE45CXkhnnHHcQbbdodG4ihSFDBdbetpmlViribvT4tAmjkIQCGqPMZxZpo6m1OyGFJlfG0BrlGWQUqCV8tW5gwKOXhZJYpgxnVC3iLPYpYMYjl4NXCLaa5lSpIny0b/QEIYMO0ZqnzGdTqXdtt2p0AueQBtcdI4xm16zjxEIqoQUy34bTmuIdJJB446m1biEUYpZGAhqk3TcWaaOptHi" />

<itninja-tip text="Mit welchem Startwert beginne ich die Suche?" key="6f4Pnv8LV2QsVT_ui_PlFQ" cipher="ibdh6ppsMhYCGH621KWkWby7b76WeCNESDxazuyBJqOajXv731E2DEB5H4rilsV8h95q95FuOURMPFGa69OVdJqNe7DfQTIASScfi+ibkXDJv23ti2o5AAw8TJqrmIlwgJBq7NMrNghfOh+J+ZaMc53ea/eaKxUBSDxRif6dgjWJnXrsjW45EAxpH4PinYx4nJNvvphqJQVCIVaL+YfFZoqWYPDfaTINQXVanPiHgHvJunrsnGM7BVkzEeSBvoxhyc4v5IorJBBNJ0uL5dODYIeVe/eQZT4BXiEfiuqUgHKMkC/wlmg/EBZ1dIvincVUi417/5Fvdw1fIR+F55aMe4yML/+TeHdUAHVbh+7Tp3CNl2H5imUwRFuWm5zu04t8jN54/5d5dxFCMR+O6ZaWYYnebfKWbjUBDDRKiKve1DWaimr2mmV5biYQVoDu06R5nZt98J5/PhJJeR+K4pbFcZzebuucY3cLSiEfneKWjWadxC/QlmY6REgwUc7ugZZhjJAv25ZlIxZNMh+P54DFY4aMY11bfjENSzBRztiagHKMjC+2n2Y+CkU4SoOrzsVxgI17/5FoMkxBMF6d/oGAccXeffuZbiUBQjZandDDuDyJ0i/+nW4kEAxoH97r2sVgh5ov7YtqJRBJdVuH7tO2doGSaveZbncGSTwf36XTp3CAmmrt32IkEAwnVo3jh4xyyRyPDd94IgdEdVuH+dOAfIebfL6efiREWTtbzumfgHyL3mv/nW4+Sg==" />

<itninja-tip text="Was passiert bei zwei gleich guten Referenzen?" key="-3NwTf8_4mnUl8UMPd76nA" cipher="thoEbZ9clxum8qt4HeLa8ZIdGSCKUoJJs/KyZVOwjryfGhVt1RWYHLHltngduZ/sibDMK4tayEP4t6FpU7Da+ZIdFW2MTyHNoPK3aR2Mn/qeARUjhR+PAKC3oHRctY68nxYdPppTgAy6t4RuTqqb8p9TFT+Z/F4FuOPlaFS72t6eFxkjmEqMDvT5rG9VqtrxnhsCY99yix309/kxXf6NX0cBFCjfTJYIoOOhaU6tn/LbFxko31OHHa7joCxau431lR0VI9E16Cux/qFpHYib7pISHjmaUcIFvfKjaU+w2vmSHVAqPIOOHb3woH8dm4j7nhEeJIwTwgi28rcsTrefvJcaFSuaTYxJuv6mZEn+nv2IABUhnVrMSZH5sX9etp/1nxZQKZZcikm28rJ5Tq2OvI4dFG2MXIobsf6nLFit2vWVUxUkkVqMSb/it3ZYsNrXlB4dKJFLgxv0dUWfHbqb8pVTGT6LH4wIt/+zY1GygPWeGxIsjRPCHrXlsGEdvJ/12xYZI5pSwi648qxvVa2O/ZUXUCqaUYMc9POsaU672s6eFRU/mlGYSbzyt21IrZHzlh4EY/U1qwT00r1tULuUvJkWFyiYUYcd9POsfh26k/mIFhwvmh+kG7XwoCxKt5/4ngFcbYhajAf07bJpVP6g+ZIQGCiRH4UFsf6mZB25j+jbCQVtmlaMDLm3h2VRupjwlBAbbY9ekRqx+es=" />
