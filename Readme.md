# Selenium QA Assignments

This repo contains my solutions for two Selenium WebDriver assignments using Java, Maven, and TestNG. The tests run against the [Omayo](https://omayo.blogspot.com/) demo page.


## Assignments

### 1. Read Text from a Disabled Button

The goal was to locate a disabled button, verify it's actually disabled, read its text value and print it to the console.

- **Element**: `//button[@id='but1']`
- **Key checks**: `isEnabled()` returns `false`, `getText()` returns `"Button1"`

![Read disabled button code](images/read-disabled-button.png)

### 2. Type into a Text Area

The goal was to clear the existing content in a text area, type new text, press Enter, and verify the value was updated correctly.

- **Element**: `//textarea[@id='ta1']`
- **Actions**: `clear()`, `sendKeys()`, then assert `value` attribute

![Write to text area code](images/write-to-text-area.png)

## Test Run

Both tests pass successfully with TestNG:

![Test run results](images/test-run-results.png)

run `ReadDisabledElementTest.java` directly from your eclipse IDE as a TestNG test.
