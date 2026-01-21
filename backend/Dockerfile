# Usamos una imagen que ya tiene Java 17 y Maven
FROM maven:3.9.6-eclipse-temurin-17

# Creamos el directorio de trabajo
WORKDIR /app

# Exponemos el puerto de Spring
EXPOSE 8080

# Este es el comando que correrá.
# Spring Boot DevTools se encargará de reiniciar
# cuando detecte cambios en el código que montamos
# desde docker-compose.yml
CMD ["mvn", "spring-boot:run"]