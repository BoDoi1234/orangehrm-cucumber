# orangehrm automation project
DEVELOP AUTOMATION PROJECT:
1. Tools: Selenium WebDriver
2. Programing Language: Java ()
3. Framework: TestNG/Maven

Build
- Multiple browsers
- Multiple language
- Multiple platform
- Multiple test environment
  => POM Design pattern: A page map a corresponding java class
- Easy to scale up
- Easy to maintain
- Easy to read/approach

Command to run test: ⇒ Decide code
`mvn test -Dtest=<className> -Dbrowser=chrome/edge/firefox
 -Dheadless=true/false -Dlanguage=english -Dplatform=desktop -DtestedEnv=prod`
`mvn test -Dtest=<className>#<methodName> -Dbrowser=chrome/edge/firefox -Dheadless=true/false -Dlanguage=english -Dplatform=desktop -DtestedEnv=prod`

## CONVENTION

### -Dlanguage accepts

- List = {english, vietnamese, chinese, german, italian, korean, japanese}

### Properties Data File

- Folder & File Name:

  - Folder environment => Contains environment properties file
    - {environmentName}.properties => Test data specific environment (e.g: dev.properties)
    - common.properties => Common Test data across all environments

  - Folder language => Contains language properties file
    - {language}.properties => Test data specific language (e.g: vietnamese.properties)
    - Note: prefix {language} must be equal system property value of -Dlanguage (e.g: -Dlanguage=english, then file name must be: english.properties)

- Key Name (applied for both json & properties file): 
  - lower case
  - separator of each word is underscore (_)

## Selenium Grid
Selenium Grid

1. JAR
2. DOCKER: Image | Container
   // Pull Hub image
   > docker pull selenium/hub:4.54.0

   // Pull node images
   > docker pull selenium/node-chrome:158.0-20261124
   > docker pull selenium/node-firefox:161.0-20261124
   > docker pull selenium/node-edge:158.0-20261124

   // Create grid network: docker network create <networkName>
   > docker network create grid-network

   // Start selenium hub container
   > docker run -d -p 4442-4444:4442-4444 --net grid-network --name selenium-hub selenium/hub:4.54.0

   // Start selenium node container
   >docker run -d --net grid-network -e SE_EVENT_BUS_HOST=selenium-hub -e SE_NODE_MAX_SESSIONS=10 -e SE_NODE_OVERRIDE_MAX_SESSIONS=true --shm-size=2g --name node-chrome selenium/node-chrome:158.0-20261124

   >docker run -d --net grid-network -e SE_EVENT_BUS_HOST=selenium-hub -e SE_NODE_MAX_SESSIONS=10 -e SE_NODE_OVERRIDE_MAX_SESSIONS=true --shm-size=2g --name node-firefox selenium/node-firefox:161.0-20261124

   >docker run -d --net grid-network -e SE_EVENT_BUS_HOST=selenium-hub -e SE_NODE_MAX_SESSIONS=10 -e SE_NODE_OVERRIDE_MAX_SESSIONS=true --shm-size=2g --name node-edge selenium/node-edge:158.0-20261124

## References
   1. JS Scrips (window/document/element): https://www.w3schools.com/jsref/dom_obj_document.asp
   2. Chrome options: https://peter.sh/experiments/chromium-command-line-switches/
   3. Selenium Grid:

      3.1. https://www.selenium.dev/documentation/grid/getting_started/

      3.2. https://github.com/seleniumhq/docker-selenium