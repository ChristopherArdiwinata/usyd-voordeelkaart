package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfCMSSuperDealComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ib0.c, reason: from toString */
/* JADX INFO: compiled from: CartSuperDealProduct.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, d2 = {"Lib0/c;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lcom/ovolab/aswgandalf/model/GandalfCMSSuperDealComponent;", "component", "", "quantity", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/aswgandalf/model/GandalfCMSSuperDealComponent;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "b", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Lcom/ovolab/aswgandalf/model/GandalfCMSSuperDealComponent;", "()Lcom/ovolab/aswgandalf/model/GandalfCMSSuperDealComponent;", "c", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CartSuperDealProduct {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Product product;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final GandalfCMSSuperDealComponent component;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String quantity;

    public CartSuperDealProduct(Product product, GandalfCMSSuperDealComponent component, String str) {
        s.i(product, "product");
        s.i(component, "component");
        this.product = product;
        this.component = component;
        this.quantity = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final GandalfCMSSuperDealComponent getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartSuperDealProduct)) {
            return false;
        }
        CartSuperDealProduct cartSuperDealProduct = (CartSuperDealProduct) other;
        return s.e(this.product, cartSuperDealProduct.product) && s.e(this.component, cartSuperDealProduct.component) && s.e(this.quantity, cartSuperDealProduct.quantity);
    }

    public int hashCode() {
        int iHashCode = ((this.product.hashCode() * 31) + this.component.hashCode()) * 31;
        String str = this.quantity;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CartSuperDealProduct(product=" + this.product + ", component=" + this.component + ", quantity=" + this.quantity + ")";
    }
}
