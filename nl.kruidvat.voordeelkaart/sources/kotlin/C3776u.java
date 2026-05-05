package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import java.util.List;
import kotlin.C3654j;
import kotlin.C3660k1;
import kotlin.InterfaceC3650i;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.e;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: y2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerCacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0018R\u0014\u00101\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00100R\u0014\u00103\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0018R\u0014\u00105\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0018R\u0014\u00106\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0018R\u0014\u00108\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0018R\u0014\u0010:\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0018R\u0016\u0010>\u001a\u0004\u0018\u00010;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0018¨\u0006A"}, d2 = {"Ly2/u;", "Lx2/i;", "Lkotlin/Function0;", "", "itemCount", "<init>", "(Lz30/a;)V", "lineIndex", "Lkotlin/Function2;", "Ll30/j0;", "onItemPrefetched", "", "Lx2/k1$b;", "m", "(ILz30/p;)Ljava/util/List;", "indexInVisibleLines", "j", "(I)I", "d", "", "o", "(I)Ljava/lang/Object;", "f", "n", "()I", "a", "Lz30/a;", "getItemCount", "()Lz30/a;", "Ly2/t0;", "b", "Ly2/t0;", "p", "()Ly2/t0;", "s", "(Ly2/t0;)V", "layoutInfo", "Lx2/k1;", "c", "Lx2/k1;", "q", "()Lx2/k1;", "t", "(Lx2/k1;)V", "state", "g", "totalItemsCount", "", "()Z", "hasVisibleItems", "i", "mainAxisExtraSpaceStart", "l", "mainAxisExtraSpaceEnd", "firstVisibleLineIndex", "h", "lastVisibleLineIndex", "k", "mainAxisViewportSize", "Ll6/e;", "getDensity", "()Ll6/e;", "density", "e", "visibleLineCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3776u implements InterfaceC3650i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<Integer> itemCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public C3775t0 layoutInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public C3660k1 state;

    public C3776u(a<Integer> aVar) {
        this.itemCount = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(p pVar, C3776u c3776u, C3660k1.c cVar) {
        pVar.invoke(Integer.valueOf(cVar.getIndex()), Integer.valueOf(c3776u.p().getPageSize()));
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC3650i
    public boolean b() {
        return !p().k().isEmpty();
    }

    @Override // kotlin.InterfaceC3650i
    public int c() {
        return (int) k.g(((long) ((C3758m) u.s0(p().k())).getIndex()) - ((long) p().getBeyondViewportPageCount()), 0L);
    }

    @Override // kotlin.InterfaceC3650i
    public int d(int indexInVisibleLines) {
        int size = p().A().size();
        int size2 = p().k().size();
        if (indexInVisibleLines < size) {
            return p().A().get(indexInVisibleLines).getIndex();
        }
        if (indexInVisibleLines >= size && indexInVisibleLines < size + size2) {
            return p().k().get(indexInVisibleLines - size).getIndex();
        }
        if (indexInVisibleLines >= size + size2) {
            return p().z().get((indexInVisibleLines - size) - size2).getIndex();
        }
        return -1;
    }

    @Override // kotlin.InterfaceC3650i
    public int e() {
        return p().A().size() + p().k().size() + p().z().size();
    }

    @Override // kotlin.InterfaceC3650i
    public int g() {
        return this.itemCount.invoke().intValue();
    }

    @Override // kotlin.InterfaceC3650i
    public e getDensity() {
        return p().getDensity();
    }

    @Override // kotlin.InterfaceC3650i
    public int h() {
        return (int) k.k(((long) ((C3758m) u.E0(p().k())).getIndex()) + ((long) p().getBeyondViewportPageCount()), ((long) g()) - 1);
    }

    @Override // kotlin.InterfaceC3650i
    public int i() {
        return Math.abs(k.j(((C3758m) u.s0(p().k())).getOffset() + p().h(), 0));
    }

    @Override // kotlin.InterfaceC3650i
    public int j(int indexInVisibleLines) {
        return p().getPageSize();
    }

    @Override // kotlin.InterfaceC3650i
    public int k() {
        return C3741g0.a(p());
    }

    @Override // kotlin.InterfaceC3650i
    public int l() {
        return Math.abs(((((C3758m) u.E0(p().k())).getOffset() + p().getPageSize()) + p().getPageSpacing()) - p().getViewportEndOffset());
    }

    @Override // kotlin.InterfaceC3650i
    public List<C3660k1.b> m(int lineIndex, final p<? super Integer, ? super Integer, j0> onItemPrefetched) {
        return u.e(q().i(lineIndex, p().getChildConstraints(), true, new l() { // from class: y2.t
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3776u.r(onItemPrefetched, this, (C3660k1.c) obj);
            }
        }));
    }

    @Override // kotlin.InterfaceC3650i
    public int n() {
        if (g() == 0) {
            return -1;
        }
        return g() - 1;
    }

    @Override // kotlin.InterfaceC3650i
    public Object o(int indexInVisibleLines) {
        int size = p().A().size();
        int size2 = p().k().size();
        return indexInVisibleLines < size ? p().A().get(indexInVisibleLines).getKey() : (indexInVisibleLines < size || indexInVisibleLines >= size + size2) ? indexInVisibleLines >= size + size2 ? p().z().get((indexInVisibleLines - size) - size2).getKey() : C3654j.INSTANCE : p().k().get(indexInVisibleLines - size).getKey();
    }

    public final C3775t0 p() {
        C3775t0 c3775t0 = this.layoutInfo;
        if (c3775t0 != null) {
            return c3775t0;
        }
        s.y("layoutInfo");
        return null;
    }

    public final C3660k1 q() {
        C3660k1 c3660k1 = this.state;
        if (c3660k1 != null) {
            return c3660k1;
        }
        s.y("state");
        return null;
    }

    public final void s(C3775t0 c3775t0) {
        this.layoutInfo = c3775t0;
    }

    public final void t(C3660k1 c3660k1) {
        this.state = c3660k1;
    }

    @Override // kotlin.InterfaceC3650i
    public int f(int lineIndex) {
        return lineIndex;
    }
}
