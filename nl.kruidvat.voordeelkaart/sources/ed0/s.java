package ed0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i6.j;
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
import o4.m;
import x5.TextStyle;

/* JADX INFO: compiled from: NoOrdersComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lo4/m;", "modifier", "Ll30/j0;", "i", "(Lo4/m;Lz3/q;II)V", "f", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {
    public static final void f(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1731455074);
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
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1731455074, i13, -1, "nl.kruidvat.customer.app.ui.orders.NoOfflinePurchaseComposable (NoOrdersComposable.kt:74)");
            }
            o4.m mVarN = t2.e3.n(t2.x3.f(mVar3, 0.0f, 1, null), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.e(), o4.e.INSTANCE.g(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_no_offline_purchase, interfaceC3901qJ, 6), "no purchase icon", null, v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarR = t2.e3.r(companion2, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ed0.q
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s.g((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarD = u5.w.d(mVarR, false, (z30.l) objE, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.no_orders_offline_title, interfaceC3901qJ, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion3 = i6.j.INSTANCE;
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar4 = mVar3;
            C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 0, 0, 131068);
            o4.m mVarR2 = t2.e3.r(companion2, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.no_orders_offline_subtitle, interfaceC3901q2, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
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
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.h(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void i(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-603433200);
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
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-603433200, i13, -1, "nl.kruidvat.customer.app.ui.orders.NoOnlinePurchaseComposable (NoOrdersComposable.kt:27)");
            }
            o4.m mVarN = t2.e3.n(t2.x3.f(mVar3, 0.0f, 1, null), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.e(), o4.e.INSTANCE.g(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new z30.l() { // from class: ed0.n
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s.j((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVar4 = mVar3;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_no_online_purchase, interfaceC3901qJ, 6), "no purchase icon", u5.w.a(companion2, (z30.l) objE), v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 0);
            o4.m mVarR = t2.e3.r(companion2, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion3.a()) {
                objE2 = new z30.l() { // from class: ed0.o
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s.k((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarD = u5.w.d(mVarR, false, (z30.l) objE2, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.no_orders_online_title, interfaceC3901qJ, 6);
            long jG = l6.x.g(21);
            long jG2 = l6.x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion4 = i6.j.INSTANCE;
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 0, 0, 131068);
            o4.m mVarR2 = t2.e3.r(companion2, 0.0f, l6.i.j((float) 0.5d), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.no_orders_online_subtitle, interfaceC3901q2, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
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
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.p
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.l(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
