# Convertisseur XML / JSON / YAML

Application de bureau JavaFX réalisée dans le thème de l'échange de données et de l'interopérabilité.

## Fonctionnalités

- Conversion XML vers JSON
- Conversion JSON vers XML
- Conversion XML vers YAML

## Technologies

- Java (compilation en version 17)
- JavaFX 21 et FXML
- Jackson (XML, JSON, YAML)
- Maven

## Structure

```
src/main/java/module-info.java
src/main/java/org/application/   Main.java, Controller.java
src/main/java/org/converter/     classes de conversion
src/main/resources/org/application/Main.fxml
```

## Lancer le projet

Prérequis : JDK 17 ou plus.

```bash
git clone https://github.com/VOTRE_NOM/xml-json-yaml-converter.git
cd xml-json-yaml-converter
./mvnw clean javafx:run
```

Sous Windows (PowerShell) : `.\mvnw.cmd clean javafx:run`

## Exemple

Entrée XML :

```xml
<etudiant><nom>Ali</nom><age>20</age></etudiant>
```

Sortie JSON :

```json
{
  "etudiant" : {
    "nom" : "Ali",
    "age" : "20"
  }
}
```

## Limites

- Les valeurs issues du XML sont des chaînes de caractères.
- La distinction entre attributs et balises XML n'est pas conservée.
- Les clés JSON doivent être des noms de balises XML valides.

## Auteur

Berradi Yahya
