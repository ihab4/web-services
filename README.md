# TP Web Services – Technologie XML et Web Services

Dépôt créé pour les travaux pratiques des web services du module **Technologie XML et Web Services**.

## Génération du code Java à partir d'un WSDL

Le plugin **Jakarta JAX-WS** d'IntelliJ IDEA nécessite la version **Ultimate**. Ce projet utilise à la place le plugin Maven **Apache CXF (`cxf-codegen-plugin`)**, qui fonctionne avec toutes les éditions d'IntelliJ IDEA (y compris Community) et en ligne de commande.

### Configuration du `pom.xml`

```xml
<properties>
  <cxf.version>4.0.5</cxf.version> <!-- vérifier la dernière version 4.x sur Maven Central -->
</properties>

<dependencies>
  <!-- Nécessaires à l'exécution du client généré -->
  <dependency>
    <groupId>org.apache.cxf</groupId>
    <artifactId>cxf-rt-frontend-jaxws</artifactId>
    <version>${cxf.version}</version>
  </dependency>
  <dependency>
    <groupId>org.apache.cxf</groupId>
    <artifactId>cxf-rt-transports-http</artifactId>
    <version>${cxf.version}</version>
  </dependency>
</dependencies>

<build>
  <plugins>
    <plugin>
      <groupId>org.apache.cxf</groupId>
      <artifactId>cxf-codegen-plugin</artifactId>
      <version>${cxf.version}</version>
      <executions>
        <execution>
          <id>generate-sources</id>
          <phase>generate-sources</phase>
          <goals>
            <goal>wsdl2java</goal>
          </goals>
          <configuration>
            <sourceRoot>${project.build.directory}/generated-sources/cxf</sourceRoot>
            <wsdlOptions>
              <wsdlOption>
                <wsdl>${project.basedir}/src/main/resources/wsdl/service.wsdl</wsdl>
                <extraargs>
                  <extraarg>-client</extraarg>
                  <extraarg>-p</extraarg>
                  <extraarg>com.example.ws.generated</extraarg> <!-- À MODIFIER -->
                  <extraarg>-verbose</extraarg>
                </extraargs>
              </wsdlOption>
            </wsdlOptions>
          </configuration>
        </execution>
      </executions>
    </plugin>
  </plugins>
</build>
```

### À personnaliser

- **Package de destination** : remplacer `com.example.ws.generated` dans la balise `<extraarg>` qui suit `-p` par le package de votre projet (ex. `ma.ensa.tp.ws`).
- **Fichier WSDL** : adapter le chemin `src/main/resources/wsdl/service.wsdl` au nom réel de votre fichier.

### Utilisation

1. Placer le WSDL (et les XSD importés) dans `src/main/resources/wsdl/`.
2. Générer le code : `mvn generate-sources`
3. Dans IntelliJ : clic droit sur le projet, puis **Maven → Reload project**.
4. Si besoin, marquer `target/generated-sources/cxf` comme **Generated Sources Root**.

> **Remarque :** CXF 4.x génère des classes `jakarta.*` et nécessite Java 17 ou supérieur. Pour du code `javax.*` (Java 8/11), utiliser CXF 3.6.x.
