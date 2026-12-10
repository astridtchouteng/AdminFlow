# Image de départ : un Linux minimal avec seulement le JRE Java 25 (pas de compilateur)
FROM eclipse-temurin:25-jre

# Dossier de travail dans l'image
WORKDIR /app

# Copie TON jar (déjà construit par Maven sur ta machine) dans l'image
COPY target/adminflow-0.0.1-SNAPSHOT.jar app.jar

# Commande lancée au démarrage de chaque conteneur
CMD ["java", "-jar", "app.jar"]