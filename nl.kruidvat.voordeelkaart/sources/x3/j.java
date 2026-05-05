package x3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n5.z0;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0004\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lx3/j;", "Ln5/z0;", "Lx3/r;", "", "isRefreshing", "Lkotlin/Function0;", "Ll30/j0;", "onRefresh", "enabled", "Lx3/s;", "state", "Ll6/i;", "threshold", "<init>", "(ZLz30/a;ZLx3/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Lx3/r;", "node", "g", "(Lx3/r;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Z", "()Z", "e", "Lz30/a;", "getOnRefresh", "()Lz30/a;", "f", "getEnabled", "Lx3/s;", "getState", "()Lx3/s;", "h", "F", "getThreshold-D9Ej5fM", "()F", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends z0<r> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isRefreshing;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onRefresh;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final s state;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float threshold;

    public /* synthetic */ j(boolean z11, z30.a aVar, boolean z12, s sVar, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, aVar, z12, sVar, f11);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public r a() {
        return new r(this.isRefreshing, this.onRefresh, this.enabled, this.state, this.threshold, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof j)) {
            return false;
        }
        j jVar = (j) other;
        return this.isRefreshing == jVar.isRefreshing && this.enabled == jVar.enabled && this.onRefresh == jVar.onRefresh && kotlin.jvm.internal.s.e(this.state, jVar.state) && l6.i.l(this.threshold, jVar.threshold);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(r node) {
        node.y3(this.onRefresh);
        node.x3(this.enabled);
        node.A3(this.state);
        node.B3(this.threshold);
        boolean isRefreshing = node.getIsRefreshing();
        boolean z11 = this.isRefreshing;
        if (isRefreshing != z11) {
            node.z3(z11);
            node.D3();
        }
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isRefreshing) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.onRefresh.hashCode()) * 31) + this.state.hashCode()) * 31) + l6.i.m(this.threshold);
    }

    private j(boolean z11, z30.a<j0> aVar, boolean z12, s sVar, float f11) {
        this.isRefreshing = z11;
        this.onRefresh = aVar;
        this.enabled = z12;
        this.state = sVar;
        this.threshold = f11;
    }
}
