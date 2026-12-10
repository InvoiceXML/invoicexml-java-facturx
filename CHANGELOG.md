# Changelog

## 0.7.0

- Add `paymentAccounts` to `PaymentDetails`: several payee bank accounts, the first is the main account. Each entry is the new `PaymentAccount` model with `paymentAccountIdentifier`, `paymentAccountName` and `bic`.
- Migration: `paymentAccountIdentifier`, `paymentAccountName` and `bic` on `PaymentDetails` are deprecated; use `paymentAccounts[0]` instead. They will be removed in the next major version.
- Add `creditorIdentifier` and `debitedAccountIdentifier` to `PaymentDetails`, so a SEPA direct debit invoice can state the seller's creditor identifier and the IBAN to be debited.
- Add `InvoiceOptions.setSchema` (`CiiSchema`) for `createCii`: `D16B` (the default) validates the CII against the generic UN/CEFACT CII D16B schema, `ZUGFERD` or `FACTURX` against the ZUGFeRD / Factur-X schema of the declared profile.
- Add `ErrorCodes.TOO_MANY_PAGES` (4025), returned when a PDF has more pages than AI extraction reads.

## 0.6.0

- Add `extractMeta`, which tells what a file is (a ZUGFeRD or Factur-X PDF, a CII or UBL e-invoice with XRechnung included, or a regular PDF or other file), with the declared profile, the validation endpoint to call next and whether the invoice embeds attachments. A file that is no e-invoice is a normal result, not an error.
- Add the `DetectFileType` example: detect a file and validate an e-invoice with the matching method.
- Add `InvoiceTypeCodes.SELF_BILLED_CREDIT_NOTE` (261) and `InvoiceTypeCodes.SELF_BILLED_PREPAYMENT_INVOICE` (500).

## 0.5.0

- Add `parseJson`, which reads a typed, scanned or photographed PDF invoice into the invoice model with AI and returns a `ParsedInvoice` with a confidence score per area and the language of the invoice. A person must check the data before it is used. A 429 on this call is not retried automatically.
- Breaking: `renderCiiToPdf` is replaced by `renderXmlToPdf`, which renders any invoice XML (CII, UBL or XRechnung) and detects the format itself.
- Add `examples/`: one runnable program per common task, built on the library source in this repository.

## 0.4.0

- Add `createCii`, which builds a plain CII XML from the invoice model, ready for `embedFacturX` to turn your own PDF into a Factur-X invoice.
- Add `createUbl`, which builds a UBL XML in the profile set by the new `InvoiceOptions.setProfile` (`UblProfile`, Peppol BIS Billing 3.0 by default).
- Add `ErrorCodes.TOTALS_MISMATCH` (4024), returned when a transformed PDF's amounts do not add up to its printed total.

## 0.3.0

- Add rendering of CII XML as PDF, conversion between formats, the Factur-X validation report and transform to Factur-X.
- Add email delivery: `emailFacturX` and `emailEmbeddedFacturX` send the invoice from your own verified domain.

## 0.2.0

- Add `despatchAdviceReference` (BT-16, the delivery note number) to `InvoiceDocument`.

## 0.1.1

- Link the website at https://www.invoicexml.com in the package metadata (the Maven Project URL now points to the website), the README and error messages.

## 0.1.0

First release.

- `FacturXClient` with create, validate, embed and extract calls for Factur-X.
- Optional French BR-FR rule set on create, validate and embed.
- EN 16931 invoice model generated from the InvoiceXML OpenAPI schema.
- Typed validation results and rule findings on rejected create requests.
- Automatic retry on HTTP 429 with `Retry-After` support.
