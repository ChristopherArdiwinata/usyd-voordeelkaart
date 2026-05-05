package wb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: wb0.p0, reason: from toString */
/* JADX INFO: compiled from: RegistrationViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ:\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0019\u0010\r¨\u0006\u001c"}, d2 = {"Lwb0/p0;", "", "", "showPasswordResetConfirmation", "isLoading", "isRegistered", "", "errorMsg", "<init>", "(ZZZLjava/lang/String;)V", "a", "(ZZZLjava/lang/String;)Lwb0/p0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "e", "c", "f", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class RegistrationUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showPasswordResetConfirmation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRegistered;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorMsg;

    public RegistrationUiState() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ RegistrationUiState b(RegistrationUiState registrationUiState, boolean z11, boolean z12, boolean z13, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = registrationUiState.showPasswordResetConfirmation;
        }
        if ((i11 & 2) != 0) {
            z12 = registrationUiState.isLoading;
        }
        if ((i11 & 4) != 0) {
            z13 = registrationUiState.isRegistered;
        }
        if ((i11 & 8) != 0) {
            str = registrationUiState.errorMsg;
        }
        return registrationUiState.a(z11, z12, z13, str);
    }

    public final RegistrationUiState a(boolean showPasswordResetConfirmation, boolean isLoading, boolean isRegistered, String errorMsg) {
        return new RegistrationUiState(showPasswordResetConfirmation, isLoading, isRegistered, errorMsg);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowPasswordResetConfirmation() {
        return this.showPasswordResetConfirmation;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegistrationUiState)) {
            return false;
        }
        RegistrationUiState registrationUiState = (RegistrationUiState) other;
        return this.showPasswordResetConfirmation == registrationUiState.showPasswordResetConfirmation && this.isLoading == registrationUiState.isLoading && this.isRegistered == registrationUiState.isRegistered && kotlin.jvm.internal.s.e(this.errorMsg, registrationUiState.errorMsg);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsRegistered() {
        return this.isRegistered;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.showPasswordResetConfirmation) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isRegistered)) * 31;
        String str = this.errorMsg;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RegistrationUiState(showPasswordResetConfirmation=" + this.showPasswordResetConfirmation + ", isLoading=" + this.isLoading + ", isRegistered=" + this.isRegistered + ", errorMsg=" + this.errorMsg + ")";
    }

    public RegistrationUiState(boolean z11, boolean z12, boolean z13, String str) {
        this.showPasswordResetConfirmation = z11;
        this.isLoading = z12;
        this.isRegistered = z13;
        this.errorMsg = str;
    }

    public /* synthetic */ RegistrationUiState(boolean z11, boolean z12, boolean z13, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? false : z13, (i11 & 8) != 0 ? null : str);
    }
}
