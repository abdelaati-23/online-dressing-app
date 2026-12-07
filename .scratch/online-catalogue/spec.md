# Online catalogue

Status: ready-for-agent

Terms in this spec are used as defined in `GLOSSARY.md`.

## Problem Statement

The Owner of a Moroccan clothing and footwear shop has no online place to show what is for sale. Clients cannot see which Items exist, at what Price, or in which sizes and Colours without visiting or messaging the shop. When they do message, "the black dress" could mean any of ten Items.

## Solution

A French-language website where the Owner posts Items from a phone and Clients browse, filter and search them without an account. A Client interested in an Item contacts the Owner through a prepared WhatsApp message or by leaving an Inquiry on the site. The sale itself is agreed off-site. The Owner keeps availability up to date with one tap per Variant.

## User Stories

### Browsing

1. As a Client, I want to browse without creating an account, so that I can look around immediately.
2. As a Client, I want a home page with new arrivals, so that I can see what has just come in.
3. As a Client, I want a home page section for Items with a Promotional Price, so that I can spot good deals.
4. As a Client, I want the home page to show only available Items, so that I am not drawn to something I cannot buy.
5. As a Client, I want each Item in the list to show its cover photo, name and Price, so that I can scan quickly.
6. As a Client, I want prices in dirhams, so that I know what I will pay.
7. As a Client, I want the original Price crossed out beside a Promotional Price, so that I can see the saving.
8. As a Client, I want Sold Out Items badged and listed after available ones, so that they do not get in my way.
9. As a Client, I want the site to work well on my phone, so that I can browse anywhere.
10. As a Client, I want long lists loaded in pages, so that the site stays fast on mobile data.

### Filtering, sorting and search

11. As a Client, I want to filter by Audience, so that I see only Women's, Men's or Children's Items.
12. As a Client, I want a unisex Item to appear under each of its Audiences, so that I do not miss it.
13. As a Client, I want to filter by Category, so that I can look only at sandals, for example.
14. As a Client, I want to filter by size within a Size System, so that shoe 38 never brings up 38 trousers.
15. As a Client, I want to filter by Colour, so that I find something that matches my outfit.
16. As a Client, I want size and Colour filters to match the same available Variant, so that every result can be bought in the combination I chose.
17. As a Client, I want to filter by price range using the price I would actually pay, so that promotions within my budget are included.
18. As a Client, I want to filter to promotions only, so that I can see every deal.
19. As a Client, I want to pick several values in one filter, so that I can see red or black Items together.
20. As a Client, I want to combine different filters, so that I can narrow the results.
21. As a Client, I want to sort by newest, price ascending or price descending, so that I can compare Items my way.
22. As a Client, I want to search names and descriptions without worrying about accents or capitals, so that "ete" finds "Été".
23. As a Client, I want filters, sort and search kept in the URL, so that I can share the page or use the back button.
24. As a Client, I want a clear message and a way to reset filters when nothing matches, so that I am not stuck.

### Viewing an Item

25. As a Client, I want to see an Item's photos, name, Price, Reference and any description, brand and material, so that I can decide whether I like it.
26. As a Client, I want choosing a Colour to show that Colour's photos, so that I see what I would get.
27. As a Client, I want to see which size and Colour combinations are available or Sold Out, so that I do not ask in vain.
28. As a Client, I want to open a Sold Out Item and still contact the Owner, so that I can ask whether it is coming back.
29. As a Client opening an old link to an Archived Item, I want to be told it is no longer available and shown similar available Items, so that the link is still useful.

### Contacting the Owner

30. As a Client, I want a WhatsApp button that prepares a French message with the Item's name, Reference, price and link, so that I do not have to describe it.
31. As a Client, I want my chosen size and Colour included in that message, so that the Owner knows what I want.
32. As a Client, I want to use the WhatsApp button without choosing a size or Colour, so that I can ask a general question about the Item.
33. As a Client, I want to leave an Inquiry about an Item with my name, phone number and message, so that I can make contact without WhatsApp.
34. As a Client, I want to leave a general Inquiry, so that I can ask about something other than an Item.
35. As a Client living abroad, I want my foreign phone number accepted, so that the Owner can reply to me.
36. As a Client, I want a clear error when a field is missing or my number is invalid, so that I can correct it.
37. As a Client, I want confirmation that my Inquiry was sent, so that I know to expect a reply.
38. As a Client, I want a short privacy notice on the form, so that I know how my details are used and how long they are kept.
39. As a Client, I want an "About the shop" page with address, hours, delivery and exchange information, so that I can buy with confidence.

### Managing Items

40. As the Owner, I want an owner area designed for my phone, so that I can post Items from the shop.
41. As the Owner, I want to save an incomplete Item as a Draft, so that I can finish it later.
42. As the Owner, I want each Item to get a permanent Reference automatically, so that Clients and I can identify it.
43. As the Owner, I want to choose an Item's Audiences, Category and Size System, so that Clients can find it.
44. As the Owner, I want to choose an Item's sizes and Colours from lists, so that filters stay consistent.
45. As the Owner, I want to offer only some size and Colour combinations, so that the Item matches what I really have.
46. As the Owner, I want to add up to 8 photos per Colour, reorder them and remove them, so that Items look good.
47. As the Owner, I want photos straight from my phone resized automatically, so that I do not have to prepare them.
48. As the Owner, I want to be told exactly what is missing when an Item cannot be Published, so that I can fix it.
49. As the Owner, I want to publish an Item, so that Clients can see it.
50. As the Owner, I want to edit a Published Item, so that I can correct mistakes immediately.
51. As the Owner, I want edits that would leave a Published Item incomplete to be refused, so that Clients never see a broken listing.
52. As the Owner, I want to mark a Variant Sold Out or available in one tap from the item list, so that updating after a sale takes seconds.
53. As the Owner, I want to set and withdraw a Promotional Price, so that I can run promotions when I choose.
54. As the Owner, I want to archive an Item, so that it leaves the catalogue without being lost.
55. As the Owner, I want to publish an Archived Item again, so that I can reuse it when it returns.
56. As the Owner, I want a republished Item to keep its original date, so that "newest" stays honest.
57. As the Owner, I want to delete a Draft, so that I can clear out mistakes.
58. As the Owner, I want to find my Items by status, name or Reference, so that I can quickly locate the one a Client mentions.
59. As the Owner, I want to change an Item's Size System by re-entering its Variants, so that I can fix a wrong choice.

### Managing the shop

60. As the Owner, I want to add and rename Categories, so that they fit what I sell.
61. As the Owner, I want to delete only unused Categories, so that no Item loses its Category.
62. As the Owner, I want to change the shop's WhatsApp number, so that Clients always reach me.
63. As the Owner, I want to edit the "About the shop" page, so that its information stays correct.

### Handling Inquiries

64. As the Owner, I want an email for each new Inquiry, so that I can reply quickly.
65. As the Owner, I want every Inquiry in an inbox even if the email fails, so that I never lose one.
66. As the Owner, I want to see each Inquiry's Item name, Reference, price, size and Colour as the Client saw them, so that later edits do not confuse the conversation.
67. As the Owner, I want to call or open WhatsApp from an Inquiry, so that replying is easy.
68. As the Owner, I want to mark an Inquiry Handled or New again, so that I know what still needs a reply.
69. As the Owner, I want spam blocked without a captcha, so that my inbox is useful and Clients are not annoyed.
70. As the Owner, I want to delete an Inquiry, so that I can honour a Client's request.
71. As the Owner, I want Inquiries deleted automatically after 12 months, so that I do not keep personal data too long.

### Access

72. As the Owner, I want to log in and out, so that only I can manage the shop.
73. As the Owner, I want to reset a forgotten password by email, so that I am never locked out.
74. As the Owner, I want no public sign-up, so that nobody else can get an account.

## Implementation Decisions

### Architecture

- The existing Spring Boot backend exposes a JSON HTTP API backed by PostgreSQL. The existing Angular application is the only consumer and contains both the public site and the owner area.
- Both are served from the same origin in production. The development server proxies API calls.
- The database schema is managed only through Flyway migrations.
- The backend is organised into four modules: Catalogue (Items, Variants, photos, Categories, filtering), Inquiries, Shop settings and Owner access.
- Email goes through standard SMTP. Photos are stored on the server's disk behind a storage interface, so that cloud storage can replace it. Time is read from an injectable clock.
- Mail and validation support must be added to the backend dependencies.

### Catalogue model

- An Item has a Reference, name, Price, optional Promotional Price, one or more Audiences, one Category, one Size System, and optional description, brand and material. It also has a publication status and a first-published date.
- The Reference is `D-` followed by a number padded to at least four digits. It is assigned when the Item is created, never changes and is never reused. It identifies the Item in public URLs.
- A Variant is unique per Item, size and Colour, and holds an available or Sold Out flag. There are no quantities. An Item's Sold Out state is always derived from its Variants, never stored.
- Photos belong to an Item and a Colour and are ordered. The Item's cover is the first photo of its first Colour.
- Audiences, Size Systems with their sizes, and the palette of about 15 Colours including Multicolour are fixed. Only Categories are editable. Initial Categories are seeded by migration.
- Size Systems are letters (XS to XXXL), numeric clothing (34 to 56), shoes (EU 16 to 48), children's ages and one-size.
- Amounts are exact decimals in MAD and must be positive. A Promotional Price must be lower than the Price.

### Publication rules

- Allowed transitions are Draft to Published, Published to Archived, and Archived to Published. Nothing returns to Draft.
- Publishing requires a name, Price, at least one Audience, a Category, a Size System, at least one Variant, and between 1 and 8 photos for every Colour used by its Variants.
- A refused publish reports every missing requirement at once. The same rules apply to each edit of a Published Item.
- The first-published date is set once and kept when an Item is republished.
- Only Drafts can be deleted. Deleting a Draft also removes its photos.
- Changing the Size System replaces all of the Item's Variants in the same operation.
- Deleting a Category in use is refused as a conflict. Items in any status count as use.

### Browsing rules

- Only Published Items appear in public lists.
- Values within one filter combine with OR, and different filters combine with AND.
- Size and Colour conditions must be satisfied together by a single available Variant. Consequently, Sold Out Items are excluded whenever a size or Colour filter is active.
- A size filter value always includes its Size System.
- Price filtering and sorting use the Promotional Price when there is one.
- The default sort is first-published date, newest first. Sold Out Items come after available ones in every sort.
- Search matches name and description, ignoring accents and case.
- Lists are paginated with a stable order.
- A public request for a Draft or unknown Reference returns "not found". A request for an Archived Item returns "gone" with similar Items, and never its Price or photos.
- Similar Items are Published, available, in the same Category and share at least one Audience.

### Contact

- The WhatsApp link is built in the browser from the shop's number in settings. The message is in French and contains the Item's name, Reference, price currently asked and link, plus any chosen size and Colour.
- An Inquiry requires a name, a valid phone number and a message. Numbers without a country code are read as Moroccan, and all numbers are stored in international format.
- An Inquiry about an Item stores its own copy of the name, Reference, size, Colour and price displayed to the Client. If the price changed while the page was open, the Inquiry keeps the one the Client saw. This copy is informational and never binds the Owner.
- An Inquiry can be about any Published Item, including a Sold Out one.
- The Inquiry is saved before the email is sent. An email failure is logged and does not affect the Client.
- Spam protection is a hidden trap field plus a rate limit per sender address. A submission that fills the trap field appears to succeed but is discarded.
- A daily job deletes Inquiries more than 12 months old, whether New or Handled.

### Owner access

- There is one Owner account, created at installation from configuration. There is no sign-up endpoint.
- Authentication uses a server-side session with a secure, HTTP-only cookie and CSRF protection. Passwords are hashed.
- Login attempts are rate limited. Password reset uses an expiring single-use link, and the response does not reveal whether an email address is known.
- Every owner endpoint requires authentication. Only catalogue reading, shop information, photo viewing, Inquiry submission, login and password reset are public.

### Photos

- Common phone formats are accepted, including HEIC if the server can decode it. Otherwise the browser must convert it before upload.
- Uploads are checked by content and size, then resized into list and detail versions. Orientation is corrected, and embedded metadata such as location is removed.

## Testing Decisions

- A good test describes behaviour visible from outside: a request and its response, or a user action and what the page shows. It does not refer to internal classes, queries or private state, so it survives refactoring.
- **Seam 1, the backend HTTP API, is the main seam.** Tests send requests to the running application with a real PostgreSQL database. Only email (recording fake), photo storage location (temporary folder) and the clock (adjustable) are replaced. This seam covers all four backend modules.
- Cases that must be covered at seam 1:
  - An Item with red/S available, red/M Sold Out and black/M available does not match "red and M".
  - Sold Out Items appear last, and disappear when a size or Colour filter is active.
  - Price filters and sorts use the Promotional Price.
  - Every publishing requirement is enforced, on publish and on live edits.
  - Republishing keeps the original first-published date.
  - Draft, Archived and unknown References respond as specified.
  - An Inquiry's copied details survive later changes to the Item.
  - An Inquiry is kept when the email fails, and deleted after 12 months.
  - Owner endpoints refuse unauthenticated requests.
- **Seam 2, Angular pages with a fake API, is kept small.** It covers only browser behaviour: filters kept in the URL, the WhatsApp link and message, photos following the chosen Colour, and one-tap Sold Out.
- There are no separate unit tests for internal classes and no end-to-end browser tests in this version. The main journeys are checked by hand before each release: post an Item, find it with filters, contact the Owner, and mark it Sold Out.
- Prior art is limited to scaffolding: the backend's Testcontainers PostgreSQL configuration and context test, and the frontend's Vitest component test. Reuse both setups.

## Out of Scope

- Cart, orders, online payment, cash-on-delivery orders, refunds and delivery tracking
- Rental
- Stock quantities and sales records
- Client accounts, favourites and reviews
- Live chat and replying to Inquiries from within the site
- Staff accounts, several shops and marketplace selling
- Arabic, other languages and right-to-left layout
- Bags and other accessories
- Size guides
- Scheduled promotions
- Choosing a hosting or email provider

## Further Notes

- **WhatsApp previews:** the Angular application is rendered in the browser, so links shared on WhatsApp will not show an Item's own photo and name as a preview. This was not discussed. It would need server-side rendering or server-generated page metadata, and is worth considering soon after the first version because sharing happens mostly on WhatsApp.
- **Law 09-08:** before launch, the Owner should check whether collecting Inquiries requires a declaration to the CNDP, Morocco's data protection authority.
- **Backups:** photos on the server's disk need backing up along with the database.
- **Git:** the project root is not a git repository, while the frontend folder has its own with one commit and no remote. Settle this before implementation starts.
