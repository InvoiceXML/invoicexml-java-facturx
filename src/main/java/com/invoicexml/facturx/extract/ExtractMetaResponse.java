package com.invoicexml.facturx.extract;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * What an uploaded file is: a ZUGFeRD or Factur-X PDF, a CII or UBL e-invoice
 * (XRechnung included), a regular PDF or any other file, plus the validation
 * endpoint to call next.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE,
        isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public final class ExtractMetaResponse {

    @JsonProperty("type")
    private String type;

    @JsonProperty("isEInvoice")
    private boolean isEInvoice;

    @JsonProperty("syntax")
    private String syntax;

    @JsonProperty("profile")
    private String profile;

    @JsonProperty("customizationId")
    private String customizationId;

    @JsonProperty("validateWith")
    private String validateWith;

    @JsonProperty("hasAttachments")
    private boolean hasAttachments;

    /** Creates an empty instance. Used by Jackson. */
    public ExtractMetaResponse() {
    }

    /**
     * Returns the kind of file: {@code "hybrid-pdf"} (a PDF carrying a ZUGFeRD,
     * Factur-X or XRechnung invoice XML), {@code "xml"} (a CII or UBL e-invoice),
     * {@code "pdf"} (a PDF without an invoice XML) or {@code "other"} (any other
     * file, including XML that is no CII or UBL invoice).
     *
     * @return the file type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns whether the file is an e-invoice, which is the case for
     * {@code "hybrid-pdf"} and {@code "xml"}.
     *
     * @return {@code true} for an e-invoice
     */
    public boolean isEInvoice() {
        return isEInvoice;
    }

    /**
     * Returns the XML syntax of the invoice, {@code "cii"} or {@code "ubl"}.
     *
     * @return the syntax, or {@code null} when the file is no e-invoice or its XML could not be read
     */
    public String getSyntax() {
        return syntax;
    }

    /**
     * Returns the profile the invoice declares, with the same values as the profile
     * in the validation results, for example {@code "en16931"}, {@code "basic"},
     * {@code "extended"}, {@code "xrechnung"} or {@code "peppol-bis-3"}.
     *
     * @return the profile, or {@code null} when the specification identifier is missing or not a known profile
     */
    public String getProfile() {
        return profile;
    }

    /**
     * Returns the specification identifier exactly as the invoice declares it.
     *
     * @return the specification identifier, or {@code null} when the invoice declares none
     */
    public String getCustomizationId() {
        return customizationId;
    }

    /**
     * Returns the validation endpoint for this file, for example
     * {@code "/v1/validate/zugferd"} or {@code "/v1/validate/cii"}. A Factur-X or
     * ZUGFeRD PDF gets {@code "/v1/validate/zugferd"}, which runs the same checks as
     * {@code validateFacturX}.
     *
     * @return the endpoint path, or {@code null} when the file is no e-invoice
     */
    public String getValidateWith() {
        return validateWith;
    }

    /**
     * Returns whether the invoice XML embeds supporting documents, which
     * {@code extractAttachments} returns.
     *
     * @return {@code true} when the invoice embeds attachments
     */
    public boolean hasAttachments() {
        return hasAttachments;
    }

    @Override
    public String toString() {
        return "ExtractMetaResponse{type=" + type + ", isEInvoice=" + isEInvoice + ", syntax=" + syntax
                + ", profile=" + profile + ", customizationId=" + customizationId
                + ", validateWith=" + validateWith + ", hasAttachments=" + hasAttachments + "}";
    }
}
