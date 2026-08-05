// Cucumber config. Paths/requires are relative to the process cwd, which is this
// Framework/ directory when `npm test`/`npm run test:*` runs (package.json lives here).
// Per MasterQAOrchestrator/PlaywrightAutomationOrchestrator.md Mode A output table,
// feature files and steps live in the SIBLING ../Scripts/ folder, not nested under
// this project — Node's relative-require model makes that a normal, working
// cross-folder reference (no compile step, unlike the Java stack's Maven wiring).
module.exports = {
    default: {
        tags: process.env.npm_config_TAGS || "",
        formatOptions: { snippetInterface: "async-await" },
        paths: ["../Scripts/features/**/*.feature"],
        publishQuiet: true,
        dryRun: false,
        require: [
            "src/support/customTypes.js",
            "src/support/hooks.js",
            "../Scripts/steps/**/*.js"
        ],
        format: [
            "progress-bar",
            "json:test-results/cucumber-report.json",
            "./src/support/allureReporter.js",
            "rerun:@rerun.txt"
        ],
        parallel: 1
    },
    rerun: {
        formatOptions: { snippetInterface: "async-await" },
        publishQuiet: true,
        dryRun: false,
        require: [
            "src/support/customTypes.js",
            "src/support/hooks.js",
            "../Scripts/steps/**/*.js"
        ],
        format: [
            "progress-bar",
            "json:test-results/cucumber-report.json",
            "./src/support/allureReporter.js",
            "rerun:@rerun.txt"
        ],
        parallel: 1
    }
};
