FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src/Main.java ./src/Main.java

RUN javac -d out src/Main.java

EXPOSE 8080

CMD ["java", "-cp", "out", "Main"]
