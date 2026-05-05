package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i6.v;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3745h1;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3559x2;
import kotlin.C3735e0;
import kotlin.C3757l1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3764o;
import kotlin.InterfaceC3777u0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import lb0.KVConsignmentUiModel;
import lb0.KVOrderDetailUiModel;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: OrdersRecapComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ae\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Llb0/b;", "consignments", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpenOrderDetails", "onHide", "onOpenCard", "s", "(Lo4/m;Ljava/util/List;Lz30/l;Lz30/l;Lz30/l;Lz3/q;II)V", "", "index", "count", "consignmentUiModel", "Lkotlin/Function0;", "onOpenPickupOrderPage", "n", "(Lo4/m;IILlb0/b;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "Llb0/d;", "pickupOrderPageOrder", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(InterfaceC3848i2 interfaceC3848i2) {
        u(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(InterfaceC3848i2 interfaceC3848i2, z30.l lVar, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1350314740, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.OrdersRecapComponent.<anonymous> (OrdersRecapComponent.kt:141)");
            }
            o4.m mVarF = t2.x3.f(modifier, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            KVOrderDetailUiModel kVOrderDetailUiModelT = t(interfaceC3848i2);
            if (kVOrderDetailUiModelT == null) {
                interfaceC3901q.Y(-252139811);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-252139810);
                kb0.j2.M(n2.j.d(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.c(), null, 2, null), kVOrderDetailUiModelT, KVApp.INSTANCE.get().getUser().e(), false, lVar, interfaceC3901q, 6, 8);
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(o4.m mVar, List list, z30.l lVar, z30.l lVar2, z30.l lVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(mVar, list, lVar, lVar2, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void n(o4.m mVar, final int i11, final int i12, final KVConsignmentUiModel consignmentUiModel, final z30.a<l30.j0> onOpenOrderDetails, final z30.a<l30.j0> onOpenPickupOrderPage, final z30.a<l30.j0> onHide, InterfaceC3901q interfaceC3901q, final int i13, final int i14) {
        o4.m mVar2;
        int i15;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        m.Companion companion;
        boolean z11;
        kb0.k next;
        kotlin.jvm.internal.s.i(consignmentUiModel, "consignmentUiModel");
        kotlin.jvm.internal.s.i(onOpenOrderDetails, "onOpenOrderDetails");
        kotlin.jvm.internal.s.i(onOpenPickupOrderPage, "onOpenPickupOrderPage");
        kotlin.jvm.internal.s.i(onHide, "onHide");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1113333272);
        int i16 = i14 & 1;
        if (i16 != 0) {
            i15 = i13 | 6;
            mVar2 = mVar;
        } else if ((i13 & 6) == 0) {
            mVar2 = mVar;
            i15 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i13;
        } else {
            mVar2 = mVar;
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i15 |= interfaceC3901qJ.d(i12) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i15 |= interfaceC3901qJ.G(consignmentUiModel) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i13 & 24576) == 0) {
            i15 |= interfaceC3901qJ.G(onOpenOrderDetails) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i15 |= interfaceC3901qJ.G(onOpenPickupOrderPage) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i13) == 0) {
            i15 |= interfaceC3901qJ.G(onHide) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i15) != 599186, i15 & 1)) {
            o4.m mVar4 = i16 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1113333272, i15, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.OrderRecapComponent (OrdersRecapComponent.kt:166)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                Iterator<kb0.k> it = kb0.k.c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String code = next.getCode();
                    String orderDeliveryType = consignmentUiModel.getOrderDeliveryType();
                    if (orderDeliveryType == null) {
                        orderDeliveryType = "";
                    }
                    if (kotlin.jvm.internal.s.e(code, orderDeliveryType)) {
                        break;
                    }
                }
                kb0.k kVar = next;
                objE = kVar == null ? kb0.k.PICKUP : kVar;
                interfaceC3901qJ.w(objE);
            }
            kb0.k kVar2 = (kb0.k) objE;
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            float f11 = 16;
            o4.m mVar5 = mVar4;
            o4.m mVarP = t2.e3.p(t2.e3.r(mVar4, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(f11), 0.0f, 2, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarP);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion4 = o4.m.INSTANCE;
            float f12 = 8;
            float f13 = 1;
            int i17 = i15;
            o4.m mVarH = n2.p.h(s4.f.a(t2.x3.h(t2.e3.n(companion4, l6.i.j(f12)), 0.0f, 1, null), b3.g.c(l6.i.j(f12))), l6.i.j(f13), ce0.a.j(), b3.g.c(l6.i.j(f12)));
            boolean z12 = (i17 & 57344) == 16384;
            Object objE2 = interfaceC3901qJ.E();
            if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.f3
                    @Override // z30.a
                    public final Object invoke() {
                        return h3.o(onOpenOrderDetails);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarL = ee0.l0.l(mVarH, (z30.a) objE2);
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion2.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarL);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I2, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            o4.m mVarH2 = t2.x3.h(companion4, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB3 = companion3.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarH3 = t2.x3.h(t2.e3.n(companion4, l6.i.j(f11)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.j(), companion2.i(), interfaceC3901qJ, 48);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarH3);
            z30.a<n5.g> aVarB4 = companion3.b();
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
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion3.c());
            C3970z5.g(interfaceC3901qC4, companion3.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion3.e());
            o4.m mVarA = t2.u3.f70811a.a(t2.x3.h(companion4, 0.0f, 1, null), 1.0f, true);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901qJ.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901qJ, mVarA);
            z30.a<n5.g> aVarB5 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB5);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC5, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion3.f());
            C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion3.c());
            C3970z5.g(interfaceC3901qC5, companion3.a());
            C3970z5.i(interfaceC3901qC5, mVarE5, companion3.e());
            String strF = consignmentUiModel.f(context, kVar2, Integer.valueOf(i11), Integer.valueOf(i12));
            v.Companion companion5 = i6.v.INSTANCE;
            C3423nc.o(strF, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion5.b(), false, 1, 1, null, new TextStyle(ce0.a.J0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901qJ, 0, 221568, 77822);
            C3423nc.o(consignmentUiModel.e(context, kVar2), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, companion5.b(), false, 2, 2, null, consignmentUiModel.o(consignmentUiModel.getConsignment()), interfaceC3901qJ, 0, 221568, 77822);
            InterfaceC3901q interfaceC3901q3 = interfaceC3901qJ;
            interfaceC3901q3.y();
            o4.m mVarR = t2.e3.r(companion4, l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901q3, 6);
            long jB = ce0.a.B();
            int i18 = z4.c.f91912g;
            C3559x2.e(cVarC, "go icon", mVarR, jB, interfaceC3901q3, i18 | 3504, 0);
            interfaceC3901q3.y();
            if (consignmentUiModel.getShowCta()) {
                interfaceC3901q3.Y(1823812505);
                C3353j2.h(ee0.l0.o(t2.x3.h(companion4, 0.0f, 1, null), l6.i.j(f11)), l6.i.j(f13), ce0.a.j(), interfaceC3901q3, 432, 0);
                o4.m mVarH4 = t2.x3.h(companion4, 0.0f, 1, null);
                boolean z13 = (i17 & 458752) == 131072;
                Object objE3 = interfaceC3901q3.E();
                if (z13 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.u2
                        @Override // z30.a
                        public final Object invoke() {
                            return h3.p(onOpenPickupOrderPage);
                        }
                    };
                    interfaceC3901q3.w(objE3);
                }
                o4.m mVarK = de0.q.K(mVarH4, (z30.a) objE3);
                InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(companion2.o(), false);
                int iHashCode6 = Long.hashCode(C3873m.b(interfaceC3901q3, 0));
                InterfaceC3888o0 interfaceC3888o0T6 = interfaceC3901q3.t();
                o4.m mVarE6 = o4.k.e(interfaceC3901q3, mVarK);
                z30.a<n5.g> aVarB6 = companion3.b();
                if (interfaceC3901q3.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q3.J();
                if (interfaceC3901q3.getInserting()) {
                    interfaceC3901q3.M(aVarB6);
                } else {
                    interfaceC3901q3.u();
                }
                InterfaceC3901q interfaceC3901qC6 = C3970z5.c(interfaceC3901q3);
                C3970z5.i(interfaceC3901qC6, interfaceC2455v0I3, companion3.d());
                C3970z5.i(interfaceC3901qC6, interfaceC3888o0T6, companion3.f());
                C3970z5.d(interfaceC3901qC6, Integer.valueOf(iHashCode6), companion3.c());
                C3970z5.g(interfaceC3901qC6, companion3.a());
                C3970z5.i(interfaceC3901qC6, mVarE6, companion3.e());
                companion = companion4;
                o4.m mVarH5 = t2.x3.h(t2.e3.r(companion4, 0.0f, l6.i.j(f12), 0.0f, l6.i.j(f12), 5, null), 0.0f, 1, null);
                z11 = false;
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.open_pickup_order_page, interfaceC3901q3, 6), mVarH5, 0L, null, 0L, null, null, null, 0L, null, i6.j.h(i6.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q3, 48, 0, 130044);
                interfaceC3901q3 = interfaceC3901q3;
                interfaceC3901q3.y();
            } else {
                companion = companion4;
                z11 = false;
                interfaceC3901q3.Y(1814312524);
            }
            interfaceC3901q3.R();
            interfaceC3901q3.y();
            interfaceC3901q3.y();
            o4.m mVarR2 = t2.x3.r(yVar.j(companion, companion2.n()), l6.i.j(24));
            boolean z14 = (i17 & 3670016) == 1048576 ? true : z11;
            Object objE4 = interfaceC3901q3.E();
            if (z14 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.v2
                    @Override // z30.a
                    public final Object invoke() {
                        return h3.q(onHide);
                    }
                };
                interfaceC3901q3.w(objE4);
            }
            C3559x2.e(s5.d.c(2131165510, interfaceC3901q3, 6), null, ee0.l0.l(mVarR2, (z30.a) objE4), ce0.a.C(), interfaceC3901q3, i18 | 3120, 0);
            interfaceC3901q2 = interfaceC3901q3;
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.w2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h3.r(mVar3, i11, i12, consignmentUiModel, onOpenOrderDetails, onOpenPickupOrderPage, onHide, i13, i14, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, int i11, int i12, KVConsignmentUiModel kVConsignmentUiModel, z30.a aVar, z30.a aVar2, z30.a aVar3, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        n(mVar, i11, i12, kVConsignmentUiModel, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i13 | 1), i14);
        return l30.j0.f45804a;
    }

    public static final void s(o4.m mVar, final List<KVConsignmentUiModel> consignments, final z30.l<? super String, l30.j0> onOpenOrderDetails, final z30.l<? super KVConsignmentUiModel, l30.j0> onHide, final z30.l<? super String, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        int i14;
        kotlin.jvm.internal.s.i(consignments, "consignments");
        kotlin.jvm.internal.s.i(onOpenOrderDetails, "onOpenOrderDetails");
        kotlin.jvm.internal.s.i(onHide, "onHide");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1609216033);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.G(consignments) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenOrderDetails) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onHide) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1609216033, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.OrdersRecapComponent (OrdersRecapComponent.kt:73)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            boolean zG = interfaceC3901qJ.G(consignments);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.t2
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(h3.v(consignments));
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            AbstractC3745h1 abstractC3745h1N = C3757l1.n(0, 0.0f, (z30.a) objE2, interfaceC3901qJ, 0, 3);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion4 = o4.m.INSTANCE;
            float f11 = 8;
            o4.m mVar5 = mVar4;
            C3735e0.g(abstractC3745h1N, t2.x3.h(companion4, 0.0f, 1, null), null, InterfaceC3764o.a.f88775a, 0, l6.i.j(f11), null, null, false, false, null, null, null, null, h4.m.e(-1147548264, true, new z30.r() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.x2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return h3.w(consignments, onOpenOrderDetails, onHide, interfaceC3848i2, (InterfaceC3777u0) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 199728, 24576, 16340);
            interfaceC3901qJ = interfaceC3901qJ;
            if (abstractC3745h1N.N() > 1) {
                interfaceC3901qJ.Y(-2069326693);
                float f12 = 16;
                o4.m mVarC = j0Var.c(t2.e3.p(companion4, l6.i.j(f12), 0.0f, 2, null), companion2.g());
                i14 = 54;
                InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.r(l6.i.j(f11)), companion2.i(), interfaceC3901qJ, 54);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarC);
                z30.a<n5.g> aVarB2 = companion3.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                C3970z5.g(interfaceC3901qC2, companion3.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
                t2.u3 u3Var = t2.u3.f70811a;
                interfaceC3901qJ.Y(-904361815);
                int iN = abstractC3745h1N.N();
                int i16 = 0;
                while (i16 < iN) {
                    t2.s.b(n2.j.d(t2.x3.r(s4.f.a(t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), b3.g.f()), l6.i.j(f11)), i16 == abstractC3745h1N.A() ? ce0.a.Q() : ce0.a.j(), null, 2, null), interfaceC3901qJ, 0);
                    i16++;
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.y();
            } else {
                i14 = 54;
                interfaceC3901qJ.Y(-2073860629);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (t(interfaceC3848i2) != null) {
                interfaceC3901qJ.Y(-267960224);
                Object objE3 = interfaceC3901qJ.E();
                InterfaceC3901q.Companion companion5 = InterfaceC3901q.INSTANCE;
                if (objE3 == companion5.a()) {
                    objE3 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.y2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(h3.A((EnumC3523u7) obj));
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE3, interfaceC3901qJ, i14, 0);
                long jC = ce0.a.c();
                Object objE4 = interfaceC3901qJ.E();
                if (objE4 == companion5.a()) {
                    objE4 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.z2
                        @Override // z30.a
                        public final Object invoke() {
                            return h3.B(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                a9.p(null, c3493s7T, null, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE4, null, null, null, null, h4.m.e(1350314740, true, new z30.r() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.a3
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return h3.C(interfaceC3848i2, lVar, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, i14), interfaceC3901qJ, 24576, 196608, 6, 1015789);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-273290271);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.b3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h3.D(mVar3, consignments, onOpenOrderDetails, onHide, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final KVOrderDetailUiModel t(InterfaceC3848i2<KVOrderDetailUiModel> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void u(InterfaceC3848i2<KVOrderDetailUiModel> interfaceC3848i2, KVOrderDetailUiModel kVOrderDetailUiModel) {
        interfaceC3848i2.setValue(kVOrderDetailUiModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(List list, final z30.l lVar, final z30.l lVar2, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3777u0 HorizontalPager, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(-1147548264, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.OrdersRecapComponent.<anonymous>.<anonymous> (OrdersRecapComponent.kt:88)");
        }
        final KVConsignmentUiModel kVConsignmentUiModel = (KVConsignmentUiModel) list.get(i11);
        o4.m mVarH = t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null);
        Integer orderIndex = kVConsignmentUiModel.getOrderIndex();
        if (orderIndex != null) {
            i11 = orderIndex.intValue();
        }
        int i13 = i11;
        int count = kVConsignmentUiModel.getCount();
        boolean zG = interfaceC3901q.G(kVConsignmentUiModel) | interfaceC3901q.X(lVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.c3
                @Override // z30.a
                public final Object invoke() {
                    return h3.x(kVConsignmentUiModel, lVar);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar = (z30.a) objE;
        boolean zG2 = interfaceC3901q.G(kVConsignmentUiModel);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.d3
                @Override // z30.a
                public final Object invoke() {
                    return h3.y(kVConsignmentUiModel, interfaceC3848i2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar2 = (z30.a) objE2;
        boolean zX = interfaceC3901q.X(lVar2) | interfaceC3901q.G(kVConsignmentUiModel);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.e3
                @Override // z30.a
                public final Object invoke() {
                    return h3.z(lVar2, kVConsignmentUiModel);
                }
            };
            interfaceC3901q.w(objE3);
        }
        n(mVarH, i13, count, kVConsignmentUiModel, aVar, aVar2, (z30.a) objE3, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(KVConsignmentUiModel kVConsignmentUiModel, z30.l lVar) {
        String code;
        Order order = kVConsignmentUiModel.getOrder();
        if (order != null && (code = order.getCode()) != null) {
            lVar.invoke(code);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(KVConsignmentUiModel kVConsignmentUiModel, InterfaceC3848i2 interfaceC3848i2) {
        Order order = kVConsignmentUiModel.getOrder();
        u(interfaceC3848i2, order != null ? lb0.e.a(order) : null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(z30.l lVar, KVConsignmentUiModel kVConsignmentUiModel) {
        lVar.invoke(kVConsignmentUiModel);
        return l30.j0.f45804a;
    }
}
