package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfProductCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfProducts", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "productCodes", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGandalfProducts", "()Ljava/util/List;", "getProductCodes", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfProductCarouselComponent extends GandalfComponent {

    @SerializedName("gandalfProducts")
    private final List<Product> gandalfProducts;

    @SerializedName("productCodes")
    private final String productCodes;

    public GandalfProductCarouselComponent(List<Product> list, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfProducts = list;
        this.productCodes = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfProductCarouselComponent copy$default(GandalfProductCarouselComponent gandalfProductCarouselComponent, List list, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfProductCarouselComponent.gandalfProducts;
        }
        if ((i11 & 2) != 0) {
            str = gandalfProductCarouselComponent.productCodes;
        }
        return gandalfProductCarouselComponent.copy(list, str);
    }

    public final List<Product> component1() {
        return this.gandalfProducts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductCodes() {
        return this.productCodes;
    }

    public final GandalfProductCarouselComponent copy(List<Product> gandalfProducts, String productCodes) {
        return new GandalfProductCarouselComponent(gandalfProducts, productCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfProductCarouselComponent)) {
            return false;
        }
        GandalfProductCarouselComponent gandalfProductCarouselComponent = (GandalfProductCarouselComponent) other;
        return s.e(this.gandalfProducts, gandalfProductCarouselComponent.gandalfProducts) && s.e(this.productCodes, gandalfProductCarouselComponent.productCodes);
    }

    public final List<Product> getGandalfProducts() {
        return this.gandalfProducts;
    }

    public final String getProductCodes() {
        return this.productCodes;
    }

    public int hashCode() {
        List<Product> list = this.gandalfProducts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.productCodes;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GandalfProductCarouselComponent(gandalfProducts=" + this.gandalfProducts + ", productCodes=" + this.productCodes + ')';
    }
}
