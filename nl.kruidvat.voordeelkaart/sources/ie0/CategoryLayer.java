package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;

/* JADX INFO: renamed from: ie0.i, reason: from toString */
/* JADX INFO: compiled from: CatalogUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, d2 = {"Lie0/i;", "", "", "level", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "navigation", "Lv4/r1;", "color", "Lie0/j;", "medicalState", "<init>", "(ILcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;JLie0/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "d", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "c", "J", "()J", "Lie0/j;", "()Lie0/j;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoryLayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int level;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final NavigationCategoryHierarchy navigation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long color;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final CategoryMedicalState medicalState;

    public /* synthetic */ CategoryLayer(int i11, NavigationCategoryHierarchy navigationCategoryHierarchy, long j11, CategoryMedicalState jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, navigationCategoryHierarchy, j11, jVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CategoryMedicalState getMedicalState() {
        return this.medicalState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final NavigationCategoryHierarchy getNavigation() {
        return this.navigation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryLayer)) {
            return false;
        }
        CategoryLayer categoryLayer = (CategoryLayer) other;
        return this.level == categoryLayer.level && kotlin.jvm.internal.s.e(this.navigation, categoryLayer.navigation) && r1.p(this.color, categoryLayer.color) && kotlin.jvm.internal.s.e(this.medicalState, categoryLayer.medicalState);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.level) * 31) + this.navigation.hashCode()) * 31) + r1.v(this.color)) * 31;
        CategoryMedicalState jVar = this.medicalState;
        return iHashCode + (jVar == null ? 0 : jVar.hashCode());
    }

    public String toString() {
        return "CategoryLayer(level=" + this.level + ", navigation=" + this.navigation + ", color=" + r1.w(this.color) + ", medicalState=" + this.medicalState + ")";
    }

    private CategoryLayer(int i11, NavigationCategoryHierarchy navigation, long j11, CategoryMedicalState jVar) {
        kotlin.jvm.internal.s.i(navigation, "navigation");
        this.level = i11;
        this.navigation = navigation;
        this.color = j11;
        this.medicalState = jVar;
    }
}
