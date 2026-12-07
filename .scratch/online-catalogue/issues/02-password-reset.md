# 02: Password reset

**What to build:** An Owner who forgot the password receives an email link and chooses a new one. This introduces SMTP email sending, with a recording fake for tests.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 01 (Owner login)

**Status:** ready-for-agent

- [ ] Requesting a reset for the Owner's address sends a French email containing a link
- [ ] The response is the same whether or not the address is known
- [ ] Reset requests are rate limited
- [ ] The link works once and expires, verified with the adjustable clock
- [ ] After a reset, the new password works, the old one does not, and existing sessions are ended
- [ ] SMTP settings come from configuration
