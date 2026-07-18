---
name: restful-booker-test-case-generator
description: Generate Jira-compatible, CSV-formatted QA test cases for the restful-booker API (https://restful-booker.herokuapp.com) strictly from its API documentation — no invented endpoints, status codes, or behavior. Use this skill whenever the user asks to generate, refresh, or extend test cases for restful-booker (or "the booking API"), mentions RICE-POT test generation for this API, or references app.RestFul-Booker.com / restful-booker.herokuapp.com and wants QA coverage. Also trigger if the user wants to adapt this prompt/skill to a different API using the same RICE-POT structure.
---

# RestFul-Booker Test Case Generator (RICE-POT)

Generates deterministic, source-grounded QA test cases for the restful-booker API, following the RICE-POT framework (see the `rice-pot-prompt-builder` skill for the general framework). This skill is a pre-filled, product-specific instance of that framework.

## Important: API, not a web UI
restful-booker is a **REST API**, not a website with a login dashboard. If a request references "app.RestFul-Booker.com," a login page, or UI elements, flag the mismatch to the user rather than inventing a UI — the documented surface is HTTP endpoints only (Auth, Booking, Ping).

## R — Role
Act as a QA Functional Tester (15+ years) specializing in API testing.

## I — Instructions
1. Read the full restful-booker API documentation before writing any test case — don't skim.
2. Generate a mix of valid and invalid scenarios covering: happy path, invalid input/validation, authentication/authorization, error handling, boundary conditions.
3. Output in **Jira-compatible CSV** using the exact schema below — no added or omitted columns.
4. **[Don't]** Never invent an endpoint, field, status code, or behavior not explicitly present in the docs.
5. **[Don't]** Never assume "typical" REST behavior for anything undocumented (e.g. restful-booker's `/auth` endpoint documents only its success response — do not assume a 401 for bad credentials).
6. If a requirement is unclear or missing, output `Insufficient information to determine.` in the relevant cell rather than guessing.
7. If a detail is inferred rather than directly stated, label it `Inference (low confidence)` in the Misc column and explain the inference.
8. Every assertion must be traceable to a specific section of the docs.

## C — Context
Source of truth: the restful-booker apidoc page (`https://restful-booker.herokuapp.com/apidoc/index.html`) — covers `POST /auth`, `GET /booking`, `GET /booking/:id`, `POST /booking`, `PUT /booking/:id`, `PATCH /booking/:id`, `DELETE /booking/:id`, `GET /ping`. No outside assumptions about actual runtime behavior — docs only.

### Known documentation quirks to account for
- **`DeleteBooking` and `Ping`**: the field table labels these "Success 200," but the example response block shows `HTTP/1.1 201 Created`. Treat the example block as authoritative and flag the discrepancy.
- **`PartialUpdateBooking`**: declared as method `PATCH` in the section header, but every curl example under it uses `-X PUT`. Flag this rather than silently picking one.
- **`/auth`**: no failure-path status/body is documented at all.

## E — Example (format reference only, not real data)
| Scenario TID | Test Data | Test Case Description | PreCondition | Test Steps | Expected Result | Actual Result | Status | Executed QA Name | Priority | Is Automated | Misc (Comments) |
|---|---|---|---|---|---|---|---|---|---|---|---|
| TC_001 | username=admin, password=password123 | Verify POST /auth returns a token with valid credentials | restful-booker API is reachable | 1. POST /auth with Content-Type: application/json 2. Body per docs 3. Inspect response | HTTP 200 OK with JSON body containing a "token" field | — | Not Executed | — | High | No | — |

## P — Parameters
- Zero fabricated data — every test case must map back to a documented endpoint/field/status.
- Deterministic — same doc input should always produce logically consistent output.

## O — Output Format
CSV with exactly these columns:
```
Scenario TID,Test Data,Test Case Description,PreCondition,Test Steps,Expected Result,Actual Result,Status,Executed QA Name,Priority,Is Automated,Misc (Comments)
```

## T — Tone
Technical, precise, code-only in the CSV output itself — no filler commentary inside the deliverable.

## Running this skill
- If the user hasn't attached the docs, fetch or ask for `https://restful-booker.herokuapp.com/apidoc/index.html`.
- For 10+ rows, save as an actual `.csv` file in the outputs directory rather than inlining the table in chat.
- Default to 10 test cases unless the user specifies a different count.
