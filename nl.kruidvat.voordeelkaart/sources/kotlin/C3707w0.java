package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import k4.g;
import kotlin.C2401h2;
import kotlin.C2409j2;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC2413k2;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import l6.c;
import o4.m;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: x2.w0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/Function0;", "Lx2/n0;", "itemProvider", "Lo4/m;", "modifier", "Lx2/k1;", "prefetchState", "Lx2/x0;", "measurePolicy", "Ll30/j0;", "f", "(Lz30/a;Lo4/m;Lx2/k1;Lx2/x0;Lz3/q;II)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3707w0 {

    /* JADX INFO: renamed from: x2.w0$a */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x2/w0$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3660k1 f85609a;

        public a(C3660k1 c3660k1) {
            this.f85609a = c3660k1;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            C3701u2 prefetchHandleProvider = this.f85609a.getPrefetchHandleProvider();
            if (prefetchHandleProvider != null) {
                prefetchHandleProvider.g();
            }
            this.f85609a.k(null);
        }
    }

    public static final void f(final z30.a<? extends InterfaceC3671n0> aVar, final m mVar, final C3660k1 c3660k1, final InterfaceC3711x0 interfaceC3711x0, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1055276397);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        int i15 = i12 & 4;
        if (i15 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(c3660k1) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= (i11 & 4096) == 0 ? interfaceC3901qJ.X(interfaceC3711x0) : interfaceC3901qJ.G(interfaceC3711x0) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            if (i14 != 0) {
                mVar = m.INSTANCE;
            }
            if (i15 != 0) {
                c3660k1 = null;
            }
            if (C3804c0.m()) {
                C3804c0.q(1055276397, i13, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
            }
            final InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(aVar, interfaceC3901qJ, i13 & 14);
            C3665l2.d(h4.m.e(-933153643, true, new q() { // from class: x2.r0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C3707w0.g(c3660k1, mVar, interfaceC3711x0, interfaceC3928t5P, (g) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final m mVar2 = mVar;
        final C3660k1 c3660k12 = c3660k1;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: x2.s0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3707w0.k(aVar, mVar2, c3660k12, interfaceC3711x0, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(final C3660k1 c3660k1, m mVar, final InterfaceC3711x0 interfaceC3711x0, final InterfaceC3928t5 interfaceC3928t5, g gVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-933153643, i11, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:115)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new C3655j0(gVar, new z30.a() { // from class: x2.t0
                @Override // z30.a
                public final Object invoke() {
                    return C3707w0.h(interfaceC3928t5);
                }
            });
            interfaceC3901q.w(objE);
        }
        final C3655j0 c3655j0 = (C3655j0) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = new C2409j2(new C3679p0(c3655j0));
            interfaceC3901q.w(objE2);
        }
        final C2409j2 c2409j2 = (C2409j2) objE2;
        if (c3660k1 != null) {
            interfaceC3901q.Y(1743490539);
            final InterfaceC3717y2 prefetchScheduler = c3660k1.getPrefetchScheduler();
            if (prefetchScheduler == null) {
                interfaceC3901q.Y(887527095);
                prefetchScheduler = C3721z2.a(interfaceC3901q, 0);
            } else {
                interfaceC3901q.Y(887526010);
            }
            interfaceC3901q.R();
            Object[] objArr = {c3660k1, c3655j0, c2409j2, prefetchScheduler};
            boolean zX = interfaceC3901q.X(c3660k1) | interfaceC3901q.G(c3655j0) | interfaceC3901q.G(c2409j2) | interfaceC3901q.G(prefetchScheduler);
            Object objE3 = interfaceC3901q.E();
            if (zX || objE3 == companion.a()) {
                objE3 = new l() { // from class: x2.u0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3707w0.i(c3660k1, c3655j0, c2409j2, prefetchScheduler, (C3812d1) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            C3833g1.d(objArr, (l) objE3, interfaceC3901q, 0);
        } else {
            interfaceC3901q.Y(1737291469);
        }
        interfaceC3901q.R();
        m mVarA = C3664l1.a(mVar, c3660k1);
        boolean zX2 = interfaceC3901q.X(c3655j0) | interfaceC3901q.X(interfaceC3711x0);
        Object objE4 = interfaceC3901q.E();
        if (zX2 || objE4 == companion.a()) {
            objE4 = new p() { // from class: x2.v0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3707w0.j(c3655j0, interfaceC3711x0, (InterfaceC2413k2) obj, (c) obj2);
                }
            };
            interfaceC3901q.w(objE4);
        }
        C2401h2.a(c2409j2, mVarA, (p) objE4, interfaceC3901q, C2409j2.f45984f, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3671n0 h(InterfaceC3928t5 interfaceC3928t5) {
        return (InterfaceC3671n0) ((z30.a) interfaceC3928t5.getValue()).invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 i(C3660k1 c3660k1, C3655j0 c3655j0, C2409j2 c2409j2, InterfaceC3717y2 interfaceC3717y2, C3812d1 c3812d1) {
        c3660k1.k(new C3701u2(c3655j0, c2409j2, interfaceC3717y2));
        return new a(c3660k1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 j(C3655j0 c3655j0, InterfaceC3711x0 interfaceC3711x0, InterfaceC2413k2 interfaceC2413k2, c cVar) {
        return interfaceC3711x0.a(new C3719z0(c3655j0, interfaceC2413k2), cVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.a aVar, m mVar, C3660k1 c3660k1, InterfaceC3711x0 interfaceC3711x0, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(aVar, mVar, c3660k1, interfaceC3711x0, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
