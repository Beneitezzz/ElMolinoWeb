# Etapa 1: Compilación (Build) con Java 25
# Usamos la imagen que tiene Maven y Java 25
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY . .
# Usamos 'mvn' directo, no './mvnw' para evitar problemas
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Run) con Java 25
FROM eclipse-temurin:25-jre
WORKDIR /app
# Copia el .jar generado en la etapa anterior
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]