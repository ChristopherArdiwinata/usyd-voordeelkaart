package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3646h;
import kotlin.C3660k1;
import kotlin.InterfaceC3710x;
import kotlin.Metadata;
import z30.a;

/* JADX INFO: renamed from: y2.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerCacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ly2/s;", "Lx2/h;", "Lx2/x;", "cacheWindow", "Lx2/k1;", "state", "Lkotlin/Function0;", "", "itemCount", "<init>", "(Lx2/x;Lx2/k1;Lz30/a;)V", "", "delta", "Ly2/t0;", "layoutInfo", "Ll30/j0;", "y", "(FLy2/t0;)V", "z", "(Ly2/t0;)V", "o", "Lx2/x;", "getCacheWindow", "()Lx2/x;", "p", "Lx2/k1;", "getState", "()Lx2/k1;", "q", "Lz30/a;", "getItemCount", "()Lz30/a;", "Ly2/u;", "r", "Ly2/u;", "cacheWindowScope", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3772s extends AbstractC3646h {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3710x cacheWindow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final C3660k1 state;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final a<Integer> itemCount;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final C3776u cacheWindowScope;

    public C3772s(InterfaceC3710x interfaceC3710x, C3660k1 c3660k1, a<Integer> aVar) {
        super(interfaceC3710x, false);
        this.cacheWindow = interfaceC3710x;
        this.state = c3660k1;
        this.itemCount = aVar;
        this.cacheWindowScope = new C3776u(aVar);
    }

    public final void y(float delta, C3775t0 layoutInfo) {
        this.cacheWindowScope.s(layoutInfo);
        this.cacheWindowScope.t(this.state);
        p(this.cacheWindowScope, -delta);
    }

    public final void z(C3775t0 layoutInfo) {
        this.cacheWindowScope.s(layoutInfo);
        this.cacheWindowScope.t(this.state);
        q(this.cacheWindowScope);
    }
}
