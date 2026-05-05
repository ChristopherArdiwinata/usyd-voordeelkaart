package ae0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import fa0.UIError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ae0.f, reason: from toString */
/* JADX INFO: compiled from: CategoryDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJB\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lae0/f;", "", "", "isLoading", "Lfa0/d;", "error", "", "Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "tiles", "", "timestamp", "<init>", "(ZLfa0/d;Ljava/util/List;J)V", "a", "(ZLfa0/d;Ljava/util/List;J)Lae0/f;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "Lfa0/d;", "getError", "()Lfa0/d;", "c", "Ljava/util/List;", "()Ljava/util/List;", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoryDetailState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PromotionTile> tiles;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public CategoryDetailState() {
        this(false, null, null, 0L, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoryDetailState b(CategoryDetailState categoryDetailState, boolean z11, UIError uIError, List list, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = categoryDetailState.isLoading;
        }
        if ((i11 & 2) != 0) {
            uIError = categoryDetailState.error;
        }
        if ((i11 & 4) != 0) {
            list = categoryDetailState.tiles;
        }
        if ((i11 & 8) != 0) {
            j11 = categoryDetailState.timestamp;
        }
        List list2 = list;
        return categoryDetailState.a(z11, uIError, list2, j11);
    }

    public final CategoryDetailState a(boolean isLoading, UIError error, List<PromotionTile> tiles, long timestamp) {
        return new CategoryDetailState(isLoading, error, tiles, timestamp);
    }

    public final List<PromotionTile> c() {
        return this.tiles;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryDetailState)) {
            return false;
        }
        CategoryDetailState categoryDetailState = (CategoryDetailState) other;
        return this.isLoading == categoryDetailState.isLoading && kotlin.jvm.internal.s.e(this.error, categoryDetailState.error) && kotlin.jvm.internal.s.e(this.tiles, categoryDetailState.tiles) && this.timestamp == categoryDetailState.timestamp;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        List<PromotionTile> list = this.tiles;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "CategoryDetailState(isLoading=" + this.isLoading + ", error=" + this.error + ", tiles=" + this.tiles + ", timestamp=" + this.timestamp + ")";
    }

    public CategoryDetailState(boolean z11, UIError uIError, List<PromotionTile> list, long j11) {
        this.isLoading = z11;
        this.error = uIError;
        this.tiles = list;
        this.timestamp = j11;
    }

    public /* synthetic */ CategoryDetailState(boolean z11, UIError uIError, List list, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : uIError, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? System.currentTimeMillis() : j11);
    }
}
