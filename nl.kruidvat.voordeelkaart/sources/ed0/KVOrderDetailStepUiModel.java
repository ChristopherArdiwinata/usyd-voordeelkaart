package ed0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import sb0.DeliveryOrderEntryGroupUiModel;

/* JADX INFO: renamed from: ed0.l, reason: from toString */
/* JADX INFO: compiled from: KVOrderDetailStepUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Led0/l;", "", "", "isSelected", "Lsb0/o6;", "orderEntryGroup", "<init>", "(ZLsb0/o6;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Lsb0/o6;", "()Lsb0/o6;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOrderDetailStepUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliveryOrderEntryGroupUiModel orderEntryGroup;

    public KVOrderDetailStepUiModel(boolean z11, DeliveryOrderEntryGroupUiModel orderEntryGroup) {
        kotlin.jvm.internal.s.i(orderEntryGroup, "orderEntryGroup");
        this.isSelected = z11;
        this.orderEntryGroup = orderEntryGroup;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeliveryOrderEntryGroupUiModel getOrderEntryGroup() {
        return this.orderEntryGroup;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVOrderDetailStepUiModel)) {
            return false;
        }
        KVOrderDetailStepUiModel kVOrderDetailStepUiModel = (KVOrderDetailStepUiModel) other;
        return this.isSelected == kVOrderDetailStepUiModel.isSelected && kotlin.jvm.internal.s.e(this.orderEntryGroup, kVOrderDetailStepUiModel.orderEntryGroup);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isSelected) * 31) + this.orderEntryGroup.hashCode();
    }

    public String toString() {
        return "KVOrderDetailStepUiModel(isSelected=" + this.isSelected + ", orderEntryGroup=" + this.orderEntryGroup + ")";
    }
}
