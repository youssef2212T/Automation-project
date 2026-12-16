# Cucumber (BDD) Setup Guide

This project now describes its 26 test cases in plain English (Gherkin) and runs them with
Cucumber on top of the existing Selenium + TestNG + Allure framework.

## 1. The idea in one picture

```
 feature file (plain English)          step definitions (Java glue)           page objects (Selenium)
 ----------------------------          ----------------------------           -----------------------
 When I add the "blueTop"      --->    @When("I add the {string}      --->    HomePage.addProductToCart(id)
 product to the cart                   product to the cart")                  ElementActions.jsClick(...)
```

* A **feature file** says WHAT is tested, in business language. Anyone can read it.
* A **step definition** says HOW a sentence is executed. It contains no locators.
* A **page object** knows the page (locators and actions). Unchanged from before.
* **Test data** still comes from JSON, so feature files contain only keys such as `"blueTop"`.

## 2. Step-by-step: what was added and why

### Step 1 - Dependencies (`pom.xml`)
| Dependency | Purpose |
|---|---|
| `cucumber-java` | the `@Given/@When/@Then` annotations and hooks |
| `cucumber-testng` | lets TestNG run Cucumber scenarios (keeps `testng.xml` as the test manager) |
| `cucumber-picocontainer` | creates ONE `TestContext` per scenario and injects it into every step class |
| `allure-cucumber7-jvm` | sends each scenario and each Gherkin step to the Allure report |

`allure-testng` was removed: with Cucumber, the Allure Cucumber plugin reports the results. Using both would
report every scenario twice.

### Step 2 - Feature files (`src/test/resources/features/`)
Six files, 26 scenarios (TC01 - TC26). Each scenario is a list of `Given / When / Then` lines.
The `@SEVERITY=blocker|critical|normal|minor` tag above a scenario sets its severity in Allure.

### Step 3 - Step definitions (`src/test/java/stepdefinitions/`)
Seven classes, one per area (Authentication, Product, Cart, Checkout, Contact, Footer, Common).
Each method is tied to a sentence:

```java
@When("I add the {string} product to the cart")
public void iAddTheProductToTheCart(String productKey) {
    new HomePage(ctx.driver()).addProductToCart(TestData.product(productKey).id());
}
```
`{string}` captures whatever is in quotes in the feature file. Assertions use TestNG `Assert`.
Page objects hold no state, so a step simply creates the page object it needs.

### Step 4 - Shared state (`context/TestContext.java`)
Steps run in separate methods and classes, so something must carry data between them: the WebDriver, the
current user, and the name of the product just added. PicoContainer creates one fresh `TestContext` per scenario
and passes it to each step class through its constructor, so scenarios never share state.

### Step 5 - Hooks (`hooks/Hooks.java`)
* `@BeforeAll` writes the Allure "Environment" widget (browser, URL, OS, Java).
* `@Before` opens a new browser for the scenario.
* `@After` attaches a screenshot and URL if the scenario failed, deletes any user the scenario created,
  and always closes the browser.

### Step 6 - Runners (`src/test/java/runners/`)
One small class per feature file:
```java
@CucumberOptions(features = "classpath:features/cart.feature",
                 glue = {"stepdefinitions", "hooks"},
                 plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"})
public class CartRunner extends AbstractTestNGCucumberTests { }
```
`features` = which file to run, `glue` = where to find step definitions and hooks,
`plugin` = console output + the Allure plugin.

### Step 7 - TestNG XML (`testng.xml`)
Lists the six runners, one `<test>` block each. TestNG still manages the run, as the project brief requires.

### Step 8 - Reusable flow (`flows/UserFlows.java`)
The full registration sequence, used both by the "register the user" step and by the precondition that creates
a user through the UI when the REST API is unavailable.

## 3. Folder map

```
src/main/java      framework/  pages/  models/  utils/        (unchanged, minus comments)
src/test/java
   context/        TestContext
   hooks/          Hooks
   flows/          UserFlows
   stepdefinitions/  7 step classes
   runners/        6 TestNG runners
src/test/resources
   features/       6 .feature files (26 scenarios)
   testdata/       JSON test data
testng.xml         master suite
```

## 4. Running

Terminal (needs Maven on the PATH):
```
mvn clean test
mvn allure:serve
```
IntelliJ: open `testng.xml`, click the green arrow next to the suite. Or open the Maven tool window,
Lifecycle, select `clean` and `test`, Run; then Plugins > allure > `allure:serve`.

Other browser: `mvn clean test -Dbrowser=chrome`.

In the Allure report, open **Behaviors** to see Feature > Scenario, and click a scenario to see every
Gherkin step with the page-object steps nested inside and a screenshot on failure.

## 5. Adding a new scenario

1. Write it in a `.feature` file using existing sentences (copy them exactly).
2. If you need a sentence that does not exist yet, add a method with a matching `@Given/@When/@Then`.
3. Put any new data in `src/test/resources/testdata/*.json` and read it with `TestData`.

Avoid `/` and `( )` in step text: Cucumber treats them as special characters.

## 6. Installing Maven on Windows

1. Download the Binary zip archive of the latest 3.9.x from https://maven.apache.org/download.cgi
2. Extract it to `C:\Tools\` so that `C:\Tools\apache-maven-3.9.x\bin\mvn.cmd` exists.
3. Start menu > "Edit the system environment variables" > Environment Variables.
4. Under User variables, New: name `JAVA_HOME`, value = your JDK folder (for example `C:\Program Files\Java\jdk-25.0.3`).
5. Select `Path` > Edit > New > `C:\Tools\apache-maven-3.9.x\bin` > OK on every window.
6. Close and reopen IntelliJ (or any terminal), then run `mvn -v`. It should print the Maven and Java versions.
