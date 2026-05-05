package lb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: lb0.h, reason: from toString */
/* JADX INFO: compiled from: KVOrderStepUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010$R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\"\u0010\u001a¨\u0006%"}, d2 = {"Llb0/h;", "", "", "isSelected", "", OTUXParamsKeys.OT_UX_TITLE, "Lx5/e;", "subtitle", "pickupAddress", "deliveryDate", "Llb0/a;", "type", "isPickup", "<init>", "(ZLjava/lang/String;Lx5/e;Ljava/lang/String;Ljava/lang/String;Llb0/a;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "g", "()Z", "b", "Ljava/lang/String;", "d", "c", "Lx5/e;", "()Lx5/e;", "e", "f", "Llb0/a;", "()Llb0/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOrderStepUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final x5.e subtitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String pickupAddress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deliveryDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final a type;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isPickup;

    public KVOrderStepUiModel(boolean z11, String str, x5.e eVar, String str2, String str3, a type, boolean z12) {
        s.i(type, "type");
        this.isSelected = z11;
        this.title = str;
        this.subtitle = eVar;
        this.pickupAddress = str2;
        this.deliveryDate = str3;
        this.type = type;
        this.isPickup = z12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeliveryDate() {
        return this.deliveryDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPickupAddress() {
        return this.pickupAddress;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final x5.e getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final a getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVOrderStepUiModel)) {
            return false;
        }
        KVOrderStepUiModel kVOrderStepUiModel = (KVOrderStepUiModel) other;
        return this.isSelected == kVOrderStepUiModel.isSelected && s.e(this.title, kVOrderStepUiModel.title) && s.e(this.subtitle, kVOrderStepUiModel.subtitle) && s.e(this.pickupAddress, kVOrderStepUiModel.pickupAddress) && s.e(this.deliveryDate, kVOrderStepUiModel.deliveryDate) && this.type == kVOrderStepUiModel.type && this.isPickup == kVOrderStepUiModel.isPickup;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsPickup() {
        return this.isPickup;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSelected) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        x5.e eVar = this.subtitle;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str2 = this.pickupAddress;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryDate;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isPickup);
    }

    public String toString() {
        boolean z11 = this.isSelected;
        String str = this.title;
        x5.e eVar = this.subtitle;
        return "KVOrderStepUiModel(isSelected=" + z11 + ", title=" + str + ", subtitle=" + ((Object) eVar) + ", pickupAddress=" + this.pickupAddress + ", deliveryDate=" + this.deliveryDate + ", type=" + this.type + ", isPickup=" + this.isPickup + ")";
    }

    public /* synthetic */ KVOrderStepUiModel(boolean z11, String str, x5.e eVar, String str2, String str3, a aVar, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, str, eVar, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, aVar, (i11 & 64) != 0 ? false : z12);
    }
}
