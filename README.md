# Febi UI Automation Framework

Selenium Java + TestNG TDD-style starter framework for `https://preapp.febi.ai/login`.

## Included
- Maven project structure
- Config/property file support
- Log4j2 logging
- `System.out.println()` checkpoints
- Extent reporting with screenshots on failure
- Reusable action and wait methods
- Excel utility and TestNG DataProviders
- Page Object Model sample pages
- Sample test classes for Login, Dashboard, Vendor, and Invoice

## Setup
1. Install Java 17 and Maven.
2. Put your test data workbook at `src/main/resources/testdata/FebiTestData.xlsx`.
3. Create `src/main/resources/config/secrets.properties` or pass values as env vars.
4. Export environment variables:
   - `FEBI_USERNAME=your_email`
   - `FEBI_PASSWORD=your_password`
5. Run:
   - `mvn clean test`

## Notes
- Replace placeholder locators after inspecting the live application DOM.
- Keep real credentials outside source control.
- Expand page objects module by module once authenticated screens are mapped.
