FROM openjdk:17-jdk
VOLUME /tmp
COPY /target/productcatalogservice-0.0.1-SNAPSHOT.jar productcatalogservice.jar

HOST_PORT:CONTAINER_PORT
EXPOSE 9090:9090

#INSTALLING UTILITIES
RUN apt-get update
RUN apt-get install -y gcc
RUN apt-get install -y curl


ENTRYPOINT ["java", "-jar", "productcatalogservice.jar"]