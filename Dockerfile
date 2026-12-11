# ---------- Stage 1 : build ----------
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /build

# (a) Ce qui change RAREMENT d'abord : les dépendances (leçon 3, le cache)
COPY pom.xml .
RUN mvn -B dependency:go-offline

# (b) Ce qui change SOUVENT ensuite : le code
COPY src ./src
RUN mvn -B package -DskipTests          # les tests sont déjà lancé dans le fichier ci.yml

# ---------- Stage 2 : runtime ----------
FROM eclipse-temurin:25-jre AS runtime
WORKDIR /app
RUN useradd --system --no-create-home adminflow   # crée un utilisateur système, sans dossier personnel
USER adminflow
COPY --from=build /build/target/adminflow-0.0.1-SNAPSHOT.jar app.jar
CMD ["java", "-jar", "app.jar"]