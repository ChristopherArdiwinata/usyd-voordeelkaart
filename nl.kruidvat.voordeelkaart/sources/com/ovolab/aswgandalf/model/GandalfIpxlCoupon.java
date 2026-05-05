package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfIpxlCoupon.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfIpxlCoupon;", "", OTUXParamsKeys.OT_UX_TITLE, "", "imageUrl", "subtitle", "expirationDate", "code", "termsConditionsTitle", "termsConditionsContent", "urlLink", "fallbackMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getImageUrl", "getSubtitle", "getExpirationDate", "getCode", "getTermsConditionsTitle", "getTermsConditionsContent", "getUrlLink", "getFallbackMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfIpxlCoupon {

    @SerializedName("code")
    private final String code;

    @SerializedName("expirationDate")
    private final String expirationDate;

    @SerializedName("fallbackMessage")
    private final String fallbackMessage;

    @SerializedName("imageUrl")
    private final String imageUrl;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("termsConditionsContent")
    private final String termsConditionsContent;

    @SerializedName("termsConditionsTitle")
    private final String termsConditionsTitle;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfIpxlCoupon() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ GandalfIpxlCoupon copy$default(GandalfIpxlCoupon gandalfIpxlCoupon, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfIpxlCoupon.title;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfIpxlCoupon.imageUrl;
        }
        if ((i11 & 4) != 0) {
            str3 = gandalfIpxlCoupon.subtitle;
        }
        if ((i11 & 8) != 0) {
            str4 = gandalfIpxlCoupon.expirationDate;
        }
        if ((i11 & 16) != 0) {
            str5 = gandalfIpxlCoupon.code;
        }
        if ((i11 & 32) != 0) {
            str6 = gandalfIpxlCoupon.termsConditionsTitle;
        }
        if ((i11 & 64) != 0) {
            str7 = gandalfIpxlCoupon.termsConditionsContent;
        }
        if ((i11 & 128) != 0) {
            str8 = gandalfIpxlCoupon.urlLink;
        }
        if ((i11 & 256) != 0) {
            str9 = gandalfIpxlCoupon.fallbackMessage;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return gandalfIpxlCoupon.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTermsConditionsTitle() {
        return this.termsConditionsTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTermsConditionsContent() {
        return this.termsConditionsContent;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFallbackMessage() {
        return this.fallbackMessage;
    }

    public final GandalfIpxlCoupon copy(String title, String imageUrl, String subtitle, String expirationDate, String code, String termsConditionsTitle, String termsConditionsContent, String urlLink, String fallbackMessage) {
        return new GandalfIpxlCoupon(title, imageUrl, subtitle, expirationDate, code, termsConditionsTitle, termsConditionsContent, urlLink, fallbackMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfIpxlCoupon)) {
            return false;
        }
        GandalfIpxlCoupon gandalfIpxlCoupon = (GandalfIpxlCoupon) other;
        return s.e(this.title, gandalfIpxlCoupon.title) && s.e(this.imageUrl, gandalfIpxlCoupon.imageUrl) && s.e(this.subtitle, gandalfIpxlCoupon.subtitle) && s.e(this.expirationDate, gandalfIpxlCoupon.expirationDate) && s.e(this.code, gandalfIpxlCoupon.code) && s.e(this.termsConditionsTitle, gandalfIpxlCoupon.termsConditionsTitle) && s.e(this.termsConditionsContent, gandalfIpxlCoupon.termsConditionsContent) && s.e(this.urlLink, gandalfIpxlCoupon.urlLink) && s.e(this.fallbackMessage, gandalfIpxlCoupon.fallbackMessage);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getFallbackMessage() {
        return this.fallbackMessage;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTermsConditionsContent() {
        return this.termsConditionsContent;
    }

    public final String getTermsConditionsTitle() {
        return this.termsConditionsTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expirationDate;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.code;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.termsConditionsTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.termsConditionsContent;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.urlLink;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.fallbackMessage;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "GandalfIpxlCoupon(title=" + this.title + ", imageUrl=" + this.imageUrl + ", subtitle=" + this.subtitle + ", expirationDate=" + this.expirationDate + ", code=" + this.code + ", termsConditionsTitle=" + this.termsConditionsTitle + ", termsConditionsContent=" + this.termsConditionsContent + ", urlLink=" + this.urlLink + ", fallbackMessage=" + this.fallbackMessage + ')';
    }

    public GandalfIpxlCoupon(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.title = str;
        this.imageUrl = str2;
        this.subtitle = str3;
        this.expirationDate = str4;
        this.code = str5;
        this.termsConditionsTitle = str6;
        this.termsConditionsContent = str7;
        this.urlLink = str8;
        this.fallbackMessage = str9;
    }

    public /* synthetic */ GandalfIpxlCoupon(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : str8, (i11 & 256) != 0 ? null : str9);
    }
}
