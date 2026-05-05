package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÉ\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006<"}, d2 = {"Lcom/ovolab/criteo/model/CriteoProduct;", "", "advertiserId", "", "clientAdvertiserId", "comparePrice", "image", "onBasketChangeBeacon", "onClickBeacon", "onLoadBeacon", "onViewBeacon", "onWishlistBeacon", "parentSKU", "price", "productId", "productName", "productPage", "rating", "renderingAttributes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdvertiserId", "()Ljava/lang/String;", "getClientAdvertiserId", "getComparePrice", "getImage", "getOnBasketChangeBeacon", "getOnClickBeacon", "getOnLoadBeacon", "getOnViewBeacon", "getOnWishlistBeacon", "getParentSKU", "getPrice", "getProductId", "getProductName", "getProductPage", "getRating", "getRenderingAttributes", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoProduct {

    @SerializedName("AdvertiserId")
    private final String advertiserId;

    @SerializedName("clientAdvertiserId")
    private final String clientAdvertiserId;

    @SerializedName(alternate = {"ComparePrice"}, value = "comparePrice")
    private final String comparePrice;

    @SerializedName(alternate = {"Image"}, value = "image")
    private final String image;

    @SerializedName("OnBasketChangeBeacon")
    private final String onBasketChangeBeacon;

    @SerializedName("OnClickBeacon")
    private final String onClickBeacon;

    @SerializedName("OnLoadBeacon")
    private final String onLoadBeacon;

    @SerializedName("OnViewBeacon")
    private final String onViewBeacon;

    @SerializedName("OnWishlistBeacon")
    private final String onWishlistBeacon;

    @SerializedName(alternate = {"ParentSKU"}, value = "parentSKU")
    private final String parentSKU;

    @SerializedName(alternate = {"Price"}, value = "price")
    private final String price;

    @SerializedName("ProductId")
    private final String productId;

    @SerializedName(alternate = {"ProductName"}, value = "productName")
    private final String productName;

    @SerializedName(alternate = {"ProductPage"}, value = "productPage")
    private final String productPage;

    @SerializedName("rating")
    private final String rating;

    @SerializedName(alternate = {"RenderingAttributes"}, value = "renderingAttributes")
    private final String renderingAttributes;

    public CriteoProduct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getParentSKU() {
        return this.parentSKU;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getProductPage() {
        return this.productPage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRenderingAttributes() {
        return this.renderingAttributes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientAdvertiserId() {
        return this.clientAdvertiserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComparePrice() {
        return this.comparePrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOnBasketChangeBeacon() {
        return this.onBasketChangeBeacon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOnClickBeacon() {
        return this.onClickBeacon;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOnLoadBeacon() {
        return this.onLoadBeacon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOnViewBeacon() {
        return this.onViewBeacon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOnWishlistBeacon() {
        return this.onWishlistBeacon;
    }

    public final CriteoProduct copy(String advertiserId, String clientAdvertiserId, String comparePrice, String image, String onBasketChangeBeacon, String onClickBeacon, String onLoadBeacon, String onViewBeacon, String onWishlistBeacon, String parentSKU, String price, String productId, String productName, String productPage, String rating, String renderingAttributes) {
        return new CriteoProduct(advertiserId, clientAdvertiserId, comparePrice, image, onBasketChangeBeacon, onClickBeacon, onLoadBeacon, onViewBeacon, onWishlistBeacon, parentSKU, price, productId, productName, productPage, rating, renderingAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoProduct)) {
            return false;
        }
        CriteoProduct criteoProduct = (CriteoProduct) other;
        return s.e(this.advertiserId, criteoProduct.advertiserId) && s.e(this.clientAdvertiserId, criteoProduct.clientAdvertiserId) && s.e(this.comparePrice, criteoProduct.comparePrice) && s.e(this.image, criteoProduct.image) && s.e(this.onBasketChangeBeacon, criteoProduct.onBasketChangeBeacon) && s.e(this.onClickBeacon, criteoProduct.onClickBeacon) && s.e(this.onLoadBeacon, criteoProduct.onLoadBeacon) && s.e(this.onViewBeacon, criteoProduct.onViewBeacon) && s.e(this.onWishlistBeacon, criteoProduct.onWishlistBeacon) && s.e(this.parentSKU, criteoProduct.parentSKU) && s.e(this.price, criteoProduct.price) && s.e(this.productId, criteoProduct.productId) && s.e(this.productName, criteoProduct.productName) && s.e(this.productPage, criteoProduct.productPage) && s.e(this.rating, criteoProduct.rating) && s.e(this.renderingAttributes, criteoProduct.renderingAttributes);
    }

    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    public final String getClientAdvertiserId() {
        return this.clientAdvertiserId;
    }

    public final String getComparePrice() {
        return this.comparePrice;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getOnBasketChangeBeacon() {
        return this.onBasketChangeBeacon;
    }

    public final String getOnClickBeacon() {
        return this.onClickBeacon;
    }

    public final String getOnLoadBeacon() {
        return this.onLoadBeacon;
    }

    public final String getOnViewBeacon() {
        return this.onViewBeacon;
    }

    public final String getOnWishlistBeacon() {
        return this.onWishlistBeacon;
    }

    public final String getParentSKU() {
        return this.parentSKU;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductPage() {
        return this.productPage;
    }

    public final String getRating() {
        return this.rating;
    }

    public final String getRenderingAttributes() {
        return this.renderingAttributes;
    }

    public int hashCode() {
        String str = this.advertiserId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientAdvertiserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.comparePrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.onBasketChangeBeacon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.onClickBeacon;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.onLoadBeacon;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.onViewBeacon;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.onWishlistBeacon;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.parentSKU;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.price;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.productId;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.productName;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.productPage;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.rating;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.renderingAttributes;
        return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
    }

    public String toString() {
        return "CriteoProduct(advertiserId=" + this.advertiserId + ", clientAdvertiserId=" + this.clientAdvertiserId + ", comparePrice=" + this.comparePrice + ", image=" + this.image + ", onBasketChangeBeacon=" + this.onBasketChangeBeacon + ", onClickBeacon=" + this.onClickBeacon + ", onLoadBeacon=" + this.onLoadBeacon + ", onViewBeacon=" + this.onViewBeacon + ", onWishlistBeacon=" + this.onWishlistBeacon + ", parentSKU=" + this.parentSKU + ", price=" + this.price + ", productId=" + this.productId + ", productName=" + this.productName + ", productPage=" + this.productPage + ", rating=" + this.rating + ", renderingAttributes=" + this.renderingAttributes + ')';
    }

    public CriteoProduct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.advertiserId = str;
        this.clientAdvertiserId = str2;
        this.comparePrice = str3;
        this.image = str4;
        this.onBasketChangeBeacon = str5;
        this.onClickBeacon = str6;
        this.onLoadBeacon = str7;
        this.onViewBeacon = str8;
        this.onWishlistBeacon = str9;
        this.parentSKU = str10;
        this.price = str11;
        this.productId = str12;
        this.productName = str13;
        this.productPage = str14;
        this.rating = str15;
        this.renderingAttributes = str16;
    }

    public /* synthetic */ CriteoProduct(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : str8, (i11 & 256) != 0 ? null : str9, (i11 & 512) != 0 ? null : str10, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str11, (i11 & 2048) != 0 ? null : str12, (i11 & 4096) != 0 ? null : str13, (i11 & 8192) != 0 ? null : str14, (i11 & 16384) != 0 ? null : str15, (i11 & 32768) != 0 ? null : str16);
    }
}
