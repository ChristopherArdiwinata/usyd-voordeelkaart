package bf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: bf.a, reason: from toString */
/* JADX INFO: compiled from: CashAppPayOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lbf/a;", "", "Lbf/f;", "oneTimeData", "Lbf/e;", "onFileData", "<init>", "(Lbf/f;Lbf/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lbf/f;", "b", "()Lbf/f;", "Lbf/e;", "()Lbf/e;", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CashAppPayAuthorizationData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CashAppPayOneTimeData oneTimeData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final CashAppPayOnFileData onFileData;

    public CashAppPayAuthorizationData(CashAppPayOneTimeData cashAppPayOneTimeData, CashAppPayOnFileData cashAppPayOnFileData) {
        this.oneTimeData = cashAppPayOneTimeData;
        this.onFileData = cashAppPayOnFileData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CashAppPayOnFileData getOnFileData() {
        return this.onFileData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CashAppPayOneTimeData getOneTimeData() {
        return this.oneTimeData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashAppPayAuthorizationData)) {
            return false;
        }
        CashAppPayAuthorizationData cashAppPayAuthorizationData = (CashAppPayAuthorizationData) other;
        return s.e(this.oneTimeData, cashAppPayAuthorizationData.oneTimeData) && s.e(this.onFileData, cashAppPayAuthorizationData.onFileData);
    }

    public int hashCode() {
        CashAppPayOneTimeData cashAppPayOneTimeData = this.oneTimeData;
        int iHashCode = (cashAppPayOneTimeData == null ? 0 : cashAppPayOneTimeData.hashCode()) * 31;
        CashAppPayOnFileData cashAppPayOnFileData = this.onFileData;
        return iHashCode + (cashAppPayOnFileData != null ? cashAppPayOnFileData.hashCode() : 0);
    }

    public String toString() {
        return "CashAppPayAuthorizationData(oneTimeData=" + this.oneTimeData + ", onFileData=" + this.onFileData + ")";
    }
}
