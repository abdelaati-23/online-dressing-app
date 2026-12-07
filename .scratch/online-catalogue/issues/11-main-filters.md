# 11: Main filters

**What to build:** Clients narrow the catalogue by Audience, Category, size and Colour, and can share the filtered page.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 08 (One-tap Sold Out)

**Status:** ready-for-agent

- [ ] Clients can filter by Audience, Category, size and Colour
- [ ] Values within a filter combine with OR, and different filters with AND
- [ ] An Item with red/S available, red/M Sold Out and black/M available does not match "red and M"
- [ ] Sold Out Items are excluded when a size or Colour filter is active, and listed last otherwise
- [ ] A size filter value includes its Size System, so shoe 38 does not match trousers 38
- [ ] A unisex Item appears under each of its Audiences, and only once when several are selected
- [ ] Filters are kept in the URL, and work with reload, sharing and the back button
- [ ] Changing a filter returns to the first page
- [ ] When nothing matches, a message and a reset action are shown
