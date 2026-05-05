package ed0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: ed0.p1, reason: from toString */
/* JADX INFO: compiled from: OrderDetailsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Led0/p1;", "", "", "orderCode", "", "isOnline", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isOnline;

    public OrderDetailsParams(String orderCode, boolean z11) {
        kotlin.jvm.internal.s.i(orderCode, "orderCode");
        this.orderCode = orderCode;
        this.isOnline = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOrderCode() {
        return this.orderCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsOnline() {
        return this.isOnline;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetailsParams)) {
            return false;
        }
        OrderDetailsParams orderDetailsParams = (OrderDetailsParams) other;
        return kotlin.jvm.internal.s.e(this.orderCode, orderDetailsParams.orderCode) && this.isOnline == orderDetailsParams.isOnline;
    }

    public int hashCode() {
        return (this.orderCode.hashCode() * 31) + Boolean.hashCode(this.isOnline);
    }

    public String toString() {
        return "OrderDetailsParams(orderCode=" + this.orderCode + ", isOnline=" + this.isOnline + ")";
    }
}
