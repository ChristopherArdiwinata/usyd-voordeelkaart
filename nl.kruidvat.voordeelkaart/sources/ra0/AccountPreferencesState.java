package ra0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ra0.b1, reason: from toString */
/* JADX INFO: compiled from: AccountStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ6\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lra0/b1;", "", "", "isLoading", "", "error", "", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentGrouped;", "consentsGroups", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "a", "(ZLjava/lang/String;Ljava/util/List;)Lra0/b1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "Ljava/lang/String;", "d", "c", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountPreferencesState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ConsentGrouped> consentsGroups;

    public AccountPreferencesState() {
        this(false, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountPreferencesState b(AccountPreferencesState accountPreferencesState, boolean z11, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = accountPreferencesState.isLoading;
        }
        if ((i11 & 2) != 0) {
            str = accountPreferencesState.error;
        }
        if ((i11 & 4) != 0) {
            list = accountPreferencesState.consentsGroups;
        }
        return accountPreferencesState.a(z11, str, list);
    }

    public final AccountPreferencesState a(boolean isLoading, String error, List<ConsentGrouped> consentsGroups) {
        kotlin.jvm.internal.s.i(consentsGroups, "consentsGroups");
        return new AccountPreferencesState(isLoading, error, consentsGroups);
    }

    public final List<ConsentGrouped> c() {
        return this.consentsGroups;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountPreferencesState)) {
            return false;
        }
        AccountPreferencesState accountPreferencesState = (AccountPreferencesState) other;
        return this.isLoading == accountPreferencesState.isLoading && kotlin.jvm.internal.s.e(this.error, accountPreferencesState.error) && kotlin.jvm.internal.s.e(this.consentsGroups, accountPreferencesState.consentsGroups);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        String str = this.error;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.consentsGroups.hashCode();
    }

    public String toString() {
        return "AccountPreferencesState(isLoading=" + this.isLoading + ", error=" + this.error + ", consentsGroups=" + this.consentsGroups + ")";
    }

    public AccountPreferencesState(boolean z11, String str, List<ConsentGrouped> consentsGroups) {
        kotlin.jvm.internal.s.i(consentsGroups, "consentsGroups");
        this.isLoading = z11;
        this.error = str;
        this.consentsGroups = consentsGroups;
    }

    public /* synthetic */ AccountPreferencesState(boolean z11, String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? kotlin.collections.u.n() : list);
    }
}
