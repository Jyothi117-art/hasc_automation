const common = {
  requireModule: ['ts-node/register'],
  require: ['src/utils/ScenarioContext.ts', 'src/helper/hooks.ts', 'src/steps/**/*.steps.ts'],
  format: ['summary', 'progress-bar', 'html:reports/cucumber-report.html', 'json:reports/cucumber-report.json'],
  paths: ['features/**/*.feature'],
  parallel: 1,
};

module.exports = {
  default: common,
};
