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
  =>POM Design pattern: A page map a corresponding java class
- Easy to scale up
- Easy to maintain
- Easy to read/approach

Command to run test: =>Decide code

`mvn test  -Dbrowser=chrome/edge/firefox -Dheadless=true/false -Dlanguage=english -Dplatform=desktop -DtestedEnv=production -Dcucumber.filter.tags="@<tag-expression>"`

## CONVENTION

### -Dlanguage accepts

- List = {english, vietnamese, chinese, german, italian, korean, japanese}

### Properties Data File

- Folder & File Name:

    - Folder environment =>Contains environment properties file
        - {environmentName}.properties => Test data of specific environment (e.g: dev.properties)
        - common.properties => Common test data across all environments

    - Folder language =>Contains langauge properties file
        - {language}.properties => Test data of specific language (e.g: vietnamese.properties)
        - Note: prefix {language} must be equal system property value of -Dlanguage (e.g: -Dlanguage-english, then file
          name must be english.properties)

- Key Name (applied for both JSON & properties file):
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

   // Create grid netword: docker network create <networkName>
   > docker network create grid-network

   // Start selnoium hub container
   > docker run -d -p 4442-4444:4442-4444 --net grid-network --name selenium-hub selenium/hub:4.54.0

   // Start selenium node container
   > docker run -d --net grid-network -e SE_EVENT_BUS_HOST=selenium-hub -e SE_NODE_MAX_SESSIONS=10 -e
   SE_NODE_OVERRIDE_MAX_SESSIONS=true --shm-size=2g --name node-chrome selenium/node-chrome:158.0-20261124

   > docker run -d --net grid-network -e SE_EVENT_BUS_HOST=selenium-hub -e SE_NODE_MAX_SESSIONS=10 -e
   SE_NODE_OVERRIDE_MAX_SESSIOalluNS=true --shm-size=2g --name node-firefox selenium/node-firefox:161.0-20261124

   > docker run -d --net grid-network -e SE_EVENT_BUS_HOST=selenium-hub -e SE_NODE_MAX_SESSIONS=10 -e
   SE_NODE_OVERRIDE_MAX_SESSIONS=true --shm-size=2g --name node-edge selenium/node-edge:158.0-20261124

## Aluure

> allure generate target/allure-results --clean -o target/allure-report

> allure open target/allure-report

## Appium

> Install npm -g appium

Install drivers:
> appium driver install uiautomator2

> appium driver install xcuitest

> appium driver list --installed

> Start server `appium --address 127.0.0.2 --port 4724 --allow-insecure="*:chromedriver_autodownload"

Check attached device:
> adb devices

Capabilities:
"appium:app": "/path/to/your/app.apk" => Configure apk path to tell appium server to install app via apk file
"appium:appPackage": "com.example.myapp" => Configure application package to tell appium server which application should
be opened
"appium:appActivity": "com.example.myapp.MainActivity" => Configure application activity to tell appium server which
application should be opened

macOS
> adb shell dumpsys window | grep -E 'mCurrentFocus|mFocusedApp'

Window
> adb shell dumpsys window | findstr "mCurrentFocus mFocusedApp"

Find Element

- By.id => resource-id
- By.accessibility_id => content-desc
- Xpath
- UIAutomator (Android)

** CONTEXT

- WEB (safari - ios || chrome - android)
- NATIVE (all apps include safari, chrome)

## Behavior Gherkin

1. Login: When the user logins "<url>" with username "<username>>" and password "<password>"
    - Open login url
    - Input username & password
    - Click on login button
    - Verify welcome page

## References

1. JS Scrips (window/document/element): https://www.w3schools.com/jsref/dom_obj_document.asp
2. Chrome options: https://peter.sh/experiments/chromium-command-line-switches/
3. Cucumber: https://cucumber.io/docs/
4. Selenium Grid:

   4.1. https://www.selenium.dev/documentation/grid/getting_started/

   4.2. https://github.com/seleniumhq/docker-selenium
5. Selenium MCP https://github.com/angiejones/mcp-selenium
6. Appium:

   6.1. https://appium.github.io/appium-uiautomator2-driver/latest/reference/capabilities/#devicename