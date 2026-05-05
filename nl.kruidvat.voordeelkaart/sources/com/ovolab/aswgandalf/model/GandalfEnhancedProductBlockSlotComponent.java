package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfEnhancedProductBlockSlotComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfEnhancedProductBlockSlotComponent;", "Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent;", "banner", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "gandalfProduct", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "gridLayoutsComponents", "", "product", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;Ljava/lang/String;)V", "getBanner", "()Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "getGandalfProduct", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getGridLayoutsComponents", "()Ljava/lang/String;", "getProduct", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfEnhancedProductBlockSlotComponent extends GandalfBlockSlotComponent {

    @SerializedName("banner")
    private final GandalfPromoBannerComponent banner;

    @SerializedName("gandalfProduct")
    private final Product gandalfProduct;

    @SerializedName("gridLayoutsComponents")
    private final String gridLayoutsComponents;

    @SerializedName("product")
    private final String product;

    public GandalfEnhancedProductBlockSlotComponent(GandalfPromoBannerComponent gandalfPromoBannerComponent, Product product, String str, String str2) {
        this.banner = gandalfPromoBannerComponent;
        this.gandalfProduct = product;
        this.gridLayoutsComponents = str;
        this.product = str2;
    }

    public static /* synthetic */ GandalfEnhancedProductBlockSlotComponent copy$default(GandalfEnhancedProductBlockSlotComponent gandalfEnhancedProductBlockSlotComponent, GandalfPromoBannerComponent gandalfPromoBannerComponent, Product product, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfPromoBannerComponent = gandalfEnhancedProductBlockSlotComponent.banner;
        }
        if ((i11 & 2) != 0) {
            product = gandalfEnhancedProductBlockSlotComponent.gandalfProduct;
        }
        if ((i11 & 4) != 0) {
            str = gandalfEnhancedProductBlockSlotComponent.gridLayoutsComponents;
        }
        if ((i11 & 8) != 0) {
            str2 = gandalfEnhancedProductBlockSlotComponent.product;
        }
        return gandalfEnhancedProductBlockSlotComponent.copy(gandalfPromoBannerComponent, product, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfPromoBannerComponent getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Product getGandalfProduct() {
        return this.gandalfProduct;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGridLayoutsComponents() {
        return this.gridLayoutsComponents;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    public final GandalfEnhancedProductBlockSlotComponent copy(GandalfPromoBannerComponent banner, Product gandalfProduct, String gridLayoutsComponents, String product) {
        return new GandalfEnhancedProductBlockSlotComponent(banner, gandalfProduct, gridLayoutsComponents, product);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfEnhancedProductBlockSlotComponent)) {
            return false;
        }
        GandalfEnhancedProductBlockSlotComponent gandalfEnhancedProductBlockSlotComponent = (GandalfEnhancedProductBlockSlotComponent) other;
        return s.e(this.banner, gandalfEnhancedProductBlockSlotComponent.banner) && s.e(this.gandalfProduct, gandalfEnhancedProductBlockSlotComponent.gandalfProduct) && s.e(this.gridLayoutsComponents, gandalfEnhancedProductBlockSlotComponent.gridLayoutsComponents) && s.e(this.product, gandalfEnhancedProductBlockSlotComponent.product);
    }

    public final GandalfPromoBannerComponent getBanner() {
        return this.banner;
    }

    public final Product getGandalfProduct() {
        return this.gandalfProduct;
    }

    public final String getGridLayoutsComponents() {
        return this.gridLayoutsComponents;
    }

    public final String getProduct() {
        return this.product;
    }

    public int hashCode() {
        GandalfPromoBannerComponent gandalfPromoBannerComponent = this.banner;
        int iHashCode = (gandalfPromoBannerComponent == null ? 0 : gandalfPromoBannerComponent.hashCode()) * 31;
        Product product = this.gandalfProduct;
        int iHashCode2 = (iHashCode + (product == null ? 0 : product.hashCode())) * 31;
        String str = this.gridLayoutsComponents;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.product;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfEnhancedProductBlockSlotComponent(banner=" + this.banner + ", gandalfProduct=" + this.gandalfProduct + ", gridLayoutsComponents=" + this.gridLayoutsComponents + ", product=" + this.product + ')';
    }
}
