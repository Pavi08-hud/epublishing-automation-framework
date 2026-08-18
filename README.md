\# ePublishing Automation Framework



\## Overview



The \*\*ePublishing Automation Framework\*\* is a Java-based test automation framework developed to automate functional testing of an ePublishing application.



The framework follows a structured automation approach using \*\*Page Object Model (POM)\*\*, \*\*Cucumber BDD\*\*, reusable action classes, step definitions, test data, and automated reporting.



It is designed to improve test execution efficiency, maintainability, reusability, and regression testing coverage across key ePublishing functionalities.



\## Key Features



\* Automated functional testing for ePublishing workflows

\* Page Object Model (POM) architecture

\* Cucumber BDD feature files

\* Reusable action classes

\* Step definition implementation

\* Centralized test data management

\* Automated test execution using Maven

\* Screenshot and reporting utilities

\* Structured test runner configuration

\* Modular and maintainable automation design



\## Technology Stack



| Technology         | Purpose                              |

| ------------------ | ------------------------------------ |

| Java               | Automation programming language      |

| Selenium WebDriver | Web UI automation                    |

| Maven              | Build and dependency management      |

| Cucumber BDD       | Behavior-driven test scenarios       |

| Page Object Model  | Maintainable page interaction design |

| Excel              | Test data management                 |

| Extent Reporting   | Test execution reporting             |



\## Framework Architecture



The framework is organized into separate layers to improve maintainability and reusability.



```text

src/test/java/

│

├── hooksreport/

│   └── Test hooks and reporting integration

│

├── nReport\_Action/

│   └── Reusable application actions

│

├── nReport\_Feature/

│   └── Cucumber feature files

│

├── nReport\_POM/

│   └── Page Object Model classes

│

├── nReport\_Stepdefinition/

│   └── Cucumber step definitions

│

└── nReport\_Utility/

&#x20;   ├── Test runner

&#x20;   ├── Test input management

&#x20;   ├── Screenshot utilities

&#x20;   └── Reporting utilities

```



\## Project Structure



```text

ePublishingApp/

│

├── src/

│   └── test/

│       └── java/

│           ├── hooksreport/

│           ├── nReport\_Action/

│           ├── nReport\_Feature/

│           ├── nReport\_POM/

│           ├── nReport\_Stepdefinition/

│           └── nReport\_Utility/

│

├── test-data/

│   └── ReferenceData.xlsx

│

├── pom.xml

├── .gitignore

└── README.md

```



\## Automation Areas



The framework contains automated scenarios covering multiple ePublishing functionalities, including:



\* Landing page

\* Book workflows

\* Edited book workflows

\* Edit history

\* Equation handling

\* Figure handling

\* Figure/Table functionality

\* Footnotes

\* Reference management

\* DOI references

\* Tables

\* Comments

\* Quick links

\* Insert URL/link functionality

\* Text styling

\* Toolbar functionality

\* Context menu

\* Zoom functionality

\* Other ePublishing workflows



\## Page Object Model



The framework uses the \*\*Page Object Model (POM)\*\* pattern to separate application page interactions from test logic.



This approach helps:



\* Reduce code duplication

\* Improve maintainability

\* Reuse page-level actions

\* Simplify test updates when the UI changes

\* Keep automation code organized



\## Cucumber BDD



Cucumber feature files are used to describe test scenarios in a readable BDD format.



The framework separates:



\*\*Feature → Step Definition → Action → Page Object\*\*



This separation makes test scenarios easier to understand and maintain.



\## Test Data



Test data is maintained separately from the automation logic.



The project includes:



```text

test-data/

└── ReferenceData.xlsx

```



This approach allows test data to be updated without modifying the core automation implementation.



\## Reporting



The framework includes reporting and screenshot utilities to support test execution analysis.



The reporting components include:



\* Extent reporting utilities

\* Screenshot capture utilities

\* Test hooks

\* Test execution management



Generated reports and temporary test output are excluded from version control through `.gitignore`.



\## How to Run



\### Prerequisites



Install the following:



\* Java JDK

\* Maven

\* Git

\* Chrome browser

\* Eclipse or IntelliJ IDEA



Verify Java:



```bash

java -version

```



Verify Maven:



```bash

mvn -version

```



\### Clone the Repository



```bash

git clone https://github.com/Pavi08-hud/epublishing-automation-framework.git

```



Navigate to the project:



```bash

cd epublishing-automation-framework

```



\### Install Dependencies



```bash

mvn clean install

```



\### Execute Tests



Tests can be executed using the configured Maven/Cucumber test runner.



```bash

mvn test

```



\## Git Workflow



The project is maintained using Git and GitHub for version control.



Typical workflow:



```bash

git add .

git commit -m "Updated automation scripts"

git push

```



\## Best Practices



\* Follow Page Object Model principles

\* Keep test data separate from test logic

\* Reuse common application actions

\* Avoid hard-coded test data where possible

\* Keep generated reports out of source control

\* Never commit passwords, API tokens, or other confidential information

\* Maintain readable and reusable automation code



\## Project Purpose



The primary objective of this framework is to provide a \*\*scalable and maintainable automation solution for ePublishing application testing\*\*, reducing repetitive manual validation and supporting efficient regression testing.



\## Author



\*\*Pavithra\*\*



