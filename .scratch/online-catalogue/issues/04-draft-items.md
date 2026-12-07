# 04: Draft Items

**What to build:** The Owner creates an Item as a Draft, fills in its details and Variants over several visits, and can delete it. Clients never see it.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 01 (Owner login)

**Status:** ready-for-agent

- [ ] A Draft can be saved incomplete and edited later
- [ ] Each Item gets a Reference such as D-0042 on creation, which never changes and is not reused after deletion
- [ ] The Owner can set name, Price, Audiences, Category, Size System, description, brand and material
- [ ] Categories come from a seeded list; Audiences, Size Systems with their sizes, and Colours are fixed
- [ ] The Owner can choose which size and Colour combinations exist; duplicates and sizes from another Size System are refused
- [ ] Changing the Size System replaces all Variants in the same operation
- [ ] Price is an exact, positive amount in MAD
- [ ] The owner area lists Drafts, and a Draft can be deleted
- [ ] A public request for a Draft returns "not found"
