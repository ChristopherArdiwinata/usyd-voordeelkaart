package fd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import hd0.PaymentModeUiModel;
import java.util.Iterator;
import java.util.List;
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
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: PaymentModeComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001ao\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lo4/m;", "modifier", "Lhd0/d;", "paymentModeUiModel", "Lcom/ovolab/asw/consumer2/network/model/Price;", "appliedGiftCardsAmount", "", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;", "appliedGiftCards", "Lkotlin/Function0;", "Ll30/j0;", "onSelect", "onGiftCardMethodSelect", "Lkotlin/Function1;", "onDeleteGiftCard", "m", "(Lo4/m;Lhd0/d;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Lz30/a;Lz30/a;Lz30/l;Lz3/q;II)V", "", "paymentModeName", "", "icons", "j", "(Lo4/m;Ljava/lang/String;Ljava/util/List;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {
    public static final void j(o4.m mVar, final String str, final List<Integer> icons, final z30.a<l30.j0> onGiftCardMethodSelect, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        o4.m mVar4;
        float f11;
        kotlin.jvm.internal.s.i(icons, "icons");
        kotlin.jvm.internal.s.i(onGiftCardMethodSelect, "onGiftCardMethodSelect");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1088640309);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(icons) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onGiftCardMethodSelect) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar5 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1088640309, i13, -1, "nl.kruidvat.customer.app.ui.payment.GiftCardMethodSelectComposable (PaymentModeComposable.kt:270)");
            }
            float f12 = 8;
            o4.m mVarA = s4.f.a(n2.p.h(mVar5, k00.a.g(1, interfaceC3901qJ, 6), ce0.a.j(), b3.g.c(l6.i.j(f12))), b3.g.c(l6.i.j(f12)));
            boolean z11 = (i13 & 7168) == 2048;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fd0.s0
                    @Override // z30.a
                    public final Object invoke() {
                        return u0.k(onGiftCardMethodSelect);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarA, (z30.a) objE);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f13 = 16;
            o4.m mVarH = x3.h(e3.n(companion3, l6.i.j(f13)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), companion.i(), interfaceC3901qJ, 48);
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
            u3 u3Var = u3.f70811a;
            if (str == null) {
                interfaceC3901qJ.Y(1537236574);
                interfaceC3901qJ.R();
                mVar4 = mVar5;
                f11 = f13;
            } else {
                interfaceC3901qJ.Y(1537236575);
                mVar4 = mVar5;
                f11 = f13;
                C3423nc.o(str, t3.e(u3Var, companion3, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 24960, 110588);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.Y(-1612961836);
            Iterator<T> it = icons.iterator();
            while (it.hasNext()) {
                C3559x2.e(s5.d.c(((Number) it.next()).intValue(), interfaceC3901qJ, 0), "icon", x3.i(e3.r(o4.m.INSTANCE, 0.0f, 0.0f, l6.i.j(f11), 0.0f, 11, null), l6.i.j(24)), v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            }
            interfaceC3901qJ.R();
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901qJ, 6), "icon", x3.r(o4.m.INSTANCE, l6.i.j(f11)), ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: fd0.t0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u0.l(mVar3, str, icons, onGiftCardMethodSelect, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, String str, List list, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(mVar, str, list, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(o4.m r102, final hd0.PaymentModeUiModel r103, com.ovolab.asw.consumer2.network.model.Price r104, java.util.List<com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction> r105, final z30.a<l30.j0> r106, final z30.a<l30.j0> r107, final z30.l<? super com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction, l30.j0> r108, kotlin.InterfaceC3901q r109, final int r110, final int r111) {
        /*
            Method dump skipped, instruction units count: 2496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.u0.m(o4.m, hd0.d, com.ovolab.asw.consumer2.network.model.Price, java.util.List, z30.a, z30.a, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.l lVar, GiftCardTransaction giftCardTransaction) {
        lVar.invoke(giftCardTransaction);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(PaymentModeUiModel paymentModeUiModel, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.c());
        u5.g0.q0(semantics, paymentModeUiModel.getIsSelected());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.s(clearAndSetSemantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(o4.m mVar, PaymentModeUiModel paymentModeUiModel, Price price, List list, z30.a aVar, z30.a aVar2, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m(mVar, paymentModeUiModel, price, list, aVar, aVar2, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
