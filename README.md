# TP Web Services – Technologie XML et Web Services

Dépôt créé pour les travaux pratiques des web services du module **Technologie XML et Web Services**.


## Tp bank service
### les tests SoapUi
<img src="images/conversion.png"/>
<img src="images/getAccount.png"/>
<img src="images/listAccounts.png"/>
### les tests client java
<img src="images/clientBank.png"/>


### Utilisation

1. Placer le WSDL (et les XSD importés) dans `src/main/resources/wsdl/`.
2. Générer le code : `mvn generate-sources`
3. Dans IntelliJ : clic droit sur le projet, puis **Maven → Reload project**.
4. Si besoin, marquer `target/generated-sources/cxf` comme **Generated Sources Root**.

> **Remarque :** CXF 4.x génère des classes `jakarta.*` et nécessite Java 17 ou supérieur. Pour du code `javax.*` (Java 8/11), utiliser CXF 3.6.x.
