package ed0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentMode;
import kotlin.C3126q1;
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
import n5.g;
import nl.kruidvat.customer.app.core.KVUtils;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: OrderDetailsPaymentModeComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;", "paymentMode", "Ll30/j0;", "c", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s1 {
    public static final void c(o4.m mVar, final PaymentMode paymentMode, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(paymentMode, "paymentMode");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1219291042);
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
            i13 |= interfaceC3901qJ.G(paymentMode) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1219291042, i13, -1, "nl.kruidvat.customer.app.ui.orders.OrderDetailsPaymentModeComposable (OrderDetailsPaymentModeComposable.kt:28)");
            }
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ed0.q1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s1.d((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarD = u5.w.d(companion3, false, (z30.l) objE, 1, null);
            o4.m mVar4 = mVar3;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.payment_mode_title, interfaceC3901qJ, 6), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            String name = paymentMode.getName();
            if (name == null) {
                interfaceC3901qJ.Y(-1540166898);
                interfaceC3901qJ.R();
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-1540166897);
                o4.m mVarH = t2.x3.h(t2.e3.r(companion3, 0.0f, l6.i.j(10), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.r(l6.i.j(8)), companion.l(), interfaceC3901qJ, 6);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH);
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
                t2.u3 u3Var = t2.u3.f70811a;
                C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.payment_mode_subtitle, new Object[]{name}, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
                ImageResource logo = paymentMode.getLogo();
                String url = logo != null ? logo.getUrl() : null;
                if (url == null) {
                    interfaceC3901qJ.Y(-220911973);
                    interfaceC3901qJ.R();
                    interfaceC3901q2 = interfaceC3901qJ;
                } else {
                    interfaceC3901qJ.Y(-220911972);
                    Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
                    o4.m mVarI = t2.x3.i(companion3, l6.i.j(24));
                    C3126q1.b(KVUtils.b(context, url), mVarI, null, null, InterfaceC2414l.INSTANCE.c(), "payment mode icon + " + paymentMode.getName(), null, interfaceC3901qJ, 24624, 76);
                    interfaceC3901q2 = interfaceC3901qJ;
                    l30.j0 j0Var2 = l30.j0.f45804a;
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.y();
                l30.j0 j0Var3 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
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
            interfaceC3878m4M.a(new z30.p() { // from class: ed0.r1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s1.e(mVar2, paymentMode, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, PaymentMode paymentMode, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, paymentMode, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
