# CarbonX

## Requirements

For building and running the application you need:

- [JDK 11](https://www.oracle.com/in/java/technologies/javase/jdk11-archive-downloads.html)
- [Maven 3](https://maven.apache.org)

## Quickstart

- [Clone](https://www.git-scm.com/docs/git-clone) the repository using) git
  clone https://github.com/sSSupplyChain/carbonx-edm
- Install [Oracle JDK11](https://www.oracle.com/in/java/technologies/javase/jdk11-archive-downloads.html) to help us
  build Java code
- Install [Maven 3.6.0](https://maven.apache.org/install.html) to help manage our dependencies
- Configure necessary Application configuration values as Environment variables like below. All required variables
  details are given in "Environment Variables" section.
    - export CARBONX_DATASOURCE_URL="<url>"
- Build and Run from your project directory
- mvn spring-boot:run

## Quickstart with IDE

We recommend using [IDEA](https://www.jetbrains.com/idea/) so these steps assume the use of that IDE.

- [Clone](https://www.git-scm.com/docs/git-clone) the repository using) git
  clone https://github.com/sSSupplyChain/carbonx-edm
- Install [Oracle JDK11](https://www.oracle.com/in/java/technologies/javase/jdk11-archive-downloads.html) to help us
  build Java code
- Install IntelliJ IDEA, Eclipse or STS any IDEA supporting maven framework.
- Open IDEA and select "Open Project", choosing `src/` from the project directory as the IDEA project location
- In the bottom right, IDEA will tell you "Maven projects need to be imported" - select "Import Changes"
- Create a [Run Configuration](https://www.jetbrains.com/help/idea/run-debug-configurations-dialog.html) for Maven,
  specifying `spring-boot:run` as the "Command Line" value in the "Parameters" pane
- Configure necessary Application Configuration values as Environment variables
- Running the application will use [Maven](https://maven.apache.org/) to install all dependencies, and then
  use [Java](https://www.java.com/) to run the application.

## Environment Variables

| Name | value                                      |
| ------ |--------------------------------------------|
| CARBONX_DATASOURCE_URL | jdbc:postgresql://<db_host>:5432/<db_name> |
| CARBONX_DATASOURCE_USERNAME | <db_username>                              |
| CARBONX_DATASOURCE_PASSWORD | <db_password>                              |
| CARBONX_BLOB_FOLDER_PREFIX | <blob_folder_prefix> e.g. carbonx-dev      |