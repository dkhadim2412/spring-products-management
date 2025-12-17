**Products Management**

Petit service REST en Spring Boot pour gérer des produits (CRUD basique).

**Résumé**: Ce projet expose une API simple pour créer, lister, récupérer et supprimer des produits. Il utilise Spring Boot, Spring Data JPA, MySQL et Lombok.

**Prérequis**
- **Java**: JDK 17
- **Maven**: le wrapper Maven est inclus (`./mvnw`)
- **Base de données**: MySQL (ou adapter `spring.datasource.url` pour une autre base)

**Configuration**
- Fichier principal: `src/main/resources/application.properties`
- Par défaut la configuration pointe vers:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/productsdb
spring.datasource.username=root
spring.datasource.password=xxxxx
```

Changez les valeurs (`url`, `username`, `password`) avant de démarrer en production.

**Compilation et lancement**

- Démarrer avec le wrapper Maven (macOS / Linux):

```bash
./mvnw spring-boot:run
```

- Construire le jar puis l'exécuter:

```bash
./mvnw clean package
java -jar target/products-management-0.0.1-SNAPSHOT.jar
```

