# 12: Price filters, sorting and search

**What to build:** Clients filter by price range or promotion, sort the results and search by text.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 10 (Promotional Prices), 11 (Main filters)

**Status:** ready-for-agent

- [ ] Clients can filter by minimum and maximum price, and by promotion only
- [ ] Price filters and sorts use the Promotional Price when there is one
- [ ] Clients can sort by newest, price ascending or price descending; newest is the default
- [ ] Sold Out Items come last in every sort
- [ ] Search matches name and description, ignoring case and accents, so "ete" finds "Été"
- [ ] Special characters in a search are treated as plain text
- [ ] These choices combine with the main filters and are kept in the URL
