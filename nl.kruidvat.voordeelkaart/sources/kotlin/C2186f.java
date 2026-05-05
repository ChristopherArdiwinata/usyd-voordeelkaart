package kotlin;

import b6.FontWeight;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import ee0.l0;
import kotlin.C3047i2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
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
import kotlin.qf;
import l30.j0;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: gd0.f, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: RightOfWithdrawalComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b²\u0006\u000e\u0010\u0007\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lkotlin/Function1;", "", "Ll30/j0;", "onClickLink", "f", "(Lz30/l;Lz3/q;I)V", "", "showInfoModal", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2186f {
    public static final void f(final l<? super String, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final InterfaceC3848i2 interfaceC3848i2;
        final l<? super String, j0> onClickLink = lVar;
        s.i(onClickLink, "onClickLink");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1100261285);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.G(onClickLink) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1100261285, i12, -1, "nl.kruidvat.customer.app.ui.payment.composable.PaymentRightOfWithdrawalComposable (RightOfWithdrawalComposable.kt:39)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            m.Companion companion2 = m.INSTANCE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new a() { // from class: gd0.a
                    @Override // z30.a
                    public final Object invoke() {
                        return C2186f.i(interfaceC3848i22);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            m mVarP = e3.p(l0.l(companion2, (a) objE2), 0.0f, i.j(8), 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(j.f70622a.j(), e.INSTANCE.i(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarP);
            g.Companion companion3 = g.INSTANCE;
            a<g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            m mVarR = e3.r(companion2, 0.0f, 0.0f, i.j(4), i.j(2), 3, null);
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.payment_right_of_withdrawal, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.f(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
            interfaceC3901qJ = interfaceC3901qJ;
            C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info, interfaceC3901qJ, 6), f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_more_info, interfaceC3901qJ, 6), x3.r(companion2, i.j(20)), ce0.a.D(), interfaceC3901qJ, z4.c.f91912g | 3456, 0);
            if (g(interfaceC3848i22)) {
                interfaceC3901qJ.Y(-1314752393);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    interfaceC3848i2 = interfaceC3848i22;
                    objE3 = new a() { // from class: gd0.b
                        @Override // z30.a
                        public final Object invoke() {
                            return C2186f.j(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                } else {
                    interfaceC3848i2 = interfaceC3848i22;
                }
                onClickLink = lVar;
                a9.p(companion2, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (a) objE3, null, null, null, null, h4.m.e(-6399922, true, new r() { // from class: gd0.c
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return C2186f.k(lVar, interfaceC3848i2, (m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 6, 196608, 6, 1015806);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                onClickLink = lVar;
                interfaceC3901qJ.Y(-1317522367);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: gd0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2186f.m(onClickLink, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean g(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void h(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(InterfaceC3848i2 interfaceC3848i2) {
        h(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(InterfaceC3848i2 interfaceC3848i2) {
        h(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(l lVar, final InterfaceC3848i2 interfaceC3848i2, m unused$var$, a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(unused$var$, "$unused$var$");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-6399922, i11, -1, "nl.kruidvat.customer.app.ui.payment.composable.PaymentRightOfWithdrawalComposable.<anonymous>.<anonymous> (RightOfWithdrawalComposable.kt:75)");
            }
            m.Companion companion = m.INSTANCE;
            float f11 = 24;
            m mVarR = e3.r(e3.p(companion, i.j(16), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, i.j(f11), 7, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.r(i.j(f11)), e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarR);
            g.Companion companion2 = g.INSTANCE;
            a<g> aVarB = companion2.b();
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
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.payment_right_of_withdrawal_modal_title, interfaceC3901q, 6), companion, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.f(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            qf.e(f.b(nl.kruidvat.voordeelkaart.R.string.payment_right_of_withdrawal_modal_description, interfaceC3901q, 6), new TextStyle(ce0.a.u0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646104, null), companion, lVar, interfaceC3901q, 384, 0);
            m mVarH = x3.h(companion, 0.0f, 1, null);
            String strB = f.b(nl.kruidvat.voordeelkaart.R.string.close, interfaceC3901q, 6);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: gd0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return C2186f.l(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3047i2.b(strB, mVarH, null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, (a) objE, interfaceC3901q, 48, 6, 1020);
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
    public static final j0 l(InterfaceC3848i2 interfaceC3848i2) {
        h(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        f(lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
