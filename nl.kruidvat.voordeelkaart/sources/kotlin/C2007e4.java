package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import java.util.Iterator;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.l;
import z30.a;

/* JADX INFO: renamed from: fb0.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartPriceDetailComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aá\u0001\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010\u001f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Ll6/i;", "internalPadding", "", "productsNumber", "", "subTotal", "totalPriceWithTaxes", "amountToPay", "discountValue", "", "isDigitalCart", "deliveryMode", "", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "appliedPromotions", "Lib0/p;", "taxes", "freeDeliveryThresholdReached", "payWithPoints", "totalGiftcardsAmount", "Lcom/ovolab/asw/consumer2/network/model/Price;", "deliveryCost", "isCart", "Lkotlin/Function0;", "Ll30/j0;", "onProductsOverview", "onDiscountsOverview", "l", "(Lo4/m;Ll6/i;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;ZLz30/a;Lz30/a;Lz3/q;III)V", "showDiscountsList", "showFinalDivider", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2007e4 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(m mVar, i iVar, int i11, String str, String str2, String str3, String str4, boolean z11, String str5, List list, List list2, boolean z12, String str6, String str7, Price price, boolean z13, a aVar, a aVar2, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        l(mVar, iVar, i11, str, str2, str3, str4, z11, str5, list, list2, z12, str6, str7, price, z13, aVar, aVar2, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0c8d  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0c9d  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0e68  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x1002  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x1091  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x10a3  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x1167  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x119d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x11a9  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x11ad  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x1383  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x138f  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x1393  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x141a  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x14e9  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x17ef  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x1802  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x184f  */
    /* JADX WARN: Removed duplicated region for block: B:533:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r136, l6.i r137, final int r138, final java.lang.String r139, final java.lang.String r140, final java.lang.String r141, java.lang.String r142, boolean r143, java.lang.String r144, final java.util.List<com.ovolab.asw.consumer2.network.model.cart.CartPromotion> r145, java.util.List<ib0.TaxUiModel> r146, boolean r147, java.lang.String r148, java.lang.String r149, com.ovolab.asw.consumer2.network.model.Price r150, boolean r151, z30.a<l30.j0> r152, z30.a<l30.j0> r153, kotlin.InterfaceC3901q r154, final int r155, final int r156, final int r157) {
        /*
            Method dump skipped, instruction units count: 6253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2007e4.l(o4.m, l6.i, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.util.List, java.util.List, boolean, java.lang.String, java.lang.String, com.ovolab.asw.consumer2.network.model.Price, boolean, z30.a, z30.a, z3.q, int, int, int):void");
    }

    private static final boolean m(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void n(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean o(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void p(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 0.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 5.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, l.INSTANCE.a());
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (aVar == null) {
            n(interfaceC3848i2, !m(interfaceC3848i2));
        } else {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(List list, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(1126159545, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartPriceDetailComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartPriceDetailComposable.kt:273)");
        }
        float f11 = 16;
        m mVarR = e3.r(x3.h(m.INSTANCE, 0.0f, 1, null), i.j(f11), 0.0f, 0.0f, 0.0f, 14, null);
        InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901q, 0);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        m mVarE = k.e(interfaceC3901q, mVarR);
        g.Companion companion = g.INSTANCE;
        a<g> aVarB = companion.b();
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
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
        C3970z5.g(interfaceC3901qC, companion.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion.e());
        t2.j0 j0Var = t2.j0.f70646a;
        interfaceC3901q.Y(484324035);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2071m4.b(x3.h(e3.r(m.INSTANCE, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null), (CartPromotion) it.next(), null, false, interfaceC3901q, 6, 12);
        }
        interfaceC3901q.R();
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 2.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 3.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 4.0f);
        return j0.f45804a;
    }
}
