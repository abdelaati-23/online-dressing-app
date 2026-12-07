# 08: One-tap Sold Out

**What to build:** After a sale, the Owner finds the Item and marks a Variant Sold Out in one tap. Clients see the change straight away.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 07 (Publish and browse)

**Status:** ready-for-agent

- [ ] The Owner can find Items by status, name or Reference
- [ ] A Variant can be switched between available and Sold Out in one tap from the item list
- [ ] If saving fails, the switch returns to its previous state with an error
- [ ] The Item page shows which Variants are Sold Out
- [ ] An Item whose Variants are all Sold Out is badged and listed after every available Item, across pages
- [ ] The Item's Sold Out state is derived from its Variants, not stored
- [ ] A Sold Out Item's page can still be opened
