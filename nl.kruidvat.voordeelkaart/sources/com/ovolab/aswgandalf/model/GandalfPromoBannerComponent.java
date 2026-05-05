package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfPromoBannerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u009f\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018¨\u0006:"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "backgroundImage", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "content", "", "colorText", "headline", "localizedURLLink", "media", "responsiveMedia", "Lcom/ovolab/aswgandalf/model/GandalfMobile;", "urlLink", "button", "Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "gandalfBanners", "", "alternativeText", "contentTile", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfImage;Lcom/ovolab/aswgandalf/model/GandalfMobile;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundImage", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getContent", "()Ljava/lang/String;", "getColorText", "getHeadline", "getLocalizedURLLink", "getMedia", "getResponsiveMedia", "()Lcom/ovolab/aswgandalf/model/GandalfMobile;", "getUrlLink", "getButton", "()Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "getGandalfBanners", "()Ljava/util/List;", "getAlternativeText", "getContentTile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfPromoBannerComponent extends GandalfComponent {

    @SerializedName("gandalfAlternativeText")
    private final String alternativeText;

    @SerializedName("backgroundImage")
    private final GandalfImage backgroundImage;

    @SerializedName("button")
    private final GandalfButtonComponent button;

    @SerializedName("colorText")
    private final String colorText;

    @SerializedName("content")
    private final String content;

    @SerializedName("contentTitle")
    private final String contentTile;

    @SerializedName("gandalfBanners")
    private final List<GandalfPromoBannerComponent> gandalfBanners;

    @SerializedName("headline")
    private final String headline;

    @SerializedName("localizedURLLink")
    private final String localizedURLLink;

    @SerializedName("media")
    private final GandalfImage media;

    @SerializedName("responsiveMedia")
    private final GandalfMobile responsiveMedia;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfPromoBannerComponent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfPromoBannerComponent copy$default(GandalfPromoBannerComponent gandalfPromoBannerComponent, GandalfImage gandalfImage, String str, String str2, String str3, String str4, GandalfImage gandalfImage2, GandalfMobile gandalfMobile, String str5, GandalfButtonComponent gandalfButtonComponent, List list, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfImage = gandalfPromoBannerComponent.backgroundImage;
        }
        if ((i11 & 2) != 0) {
            str = gandalfPromoBannerComponent.content;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfPromoBannerComponent.colorText;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfPromoBannerComponent.headline;
        }
        if ((i11 & 16) != 0) {
            str4 = gandalfPromoBannerComponent.localizedURLLink;
        }
        if ((i11 & 32) != 0) {
            gandalfImage2 = gandalfPromoBannerComponent.media;
        }
        if ((i11 & 64) != 0) {
            gandalfMobile = gandalfPromoBannerComponent.responsiveMedia;
        }
        if ((i11 & 128) != 0) {
            str5 = gandalfPromoBannerComponent.urlLink;
        }
        if ((i11 & 256) != 0) {
            gandalfButtonComponent = gandalfPromoBannerComponent.button;
        }
        if ((i11 & 512) != 0) {
            list = gandalfPromoBannerComponent.gandalfBanners;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str6 = gandalfPromoBannerComponent.alternativeText;
        }
        if ((i11 & 2048) != 0) {
            str7 = gandalfPromoBannerComponent.contentTile;
        }
        String str8 = str6;
        String str9 = str7;
        GandalfButtonComponent gandalfButtonComponent2 = gandalfButtonComponent;
        List list2 = list;
        GandalfMobile gandalfMobile2 = gandalfMobile;
        String str10 = str5;
        String str11 = str4;
        GandalfImage gandalfImage3 = gandalfImage2;
        return gandalfPromoBannerComponent.copy(gandalfImage, str, str2, str3, str11, gandalfImage3, gandalfMobile2, str10, gandalfButtonComponent2, list2, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfImage getBackgroundImage() {
        return this.backgroundImage;
    }

    public final List<GandalfPromoBannerComponent> component10() {
        return this.gandalfBanners;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAlternativeText() {
        return this.alternativeText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getContentTile() {
        return this.contentTile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColorText() {
        return this.colorText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocalizedURLLink() {
        return this.localizedURLLink;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GandalfImage getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GandalfMobile getResponsiveMedia() {
        return this.responsiveMedia;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    public final GandalfPromoBannerComponent copy(GandalfImage backgroundImage, String content, String colorText, String headline, String localizedURLLink, GandalfImage media, GandalfMobile responsiveMedia, String urlLink, GandalfButtonComponent button, List<GandalfPromoBannerComponent> gandalfBanners, String alternativeText, String contentTile) {
        return new GandalfPromoBannerComponent(backgroundImage, content, colorText, headline, localizedURLLink, media, responsiveMedia, urlLink, button, gandalfBanners, alternativeText, contentTile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfPromoBannerComponent)) {
            return false;
        }
        GandalfPromoBannerComponent gandalfPromoBannerComponent = (GandalfPromoBannerComponent) other;
        return s.e(this.backgroundImage, gandalfPromoBannerComponent.backgroundImage) && s.e(this.content, gandalfPromoBannerComponent.content) && s.e(this.colorText, gandalfPromoBannerComponent.colorText) && s.e(this.headline, gandalfPromoBannerComponent.headline) && s.e(this.localizedURLLink, gandalfPromoBannerComponent.localizedURLLink) && s.e(this.media, gandalfPromoBannerComponent.media) && s.e(this.responsiveMedia, gandalfPromoBannerComponent.responsiveMedia) && s.e(this.urlLink, gandalfPromoBannerComponent.urlLink) && s.e(this.button, gandalfPromoBannerComponent.button) && s.e(this.gandalfBanners, gandalfPromoBannerComponent.gandalfBanners) && s.e(this.alternativeText, gandalfPromoBannerComponent.alternativeText) && s.e(this.contentTile, gandalfPromoBannerComponent.contentTile);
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

    public final String getColorText() {
        return this.colorText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getContentTile() {
        return this.contentTile;
    }

    public final List<GandalfPromoBannerComponent> getGandalfBanners() {
        return this.gandalfBanners;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final String getLocalizedURLLink() {
        return this.localizedURLLink;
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
        GandalfImage gandalfImage = this.backgroundImage;
        int iHashCode = (gandalfImage == null ? 0 : gandalfImage.hashCode()) * 31;
        String str = this.content;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.colorText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headline;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.localizedURLLink;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        GandalfImage gandalfImage2 = this.media;
        int iHashCode6 = (iHashCode5 + (gandalfImage2 == null ? 0 : gandalfImage2.hashCode())) * 31;
        GandalfMobile gandalfMobile = this.responsiveMedia;
        int iHashCode7 = (iHashCode6 + (gandalfMobile == null ? 0 : gandalfMobile.hashCode())) * 31;
        String str5 = this.urlLink;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        GandalfButtonComponent gandalfButtonComponent = this.button;
        int iHashCode9 = (iHashCode8 + (gandalfButtonComponent == null ? 0 : gandalfButtonComponent.hashCode())) * 31;
        List<GandalfPromoBannerComponent> list = this.gandalfBanners;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.alternativeText;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.contentTile;
        return iHashCode11 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "GandalfPromoBannerComponent(backgroundImage=" + this.backgroundImage + ", content=" + this.content + ", colorText=" + this.colorText + ", headline=" + this.headline + ", localizedURLLink=" + this.localizedURLLink + ", media=" + this.media + ", responsiveMedia=" + this.responsiveMedia + ", urlLink=" + this.urlLink + ", button=" + this.button + ", gandalfBanners=" + this.gandalfBanners + ", alternativeText=" + this.alternativeText + ", contentTile=" + this.contentTile + ')';
    }

    public GandalfPromoBannerComponent(GandalfImage gandalfImage, String str, String str2, String str3, String str4, GandalfImage gandalfImage2, GandalfMobile gandalfMobile, String str5, GandalfButtonComponent gandalfButtonComponent, List<GandalfPromoBannerComponent> list, String str6, String str7) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.backgroundImage = gandalfImage;
        this.content = str;
        this.colorText = str2;
        this.headline = str3;
        this.localizedURLLink = str4;
        this.media = gandalfImage2;
        this.responsiveMedia = gandalfMobile;
        this.urlLink = str5;
        this.button = gandalfButtonComponent;
        this.gandalfBanners = list;
        this.alternativeText = str6;
        this.contentTile = str7;
    }

    public /* synthetic */ GandalfPromoBannerComponent(GandalfImage gandalfImage, String str, String str2, String str3, String str4, GandalfImage gandalfImage2, GandalfMobile gandalfMobile, String str5, GandalfButtonComponent gandalfButtonComponent, List list, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfImage, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : gandalfImage2, (i11 & 64) != 0 ? null : gandalfMobile, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : gandalfButtonComponent, (i11 & 512) != 0 ? null : list, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str6, (i11 & 2048) != 0 ? null : str7);
    }
}
