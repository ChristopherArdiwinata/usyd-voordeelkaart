package rb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: rb0.q, reason: from toString */
/* JADX INFO: compiled from: CatalogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lrb0/q;", "", "", "shouldResetRootLevel", "showQuickLinks", "<init>", "(ZZ)V", "a", "(ZZ)Lrb0/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CatalogUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean shouldResetRootLevel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showQuickLinks;

    /* JADX WARN: Illegal instructions before constructor call */
    public CatalogUiState() {
        boolean z11 = false;
        this(z11, z11, 3, null);
    }

    public static /* synthetic */ CatalogUiState b(CatalogUiState catalogUiState, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = catalogUiState.shouldResetRootLevel;
        }
        if ((i11 & 2) != 0) {
            z12 = catalogUiState.showQuickLinks;
        }
        return catalogUiState.a(z11, z12);
    }

    public final CatalogUiState a(boolean shouldResetRootLevel, boolean showQuickLinks) {
        return new CatalogUiState(shouldResetRootLevel, showQuickLinks);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getShouldResetRootLevel() {
        return this.shouldResetRootLevel;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowQuickLinks() {
        return this.showQuickLinks;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogUiState)) {
            return false;
        }
        CatalogUiState catalogUiState = (CatalogUiState) other;
        return this.shouldResetRootLevel == catalogUiState.shouldResetRootLevel && this.showQuickLinks == catalogUiState.showQuickLinks;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.shouldResetRootLevel) * 31) + Boolean.hashCode(this.showQuickLinks);
    }

    public String toString() {
        return "CatalogUiState(shouldResetRootLevel=" + this.shouldResetRootLevel + ", showQuickLinks=" + this.showQuickLinks + ")";
    }

    public CatalogUiState(boolean z11, boolean z12) {
        this.shouldResetRootLevel = z11;
        this.showQuickLinks = z12;
    }

    public /* synthetic */ CatalogUiState(boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12);
    }
}
