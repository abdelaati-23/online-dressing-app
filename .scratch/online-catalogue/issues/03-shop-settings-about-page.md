# 03: Shop settings and About page

**What to build:** The Owner edits the shop's WhatsApp number and its address, hours, delivery and exchange information. Clients read that information on an "About the shop" page.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 01 (Owner login)

**Status:** ready-for-agent

- [ ] The Owner can change the WhatsApp number; an invalid number is refused with a clear error
- [ ] Numbers without a country code are read as Moroccan, and numbers are stored in international format
- [ ] The Owner can edit the address, hours, delivery and exchange information
- [ ] Clients see the updated information without logging in
- [ ] Text entered by the Owner is displayed safely and keeps its line breaks
- [ ] Only the Owner can change settings
