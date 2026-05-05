package ra0;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import uc0.MyKvAdvantage;

/* JADX INFO: renamed from: ra0.e1, reason: from toString */
/* JADX INFO: compiled from: AccountStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J²\u0001\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b+\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b*\u00102R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b(\u00102R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b0\u00102R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b4\u00102R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b3\u0010'R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b,\u0010'R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b5\u00107R\u0011\u00109\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b8\u0010'¨\u0006:"}, d2 = {"Lra0/e1;", "", "", "isLoading", "isFetchingPosition", "isLoggedUser", "isMemberUser", "", "error", "", "Luc0/i1;", "advantages", "Lra0/x0;", "accountItems", "privacyItems", "termsAndConditionsItems", "showConfirmationDialog", "goToProfile", "Lcom/google/android/gms/maps/model/LatLng;", "userPosition", "<init>", "(Ljava/lang/Boolean;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLcom/google/android/gms/maps/model/LatLng;)V", "a", "(Ljava/lang/Boolean;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLcom/google/android/gms/maps/model/LatLng;)Lra0/e1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "b", "Z", "j", "()Z", "c", "l", "d", "m", "e", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "f", "Ljava/util/List;", "()Ljava/util/List;", "g", "h", "i", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "n", "isUserLoggedAndMember", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isFetchingPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isLoggedUser;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean isMemberUser;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable error;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<MyKvAdvantage> advantages;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<x0> accountItems;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<x0> privacyItems;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<x0> termsAndConditionsItems;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showConfirmationDialog;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean goToProfile;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final LatLng userPosition;

    public AccountUiState() {
        this(null, false, null, null, null, null, null, null, null, false, false, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountUiState b(AccountUiState accountUiState, Boolean bool, boolean z11, Boolean bool2, Boolean bool3, Throwable th2, List list, List list2, List list3, List list4, boolean z12, boolean z13, LatLng latLng, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = accountUiState.isLoading;
        }
        if ((i11 & 2) != 0) {
            z11 = accountUiState.isFetchingPosition;
        }
        if ((i11 & 4) != 0) {
            bool2 = accountUiState.isLoggedUser;
        }
        if ((i11 & 8) != 0) {
            bool3 = accountUiState.isMemberUser;
        }
        if ((i11 & 16) != 0) {
            th2 = accountUiState.error;
        }
        if ((i11 & 32) != 0) {
            list = accountUiState.advantages;
        }
        if ((i11 & 64) != 0) {
            list2 = accountUiState.accountItems;
        }
        if ((i11 & 128) != 0) {
            list3 = accountUiState.privacyItems;
        }
        if ((i11 & 256) != 0) {
            list4 = accountUiState.termsAndConditionsItems;
        }
        if ((i11 & 512) != 0) {
            z12 = accountUiState.showConfirmationDialog;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            z13 = accountUiState.goToProfile;
        }
        if ((i11 & 2048) != 0) {
            latLng = accountUiState.userPosition;
        }
        boolean z14 = z13;
        LatLng latLng2 = latLng;
        List list5 = list4;
        boolean z15 = z12;
        List list6 = list2;
        List list7 = list3;
        Throwable th3 = th2;
        List list8 = list;
        return accountUiState.a(bool, z11, bool2, bool3, th3, list8, list6, list7, list5, z15, z14, latLng2);
    }

    public final AccountUiState a(Boolean isLoading, boolean isFetchingPosition, Boolean isLoggedUser, Boolean isMemberUser, Throwable error, List<MyKvAdvantage> advantages, List<? extends x0> accountItems, List<? extends x0> privacyItems, List<? extends x0> termsAndConditionsItems, boolean showConfirmationDialog, boolean goToProfile, LatLng userPosition) {
        return new AccountUiState(isLoading, isFetchingPosition, isLoggedUser, isMemberUser, error, advantages, accountItems, privacyItems, termsAndConditionsItems, showConfirmationDialog, goToProfile, userPosition);
    }

    public final List<x0> c() {
        return this.accountItems;
    }

    public final List<MyKvAdvantage> d() {
        return this.advantages;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getGoToProfile() {
        return this.goToProfile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountUiState)) {
            return false;
        }
        AccountUiState accountUiState = (AccountUiState) other;
        return kotlin.jvm.internal.s.e(this.isLoading, accountUiState.isLoading) && this.isFetchingPosition == accountUiState.isFetchingPosition && kotlin.jvm.internal.s.e(this.isLoggedUser, accountUiState.isLoggedUser) && kotlin.jvm.internal.s.e(this.isMemberUser, accountUiState.isMemberUser) && kotlin.jvm.internal.s.e(this.error, accountUiState.error) && kotlin.jvm.internal.s.e(this.advantages, accountUiState.advantages) && kotlin.jvm.internal.s.e(this.accountItems, accountUiState.accountItems) && kotlin.jvm.internal.s.e(this.privacyItems, accountUiState.privacyItems) && kotlin.jvm.internal.s.e(this.termsAndConditionsItems, accountUiState.termsAndConditionsItems) && this.showConfirmationDialog == accountUiState.showConfirmationDialog && this.goToProfile == accountUiState.goToProfile && kotlin.jvm.internal.s.e(this.userPosition, accountUiState.userPosition);
    }

    public final List<x0> f() {
        return this.privacyItems;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getShowConfirmationDialog() {
        return this.showConfirmationDialog;
    }

    public final List<x0> h() {
        return this.termsAndConditionsItems;
    }

    public int hashCode() {
        Boolean bool = this.isLoading;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + Boolean.hashCode(this.isFetchingPosition)) * 31;
        Boolean bool2 = this.isLoggedUser;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isMemberUser;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Throwable th2 = this.error;
        int iHashCode4 = (iHashCode3 + (th2 == null ? 0 : th2.hashCode())) * 31;
        List<MyKvAdvantage> list = this.advantages;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<x0> list2 = this.accountItems;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<x0> list3 = this.privacyItems;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<x0> list4 = this.termsAndConditionsItems;
        int iHashCode8 = (((((iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31) + Boolean.hashCode(this.showConfirmationDialog)) * 31) + Boolean.hashCode(this.goToProfile)) * 31;
        LatLng latLng = this.userPosition;
        return iHashCode8 + (latLng != null ? latLng.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final LatLng getUserPosition() {
        return this.userPosition;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsFetchingPosition() {
        return this.isFetchingPosition;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getIsLoggedUser() {
        return this.isLoggedUser;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getIsMemberUser() {
        return this.isMemberUser;
    }

    public final boolean n() {
        Boolean bool = this.isLoggedUser;
        Boolean bool2 = Boolean.TRUE;
        return kotlin.jvm.internal.s.e(bool, bool2) && kotlin.jvm.internal.s.e(this.isMemberUser, bool2);
    }

    public String toString() {
        return "AccountUiState(isLoading=" + this.isLoading + ", isFetchingPosition=" + this.isFetchingPosition + ", isLoggedUser=" + this.isLoggedUser + ", isMemberUser=" + this.isMemberUser + ", error=" + this.error + ", advantages=" + this.advantages + ", accountItems=" + this.accountItems + ", privacyItems=" + this.privacyItems + ", termsAndConditionsItems=" + this.termsAndConditionsItems + ", showConfirmationDialog=" + this.showConfirmationDialog + ", goToProfile=" + this.goToProfile + ", userPosition=" + this.userPosition + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccountUiState(Boolean bool, boolean z11, Boolean bool2, Boolean bool3, Throwable th2, List<MyKvAdvantage> list, List<? extends x0> list2, List<? extends x0> list3, List<? extends x0> list4, boolean z12, boolean z13, LatLng latLng) {
        this.isLoading = bool;
        this.isFetchingPosition = z11;
        this.isLoggedUser = bool2;
        this.isMemberUser = bool3;
        this.error = th2;
        this.advantages = list;
        this.accountItems = list2;
        this.privacyItems = list3;
        this.termsAndConditionsItems = list4;
        this.showConfirmationDialog = z12;
        this.goToProfile = z13;
        this.userPosition = latLng;
    }

    public /* synthetic */ AccountUiState(Boolean bool, boolean z11, Boolean bool2, Boolean bool3, Throwable th2, List list, List list2, List list3, List list4, boolean z12, boolean z13, LatLng latLng, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? null : bool2, (i11 & 8) != 0 ? null : bool3, (i11 & 16) != 0 ? null : th2, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : list2, (i11 & 128) != 0 ? null : list3, (i11 & 256) != 0 ? null : list4, (i11 & 512) != 0 ? false : z12, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 0 ? z13 : false, (i11 & 2048) != 0 ? null : latLng);
    }
}
