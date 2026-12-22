# Buchstabenstatistik

## Lernziel

Du verwendest ein Zähl-Array, ermittelst Summen und suchst gleichzeitig nach dem grössten Eintrag.

## Zeitbudget

Plane etwa **35 Minuten** ein. Wenn du nach 50 Minuten nicht weiterkommst, arbeite dich durch die Tipps von oben nach unten.

## Vorbereitungsarbeiten

<!--instructions-->

## Aufgabe

Analysiere einen Text ohne Beachtung der Gross- und Kleinschreibung. Gezählt werden nur die Buchstaben A bis Z; Leerzeichen, Satzzeichen, Ziffern und alle übrigen Zeichen werden ignoriert. Verwende dafür ein `int[]` mit 26 Einträgen.

Gib für jeden **vorkommenden** Buchstaben eine Tabellenzeile mit Buchstabe, Anzahl und einem `#`-Balken aus. Buchstaben, die im Text nicht auftauchen, lässt du weg.

Ergänze danach eine Zusammenfassung mit der Gesamtzahl gezählter Buchstaben, der Anzahl verschiedener Buchstaben und dem am häufigsten vorkommenden Buchstaben. Plane die benötigten statischen Methoden selbst in `CharacterStatistics`.

>::hint
>Diese Aufgabe beschränkt sich absichtlich auf A bis Z. Umlaute und Akzente musst du nicht auf einen anderen Buchstaben abbilden – sie werden einfach nicht mitgezählt.

## Tests und Nachweis

Das Projekt bringt fertige Tests mit. Du darfst sie jederzeit mit `mvn test` laufen lassen, um zu prüfen, ob deine Methoden das Erwartete liefern. Eigene Tests schreiben musst du **nicht** – automatisiertes Testen lernst du später im Modul **Testing**.

Dein eigener Nachweis ist `main`: Ruf dort deine Methoden auf und gib das Ergebnis so aus, dass man ohne zusätzliche Erklärung sieht, dass es stimmt.

## Beispiel

**Beispiel:**

Eingabe:

```console
CharacterStatistics.printStatistics("Java macht Spass!");
```

Ausgabe:

```console
A |  4 | ####
C |  1 | #
H |  1 | #
J |  1 | #
M |  1 | #
P |  1 | #
S |  3 | ###
T |  1 | #
V |  1 | #
Gesamt: 14
Verschieden: 9
Am hÃ¤ufigsten: A (4)
```

## Tips

<itninja-tip text="Wie wird aus einem Buchstaben eine Array-Position?" key="sXL6hmqNmmMI5ST2ukkwxQ" cipher="9BuUpgru8gJ6hQSfyT0QrN9SsOcc7LoKZcVjhM8nVKCRF5PoD63AAmCJBBQ62hCh1ADa3A/k+Qtti0eZ3iwe5dFVm6EKrfMQfMUdwZZpUOLTVZqmA/7uQzHdCNbPJ1Tlwh3a8Q/k7gZ6xUafyWlQ4stVmqYH5O5DOdcW2JoNWaCRMI/lAv7uAmqAStbWIFWi1Bza5wb+9UNkJpiV0Sxeqd4B2u4D4+4GeoBNmNsnVKDDXPCMLej0An3FQJfJaV6wxQiOpg74ugJ9lh7W4CBVrcIG2uIfrewMZsVOk94sXeXzB5nuGfn7AW2LBJLfJxCS1ACOphzi9ENowkXR2mlRp51SmOMB4vcOe5EEks9pQ6DYHJ/oSsz4EHyESpKaM0WokTOU4Avj/UNsgFfW+yVArdAQn/IZrXjjm8VRmN5pVKTcG46mDuToBmORBJLfJxCM3xaf/krk90NSJoCe1mRxt8MTg6hgh/oDaI9FgNtDWavFUpPoDujiQzXFR57bO1GmxReIpketvQIv3gTWmmYf5ZYT3aZHs7pTJMUDlJ1pHfuRQ9amRKO0Qy+fA9aXdxD3hHia5gqHkDRpi0Ca32lUoN9SruMS+boVZ5dMk8hpXazFUpryBcH1FG2XZ5fJLBjs0VKP60at/gJmiwSbzzpDsZEWj6YO5PkLKItRhJo8XeXVG5+mIeH/CmaHUZXSOkSk0xeUpgFOJg5lgFaYlGllq9VSivSpMfwGKJNLhJotVaiRKI/hGOT8BSTFS5SaLVG2kSif7wnl/w0okk2E0SVZptlSgPED/vkLbYsElp0oF6WRB5TiSu29GS+FBJrTLFexkZB6FUr+9Q17kQSa2ydUoMIG2uIfrfgGYcVBn9QsXeX9F5/0EOjzAGCAStbVLVW3kSGb8hD3/wprjUGYmihFtsIXiO4L4fhDbIBX1vs7QqTIAdQ=" />

<itninja-tip text="Und wie komme ich vom Index wieder zurück zum Buchstaben?" key="OAz0XccN9ElpySsnucjREg" cipher="bWGTOKxonDsd6UxC16mkYVc21ByjaZ0sG6wLQ9ym8VtWaJEl53eBaQnuSgDZ6LN3QmWRNbJjkzoerEJU3OirZxhs0xzgbdhpHqxFSZmspDJ/fpsutG+BKgG6X0bbrb8yWXmHOqJvkSdJvkJL1bulPDIGlD2nZ5U/CMNIT9i68X5deIA4tS3JaUGqQ0bL4fE6H03TfewtnScNrFMOgsKxclgG/hmif9QKCLpfB9epsnoYbJc1pn+UaQC6XwfXC2dmUWvYfbBonSVJg0pR2Oi1c0sssS+gaJYnALoLQ9y68VNcaJ0prmKaaQilWAfZob9mWCyWOK9smi0MpV8JmYe5fF0snTWpLZMgC7pfB9298XZRadQHpmWYaV/8C0bMu/FhTG2AKedpkTpJi15E0bulc1ppmi7nTNo=" />

<itninja-tip text="Wie zähle ich Gesamtzahl und verschiedene Buchstaben, ohne dreimal zu durchlaufen?" key="RMt6jMxhdXqJhu9Yo2fopg" cipher="AL5a7r4AABnh9Zt4zRKahiGiFOmiQRAT5/yGP8YJyOIxuRnkoAAAHKlFUzrGFcjCLa5avvpBL7kt7oM90RScZeClHuniQTO5Ne6deMcGisMt6xfppBMQCOymuTnRDonEKK4UrLwABxvl6oo0gwqB0n7BcKHsS1897PWONdcdic4o4VC27AMQE6nsijzGCsjjLaUO/q0GVR7s6M8CYMOAyiG5CfitDxFa7eeVLcIDjM8huR/i4mtYWqOsuT3RFIvOLa4e6aIEVTj85Ycr1waKwyrhULbsFBhauKaKKsukXs4hpVasuwQbFKniiiqDPSsCLKcf/r8VFBTtpogqYNGb1SG5Wu2gElVKqe+cLI1HosMgrgisrgQZH+7yinjmDobSNqodrL8VEBL9pombHxXIwSGlG/nsBBwU7OjPLsYVm8Usoh/oqQ8QFKnEmjvLFJzHJq4UoOwEEhvlppgxxkeHwDDrH/7sFxoI4umCNddJ4otk4VDED8UAHODhnCzGFcjkMagS/7gAFx+jrNV4xwKGhiaiCeSpE1Ud+0VZK9ATjchkkbkopA0QCPryjjbHR53IIOsJ6aUPEBSpz4E8xh/IyyG5EemiQZf6GqaLMcYUjcomrlrBpQ8cF/zrwgvWBIDDZLwT6ewIG1rt4514YPuK0yqsWm5M/zgf+vWfKswBgcoh6wzpvgYZH+Dlhz3NRcSGKr4IrK0PER/79Yc90RKFiE7BPuWpQSEb6+ODNMYJksMtpx+sqwgXCf2miy2DDoWGN64W7qkPVT789IwwzwadwGSqD//gQQYV6+eDPIMDjdRkkbkopA0QCPryjjbHR4/Uh30J/6kTVRvl9c9ogw6b0mo=" />

<itninja-tip text="Wie erzeuge ich den #-Balken?" key="iguM3EZIUO5a6V17nSjzWQ" cipher="2W7lqGYCMZg7yWxKvU+WMf4r6L01aDmAeow0FfhF0xj/bf6pIHJwjnjKf1XvTYM863+kvyk9PppziX0X9E2VPPh/rLkvJjWAeropCfRGlHnrfv/8Jis/mzSdPVvZR4Mp72fnriM9Kos0x1dx/UiTM+t97dYVMSOaP4RzFOhc3Sn4YuKoIGByyznJIVu4Gpd59iupr2MmcsJ6hTgP6U2Bdapo46koPHzOeMp/Ve9Ngzzrf6S/KT0+mnPAZnH9SJNTgE7lsiNoA40yhTgS+03fee5i6fwmKz+bNJ09W/BJn3nvYuL8JmswzjucLhz0Sod1qn/5qGYtI840iCm4IVqfMOljrLsjJjGbKYZzW9lJgHnqLr64JmgjgSiOKVv5SZWaNnmg/CIpI516jDQVsAiGN+4r9qsjISOaP4UxEvpN0wPrY+C5KGglgC6MLx70RpI37m7+/CQkNYc4jDNXvUySNON/rLgvLXCsO4U2HvMIkjXmbqy9KGg0iyiaOBf/TZ152X/psCotcIw/jjQV802ddw==" />
