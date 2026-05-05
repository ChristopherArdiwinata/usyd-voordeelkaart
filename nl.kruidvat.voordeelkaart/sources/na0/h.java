package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import fa0.UIError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CartRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\n\u0006\u000bB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lna0/h;", "", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)V", "a", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "d", "b", "c", "Lna0/h$a;", "Lna0/h$b;", "Lna0/h$c;", "Lna0/h$d;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Cart cart;

    /* JADX INFO: renamed from: na0.h$a, reason: from toString */
    /* JADX INFO: compiled from: CartRepository.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lna0/h$a;", "Lna0/h;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "Lfa0/d;", "error", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Lfa0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "a", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "c", "Lfa0/d;", "()Lfa0/d;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Error extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Cart cart;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final UIError error;

        public Error(Cart cart, UIError uIError) {
            super(cart, null);
            this.cart = cart;
            this.error = uIError;
        }

        @Override // na0.h
        /* JADX INFO: renamed from: a, reason: from getter */
        public Cart getCart() {
            return this.cart;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final UIError getError() {
            return this.error;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return kotlin.jvm.internal.s.e(this.cart, error.cart) && kotlin.jvm.internal.s.e(this.error, error.error);
        }

        public int hashCode() {
            Cart cart = this.cart;
            int iHashCode = (cart == null ? 0 : cart.hashCode()) * 31;
            UIError uIError = this.error;
            return iHashCode + (uIError != null ? uIError.hashCode() : 0);
        }

        public String toString() {
            return "Error(cart=" + this.cart + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: na0.h$b, reason: from toString */
    /* JADX INFO: compiled from: CartRepository.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lna0/h$b;", "Lna0/h;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "a", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class InProgress extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Cart cart;

        public InProgress(Cart cart) {
            super(cart, null);
            this.cart = cart;
        }

        @Override // na0.h
        /* JADX INFO: renamed from: a, reason: from getter */
        public Cart getCart() {
            return this.cart;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InProgress) && kotlin.jvm.internal.s.e(this.cart, ((InProgress) other).cart);
        }

        public int hashCode() {
            Cart cart = this.cart;
            if (cart == null) {
                return 0;
            }
            return cart.hashCode();
        }

        public String toString() {
            return "InProgress(cart=" + this.cart + ")";
        }
    }

    /* JADX INFO: compiled from: CartRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lna0/h$c;", "Lna0/h;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f51873b = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f51874c = 8;

        /* JADX WARN: Multi-variable type inference failed */
        private c() {
            super(null, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: na0.h$d, reason: from toString */
    /* JADX INFO: compiled from: CartRepository.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lna0/h$d;", "Lna0/h;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "a", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Success extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Cart cart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Cart cart) {
            super(cart, null);
            kotlin.jvm.internal.s.i(cart, "cart");
            this.cart = cart;
        }

        @Override // na0.h
        /* JADX INFO: renamed from: a, reason: from getter */
        public Cart getCart() {
            return this.cart;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && kotlin.jvm.internal.s.e(this.cart, ((Success) other).cart);
        }

        public int hashCode() {
            return this.cart.hashCode();
        }

        public String toString() {
            return "Success(cart=" + this.cart + ")";
        }
    }

    public /* synthetic */ h(Cart cart, DefaultConstructorMarker defaultConstructorMarker) {
        this(cart);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public Cart getCart() {
        return this.cart;
    }

    private h(Cart cart) {
        this.cart = cart;
    }
}
