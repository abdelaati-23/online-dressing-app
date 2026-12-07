# 01: Owner login

**What to build:** The Owner logs in to a phone-friendly owner area and logs out again. Nobody else can enter. This is the first path through Angular, the API and PostgreSQL, so it also establishes both test seams.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** None (can start immediately)

**Status:** ready-for-agent

- [ ] The single Owner account is created at installation from configuration, with a hashed password; restarting does not duplicate or reset it
- [ ] The Owner can log in and log out in the French interface, and stays logged in after a page reload
- [ ] Wrong credentials show one generic error, and repeated attempts are rate limited
- [ ] Owner endpoints refuse unauthenticated requests, and the owner area redirects to login
- [ ] Sessions use a secure, HTTP-only cookie with CSRF protection
- [ ] There is no sign-up endpoint
- [ ] The schema is created by Flyway, and the development server proxies API calls
- [ ] API tests run over HTTP against real PostgreSQL with an adjustable clock, and frontend tests run against a fake API
- [ ] The steps to run the application locally are documented
