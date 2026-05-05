package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ovolab.criteo.utils.PlacementRenderingDeserializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0003J\u008d\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016¨\u00062"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "", "format", "Lcom/ovolab/criteo/model/CriteoPlacementFormat;", "onBundleBasketChangeBeacon", "", "onClickBeacon", "onFileClickBeacon", "onLoadBeacon", "onViewBeacon", "products", "", "Lcom/ovolab/criteo/model/CriteoProduct;", "rendering", "Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "productsOrder", "Lcom/ovolab/criteo/model/CriteoPlacementOrder;", "tagVideoVast", "(Lcom/ovolab/criteo/model/CriteoPlacementFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/ovolab/criteo/model/CriteoPlacementRendering;Ljava/util/List;Ljava/lang/String;)V", "getFormat", "()Lcom/ovolab/criteo/model/CriteoPlacementFormat;", "getOnBundleBasketChangeBeacon", "()Ljava/lang/String;", "getOnClickBeacon", "getOnFileClickBeacon", "getOnLoadBeacon", "getOnViewBeacon", "getProducts", "()Ljava/util/List;", "getProductsOrder", "getRendering", "()Lcom/ovolab/criteo/model/CriteoPlacementRendering;", "getTagVideoVast", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoPlacementDetail {

    @SerializedName("format")
    private final CriteoPlacementFormat format;

    @SerializedName("OnBundleBasketChangeBeacon")
    private final String onBundleBasketChangeBeacon;

    @SerializedName("OnClickBeacon")
    private final String onClickBeacon;

    @SerializedName("OnFileClickBeacon")
    private final String onFileClickBeacon;

    @SerializedName("OnLoadBeacon")
    private final String onLoadBeacon;

    @SerializedName("OnViewBeacon")
    private final String onViewBeacon;

    @SerializedName("products")
    private final List<CriteoProduct> products;

    @SerializedName("products_order")
    private final List<CriteoPlacementOrder> productsOrder;

    @SerializedName("rendering")
    @JsonAdapter(PlacementRenderingDeserializer.class)
    private final CriteoPlacementRendering rendering;

    @SerializedName("TagVideoVAST")
    private final String tagVideoVast;

    public CriteoPlacementDetail() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CriteoPlacementDetail copy$default(CriteoPlacementDetail criteoPlacementDetail, CriteoPlacementFormat criteoPlacementFormat, String str, String str2, String str3, String str4, String str5, List list, CriteoPlacementRendering criteoPlacementRendering, List list2, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            criteoPlacementFormat = criteoPlacementDetail.format;
        }
        if ((i11 & 2) != 0) {
            str = criteoPlacementDetail.onBundleBasketChangeBeacon;
        }
        if ((i11 & 4) != 0) {
            str2 = criteoPlacementDetail.onClickBeacon;
        }
        if ((i11 & 8) != 0) {
            str3 = criteoPlacementDetail.onFileClickBeacon;
        }
        if ((i11 & 16) != 0) {
            str4 = criteoPlacementDetail.onLoadBeacon;
        }
        if ((i11 & 32) != 0) {
            str5 = criteoPlacementDetail.onViewBeacon;
        }
        if ((i11 & 64) != 0) {
            list = criteoPlacementDetail.products;
        }
        if ((i11 & 128) != 0) {
            criteoPlacementRendering = criteoPlacementDetail.rendering;
        }
        if ((i11 & 256) != 0) {
            list2 = criteoPlacementDetail.productsOrder;
        }
        if ((i11 & 512) != 0) {
            str6 = criteoPlacementDetail.tagVideoVast;
        }
        List list3 = list2;
        String str7 = str6;
        List list4 = list;
        CriteoPlacementRendering criteoPlacementRendering2 = criteoPlacementRendering;
        String str8 = str4;
        String str9 = str5;
        return criteoPlacementDetail.copy(criteoPlacementFormat, str, str2, str3, str8, str9, list4, criteoPlacementRendering2, list3, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CriteoPlacementFormat getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTagVideoVast() {
        return this.tagVideoVast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOnBundleBasketChangeBeacon() {
        return this.onBundleBasketChangeBeacon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOnClickBeacon() {
        return this.onClickBeacon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOnFileClickBeacon() {
        return this.onFileClickBeacon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOnLoadBeacon() {
        return this.onLoadBeacon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOnViewBeacon() {
        return this.onViewBeacon;
    }

    public final List<CriteoProduct> component7() {
        return this.products;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CriteoPlacementRendering getRendering() {
        return this.rendering;
    }

    public final List<CriteoPlacementOrder> component9() {
        return this.productsOrder;
    }

    public final CriteoPlacementDetail copy(CriteoPlacementFormat format, String onBundleBasketChangeBeacon, String onClickBeacon, String onFileClickBeacon, String onLoadBeacon, String onViewBeacon, List<CriteoProduct> products, CriteoPlacementRendering rendering, List<CriteoPlacementOrder> productsOrder, String tagVideoVast) {
        return new CriteoPlacementDetail(format, onBundleBasketChangeBeacon, onClickBeacon, onFileClickBeacon, onLoadBeacon, onViewBeacon, products, rendering, productsOrder, tagVideoVast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoPlacementDetail)) {
            return false;
        }
        CriteoPlacementDetail criteoPlacementDetail = (CriteoPlacementDetail) other;
        return this.format == criteoPlacementDetail.format && s.e(this.onBundleBasketChangeBeacon, criteoPlacementDetail.onBundleBasketChangeBeacon) && s.e(this.onClickBeacon, criteoPlacementDetail.onClickBeacon) && s.e(this.onFileClickBeacon, criteoPlacementDetail.onFileClickBeacon) && s.e(this.onLoadBeacon, criteoPlacementDetail.onLoadBeacon) && s.e(this.onViewBeacon, criteoPlacementDetail.onViewBeacon) && s.e(this.products, criteoPlacementDetail.products) && s.e(this.rendering, criteoPlacementDetail.rendering) && s.e(this.productsOrder, criteoPlacementDetail.productsOrder) && s.e(this.tagVideoVast, criteoPlacementDetail.tagVideoVast);
    }

    public final CriteoPlacementFormat getFormat() {
        return this.format;
    }

    public final String getOnBundleBasketChangeBeacon() {
        return this.onBundleBasketChangeBeacon;
    }

    public final String getOnClickBeacon() {
        return this.onClickBeacon;
    }

    public final String getOnFileClickBeacon() {
        return this.onFileClickBeacon;
    }

    public final String getOnLoadBeacon() {
        return this.onLoadBeacon;
    }

    public final String getOnViewBeacon() {
        return this.onViewBeacon;
    }

    public final List<CriteoProduct> getProducts() {
        return this.products;
    }

    public final List<CriteoPlacementOrder> getProductsOrder() {
        return this.productsOrder;
    }

    public final CriteoPlacementRendering getRendering() {
        return this.rendering;
    }

    public final String getTagVideoVast() {
        return this.tagVideoVast;
    }

    public int hashCode() {
        CriteoPlacementFormat criteoPlacementFormat = this.format;
        int iHashCode = (criteoPlacementFormat == null ? 0 : criteoPlacementFormat.hashCode()) * 31;
        String str = this.onBundleBasketChangeBeacon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.onClickBeacon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.onFileClickBeacon;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.onLoadBeacon;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.onViewBeacon;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<CriteoProduct> list = this.products;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        CriteoPlacementRendering criteoPlacementRendering = this.rendering;
        int iHashCode8 = (iHashCode7 + (criteoPlacementRendering == null ? 0 : criteoPlacementRendering.hashCode())) * 31;
        List<CriteoPlacementOrder> list2 = this.productsOrder;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.tagVideoVast;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "CriteoPlacementDetail(format=" + this.format + ", onBundleBasketChangeBeacon=" + this.onBundleBasketChangeBeacon + ", onClickBeacon=" + this.onClickBeacon + ", onFileClickBeacon=" + this.onFileClickBeacon + ", onLoadBeacon=" + this.onLoadBeacon + ", onViewBeacon=" + this.onViewBeacon + ", products=" + this.products + ", rendering=" + this.rendering + ", productsOrder=" + this.productsOrder + ", tagVideoVast=" + this.tagVideoVast + ')';
    }

    public CriteoPlacementDetail(CriteoPlacementFormat criteoPlacementFormat, String str, String str2, String str3, String str4, String str5, List<CriteoProduct> list, CriteoPlacementRendering criteoPlacementRendering, List<CriteoPlacementOrder> list2, String str6) {
        this.format = criteoPlacementFormat;
        this.onBundleBasketChangeBeacon = str;
        this.onClickBeacon = str2;
        this.onFileClickBeacon = str3;
        this.onLoadBeacon = str4;
        this.onViewBeacon = str5;
        this.products = list;
        this.rendering = criteoPlacementRendering;
        this.productsOrder = list2;
        this.tagVideoVast = str6;
    }

    public /* synthetic */ CriteoPlacementDetail(CriteoPlacementFormat criteoPlacementFormat, String str, String str2, String str3, String str4, String str5, List list, CriteoPlacementRendering criteoPlacementRendering, List list2, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : criteoPlacementFormat, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : list, (i11 & 128) != 0 ? null : criteoPlacementRendering, (i11 & 256) != 0 ? null : list2, (i11 & 512) != 0 ? null : str6);
    }
}
