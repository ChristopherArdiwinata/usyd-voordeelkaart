package sb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import fa0.UIError;
import ib0.KVCartUiModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: sb0.c7, reason: from toString */
/* JADX INFO: compiled from: MissingOffersViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011Jr\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u0004\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010'R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b%\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b#\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001e\u00100\u001a\u0004\b-\u00101¨\u00062"}, d2 = {"Lsb0/c7;", "", "", "isLoading", "isCartEdited", "showSkipButton", "showRestorePopup", "Lib0/f;", "cartState", "", "timestamp", "goBack", "Lfa0/d;", "error", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "<init>", "(ZZZZLib0/f;JLjava/lang/Boolean;Lfa0/d;Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "a", "(ZZZZLib0/f;JLjava/lang/Boolean;Lfa0/d;Lcom/ovolab/asw/consumer2/network/model/user/User;)Lsb0/c7;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "i", "()Z", "b", "c", "g", "d", "f", "e", "Lib0/f;", "()Lib0/f;", "J", "getTimestamp", "()J", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "h", "Lfa0/d;", "()Lfa0/d;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MissingOffersUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isCartEdited;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showSkipButton;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showRestorePopup;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVCartUiModel cartState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean goBack;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final User user;

    public MissingOffersUiState() {
        this(false, false, false, false, null, 0L, null, null, null, 511, null);
    }

    public static /* synthetic */ MissingOffersUiState b(MissingOffersUiState missingOffersUiState, boolean z11, boolean z12, boolean z13, boolean z14, KVCartUiModel kVCartUiModel, long j11, Boolean bool, UIError uIError, User user, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = missingOffersUiState.isLoading;
        }
        if ((i11 & 2) != 0) {
            z12 = missingOffersUiState.isCartEdited;
        }
        if ((i11 & 4) != 0) {
            z13 = missingOffersUiState.showSkipButton;
        }
        if ((i11 & 8) != 0) {
            z14 = missingOffersUiState.showRestorePopup;
        }
        if ((i11 & 16) != 0) {
            kVCartUiModel = missingOffersUiState.cartState;
        }
        if ((i11 & 32) != 0) {
            j11 = missingOffersUiState.timestamp;
        }
        if ((i11 & 64) != 0) {
            bool = missingOffersUiState.goBack;
        }
        if ((i11 & 128) != 0) {
            uIError = missingOffersUiState.error;
        }
        if ((i11 & 256) != 0) {
            user = missingOffersUiState.user;
        }
        User user2 = user;
        Boolean bool2 = bool;
        long j12 = j11;
        boolean z15 = z14;
        KVCartUiModel kVCartUiModel2 = kVCartUiModel;
        boolean z16 = z13;
        return missingOffersUiState.a(z11, z12, z16, z15, kVCartUiModel2, j12, bool2, uIError, user2);
    }

    public final MissingOffersUiState a(boolean isLoading, boolean isCartEdited, boolean showSkipButton, boolean showRestorePopup, KVCartUiModel cartState, long timestamp, Boolean goBack, UIError error, User user) {
        return new MissingOffersUiState(isLoading, isCartEdited, showSkipButton, showRestorePopup, cartState, timestamp, goBack, error, user);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final KVCartUiModel getCartState() {
        return this.cartState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final UIError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getGoBack() {
        return this.goBack;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissingOffersUiState)) {
            return false;
        }
        MissingOffersUiState missingOffersUiState = (MissingOffersUiState) other;
        return this.isLoading == missingOffersUiState.isLoading && this.isCartEdited == missingOffersUiState.isCartEdited && this.showSkipButton == missingOffersUiState.showSkipButton && this.showRestorePopup == missingOffersUiState.showRestorePopup && kotlin.jvm.internal.s.e(this.cartState, missingOffersUiState.cartState) && this.timestamp == missingOffersUiState.timestamp && kotlin.jvm.internal.s.e(this.goBack, missingOffersUiState.goBack) && kotlin.jvm.internal.s.e(this.error, missingOffersUiState.error) && kotlin.jvm.internal.s.e(this.user, missingOffersUiState.user);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowRestorePopup() {
        return this.showRestorePopup;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getShowSkipButton() {
        return this.showSkipButton;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.isCartEdited)) * 31) + Boolean.hashCode(this.showSkipButton)) * 31) + Boolean.hashCode(this.showRestorePopup)) * 31;
        KVCartUiModel kVCartUiModel = this.cartState;
        int iHashCode2 = (((iHashCode + (kVCartUiModel == null ? 0 : kVCartUiModel.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31;
        Boolean bool = this.goBack;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        UIError uIError = this.error;
        int iHashCode4 = (iHashCode3 + (uIError == null ? 0 : uIError.hashCode())) * 31;
        User user = this.user;
        return iHashCode4 + (user != null ? user.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public String toString() {
        return "MissingOffersUiState(isLoading=" + this.isLoading + ", isCartEdited=" + this.isCartEdited + ", showSkipButton=" + this.showSkipButton + ", showRestorePopup=" + this.showRestorePopup + ", cartState=" + this.cartState + ", timestamp=" + this.timestamp + ", goBack=" + this.goBack + ", error=" + this.error + ", user=" + this.user + ")";
    }

    public MissingOffersUiState(boolean z11, boolean z12, boolean z13, boolean z14, KVCartUiModel kVCartUiModel, long j11, Boolean bool, UIError uIError, User user) {
        this.isLoading = z11;
        this.isCartEdited = z12;
        this.showSkipButton = z13;
        this.showRestorePopup = z14;
        this.cartState = kVCartUiModel;
        this.timestamp = j11;
        this.goBack = bool;
        this.error = uIError;
        this.user = user;
    }

    public /* synthetic */ MissingOffersUiState(boolean z11, boolean z12, boolean z13, boolean z14, KVCartUiModel kVCartUiModel, long j11, Boolean bool, UIError uIError, User user, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? true : z13, (i11 & 8) != 0 ? false : z14, (i11 & 16) != 0 ? null : kVCartUiModel, (i11 & 32) != 0 ? System.currentTimeMillis() : j11, (i11 & 64) != 0 ? null : bool, (i11 & 128) != 0 ? null : uIError, (i11 & 256) != 0 ? null : user);
    }
}
