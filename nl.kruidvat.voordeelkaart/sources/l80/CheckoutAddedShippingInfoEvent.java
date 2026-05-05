package l80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: l80.d, reason: from toString */
/* JADX INFO: compiled from: CheckoutAddedShippingInfoEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ll80/d;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "a", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CheckoutAddedShippingInfoEvent extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Cart cart;

    public CheckoutAddedShippingInfoEvent(Cart cart) {
        s.i(cart, "cart");
        this.cart = cart;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Cart getCart() {
        return this.cart;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckoutAddedShippingInfoEvent) && s.e(this.cart, ((CheckoutAddedShippingInfoEvent) other).cart);
    }

    public int hashCode() {
        return this.cart.hashCode();
    }

    public String toString() {
        return "CheckoutAddedShippingInfoEvent(cart=" + this.cart + ")";
    }
}
