package sb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: renamed from: sb0.m6, reason: from toString */
/* JADX INFO: compiled from: CheckoutDeliveryModesUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"Lsb0/m6;", "", "Lsb0/h5;", "type", "", "deliveryModeCode", OTUXParamsKeys.OT_UX_DESCRIPTION, "<init>", "(Lsb0/h5;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lsb0/h5;", "c", "()Lsb0/h5;", "b", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryModeUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final h5 type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deliveryModeCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String description;

    public DeliveryModeUiModel(h5 type, String deliveryModeCode, String description) {
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(deliveryModeCode, "deliveryModeCode");
        kotlin.jvm.internal.s.i(description, "description");
        this.type = type;
        this.deliveryModeCode = deliveryModeCode;
        this.description = description;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeliveryModeCode() {
        return this.deliveryModeCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final h5 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryModeUiModel)) {
            return false;
        }
        DeliveryModeUiModel deliveryModeUiModel = (DeliveryModeUiModel) other;
        return this.type == deliveryModeUiModel.type && kotlin.jvm.internal.s.e(this.deliveryModeCode, deliveryModeUiModel.deliveryModeCode) && kotlin.jvm.internal.s.e(this.description, deliveryModeUiModel.description);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.deliveryModeCode.hashCode()) * 31) + this.description.hashCode();
    }

    public String toString() {
        return "DeliveryModeUiModel(type=" + this.type + ", deliveryModeCode=" + this.deliveryModeCode + ", description=" + this.description + ")";
    }
}
