package sc0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import ee0.l0;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import z30.p;

/* JADX INFO: compiled from: MedGuideDrogistBanner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "e", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final void e(m mVar, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final m mVar2;
        int i13;
        final z30.a<j0> onClick = aVar;
        s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1169309357);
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
            i13 |= interfaceC3901qJ.G(onClick) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            final m mVar3 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1169309357, i13, -1, "nl.kruidvat.customer.app.ui.medical.MedGuideDrogistBanner (MedGuideDrogistBanner.kt:48)");
            }
            if (aa0.f.f1293a.c()) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    interfaceC3878m4M.a(new p() { // from class: sc0.h
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return l.f(mVar3, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int i15 = i13;
            final String str = s5.f.b(nl.kruidvat.voordeelkaart.R.string.medguide_bigbanner_title_bold, interfaceC3901qJ, 6) + " " + s5.f.b(nl.kruidvat.voordeelkaart.R.string.medguide_bigbanner_title_regular, interfaceC3901qJ, 6) + ", " + s5.f.b(nl.kruidvat.voordeelkaart.R.string.medguide_bigbanner_action, interfaceC3901qJ, 6);
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            m mVarH = x3.h(mVar3, 0.0f, 1, null);
            boolean z11 = (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sc0.i
                    @Override // z30.a
                    public final Object invoke() {
                        return l.g(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            m mVarA = x3.A(n2.j.d(l0.l(mVarH, (z30.a) objE), ce0.a.L(), null, 2, null), null, false, 3, null);
            boolean zX = interfaceC3901qJ.X(str);
            Object objE2 = interfaceC3901qJ.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: sc0.j
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l.h(str, (i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            m mVarA2 = w.a(mVarA, (z30.l) objE2);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, companion.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarA2);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            interfaceC3901qJ.Y(635236396);
            e.b bVar = new e.b(0, 1, null);
            interfaceC3901qJ.Y(635237476);
            int iQ = bVar.q(new SpanStyle(0L, 0L, new FontWeight(700), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.medguide_bigbanner_title_bold, interfaceC3901qJ, 6));
                j0 j0Var2 = j0.f45804a;
                bVar.n(iQ);
                interfaceC3901qJ.R();
                bVar.h(" ");
                bVar.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.medguide_bigbanner_title_regular, interfaceC3901qJ, 6));
                m mVar4 = mVar3;
                x5.e eVarR = bVar.r();
                interfaceC3901qJ.R();
                TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(21), FontWeight.INSTANCE.h(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
                m.Companion companion3 = m.INSTANCE;
                C3423nc.p(eVarR, e3.r(e3.p(companion3, l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle, interfaceC3901qJ, 48, 0, 262140);
                C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.medguide_bigbanner_action, interfaceC3901qJ, 6), new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), e3.p(companion3, l6.i.j(f11), 0.0f, 2, null), ce0.a.Y(), 0L, 0L, 0.0f, null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, null, null, null, 14, null), null, null, false, k00.a.g(36, interfaceC3901qJ, 6), l6.i.j(f11), 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901qJ, 3456, 24576, (i15 << 6) & 7168, 8363504);
                onClick = aVar;
                interfaceC3901qJ = interfaceC3901qJ;
                m mVarH2 = x3.h(companion3, 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
                C3970z5.g(interfaceC3901qC2, companion2.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
                y yVar = y.f70889a;
                z4.c cVarC = s5.d.c(2131165787, interfaceC3901qJ, 6);
                InterfaceC2414l interfaceC2414lE = InterfaceC2414l.INSTANCE.e();
                m mVarG = x3.g(yVar.j(companion3, companion.d()), 0.9f);
                int i16 = z4.c.f91912g;
                k1.c(cVarC, null, mVarG, null, interfaceC2414lE, 0.0f, null, interfaceC3901qJ, i16 | 24624, 104);
                k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.logo_teamgezond, interfaceC3901qJ, 6), null, e3.r(yVar.j(companion3, companion.n()), 0.0f, 0.0f, l6.i.j(f11), 0.0f, 11, null), null, null, 0.0f, null, interfaceC3901qJ, i16 | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                interfaceC3901qJ.y();
                interfaceC3901qJ.y();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                mVar2 = mVar4;
            } catch (Throwable th2) {
                bVar.n(iQ);
                throw th2;
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901qJ.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new p() { // from class: sc0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.i(mVar2, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(String str, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.b0(clearAndSetSemantics, str);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
