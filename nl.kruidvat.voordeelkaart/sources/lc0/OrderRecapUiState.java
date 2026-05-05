package lc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lb0.KVOrderDetailUiModel;

/* JADX INFO: renamed from: lc0.o3, reason: from toString */
/* JADX INFO: compiled from: GandalfStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Llc0/o3;", "", "Llb0/d;", "order", "", "orderCode", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "<init>", "(Llb0/d;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Llb0/d;", "()Llb0/d;", "b", "Ljava/lang/String;", "getOrderCode", "c", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "getUser", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderRecapUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVOrderDetailUiModel order;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    public OrderRecapUiState() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final KVOrderDetailUiModel getOrder() {
        return this.order;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderRecapUiState)) {
            return false;
        }
        OrderRecapUiState orderRecapUiState = (OrderRecapUiState) other;
        return kotlin.jvm.internal.s.e(this.order, orderRecapUiState.order) && kotlin.jvm.internal.s.e(this.orderCode, orderRecapUiState.orderCode) && kotlin.jvm.internal.s.e(this.user, orderRecapUiState.user);
    }

    public int hashCode() {
        KVOrderDetailUiModel kVOrderDetailUiModel = this.order;
        int iHashCode = (((kVOrderDetailUiModel == null ? 0 : kVOrderDetailUiModel.hashCode()) * 31) + this.orderCode.hashCode()) * 31;
        User user = this.user;
        return iHashCode + (user != null ? user.hashCode() : 0);
    }

    public String toString() {
        return "OrderRecapUiState(order=" + this.order + ", orderCode=" + this.orderCode + ", user=" + this.user + ")";
    }

    public OrderRecapUiState(KVOrderDetailUiModel kVOrderDetailUiModel, String orderCode, User user) {
        kotlin.jvm.internal.s.i(orderCode, "orderCode");
        this.order = kVOrderDetailUiModel;
        this.orderCode = orderCode;
        this.user = user;
    }

    public /* synthetic */ OrderRecapUiState(KVOrderDetailUiModel kVOrderDetailUiModel, String str, User user, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : kVOrderDetailUiModel, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? null : user);
    }
}
