package kotlin;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3007e2;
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
import kotlin.a9;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z4.c;

/* JADX INFO: renamed from: fb0.s3, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CartOutOfStockPopup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "e", "(Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "h", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Function0 {
    public static final void e(final a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1281459865);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(onDismiss) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1281459865, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartOutOfStockPopup (CartOutOfStockPopup.kt:43)");
            }
            boolean z11 = (i12 & 14) == 4;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: fb0.q3
                    @Override // z30.a
                    public final Object invoke() {
                        return Function0.f(onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (a) objE, null, null, null, null, C2176z6.f29612a.c(), interfaceC3901q2, 0, 0, 6, 1015807);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: fb0.r3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.g(onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final void h(m mVar, a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final a<j0> onDismiss = aVar;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(398667931);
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
            i13 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 19) != 18, i15 & 1)) {
            m mVar3 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(398667931, i15, -1, "nl.kruidvat.customer.app.ui.cart.OutOfStockComposable (CartOutOfStockPopup.kt:61)");
            }
            m mVar4 = mVar3;
            float f11 = 16;
            m mVarR = e3.r(x3.h(v2.i(mVar3, v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null), 0.0f, 1, null), i.j(f11), 0.0f, i.j(f11), 0.0f, 10, null);
            j.m mVarK = j.f70622a.k();
            e.Companion companion = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarR);
            g.Companion companion2 = g.INSTANCE;
            a<g> aVarB = companion2.b();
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
            m.Companion companion3 = m.INSTANCE;
            C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_warning_24, interfaceC3901qJ, 6), "warning icon", j0Var.c(x3.r(companion3, i.j(84)), companion.k()), ce0.a.R(), interfaceC3901qJ, c.f91912g | 3120, 0);
            m mVarR2 = e3.r(companion3, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: fb0.o3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Function0.i((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            m mVarD = w.d(mVarR2, false, (l) objE, 1, null);
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.cart_oos_title, interfaceC3901qJ, 6), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            m mVarR3 = e3.r(companion3, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null);
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.cart_oos_subtitle, interfaceC3901qJ, 6), mVarR3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            C3007e2.h(f.b(nl.kruidvat.voordeelkaart.R.string.tooltip_action, interfaceC3901qJ, 6), new TextStyle(ce0.a.s(), x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.p(x3.h(companion3, 0.0f, 1, null), 0.0f, i.j(24), 1, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901qJ, 200064, 0, (i15 << 6) & 7168, 8388560);
            onDismiss = aVar;
            interfaceC3901q2 = interfaceC3901qJ;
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
            interfaceC3878m4M.a(new p() { // from class: fb0.p3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.j(mVar2, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(m mVar, a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
