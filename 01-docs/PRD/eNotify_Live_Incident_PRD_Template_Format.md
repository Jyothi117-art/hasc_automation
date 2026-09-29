# Product Requirements Document (PRD)
## Feature: Live Incident Reporting
**Product:** eNotify Emergency Notification System

## Overview

The eNotify Emergency Notification System is an industrial incident reporting and emergency response platform. It enables plant operators and shift supervisors to capture incident parameters and issue rapid, standardized emergency notifications to internal leadership, neighboring industrial facilities, Local Emergency Planning Committees (LEPCs), emergency responders (911, Coast Guard), and community stakeholders.

The primary goal of the Live Incident reporting workflow is to allow operators to complete an incident report in under 90 seconds and trigger automated multi-channel broadcasts based on severity, weather conditions, and chemical release parameters.

## Included Components and Functional Requirements

### 1. What Happened — Incident Classification & Attributes

- **Incident Classification Severity:** The operator must select one severity level:
  - **Level 3 - Warning (Off-Site Impact):** Incident has an active off-site impact (large chemical release, fire, explosion) requiring public protective actions such as evacuations or shelter-in-place.
  - **Level 2 - Watch (Potential Off-Site Impact):** Incident is contained on-site but has potential to escalate and impact off-site areas.
  - **Level 1 - Courtesy Notification (On-Site Only):** Incident is contained on-site with zero off-site impact.
- **Incident Type:** Multi-select checklist including `Explosion`, `Chemical`, `Fire`, `Process/Unit Upset`, `Medical`, `Security`, `Odor`, and `Other`.
  - Selecting `Other` dynamically displays a required text input field to enter the classification.
- **Noticeable To The Community:** Multi-select checklist including `Emergency Vehicles`, `Flames`, `Flaring`, `Noise`, `Odor`, `Sirens`, `Smoke`, `Activity`, or `None`.

### 2. Timing, Description & Responsible Party

- **Incident Status:** Selection between `Occurred`, `Discovered` (default), or `Planned`.
- **Date of Incident:** Defaults to the current local date.
- **Time of Incident:** 24-hour format and defaults to the current local time.
- **Incident Duration:** Duration in days, defaulting to 30 days and used to pause daily reminder emails until closure.
- **Description:** Free-text input field with real-time character counter validation from 0 to 1000 characters.
- **Designated Contact Person:** Dropdown populated with facility staff.
- **Reporter Data:** Auto-filled/editable Reporter Name and Phone.
- **Responsible Party:** Optional checkbox for pipeline or third-party incidents (`Other Party Responsible?`).
  - When selected, the following fields are displayed: Corporation Name, Address, City, State, ZIP, and Plant Name.
  - For third-party incidents, Reporter Data fields including Name, Phone, Email, Title, and Cell must be completed.

### 3. Impact — Weather, Chemicals Released & Protective Action

- **Weather Station Feed:** Auto-populates live data from local weather stations, including Wind Speed in MPH and an 8-point Wind Direction selector, with manual override support.
- **Chemical Selection:** Provides toggles for `No Chemicals`, `Unknown`, and `Known Chemicals`.
  - Supports searching the site chemical database for Benzene, Ethylene, Hydrogen Sulfide, Ammonia, Chlorine, Propylene, Methanol, and Toluene.
  - Supports custom chemical entries.
  - Each chemical entry captures Quantity, Unit, and Release Medium (`Air`, `Water`, or `Land`).
- **Protective Action Guidance:** Choice between:
  - `No Protective Action (Internal Only)`
  - `Shelter in Place - Industrial`
  - `Shelter in Place - Public`
  - `Other`, with custom text entry.

### 4. Notify — Distances, Recipients Breakdown & Verification

- **Downwind Notification Distance:** Selector from 0.5 to 5 miles or custom, calculated using the wind direction vector.
- **Plant Boundary Radius:** 360-degree radius selector from 1 to 5 miles.
- **Contact Deduplication:** Automated deduplication removes duplicate contacts where spatial zones overlap.
- **Recipients Breakdown:** Dynamic real-time calculation showing total unique contact counts categorized by:
  - Neighboring Facilities
  - Response Agencies (LEPCs, Coast Guard, 911)
  - Internal Personnel
  - Other Organizations
- **Alert Text Preview:** Real-time preview showing formatted CAER (Community Awareness & Emergency Response) alert message text.
- **Summary & Final Confirmation:** Editable Summary screen with inline Edit buttons for each step.
- **Legal Confirmation:** Mandatory checkbox acknowledging accuracy and authorized dispatch.
- **Final Action:** `Confirm & Send Notification` CTA.

### 5. Cancellation Modal

- **UI Element:** Cancellation confirmation modal.
- **Functionality:** Tapping `Cancel` at any step triggers a warning modal:
  - `Cancel Incident Report? All entered information will be lost`
- **Available Actions:**
  - `Continue Reporting`
  - `Yes, Cancel Report`
- The modal is intended to prevent accidental data loss.

## Inclusions

- Only the Live Incident Reporting workflow and the components and functionalities listed above are included.
- The workflow consists of the four reporting steps:
  1. What Happened
  2. Timing, Description & Responsible Party
  3. Impact
  4. Notify
- The cancellation confirmation modal is included as part of the reporting workflow.
- All functionality explicitly described in this document is within scope.

## Exclusions

- No assumptions are to be made beyond this document.
- No additional steps, widgets, fields, actions, integrations, notifications, or workflows are permitted unless explicitly listed above.
- No functionality outside the Live Incident Reporting workflow is included.
