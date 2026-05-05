package ie0;

import com.adyen.threeds2.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import uc0.MyKvUserPersonalOffer;

/* JADX INFO: renamed from: ie0.p0, reason: from toString */
/* JADX INFO: compiled from: UserOffersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00120\b\u0002\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n¢\u0006\u0004\b\f\u0010\rJX\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u000420\b\u0002\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR?\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, d2 = {"Lie0/p0;", "", "", "isLoading", "", "exception", "Ljava/util/HashMap;", "", "", "Luc0/k1;", "Lkotlin/collections/HashMap;", "allOffers", "<init>", "(ZLjava/lang/Throwable;Ljava/util/HashMap;)V", "a", "(ZLjava/lang/Throwable;Ljava/util/HashMap;)Lie0/p0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "Ljava/lang/Throwable;", "getException", "()Ljava/lang/Throwable;", "c", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UserOfferUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable exception;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final HashMap<String, List<MyKvUserPersonalOffer>> allOffers;

    public UserOfferUiState() {
        this(false, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserOfferUiState b(UserOfferUiState userOfferUiState, boolean z11, Throwable th2, HashMap map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = userOfferUiState.isLoading;
        }
        if ((i11 & 2) != 0) {
            th2 = userOfferUiState.exception;
        }
        if ((i11 & 4) != 0) {
            map = userOfferUiState.allOffers;
        }
        return userOfferUiState.a(z11, th2, map);
    }

    public final UserOfferUiState a(boolean isLoading, Throwable exception, HashMap<String, List<MyKvUserPersonalOffer>> allOffers) {
        kotlin.jvm.internal.s.i(allOffers, "allOffers");
        return new UserOfferUiState(isLoading, exception, allOffers);
    }

    public final HashMap<String, List<MyKvUserPersonalOffer>> c() {
        return this.allOffers;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserOfferUiState)) {
            return false;
        }
        UserOfferUiState userOfferUiState = (UserOfferUiState) other;
        return this.isLoading == userOfferUiState.isLoading && kotlin.jvm.internal.s.e(this.exception, userOfferUiState.exception) && kotlin.jvm.internal.s.e(this.allOffers, userOfferUiState.allOffers);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        Throwable th2 = this.exception;
        return ((iHashCode + (th2 == null ? 0 : th2.hashCode())) * 31) + this.allOffers.hashCode();
    }

    public String toString() {
        return "UserOfferUiState(isLoading=" + this.isLoading + ", exception=" + this.exception + ", allOffers=" + this.allOffers + ")";
    }

    public UserOfferUiState(boolean z11, Throwable th2, HashMap<String, List<MyKvUserPersonalOffer>> allOffers) {
        kotlin.jvm.internal.s.i(allOffers, "allOffers");
        this.isLoading = z11;
        this.exception = th2;
        this.allOffers = allOffers;
    }

    public /* synthetic */ UserOfferUiState(boolean z11, Throwable th2, HashMap map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : th2, (i11 & 4) != 0 ? new HashMap() : map);
    }
}
