FROM adoptopenjdk/openjdk11

MAINTAINER Fabian Perez <fperezv@payqa.dev>

ADD payqa-mipichanga-ws-dataaccess-api/target/payqa-mipichanga-ws-dataaccess.jar payqa-mipichanga-ws-dataaccess.jar

ENTRYPOINT ["java", "-jar", "payqa-mipichanga-ws-dataaccess.jar"]