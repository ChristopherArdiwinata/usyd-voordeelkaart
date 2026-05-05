package ed0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.OrderHistory;
import fa0.UIError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ed0.b4, reason: from toString */
/* JADX INFO: compiled from: OrderHistoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0003\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Led0/b4;", "", "", "isLoading", "Lfa0/d;", "error", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "orderHistory", "", "timestamp", "<init>", "(ZLfa0/d;Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Lfa0/d;", "getError", "()Lfa0/d;", "c", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "getOrderHistory", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "d", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderHistoryUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final OrderHistory orderHistory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public OrderHistoryUiState(boolean z11, UIError uIError, OrderHistory orderHistory, long j11) {
        this.isLoading = z11;
        this.error = uIError;
        this.orderHistory = orderHistory;
        this.timestamp = j11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderHistoryUiState)) {
            return false;
        }
        OrderHistoryUiState orderHistoryUiState = (OrderHistoryUiState) other;
        return this.isLoading == orderHistoryUiState.isLoading && kotlin.jvm.internal.s.e(this.error, orderHistoryUiState.error) && kotlin.jvm.internal.s.e(this.orderHistory, orderHistoryUiState.orderHistory) && this.timestamp == orderHistoryUiState.timestamp;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        OrderHistory orderHistory = this.orderHistory;
        return ((iHashCode2 + (orderHistory != null ? orderHistory.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "OrderHistoryUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", orderHistory=" + this.orderHistory + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ OrderHistoryUiState(boolean z11, UIError uIError, OrderHistory orderHistory, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : uIError, (i11 & 4) != 0 ? null : orderHistory, (i11 & 8) != 0 ? System.currentTimeMillis() : j11);
    }
}
