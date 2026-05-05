package bf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: bf.d, reason: from toString */
/* JADX INFO: compiled from: CashAppPayInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lbf/d;", "", "", "isStorePaymentSelected", "Lbf/a;", "authorizationData", "<init>", "(ZLbf/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "d", "(Z)V", "Lbf/a;", "()Lbf/a;", "c", "(Lbf/a;)V", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CashAppPayInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isStorePaymentSelected;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private CashAppPayAuthorizationData authorizationData;

    /* JADX WARN: Multi-variable type inference failed */
    public CashAppPayInputData() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CashAppPayAuthorizationData getAuthorizationData() {
        return this.authorizationData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsStorePaymentSelected() {
        return this.isStorePaymentSelected;
    }

    public final void c(CashAppPayAuthorizationData cashAppPayAuthorizationData) {
        this.authorizationData = cashAppPayAuthorizationData;
    }

    public final void d(boolean z11) {
        this.isStorePaymentSelected = z11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashAppPayInputData)) {
            return false;
        }
        CashAppPayInputData cashAppPayInputData = (CashAppPayInputData) other;
        return this.isStorePaymentSelected == cashAppPayInputData.isStorePaymentSelected && s.e(this.authorizationData, cashAppPayInputData.authorizationData);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isStorePaymentSelected) * 31;
        CashAppPayAuthorizationData cashAppPayAuthorizationData = this.authorizationData;
        return iHashCode + (cashAppPayAuthorizationData == null ? 0 : cashAppPayAuthorizationData.hashCode());
    }

    public String toString() {
        return "CashAppPayInputData(isStorePaymentSelected=" + this.isStorePaymentSelected + ", authorizationData=" + this.authorizationData + ")";
    }

    public CashAppPayInputData(boolean z11, CashAppPayAuthorizationData cashAppPayAuthorizationData) {
        this.isStorePaymentSelected = z11;
        this.authorizationData = cashAppPayAuthorizationData;
    }

    public /* synthetic */ CashAppPayInputData(boolean z11, CashAppPayAuthorizationData cashAppPayAuthorizationData, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : cashAppPayAuthorizationData);
    }
}
