package lc0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: lc0.j3, reason: from toString */
/* JADX INFO: compiled from: GandalfStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Llc0/j3;", "", "", "Llc0/o3;", "bannerOrders", "", "timestamp", "<init>", "(Ljava/util/List;J)V", "a", "(Ljava/util/List;J)Llc0/j3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class HomeBannerOrders {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<OrderRecapUiState> bannerOrders;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public HomeBannerOrders() {
        this(null, 0L, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeBannerOrders b(HomeBannerOrders homeBannerOrders, List list, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = homeBannerOrders.bannerOrders;
        }
        if ((i11 & 2) != 0) {
            j11 = homeBannerOrders.timestamp;
        }
        return homeBannerOrders.a(list, j11);
    }

    public final HomeBannerOrders a(List<OrderRecapUiState> bannerOrders, long timestamp) {
        kotlin.jvm.internal.s.i(bannerOrders, "bannerOrders");
        return new HomeBannerOrders(bannerOrders, timestamp);
    }

    public final List<OrderRecapUiState> c() {
        return this.bannerOrders;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeBannerOrders)) {
            return false;
        }
        HomeBannerOrders homeBannerOrders = (HomeBannerOrders) other;
        return kotlin.jvm.internal.s.e(this.bannerOrders, homeBannerOrders.bannerOrders) && this.timestamp == homeBannerOrders.timestamp;
    }

    public int hashCode() {
        return (this.bannerOrders.hashCode() * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "HomeBannerOrders(bannerOrders=" + this.bannerOrders + ", timestamp=" + this.timestamp + ")";
    }

    public HomeBannerOrders(List<OrderRecapUiState> bannerOrders, long j11) {
        kotlin.jvm.internal.s.i(bannerOrders, "bannerOrders");
        this.bannerOrders = bannerOrders;
        this.timestamp = j11;
    }

    public /* synthetic */ HomeBannerOrders(List list, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? kotlin.collections.u.n() : list, (i11 & 2) != 0 ? System.currentTimeMillis() : j11);
    }
}
