import { defineParameterType } from '@cucumber/cucumber';

/**
 * Custom Cucumber parameter types.
 *
 * {jObj}  — parses a JSON object literal embedded in step text.
 * {list}  — parses a comma-separated list into a string array.
 */

defineParameterType({
  name: 'jObj',
  regexp: /\{.*\}/,
  transformer: (jsonString: string): Record<string, unknown> => {
    return JSON.parse(jsonString) as Record<string, unknown>;
  },
});

defineParameterType({
  name: 'list',
  regexp: /"([^"]+(?:,\s*[^"]+)*)"/,
  transformer: (listString: string): string[] => {
    return listString.split(',').map((item) => item.trim());
  },
});
