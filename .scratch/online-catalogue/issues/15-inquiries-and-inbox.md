# 15: Inquiries and inbox

**What to build:** A Client leaves an Inquiry about an Item or the shop in general. The Owner reads it in an inbox, replies by phone or WhatsApp, and marks it Handled.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 10 (Promotional Prices)

**Status:** ready-for-agent

- [ ] A Client can send an Inquiry from an Item's page, including a Sold Out one, or from a general contact page
- [ ] Name, valid phone number and message are required, with clear errors
- [ ] Moroccan and foreign numbers are accepted; those without a country code are read as Moroccan, and all are stored in international format
- [ ] A size and Colour can be included but are optional
- [ ] The Inquiry keeps the Item's name, Reference, size, Colour and price displayed to the Client, even if the price changed while the page was open or the Item changes later
- [ ] The form shows a short privacy notice, including the 12-month retention period
- [ ] The Client sees a confirmation after sending
- [ ] The inbox lists Inquiries newest first and distinguishes New from Handled
- [ ] The Owner can call or open WhatsApp from an Inquiry, mark it Handled or New, and delete it
- [ ] Only the Owner can read Inquiries
