package yh;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.o;

/* JADX INFO: renamed from: yh.d, reason: from toString */
/* JADX INFO: compiled from: IssuerListOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, d2 = {"Lyh/d;", "Lof/o;", "Lyh/e;", "selectedIssuer", "<init>", "(Lyh/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lyh/e;", "()Lyh/e;", "b", "Z", "()Z", "isValid", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class IssuerListOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final IssuerModel selectedIssuer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isValid;

    public IssuerListOutputData(IssuerModel issuerModel) {
        this.selectedIssuer = issuerModel;
        this.isValid = issuerModel != null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final IssuerModel getSelectedIssuer() {
        return this.selectedIssuer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsValid() {
        return this.isValid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IssuerListOutputData) && s.e(this.selectedIssuer, ((IssuerListOutputData) other).selectedIssuer);
    }

    public int hashCode() {
        IssuerModel issuerModel = this.selectedIssuer;
        if (issuerModel == null) {
            return 0;
        }
        return issuerModel.hashCode();
    }

    public String toString() {
        return "IssuerListOutputData(selectedIssuer=" + this.selectedIssuer + ")";
    }
}
