package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfProductOfDayComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductOfDayComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfProduct", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "getGandalfProduct", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfProductOfDayComponent extends GandalfComponent {

    @SerializedName("gandalfProduct")
    private final Product gandalfProduct;

    public GandalfProductOfDayComponent(Product product) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfProduct = product;
    }

    public static /* synthetic */ GandalfProductOfDayComponent copy$default(GandalfProductOfDayComponent gandalfProductOfDayComponent, Product product, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            product = gandalfProductOfDayComponent.gandalfProduct;
        }
        return gandalfProductOfDayComponent.copy(product);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Product getGandalfProduct() {
        return this.gandalfProduct;
    }

    public final GandalfProductOfDayComponent copy(Product gandalfProduct) {
        return new GandalfProductOfDayComponent(gandalfProduct);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfProductOfDayComponent) && s.e(this.gandalfProduct, ((GandalfProductOfDayComponent) other).gandalfProduct);
    }

    public final Product getGandalfProduct() {
        return this.gandalfProduct;
    }

    public int hashCode() {
        Product product = this.gandalfProduct;
        if (product == null) {
            return 0;
        }
        return product.hashCode();
    }

    public String toString() {
        return "GandalfProductOfDayComponent(gandalfProduct=" + this.gandalfProduct + ')';
    }
}
