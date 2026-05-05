package vc0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import ee0.l0;
import i6.v;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import n2.k1;
import n2.p;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.q3;
import t2.u3;
import t2.y;
import x5.TextStyle;

/* JADX INFO: compiled from: BabyClubBoxComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "d", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final void d(o4.m mVar, final z30.a<j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1977943440);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1977943440, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.babyclub.BabyClubBoxComposable (BabyClubBoxComposable.kt:36)");
            }
            float f11 = 8;
            o4.m mVarA = s4.f.a(mVar3, b3.g.c(l6.i.j(f11)));
            int i15 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z11 = i15 == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: vc0.a
                    @Override // z30.a
                    public final Object invoke() {
                        return d.e(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarH = p.h(n2.j.c(l0.l(mVarA, (z30.a) objE), ce0.a.j0(), b3.g.c(l6.i.j(f11))), l6.i.j(1), ce0.a.a(), b3.g.c(l6.i.j(f11)));
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f12 = 16;
            o4.m mVarN = e3.n(companion3, l6.i.j(f12));
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), companion.l(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarN);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            u3 u3Var = u3.f70811a;
            o4.m mVarA2 = u3Var.a(companion3, 1.0f, false);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA2);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_join_title, interfaceC3901qJ, 6);
            v.Companion companion4 = v.INSTANCE;
            o4.m mVar4 = mVar3;
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, 2, 0, null, new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(800), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(26), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 24960, 110590);
            o4.m mVarR = e3.r(companion3, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_join_subtitle, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion4.b(), false, 2, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 24960, 110588);
            o4.m mVarR2 = e3.r(companion3, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_join_button, interfaceC3901qJ, 6);
            long jQ = ce0.a.Q();
            float fG = k00.a.g(36, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.t0(), x.g(16), FontWeight.INSTANCE.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
            boolean z12 = i15 == 32;
            Object objE2 = interfaceC3901qJ.E();
            if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: vc0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return d.f(onClick);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3007e2.h(strB2, textStyle, mVarR2, jQ, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, fG, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901qJ, 3456, 0, 0, 8379888);
            interfaceC3901qJ.y();
            k1.c(s5.d.c(2131165784, interfaceC3901qJ, 6), "baby club", u3Var.c(companion3, companion.i()), null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: vc0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(mVar2, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
