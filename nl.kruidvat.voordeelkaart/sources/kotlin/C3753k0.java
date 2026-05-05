package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.AbstractC3714y;
import kotlin.C3652i1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3666m;
import kotlin.InterfaceC3671n0;
import kotlin.InterfaceC3683q0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: y2.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010$\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b¨\u0006%"}, d2 = {"Ly2/k0;", "Lx2/n0;", "Ly2/h1;", "state", "Lx2/y;", "Ly2/x;", "intervalContent", "Lx2/q0;", "keyIndexMap", "<init>", "(Ly2/h1;Lx2/y;Lx2/q0;)V", "", "index", "", "key", "Ll30/j0;", "h", "(ILjava/lang/Object;Lz3/q;I)V", "d", "(I)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ly2/h1;", "b", "Lx2/y;", "Lx2/q0;", "Ly2/v0;", "Ly2/v0;", "pagerScopeImpl", "itemCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3753k0 implements InterfaceC3671n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3745h1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3714y<C3782x> intervalContent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3683q0 keyIndexMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C3779v0 pagerScopeImpl = C3779v0.f88844a;

    public C3753k0(AbstractC3745h1 abstractC3745h1, AbstractC3714y<C3782x> abstractC3714y, InterfaceC3683q0 interfaceC3683q0) {
        this.state = abstractC3745h1;
        this.intervalContent = abstractC3714y;
        this.keyIndexMap = interfaceC3683q0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(C3753k0 c3753k0, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1142237095, i12, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:210)");
            }
            InterfaceC3666m.a aVar = c3753k0.intervalContent.m().get(i11);
            ((C3782x) aVar.c()).a().f(c3753k0.pagerScopeImpl, Integer.valueOf(i11 - aVar.getStartIndex()), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(C3753k0 c3753k0, int i11, Object obj, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3753k0.h(i11, obj, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC3671n0
    public int a() {
        return this.intervalContent.n();
    }

    @Override // kotlin.InterfaceC3671n0
    public int c(Object key) {
        return this.keyIndexMap.c(key);
    }

    @Override // kotlin.InterfaceC3671n0
    public Object d(int index) {
        Object objD = this.keyIndexMap.d(index);
        return objD == null ? this.intervalContent.o(index) : objD;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C3753k0) {
            return s.e(this.intervalContent, ((C3753k0) other).intervalContent);
        }
        return false;
    }

    @Override // kotlin.InterfaceC3671n0
    public void h(final int i11, Object obj, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        final int i14;
        final Object obj2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1201380429);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.d(i11) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(obj) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(this) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1201380429, i13, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:208)");
            }
            i14 = i11;
            obj2 = obj;
            C3652i1.c(obj2, i14, this.state.getPinnedPages(), m.e(1142237095, true, new p() { // from class: y2.i0
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return C3753k0.l(this.f88706a, i11, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            i14 = i11;
            obj2 = obj;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: y2.j0
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return C3753k0.m(this.f88711a, i14, obj2, i12, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public int hashCode() {
        return this.intervalContent.hashCode();
    }
}
