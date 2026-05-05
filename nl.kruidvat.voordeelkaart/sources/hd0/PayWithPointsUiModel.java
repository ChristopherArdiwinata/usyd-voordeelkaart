package hd0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.payment.PayWithPointsEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: hd0.a, reason: from toString */
/* JADX INFO: compiled from: PayWithPointsUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lhd0/a;", "", "", "isActive", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "entry", "<init>", "(ZLcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "()Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PayWithPointsUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isActive;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final PayWithPointsEntry entry;

    public PayWithPointsUiModel(boolean z11, PayWithPointsEntry payWithPointsEntry) {
        this.isActive = z11;
        this.entry = payWithPointsEntry;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PayWithPointsEntry getEntry() {
        return this.entry;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayWithPointsUiModel)) {
            return false;
        }
        PayWithPointsUiModel payWithPointsUiModel = (PayWithPointsUiModel) other;
        return this.isActive == payWithPointsUiModel.isActive && s.e(this.entry, payWithPointsUiModel.entry);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isActive) * 31;
        PayWithPointsEntry payWithPointsEntry = this.entry;
        return iHashCode + (payWithPointsEntry == null ? 0 : payWithPointsEntry.hashCode());
    }

    public String toString() {
        return "PayWithPointsUiModel(isActive=" + this.isActive + ", entry=" + this.entry + ")";
    }
}
