package kotlin;

import b6.FontWeight;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import ee0.l0;
import i6.j;
import java.util.List;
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
import u5.g0;
import u5.i0;
import x5.SpanStyle;
import x5.TextStyle;
import z30.a;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: OnlineCartSummaryComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aµ\u0002\u0010&\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001f\u001a\u00020\u00142\b\b\u0002\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\u00142\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0007¢\u0006\u0004\b&\u0010'\u001ai\u00102\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010.\u001a\u00020\u00142\b\b\u0002\u0010/\u001a\u00020\u00142\b\b\u0002\u00100\u001a\u00020\u00142\b\b\u0002\u00101\u001a\u00020\u0014H\u0007¢\u0006\u0004\b2\u00103\u001a\u000f\u00104\u001a\u00020$H\u0007¢\u0006\u0004\b4\u00105¨\u00067²\u0006\u000e\u00106\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "Lda0/s;", "uspItemsList", "", "productsNumber", "", "subTotal", "totalPriceWithTax", "amountToPay", "deliveryMode", "discountValue", "payWithPointsFormattedValue", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "appliedPromotions", "Lib0/p;", "taxes", "Lib0/j;", "digitalEntries", "", "hasOnlyDigitalProducts", "earnedPoints", "earnedDigitalSavingsStamps", "Lcom/ovolab/asw/consumer2/network/model/loyalty/PromotionLoyaltyPoints;", "digitalSavingsPointsPerCampaign", "spentPoints", "userPoints", "Lcom/ovolab/asw/consumer2/network/model/Price;", "deliveryCost", "freeDeliveryThresholdReached", "isCheckoutButtonEnabled", "isLoggedIn", "isUserMember", "checkoutBlockedText", "Lkotlin/Function0;", "Ll30/j0;", "onGoToCheckout", "n", "(Lo4/m;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;ZZZZLjava/lang/String;Lz30/a;Lz3/q;IIII)V", "text", "points", "Lx5/b4;", "textStyle", "Lx5/g3;", "style", "isEarned", "showSpace", "showDivider", "isFinalDivider", "l", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lx5/b4;Lx5/g3;ZZZZLz3/q;II)V", "t", "(Lz3/q;I)V", "showInfoModal", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        t(interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r65, final java.lang.String r66, final java.lang.String r67, x5.TextStyle r68, x5.SpanStyle r69, boolean r70, boolean r71, boolean r72, boolean r73, kotlin.InterfaceC3901q r74, final int r75, final int r76) {
        /*
            Method dump skipped, instruction units count: 1047
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.k8.l(o4.m, java.lang.String, java.lang.String, x5.b4, x5.g3, boolean, boolean, boolean, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(m mVar, String str, String str2, TextStyle textStyle, SpanStyle spanStyle, boolean z11, boolean z12, boolean z13, boolean z14, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, str, str2, textStyle, spanStyle, z11, z12, z13, z14, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r90, final java.util.List<? extends da0.s> r91, final int r92, final java.lang.String r93, final java.lang.String r94, final java.lang.String r95, java.lang.String r96, java.lang.String r97, java.lang.String r98, final java.util.List<com.ovolab.asw.consumer2.network.model.cart.CartPromotion> r99, java.util.List<ib0.TaxUiModel> r100, java.util.List<ib0.KVOnlineOrderEntryUiModel> r101, boolean r102, java.lang.Integer r103, java.lang.Integer r104, java.util.List<com.ovolab.asw.consumer2.network.model.loyalty.PromotionLoyaltyPoints> r105, java.lang.Integer r106, java.lang.Integer r107, com.ovolab.asw.consumer2.network.model.Price r108, boolean r109, boolean r110, boolean r111, boolean r112, java.lang.String r113, final z30.a<l30.j0> r114, kotlin.InterfaceC3901q r115, final int r116, final int r117, final int r118, final int r119) {
        /*
            Method dump skipped, instruction units count: 2245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.k8.n(o4.m, java.util.List, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, java.util.List, boolean, java.lang.Integer, java.lang.Integer, java.util.List, java.lang.Integer, java.lang.Integer, com.ovolab.asw.consumer2.network.model.Price, boolean, boolean, boolean, boolean, java.lang.String, z30.a, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 20.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 30.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 40.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, 50.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(m mVar, List list, int i11, String str, String str2, String str3, String str4, String str5, String str6, List list2, List list3, List list4, boolean z11, Integer num, Integer num2, List list5, Integer num3, Integer num4, Price price, boolean z12, boolean z13, boolean z14, boolean z15, String str7, a aVar, int i12, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        n(mVar, list, i11, str, str2, str3, str4, str5, str6, list2, list3, list4, z11, num, num2, list5, num3, num4, price, z12, z13, z14, z15, str7, aVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), C3905q3.a(i14), i15);
        return j0.f45804a;
    }

    public static final void t(InterfaceC3901q interfaceC3901q, final int i11) {
        final InterfaceC3848i2 interfaceC3848i2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-441465501);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-441465501, i11, -1, "nl.kruidvat.customer.app.ui.cart.ReturnOldAppliancesComposable (OnlineCartSummaryComposable.kt:268)");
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
                objE2 = new a() { // from class: fb0.g8
                    @Override // z30.a
                    public final Object invoke() {
                        return k8.w(interfaceC3848i22);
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
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.summary_return_old_appliances, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.f(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
            interfaceC3901qJ = interfaceC3901qJ;
            C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info, interfaceC3901qJ, 6), f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_more_info, interfaceC3901qJ, 6), x3.r(companion2, i.j(20)), ce0.a.D(), interfaceC3901qJ, z4.c.f91912g | 3456, 0);
            if (u(interfaceC3848i22)) {
                interfaceC3901qJ.Y(1891753944);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    interfaceC3848i2 = interfaceC3848i22;
                    objE3 = new a() { // from class: fb0.h8
                        @Override // z30.a
                        public final Object invoke() {
                            return k8.x(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                } else {
                    interfaceC3848i2 = interfaceC3848i22;
                }
                a9.p(companion2, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (a) objE3, null, null, null, null, h4.m.e(-1753096820, true, new r() { // from class: fb0.i8
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return k8.y(interfaceC3848i2, (m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 6, 196608, 6, 1015806);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(1881032067);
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
            interfaceC3878m4M.a(new p() { // from class: fb0.j8
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k8.A(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean u(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void v(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(InterfaceC3848i2 interfaceC3848i2) {
        v(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(InterfaceC3848i2 interfaceC3848i2) {
        v(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(final InterfaceC3848i2 interfaceC3848i2, m unused$var$, a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(unused$var$, "$unused$var$");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1753096820, i11, -1, "nl.kruidvat.customer.app.ui.cart.ReturnOldAppliancesComposable.<anonymous>.<anonymous> (OnlineCartSummaryComposable.kt:304)");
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
            String strB = f.b(nl.kruidvat.voordeelkaart.R.string.summary_return_old_appliances_modal_title, interfaceC3901q, 6);
            long jG = x.g(24);
            long jG2 = x.g(20);
            b6.m mVarB = c.b();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion3 = i6.j.INSTANCE;
            C3423nc.o(strB, companion, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, 0L, null, null, null, 0L, null, null, null, companion3.f(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.summary_return_old_appliances_modal_description, interfaceC3901q, 6), companion, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, companion3.f(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            m mVarH = x3.h(companion, 0.0f, 1, null);
            String strB2 = f.b(nl.kruidvat.voordeelkaart.R.string.close, interfaceC3901q, 6);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: fb0.a8
                    @Override // z30.a
                    public final Object invoke() {
                        return k8.z(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3047i2.b(strB2, mVarH, null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, (a) objE, interfaceC3901q, 48, 6, 1020);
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
    public static final j0 z(InterfaceC3848i2 interfaceC3848i2) {
        v(interfaceC3848i2, false);
        return j0.f45804a;
    }
}
