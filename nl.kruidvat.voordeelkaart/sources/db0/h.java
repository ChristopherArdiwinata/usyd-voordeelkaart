package db0;

import ab0.BabyClubState;
import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import h4.m;
import kotlin.C2991c6;
import kotlin.C3007e2;
import kotlin.C3027g2;
import kotlin.C3042h7;
import kotlin.C3238b7;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.jvm.internal.s;
import kotlin.rg;
import l30.j0;
import l6.i;
import l6.x;
import n2.k1;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.j;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: compiled from: BabyClubOptOutScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lab0/k;", "babyClubState", "Lkotlin/Function0;", "Ll30/j0;", "onBabyClubOptOut", "onBack", "h", "(Lab0/k;Lz30/a;Lz30/a;Lz3/q;I)V", "", "showOptOut", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final void h(final BabyClubState babyClubState, final z30.a<j0> onBabyClubOptOut, final z30.a<j0> onBack, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        s.i(babyClubState, "babyClubState");
        s.i(onBabyClubOptOut, "onBabyClubOptOut");
        s.i(onBack, "onBack");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-590448551);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(babyClubState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onBabyClubOptOut) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-590448551, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.optout.BabyClubOptOutScreen (BabyClubOptOutScreen.kt:51)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            boolean zG = interfaceC3901qJ.G(babyClubState);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: db0.a
                    @Override // z30.a
                    public final Object invoke() {
                        return h.k(babyClubState, interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.h((z30.a) objE2, interfaceC3901qJ, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(null, m.e(-844480235, true, new p() { // from class: db0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.l(onBack, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, m.e(-1775843990, true, new q() { // from class: db0.c
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return h.m(babyClubState, onBack, interfaceC3848i2, onBabyClubOptOut, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 805306416, 509);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: db0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.q(babyClubState, onBabyClubOptOut, onBack, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean i(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void j(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(BabyClubState babyClubState, InterfaceC3848i2 interfaceC3848i2) {
        if (s.e(babyClubState.getIsOptOut(), Boolean.TRUE)) {
            j(interfaceC3848i2, false);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-844480235, i11, -1, "nl.kruidvat.customer.app.ui.babyclub.optout.BabyClubOptOutScreen.<anonymous> (BabyClubOptOutScreen.kt:63)");
            }
            rg.h(null, 0L, false, null, null, null, null, 0L, null, false, null, aVar, interfaceC3901q, 384, 0, 2043);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(final BabyClubState babyClubState, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar2, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        int i13;
        s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1775843990, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.optout.BabyClubOptOutScreen.<anonymous> (BabyClubOptOutScreen.kt:69)");
            }
            float f11 = 16;
            j.f fVarR = j.f70622a.r(i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarL = e3.l(n2.j.d(x3.f(companion, 0.0f, 1, null), ce0.a.b0(), null, 2, null), it);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_babyclub, interfaceC3901q, 6), e3.n(n2.j.d(x3.h(companion, 0.0f, 1, null), ce0.a.M(), null, 2, null), i.j(f11)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            k1.c(s5.d.c(2131165324, interfaceC3901q, 6), "baby club", x3.h(companion, 0.0f, 1, null), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_title, interfaceC3901q, 6), e3.p(companion, i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(32), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(38), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_subtitle, interfaceC3901q, 6), e3.p(companion, i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_action, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.e(), x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
            long jG = r1.INSTANCE.g();
            float fJ = i.j(1);
            long jE = ce0.a.e();
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, r1.j(ce0.a.e()), null, null, 12, null);
            o4.m mVarP = e3.p(companion, i.j(f11), 0.0f, 2, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new z30.a() { // from class: db0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return h.n(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3007e2.h(strB, textStyle, mVarP, jG, 0L, jE, fJ, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 1772928, 0, 3072, 8387984);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.y();
            if (i(interfaceC3848i2)) {
                interfaceC3901q2.Y(1241693607);
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == companion3.a()) {
                    objE2 = new z30.a() { // from class: db0.f
                        @Override // z30.a
                        public final Object invoke() {
                            return h.o(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE2, null, null, null, null, h4.m.e(1697515645, true, new r() { // from class: db0.g
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return h.p(babyClubState, aVar2, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 0, 196608, 6, 1015807);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
                i13 = 1236230136;
            } else {
                i13 = 1236230136;
                interfaceC3901q2.Y(1236230136);
                interfaceC3901q2.R();
            }
            if (s.e(babyClubState.getIsOptOut(), Boolean.TRUE)) {
                interfaceC3901q2.Y(1243982647);
                C2991c6.f(null, s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_popup_title, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_popup_subtitle, interfaceC3901q2, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_popup_action, interfaceC3901q2, 6), 0L, ce0.a.s0(), 0L, aVar, interfaceC3901q2, 196608, 81);
            } else {
                interfaceC3901q2.Y(i13);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(InterfaceC3848i2 interfaceC3848i2) {
        j(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(InterfaceC3848i2 interfaceC3848i2) {
        j(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(BabyClubState babyClubState, z30.a aVar, o4.m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1697515645, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.optout.BabyClubOptOutScreen.<anonymous>.<anonymous> (BabyClubOptOutScreen.kt:146)");
            }
            float f11 = 16;
            j.f fVarR = j.f70622a.r(i.j(f11));
            o4.m mVarR = e3.r(modifier, i.j(f11), 0.0f, i.j(f11), i.j(32), 2, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, companion.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarR);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_warning, interfaceC3901q, 6);
            m.Companion companion3 = o4.m.INSTANCE;
            k1.c(cVarC, null, x3.r(companion3, i.j(56)), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_modal_title, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_modal_subtitle, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (babyClubState.getIsLoading()) {
                interfaceC3901q.Y(-1615465212);
                C3042h7.b(j0Var.c(x3.r(companion3, i.j(48)), companion.g()), 0L, 0.0f, 0.0f, interfaceC3901q, 0, 14);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1615183205);
                C3027g2.b(s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_opt_out_modal_action, interfaceC3901q, 6), e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), null, !s.e(babyClubState.getIsOptOut(), Boolean.TRUE), null, false, 0.0f, 0.0f, 0.0f, aVar, interfaceC3901q, 48, 500);
                interfaceC3901q.R();
            }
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
    public static final j0 q(BabyClubState babyClubState, z30.a aVar, z30.a aVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        h(babyClubState, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
