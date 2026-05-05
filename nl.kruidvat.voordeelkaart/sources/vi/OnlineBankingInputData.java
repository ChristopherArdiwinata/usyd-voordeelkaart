package vi;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: vi.a, reason: from toString */
/* JADX INFO: compiled from: OnlineBankingInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Lvi/a;", "", "Lvi/b;", "selectedIssuer", "<init>", "(Lvi/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lvi/b;", "()Lvi/b;", "b", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OnlineBankingInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private OnlineBankingModel selectedIssuer;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineBankingInputData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OnlineBankingModel getSelectedIssuer() {
        return this.selectedIssuer;
    }

    public final void b(OnlineBankingModel onlineBankingModel) {
        this.selectedIssuer = onlineBankingModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OnlineBankingInputData) && s.e(this.selectedIssuer, ((OnlineBankingInputData) other).selectedIssuer);
    }

    public int hashCode() {
        OnlineBankingModel onlineBankingModel = this.selectedIssuer;
        if (onlineBankingModel == null) {
            return 0;
        }
        return onlineBankingModel.hashCode();
    }

    public String toString() {
        return "OnlineBankingInputData(selectedIssuer=" + this.selectedIssuer + ")";
    }

    public OnlineBankingInputData(OnlineBankingModel onlineBankingModel) {
        this.selectedIssuer = onlineBankingModel;
    }

    public /* synthetic */ OnlineBankingInputData(OnlineBankingModel onlineBankingModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : onlineBankingModel);
    }
}
