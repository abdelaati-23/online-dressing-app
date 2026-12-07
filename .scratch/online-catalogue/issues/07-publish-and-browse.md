# 07: Publish and browse

**What to build:** The Owner publishes a complete Item. Clients find it in the catalogue list and open its page, where choosing a Colour shows that Colour's photos.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 06 (Photos per Colour)

**Status:** ready-for-agent

- [ ] Publishing requires a name, Price, Audience, Category, Size System, Variant, and 1 to 8 photos for every Colour used
- [ ] A refused publish lists every missing requirement at once
- [ ] The first-published date is recorded
- [ ] The public list shows only Published Items, newest first, with cover, name and price in MAD
- [ ] The list is paginated in a stable order
- [ ] The Item page is addressed by Reference and shows photos, details and Variants
- [ ] Choosing a Colour shows that Colour's photos
- [ ] Unknown References show a "not found" page
- [ ] Until live editing is delivered, changes to a Published Item are refused
- [ ] A Published Item cannot be deleted
- [ ] Public pages work well on a phone
