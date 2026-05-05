package w2;

import com.adyen.threeds2.R;
import kotlin.C3652i1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3666m;
import kotlin.InterfaceC3683q0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b\u001e\u0010!R\u0014\u0010\"\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lw2/v;", "Lw2/s;", "Lw2/i1;", "state", "Lw2/p;", "intervalContent", "Lx2/q0;", "keyIndexMap", "<init>", "(Lw2/i1;Lw2/p;Lx2/q0;)V", "", "index", "", "d", "(I)Ljava/lang/Object;", "f", "key", "Ll30/j0;", "h", "(ILjava/lang/Object;Lz3/q;I)V", "c", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Lw2/i1;", "b", "Lw2/p;", "Lx2/q0;", "()Lx2/q0;", "itemCount", "Lf2/o;", "e", "()Lf2/o;", "headerIndexes", "Lw2/d1;", "i", "()Lw2/d1;", "spanLayoutProvider", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class v implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p intervalContent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3683q0 keyIndexMap;

    public v(i1 i1Var, p pVar, InterfaceC3683q0 interfaceC3683q0) {
        this.state = i1Var;
        this.intervalContent = pVar;
        this.keyIndexMap = interfaceC3683q0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(v vVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(726189336, i12, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item.<anonymous> (LazyGridItemProvider.kt:81)");
            }
            InterfaceC3666m.a<j> aVar = vVar.intervalContent.m().get(i11);
            aVar.c().a().f(a0.f82206a, Integer.valueOf(i11 - aVar.getStartIndex()), interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(v vVar, int i11, Object obj, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        vVar.h(i11, obj, interfaceC3901q, C3905q3.a(i12 | 1));
        return l30.j0.f45804a;
    }

    @Override // kotlin.InterfaceC3671n0
    public int a() {
        return this.intervalContent.n();
    }

    @Override // w2.s
    /* JADX INFO: renamed from: b, reason: from getter */
    public InterfaceC3683q0 getKeyIndexMap() {
        return this.keyIndexMap;
    }

    @Override // kotlin.InterfaceC3671n0
    public int c(Object key) {
        return getKeyIndexMap().c(key);
    }

    @Override // kotlin.InterfaceC3671n0
    public Object d(int index) {
        Object objD = getKeyIndexMap().d(index);
        return objD == null ? this.intervalContent.o(index) : objD;
    }

    @Override // w2.s
    public f2.o e() {
        return this.intervalContent.w();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof v) {
            return kotlin.jvm.internal.s.e(this.intervalContent, ((v) other).intervalContent);
        }
        return false;
    }

    @Override // kotlin.InterfaceC3671n0
    public Object f(int index) {
        return this.intervalContent.l(index);
    }

    @Override // kotlin.InterfaceC3671n0
    public void h(final int i11, Object obj, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        final int i14;
        final Object obj2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1493551140);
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
                C3804c0.q(1493551140, i13, -1, "androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl.Item (LazyGridItemProvider.kt:79)");
            }
            i14 = i11;
            obj2 = obj;
            C3652i1.c(obj2, i14, this.state.getPinnedItems(), h4.m.e(726189336, true, new z30.p() { // from class: w2.t
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return v.l(this.f82429a, i11, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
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
            interfaceC3878m4M.a(new z30.p() { // from class: w2.u
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return v.m(this.f82433a, i14, obj2, i12, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public int hashCode() {
        return this.intervalContent.hashCode();
    }

    @Override // w2.s
    public d1 i() {
        return this.intervalContent.getSpanLayoutProvider();
    }
}
