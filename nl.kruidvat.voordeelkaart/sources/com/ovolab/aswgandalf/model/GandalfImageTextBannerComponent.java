package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfImageTextBannerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfImageTextBannerComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "content", "", "headline", "media", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "backgroundImage", "urlLink", "button", "Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "responsiveMedia", "Lcom/ovolab/aswgandalf/model/GandalfMobile;", "alternativeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfImage;Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;Lcom/ovolab/aswgandalf/model/GandalfMobile;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getHeadline", "getMedia", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getBackgroundImage", "getUrlLink", "getButton", "()Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "getResponsiveMedia", "()Lcom/ovolab/aswgandalf/model/GandalfMobile;", "getAlternativeText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfImageTextBannerComponent extends GandalfComponent {

    @SerializedName("gandalfAlternativeText")
    private final String alternativeText;

    @SerializedName("backgroundImage")
    private final GandalfImage backgroundImage;

    @SerializedName("button")
    private final GandalfButtonComponent button;

    @SerializedName("content")
    private final String content;

    @SerializedName("headline")
    private final String headline;

    @SerializedName("media")
    private final GandalfImage media;

    @SerializedName("responsiveMedia")
    private final GandalfMobile responsiveMedia;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfImageTextBannerComponent(String str, String str2, GandalfImage gandalfImage, GandalfImage gandalfImage2, String str3, GandalfButtonComponent gandalfButtonComponent, GandalfMobile gandalfMobile, String str4) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.content = str;
        this.headline = str2;
        this.media = gandalfImage;
        this.backgroundImage = gandalfImage2;
        this.urlLink = str3;
        this.button = gandalfButtonComponent;
        this.responsiveMedia = gandalfMobile;
        this.alternativeText = str4;
    }

    public static /* synthetic */ GandalfImageTextBannerComponent copy$default(GandalfImageTextBannerComponent gandalfImageTextBannerComponent, String str, String str2, GandalfImage gandalfImage, GandalfImage gandalfImage2, String str3, GandalfButtonComponent gandalfButtonComponent, GandalfMobile gandalfMobile, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfImageTextBannerComponent.content;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfImageTextBannerComponent.headline;
        }
        if ((i11 & 4) != 0) {
            gandalfImage = gandalfImageTextBannerComponent.media;
        }
        if ((i11 & 8) != 0) {
            gandalfImage2 = gandalfImageTextBannerComponent.backgroundImage;
        }
        if ((i11 & 16) != 0) {
            str3 = gandalfImageTextBannerComponent.urlLink;
        }
        if ((i11 & 32) != 0) {
            gandalfButtonComponent = gandalfImageTextBannerComponent.button;
        }
        if ((i11 & 64) != 0) {
            gandalfMobile = gandalfImageTextBannerComponent.responsiveMedia;
        }
        if ((i11 & 128) != 0) {
            str4 = gandalfImageTextBannerComponent.alternativeText;
        }
        GandalfMobile gandalfMobile2 = gandalfMobile;
        String str5 = str4;
        String str6 = str3;
        GandalfButtonComponent gandalfButtonComponent2 = gandalfButtonComponent;
        return gandalfImageTextBannerComponent.copy(str, str2, gandalfImage, gandalfImage2, str6, gandalfButtonComponent2, gandalfMobile2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GandalfImage getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GandalfImage getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GandalfMobile getResponsiveMedia() {
        return this.responsiveMedia;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAlternativeText() {
        return this.alternativeText;
    }

    public final GandalfImageTextBannerComponent copy(String content, String headline, GandalfImage media, GandalfImage backgroundImage, String urlLink, GandalfButtonComponent button, GandalfMobile responsiveMedia, String alternativeText) {
        return new GandalfImageTextBannerComponent(content, headline, media, backgroundImage, urlLink, button, responsiveMedia, alternativeText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfImageTextBannerComponent)) {
            return false;
        }
        GandalfImageTextBannerComponent gandalfImageTextBannerComponent = (GandalfImageTextBannerComponent) other;
        return s.e(this.content, gandalfImageTextBannerComponent.content) && s.e(this.headline, gandalfImageTextBannerComponent.headline) && s.e(this.media, gandalfImageTextBannerComponent.media) && s.e(this.backgroundImage, gandalfImageTextBannerComponent.backgroundImage) && s.e(this.urlLink, gandalfImageTextBannerComponent.urlLink) && s.e(this.button, gandalfImageTextBannerComponent.button) && s.e(this.responsiveMedia, gandalfImageTextBannerComponent.responsiveMedia) && s.e(this.alternativeText, gandalfImageTextBannerComponent.alternativeText);
    }

    public final String getAlternativeText() {
        return this.alternativeText;
    }

    public final GandalfImage getBackgroundImage() {
        return this.backgroundImage;
    }

    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final GandalfImage getMedia() {
        return this.media;
    }

    public final GandalfMobile getResponsiveMedia() {
        return this.responsiveMedia;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headline;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        GandalfImage gandalfImage = this.media;
        int iHashCode3 = (iHashCode2 + (gandalfImage == null ? 0 : gandalfImage.hashCode())) * 31;
        GandalfImage gandalfImage2 = this.backgroundImage;
        int iHashCode4 = (iHashCode3 + (gandalfImage2 == null ? 0 : gandalfImage2.hashCode())) * 31;
        String str3 = this.urlLink;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GandalfButtonComponent gandalfButtonComponent = this.button;
        int iHashCode6 = (iHashCode5 + (gandalfButtonComponent == null ? 0 : gandalfButtonComponent.hashCode())) * 31;
        GandalfMobile gandalfMobile = this.responsiveMedia;
        int iHashCode7 = (iHashCode6 + (gandalfMobile == null ? 0 : gandalfMobile.hashCode())) * 31;
        String str4 = this.alternativeText;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GandalfImageTextBannerComponent(content=" + this.content + ", headline=" + this.headline + ", media=" + this.media + ", backgroundImage=" + this.backgroundImage + ", urlLink=" + this.urlLink + ", button=" + this.button + ", responsiveMedia=" + this.responsiveMedia + ", alternativeText=" + this.alternativeText + ')';
    }

    public /* synthetic */ GandalfImageTextBannerComponent(String str, String str2, GandalfImage gandalfImage, GandalfImage gandalfImage2, String str3, GandalfButtonComponent gandalfButtonComponent, GandalfMobile gandalfMobile, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, gandalfImage, gandalfImage2, str3, gandalfButtonComponent, gandalfMobile, (i11 & 128) != 0 ? null : str4);
    }
}
