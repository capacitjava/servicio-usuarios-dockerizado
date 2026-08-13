FROM eclipse-temurin:21
EXPOSE 7575
ADD target/servicio-usuarios-dockerizado.jar servicio-usuarios-dockerizado.jar
ENTRYPOINT ["java","-jar","/servicio-usuarios-dockerizado.jar"]