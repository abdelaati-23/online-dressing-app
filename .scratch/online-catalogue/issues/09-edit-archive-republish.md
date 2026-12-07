# 09: Edit live, archive and republish

**What to build:** The Owner corrects Published Items, withdraws them and brings them back. Clients with an old link are shown similar Items.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 08 (One-tap Sold Out)

**Status:** ready-for-agent

- [ ] Every editable part of a Published Item can be changed, including Variants, photos and Size System
- [ ] An edit that would break a publishing requirement is refused, and nothing is changed
- [ ] A correct way exists to add a Colour, or change the Size System, on a Published Item without passing through an invalid state
- [ ] A Published Item can be Archived, and an Archived Item Published again if it meets the requirements
- [ ] Republishing keeps the original first-published date
- [ ] Archived Items leave the public list, cannot be deleted and cannot return to Draft
- [ ] An Archived Item's public link answers "gone" and shows up to a handful of similar Items, without its Price or photos
- [ ] Similar Items are Published, available, in the same Category and share an Audience
