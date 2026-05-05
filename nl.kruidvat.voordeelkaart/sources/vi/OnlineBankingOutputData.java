package vi;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import of.t;

/* JADX INFO: renamed from: vi.c, reason: from toString */
/* JADX INFO: compiled from: OnlineBankingOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lvi/c;", "Lof/o;", "Lvi/b;", "selectedIssuer", "<init>", "(Lvi/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lvi/b;", "()Lvi/b;", "Lof/l;", "b", "Lof/l;", "()Lof/l;", "selectedIssuerField", "c", "()Z", "isValid", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OnlineBankingOutputData implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final OnlineBankingModel selectedIssuer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FieldState<OnlineBankingModel> selectedIssuerField;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineBankingOutputData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OnlineBankingModel getSelectedIssuer() {
        return this.selectedIssuer;
    }

    public final FieldState<OnlineBankingModel> b() {
        return this.selectedIssuerField;
    }

    public boolean c() {
        return this.selectedIssuerField.getValidation().a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnlineBankingOutputData) && s.e(this.selectedIssuer, ((OnlineBankingOutputData) other).selectedIssuer);
    }

    public int hashCode() {
        OnlineBankingModel onlineBankingModel = this.selectedIssuer;
        if (onlineBankingModel == null) {
            return 0;
        }
        return onlineBankingModel.hashCode();
    }

    public String toString() {
        return "OnlineBankingOutputData(selectedIssuer=" + this.selectedIssuer + ")";
    }

    public OnlineBankingOutputData(OnlineBankingModel onlineBankingModel) {
        this.selectedIssuer = onlineBankingModel;
        this.selectedIssuerField = new FieldState<>(onlineBankingModel, onlineBankingModel == null ? new t.Invalid(qi.c.f63287a, false, 2, null) : t.b.f58004a);
    }

    public /* synthetic */ OnlineBankingOutputData(OnlineBankingModel onlineBankingModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : onlineBankingModel);
    }
}
