package ec0;

import com.adyen.threeds2.R;
import ee0.l0;
import kotlin.C3246c0;
import kotlin.C3334hd;
import kotlin.C3364jd;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;

/* JADX INFO: compiled from: EngagementToolbarComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "c", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    public static final void c(o4.m mVar, final z30.a<j0> onClose, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(onClose, "onClose");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(467274237);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onClose) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(467274237, i13, -1, "nl.kruidvat.customer.app.ui.engagement.EngagementToolbarComposable (EngagementToolbarComposable.kt:45)");
            }
            C3364jd c3364jd = C3364jd.f78397a;
            int i15 = C3364jd.f78407k;
            interfaceC3901q2 = interfaceC3901qJ;
            C3334hd c3334hdG = c3364jd.g(ce0.a.c(), 0L, 0L, 0L, 0L, interfaceC3901q2, (i15 << 15) | 6, 30);
            c cVar = c.f25412a;
            mVar2 = mVar3;
            C3246c0.o(cVar.d(), mVar2, cVar.c(), h4.m.e(1353858029, true, new z30.q() { // from class: ec0.n
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p.d(onClose, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q2, 54), 0.0f, c3364jd.f(interfaceC3901qJ, i15), c3334hdG, null, interfaceC3901q2, ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 3462, 144);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ec0.o
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p.e(mVar2, onClose, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(z30.a aVar, t3 CenterAlignedTopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1353858029, i11, -1, "nl.kruidvat.customer.app.ui.engagement.EngagementToolbarComposable.<anonymous> (EngagementToolbarComposable.kt:64)");
            }
            j.e eVarF = t2.j.f70622a.f();
            e.c cVarI = o4.e.INSTANCE.i();
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarR = e3.r(companion, 0.0f, 0.0f, l6.i.j(16), 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(eVarF, cVarI, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarR);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901q, 6), null, l0.l(s4.f.a(companion, b3.g.c(l6.i.j(25))), aVar), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3120, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
