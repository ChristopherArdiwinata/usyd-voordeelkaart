package pc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: pc0.x0, reason: from toString */
/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lpc0/x0;", "", "", "isBarVisible", "showMyLoyaltyCardSheet", "myLoyaltyCardSheetShowCardScanner", "isMainAppInitialized", "<init>", "(ZZZZ)V", "a", "(ZZZZ)Lpc0/x0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "d", "c", "f", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MainUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isBarVisible;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showMyLoyaltyCardSheet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean myLoyaltyCardSheetShowCardScanner;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isMainAppInitialized;

    public MainUiState() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ MainUiState b(MainUiState mainUiState, boolean z11, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = mainUiState.isBarVisible;
        }
        if ((i11 & 2) != 0) {
            z12 = mainUiState.showMyLoyaltyCardSheet;
        }
        if ((i11 & 4) != 0) {
            z13 = mainUiState.myLoyaltyCardSheetShowCardScanner;
        }
        if ((i11 & 8) != 0) {
            z14 = mainUiState.isMainAppInitialized;
        }
        return mainUiState.a(z11, z12, z13, z14);
    }

    public final MainUiState a(boolean isBarVisible, boolean showMyLoyaltyCardSheet, boolean myLoyaltyCardSheetShowCardScanner, boolean isMainAppInitialized) {
        return new MainUiState(isBarVisible, showMyLoyaltyCardSheet, myLoyaltyCardSheetShowCardScanner, isMainAppInitialized);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getMyLoyaltyCardSheetShowCardScanner() {
        return this.myLoyaltyCardSheetShowCardScanner;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowMyLoyaltyCardSheet() {
        return this.showMyLoyaltyCardSheet;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsBarVisible() {
        return this.isBarVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainUiState)) {
            return false;
        }
        MainUiState mainUiState = (MainUiState) other;
        return this.isBarVisible == mainUiState.isBarVisible && this.showMyLoyaltyCardSheet == mainUiState.showMyLoyaltyCardSheet && this.myLoyaltyCardSheetShowCardScanner == mainUiState.myLoyaltyCardSheetShowCardScanner && this.isMainAppInitialized == mainUiState.isMainAppInitialized;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsMainAppInitialized() {
        return this.isMainAppInitialized;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isBarVisible) * 31) + Boolean.hashCode(this.showMyLoyaltyCardSheet)) * 31) + Boolean.hashCode(this.myLoyaltyCardSheetShowCardScanner)) * 31) + Boolean.hashCode(this.isMainAppInitialized);
    }

    public String toString() {
        return "MainUiState(isBarVisible=" + this.isBarVisible + ", showMyLoyaltyCardSheet=" + this.showMyLoyaltyCardSheet + ", myLoyaltyCardSheetShowCardScanner=" + this.myLoyaltyCardSheetShowCardScanner + ", isMainAppInitialized=" + this.isMainAppInitialized + ")";
    }

    public MainUiState(boolean z11, boolean z12, boolean z13, boolean z14) {
        this.isBarVisible = z11;
        this.showMyLoyaltyCardSheet = z12;
        this.myLoyaltyCardSheetShowCardScanner = z13;
        this.isMainAppInitialized = z14;
    }

    public /* synthetic */ MainUiState(boolean z11, boolean z12, boolean z13, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? true : z13, (i11 & 8) != 0 ? false : z14);
    }
}
