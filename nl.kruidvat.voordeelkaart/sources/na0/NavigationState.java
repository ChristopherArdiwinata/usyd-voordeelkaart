package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: na0.t, reason: from toString */
/* JADX INFO: compiled from: CategoriesRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lna0/t;", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "navigation", "", "isInProgress", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Z)V", "a", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Z)Lna0/t;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "c", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "b", "Z", "d", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class NavigationState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final NavigationCategoryHierarchy navigation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInProgress;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationState() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NavigationState b(NavigationState navigationState, NavigationCategoryHierarchy navigationCategoryHierarchy, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            navigationCategoryHierarchy = navigationState.navigation;
        }
        if ((i11 & 2) != 0) {
            z11 = navigationState.isInProgress;
        }
        return navigationState.a(navigationCategoryHierarchy, z11);
    }

    public final NavigationState a(NavigationCategoryHierarchy navigation, boolean isInProgress) {
        return new NavigationState(navigation, isInProgress);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final NavigationCategoryHierarchy getNavigation() {
        return this.navigation;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsInProgress() {
        return this.isInProgress;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationState)) {
            return false;
        }
        NavigationState navigationState = (NavigationState) other;
        return kotlin.jvm.internal.s.e(this.navigation, navigationState.navigation) && this.isInProgress == navigationState.isInProgress;
    }

    public int hashCode() {
        NavigationCategoryHierarchy navigationCategoryHierarchy = this.navigation;
        return ((navigationCategoryHierarchy == null ? 0 : navigationCategoryHierarchy.hashCode()) * 31) + Boolean.hashCode(this.isInProgress);
    }

    public String toString() {
        return "NavigationState(navigation=" + this.navigation + ", isInProgress=" + this.isInProgress + ")";
    }

    public NavigationState(NavigationCategoryHierarchy navigationCategoryHierarchy, boolean z11) {
        this.navigation = navigationCategoryHierarchy;
        this.isInProgress = z11;
    }

    public /* synthetic */ NavigationState(NavigationCategoryHierarchy navigationCategoryHierarchy, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : navigationCategoryHierarchy, (i11 & 2) != 0 ? false : z11);
    }
}
