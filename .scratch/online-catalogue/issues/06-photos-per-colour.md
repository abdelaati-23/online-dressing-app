# 06: Photos per Colour

**What to build:** From a phone, the Owner adds photos to each Colour of an Item, reorders them and removes them.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 04 (Draft Items)

**Status:** ready-for-agent

- [ ] The Owner can upload, reorder and remove photos for each Colour
- [ ] A ninth photo for one Colour is refused
- [ ] Common phone formats work, including HEIC, converted in the browser if the server cannot decode it
- [ ] Files that are not images or are too large are refused, based on content rather than file name
- [ ] Photos are resized into list and detail versions, with orientation corrected and embedded metadata removed
- [ ] The cover is the first photo of the Item's first Colour
- [ ] Deleting a Draft, or removing a Colour from an Item, also removes the related photos
- [ ] Photos of Drafts are not publicly viewable
- [ ] Storage sits behind a replaceable interface, and tests use a temporary folder
