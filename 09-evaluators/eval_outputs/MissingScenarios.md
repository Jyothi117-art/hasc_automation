# Missing Scenarios – eNotify Functional Test Cases

Scenarios the Test Case Evaluator found missing from `07-outputs/TestCases/FunctionalTestCases.md`. These are recommendations for test design; no test cases were added by the evaluator.

| ID | Category | Requirement | Feature | Missing Scenario | Risk |
|---|---|---|---|---|---|
| MS-01 | Negative | LIR-2.7 | Reporter Data | Clear the auto-filled Reporter Phone (non-third-party report) and attempt to proceed. | High |
| MS-02 | Negative / Boundary | LIR-4.2 | Plant Boundary Radius | Verify no radius below 1 mi or above 5 mi can be selected, and whether a custom radius is offered. | Medium |
| MS-03 | Negative | LIR-4.3 | Contact Deduplication | Two different contacts at the same organisation inside overlapping zones must both be notified (no false deduplication). | High |
| MS-04 | Exception | LIR-2.6 | Designated Contact Person | Facility with no staff: dropdown empty state and whether the operator can proceed. | Medium |
| MS-05 | Exception | LIR-3.4 | Chemical Search | Chemical database service unavailable during search. | Medium |
| MS-06 | Exception | LIR-4.4 | Recipients Breakdown | Recipient calculation service error or timeout on Step 4. | High |
| MS-07 | Boundary | LIR-1.3; LIR-3.7; LIR-3.5 | Text Fields | Maximum length and special characters for 'Other' incident type, 'Other' protective action and custom chemical name (pending GAP-24). | Medium |
| MS-08 | Functional | LIR-3.7; LIR-4.5 | Protective Action | Custom 'Other' protective action text is shown correctly in the CAER message. | High |
| MS-09 | Decision | LIR-2.1; LIR-2.2 | Incident Status / Date | 'Planned' status with a past date (complement of TC_TIME_DATE_003, pending GAP-13). | Medium |
| MS-10 | Alternate | LIR-5.1 | Editable Summary | Inline Edit for Timing, Description, Designated Contact, Responsible Party, Chemicals and Protective Action (only Incident Details and Weather are covered). | Medium |
| MS-11 | State Transition | LIR-5.1; LIR-5.2 | Legal Confirmation | Legal Confirmation ticked, then Edit used and Summary re-opened: is the confirmation reset? | High |
| MS-12 | Validation | LIR-3.6 | Chemical Attributes | Unit dropdown lists the approved units (pending GAP-22). | Low |
| MS-13 | Validation | LIR-2.3 | Time of Incident | Non-numeric and 12-hour (AM/PM) input in the 24-hour time field. | Low |
| MS-14 | Edge | LIR-5.3 | Confirm & Send | Two operators at the same facility submit reports concurrently. | Medium |
| MS-15 | Validation | LIR-2.2; LIR-2.3 | Date / Time | Plant time zone differs from the operator's browser time zone (pending GAP-14). | Medium |

**Total: 15** – High 5, Medium 8, Low 2.
