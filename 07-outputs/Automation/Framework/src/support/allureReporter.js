// Cucumber formatter wiring Allure result output.
// Per playwright-javascript-standards.md "Reporting Standards".
const { CucumberJSAllureFormatter } = require("allure-cucumberjs");

module.exports = class AllureFormatter extends CucumberJSAllureFormatter {
    constructor(options) {
        super(options, {
            resultsDir: "allure-results",
        });
    }
};
