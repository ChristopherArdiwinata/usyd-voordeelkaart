package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfPromoResponsiveBannerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0099\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006<"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPromoResponsiveBannerComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "backgroundImage", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "content", "", "headline", "colorText", "localizedURLLink", "media", "responsiveMedia", "Lcom/ovolab/aswgandalf/model/GandalfMobile;", "urlLink", "ipxlCoupon", "Lcom/ovolab/aswgandalf/model/GandalfIpxlCoupon;", "gandalfProduct", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "alternativeText", "button", "Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfImage;Lcom/ovolab/aswgandalf/model/GandalfMobile;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfIpxlCoupon;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;)V", "getBackgroundImage", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getContent", "()Ljava/lang/String;", "getHeadline", "getColorText", "getLocalizedURLLink", "getMedia", "getResponsiveMedia", "()Lcom/ovolab/aswgandalf/model/GandalfMobile;", "getUrlLink", "getIpxlCoupon", "()Lcom/ovolab/aswgandalf/model/GandalfIpxlCoupon;", "getGandalfProduct", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getAlternativeText", "getButton", "()Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfPromoResponsiveBannerComponent extends GandalfComponent {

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

    @SerializedName("gandalfProduct")
    private final Product gandalfProduct;

    @SerializedName("headline")
    private final String headline;

    @SerializedName("gandalfActiesPromoties")
    private final GandalfIpxlCoupon ipxlCoupon;

    @SerializedName("localizedURLLink")
    private final String localizedURLLink;

    @SerializedName("media")
    private final GandalfImage media;

    @SerializedName("responsiveMedia")
    private final GandalfMobile responsiveMedia;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfPromoResponsiveBannerComponent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ GandalfPromoResponsiveBannerComponent copy$default(GandalfPromoResponsiveBannerComponent gandalfPromoResponsiveBannerComponent, GandalfImage gandalfImage, String str, String str2, String str3, String str4, GandalfImage gandalfImage2, GandalfMobile gandalfMobile, String str5, GandalfIpxlCoupon gandalfIpxlCoupon, Product product, String str6, GandalfButtonComponent gandalfButtonComponent, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfImage = gandalfPromoResponsiveBannerComponent.backgroundImage;
        }
        if ((i11 & 2) != 0) {
            str = gandalfPromoResponsiveBannerComponent.content;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfPromoResponsiveBannerComponent.headline;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfPromoResponsiveBannerComponent.colorText;
        }
        if ((i11 & 16) != 0) {
            str4 = gandalfPromoResponsiveBannerComponent.localizedURLLink;
        }
        if ((i11 & 32) != 0) {
            gandalfImage2 = gandalfPromoResponsiveBannerComponent.media;
        }
        if ((i11 & 64) != 0) {
            gandalfMobile = gandalfPromoResponsiveBannerComponent.responsiveMedia;
        }
        if ((i11 & 128) != 0) {
            str5 = gandalfPromoResponsiveBannerComponent.urlLink;
        }
        if ((i11 & 256) != 0) {
            gandalfIpxlCoupon = gandalfPromoResponsiveBannerComponent.ipxlCoupon;
        }
        if ((i11 & 512) != 0) {
            product = gandalfPromoResponsiveBannerComponent.gandalfProduct;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            str6 = gandalfPromoResponsiveBannerComponent.alternativeText;
        }
        if ((i11 & 2048) != 0) {
            gandalfButtonComponent = gandalfPromoResponsiveBannerComponent.button;
        }
        String str7 = str6;
        GandalfButtonComponent gandalfButtonComponent2 = gandalfButtonComponent;
        GandalfIpxlCoupon gandalfIpxlCoupon2 = gandalfIpxlCoupon;
        Product product2 = product;
        GandalfMobile gandalfMobile2 = gandalfMobile;
        String str8 = str5;
        String str9 = str4;
        GandalfImage gandalfImage3 = gandalfImage2;
        return gandalfPromoResponsiveBannerComponent.copy(gandalfImage, str, str2, str3, str9, gandalfImage3, gandalfMobile2, str8, gandalfIpxlCoupon2, product2, str7, gandalfButtonComponent2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfImage getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Product getGandalfProduct() {
        return this.gandalfProduct;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAlternativeText() {
        return this.alternativeText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColorText() {
        return this.colorText;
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
    public final GandalfIpxlCoupon getIpxlCoupon() {
        return this.ipxlCoupon;
    }

    public final GandalfPromoResponsiveBannerComponent copy(GandalfImage backgroundImage, String content, String headline, String colorText, String localizedURLLink, GandalfImage media, GandalfMobile responsiveMedia, String urlLink, GandalfIpxlCoupon ipxlCoupon, Product gandalfProduct, String alternativeText, GandalfButtonComponent button) {
        return new GandalfPromoResponsiveBannerComponent(backgroundImage, content, headline, colorText, localizedURLLink, media, responsiveMedia, urlLink, ipxlCoupon, gandalfProduct, alternativeText, button);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfPromoResponsiveBannerComponent)) {
            return false;
        }
        GandalfPromoResponsiveBannerComponent gandalfPromoResponsiveBannerComponent = (GandalfPromoResponsiveBannerComponent) other;
        return s.e(this.backgroundImage, gandalfPromoResponsiveBannerComponent.backgroundImage) && s.e(this.content, gandalfPromoResponsiveBannerComponent.content) && s.e(this.headline, gandalfPromoResponsiveBannerComponent.headline) && s.e(this.colorText, gandalfPromoResponsiveBannerComponent.colorText) && s.e(this.localizedURLLink, gandalfPromoResponsiveBannerComponent.localizedURLLink) && s.e(this.media, gandalfPromoResponsiveBannerComponent.media) && s.e(this.responsiveMedia, gandalfPromoResponsiveBannerComponent.responsiveMedia) && s.e(this.urlLink, gandalfPromoResponsiveBannerComponent.urlLink) && s.e(this.ipxlCoupon, gandalfPromoResponsiveBannerComponent.ipxlCoupon) && s.e(this.gandalfProduct, gandalfPromoResponsiveBannerComponent.gandalfProduct) && s.e(this.alternativeText, gandalfPromoResponsiveBannerComponent.alternativeText) && s.e(this.button, gandalfPromoResponsiveBannerComponent.button);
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

    public final Product getGandalfProduct() {
        return this.gandalfProduct;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final GandalfIpxlCoupon getIpxlCoupon() {
        return this.ipxlCoupon;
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
        String str2 = this.headline;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.colorText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.localizedURLLink;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        GandalfImage gandalfImage2 = this.media;
        int iHashCode6 = (iHashCode5 + (gandalfImage2 == null ? 0 : gandalfImage2.hashCode())) * 31;
        GandalfMobile gandalfMobile = this.responsiveMedia;
        int iHashCode7 = (iHashCode6 + (gandalfMobile == null ? 0 : gandalfMobile.hashCode())) * 31;
        String str5 = this.urlLink;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        GandalfIpxlCoupon gandalfIpxlCoupon = this.ipxlCoupon;
        int iHashCode9 = (iHashCode8 + (gandalfIpxlCoupon == null ? 0 : gandalfIpxlCoupon.hashCode())) * 31;
        Product product = this.gandalfProduct;
        int iHashCode10 = (iHashCode9 + (product == null ? 0 : product.hashCode())) * 31;
        String str6 = this.alternativeText;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        GandalfButtonComponent gandalfButtonComponent = this.button;
        return iHashCode11 + (gandalfButtonComponent != null ? gandalfButtonComponent.hashCode() : 0);
    }

    public String toString() {
        return "GandalfPromoResponsiveBannerComponent(backgroundImage=" + this.backgroundImage + ", content=" + this.content + ", headline=" + this.headline + ", colorText=" + this.colorText + ", localizedURLLink=" + this.localizedURLLink + ", media=" + this.media + ", responsiveMedia=" + this.responsiveMedia + ", urlLink=" + this.urlLink + ", ipxlCoupon=" + this.ipxlCoupon + ", gandalfProduct=" + this.gandalfProduct + ", alternativeText=" + this.alternativeText + ", button=" + this.button + ')';
    }

    public GandalfPromoResponsiveBannerComponent(GandalfImage gandalfImage, String str, String str2, String str3, String str4, GandalfImage gandalfImage2, GandalfMobile gandalfMobile, String str5, GandalfIpxlCoupon gandalfIpxlCoupon, Product product, String str6, GandalfButtonComponent gandalfButtonComponent) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.backgroundImage = gandalfImage;
        this.content = str;
        this.headline = str2;
        this.colorText = str3;
        this.localizedURLLink = str4;
        this.media = gandalfImage2;
        this.responsiveMedia = gandalfMobile;
        this.urlLink = str5;
        this.ipxlCoupon = gandalfIpxlCoupon;
        this.gandalfProduct = product;
        this.alternativeText = str6;
        this.button = gandalfButtonComponent;
    }

    public /* synthetic */ GandalfPromoResponsiveBannerComponent(GandalfImage gandalfImage, String str, String str2, String str3, String str4, GandalfImage gandalfImage2, GandalfMobile gandalfMobile, String str5, GandalfIpxlCoupon gandalfIpxlCoupon, Product product, String str6, GandalfButtonComponent gandalfButtonComponent, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfImage, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : gandalfImage2, (i11 & 64) != 0 ? null : gandalfMobile, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : gandalfIpxlCoupon, (i11 & 512) != 0 ? null : product, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str6, (i11 & 2048) != 0 ? null : gandalfButtonComponent);
    }
}
