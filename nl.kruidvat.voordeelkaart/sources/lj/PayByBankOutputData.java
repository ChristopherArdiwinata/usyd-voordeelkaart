package lj;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.o;
import yh.IssuerModel;

/* JADX INFO: renamed from: lj.b, reason: from toString */
/* JADX INFO: compiled from: PayByBankOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001d"}, d2 = {"Llj/b;", "Lof/o;", "Lyh/e;", "selectedIssuer", "", "issuers", "<init>", "(Lyh/e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lyh/e;", "b", "()Lyh/e;", "Ljava/util/List;", "()Ljava/util/List;", "c", "Z", "()Z", "isValid", "paybybank_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PayByBankOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final IssuerModel selectedIssuer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<IssuerModel> issuers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isValid;

    public PayByBankOutputData(IssuerModel issuerModel, List<IssuerModel> issuers) {
        s.i(issuers, "issuers");
        this.selectedIssuer = issuerModel;
        this.issuers = issuers;
        this.isValid = issuerModel != null;
    }

    public final List<IssuerModel> a() {
        return this.issuers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final IssuerModel getSelectedIssuer() {
        return this.selectedIssuer;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsValid() {
        return this.isValid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayByBankOutputData)) {
            return false;
        }
        PayByBankOutputData payByBankOutputData = (PayByBankOutputData) other;
        return s.e(this.selectedIssuer, payByBankOutputData.selectedIssuer) && s.e(this.issuers, payByBankOutputData.issuers);
    }

    public int hashCode() {
        IssuerModel issuerModel = this.selectedIssuer;
        return ((issuerModel == null ? 0 : issuerModel.hashCode()) * 31) + this.issuers.hashCode();
    }

    public String toString() {
        return "PayByBankOutputData(selectedIssuer=" + this.selectedIssuer + ", issuers=" + this.issuers + ")";
    }
}
