package kb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3353j2;
import kotlin.C3423nc;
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
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderConfirmationCustomerCare.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "modifier", "Lx5/b4;", "textStyle", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "k", "(Lo4/m;Lx5/b4;Lz30/a;Lz3/q;II)V", "f", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    public static final void f(o4.m mVar, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1889274086);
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
                C3804c0.q(1889274086, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.CustomerCareComposable (OrderConfirmationCustomerCare.kt:59)");
            }
            float f11 = 16;
            o4.m mVar4 = mVar3;
            float f12 = 1;
            o4.m mVarH = n2.p.h(e3.r(mVar3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(f12), ce0.a.j(), b3.g.c(l6.i.j(8)));
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarH2 = x3.h(e3.n(companion3, l6.i.j(f11)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), companion.l(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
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
            o4.m mVarA = u3Var.a(companion3, 1.0f, false);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA);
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            int i15 = i13;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_customer_care_title, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.order_confirmation_customer_care_subtitle, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ.y();
            o4.m mVarR = x3.r(e3.r(companion3, l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null), l6.i.j(64));
            z4.c cVarC = s5.d.c(2131165530, interfaceC3901qJ, 6);
            long jH = v4.r1.INSTANCE.h();
            int i16 = z4.c.f91912g;
            C3559x2.e(cVarC, "employee image", mVarR, jH, interfaceC3901qJ, i16 | 3504, 0);
            interfaceC3901qJ.y();
            C3353j2.h(e3.p(companion3, l6.i.j(f11), 0.0f, 2, null), l6.i.j(f12), ce0.a.j(), interfaceC3901qJ, 438, 0);
            boolean z11 = (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: kb0.q
                    @Override // z30.a
                    public final Object invoke() {
                        return u.g(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarH3 = x3.h(e3.o(ee0.l0.l(companion3, (z30.a) objE), l6.i.j(f11), l6.i.j(f11)), 0.0f, 1, null);
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion4.a()) {
                objE2 = new z30.l() { // from class: kb0.r
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return u.h((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarD = u5.w.d(mVarH3, false, (z30.l) objE2, 1, null);
            InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.h(), companion.i(), interfaceC3901qJ, 54);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarD);
            z30.a<n5.g> aVarB4 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0B2, companion2.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion2.c());
            C3970z5.g(interfaceC3901qC4, companion2.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
            o4.m mVarE5 = t3.e(u3Var, companion3, 1.0f, false, 2, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.go_to_customer_care, interfaceC3901qJ, 6), mVarE5, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            o4.m mVarR2 = x3.r(companion3, l6.i.j(f11));
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion4.a()) {
                objE3 = new z30.l() { // from class: kb0.s
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return u.i((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right, interfaceC3901qJ, 6), "", u5.w.a(mVarR2, (z30.l) objE3), ce0.a.B(), interfaceC3901qJ, i16 | 3120, 0);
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
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.j(mVar2, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.s(clearAndSetSemantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r45, x5.TextStyle r46, final z30.a<l30.j0> r47, kotlin.InterfaceC3901q r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.u.k(o4.m, x5.b4, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, TextStyle textStyle, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, textStyle, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
