# 16: Inquiry emails, spam protection and retention

**What to build:** The Owner is emailed about each new Inquiry, spam is kept out without a captcha, and old Inquiries are deleted automatically. Required before launch.

Spec: `.scratch/online-catalogue/spec.md`. Use the terms in `GLOSSARY.md`.

**Blocked by:** 02 (Password reset), 15 (Inquiries and inbox)

**Status:** ready-for-agent

- [ ] Each new Inquiry sends the Owner an email with its details
- [ ] If the email fails, the Inquiry is still in the inbox, the Client still sees a confirmation and the failure is logged
- [ ] A submission that fills the hidden trap field appears to succeed but is not saved or emailed
- [ ] Too many submissions from one sender address are refused with a clear message
- [ ] The rate limit uses the real sender address behind a trusted proxy, and cannot be bypassed with a forged header
- [ ] A daily job deletes Inquiries more than 12 months old, New or Handled, verified with the adjustable clock
