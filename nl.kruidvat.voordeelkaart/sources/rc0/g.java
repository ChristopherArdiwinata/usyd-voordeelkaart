package rc0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import ib0.MarketplaceSellerInfoUiModel;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3423nc;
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
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import x5.TextStyle;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: MarketplaceSellerInfoSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lib0/l;", "marketplaceInfo", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "i", "(Lib0/l;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "g", "(Lo4/m;Lib0/l;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final void g(m mVar, final MarketplaceSellerInfoUiModel marketplaceInfo, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        m.Companion companion;
        int i14;
        int i15;
        int i16;
        InterfaceC3901q interfaceC3901q3;
        m.Companion companion2;
        s.i(marketplaceInfo, "marketplaceInfo");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-561278642);
        int i17 = i12 & 1;
        if (i17 != 0) {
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
            i13 |= interfaceC3901qJ.G(marketplaceInfo) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        int i18 = i13;
        if (interfaceC3901qJ.q((i18 & 147) != 146, i18 & 1)) {
            m mVar4 = i17 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-561278642, i18, -1, "nl.kruidvat.customer.app.ui.marketplace.MarketplaceSellerInfoComposable (MarketplaceSellerInfoSheet.kt:58)");
            }
            m mVar5 = mVar4;
            float f11 = 16;
            m mVarR = e3.r(x3.h(v2.i(mVar4, v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null), 0.0f, 1, null), i.j(f11), 0.0f, i.j(f11), 0.0f, 10, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarR);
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
            m.Companion companion4 = m.INSTANCE;
            float f12 = 50;
            C3126q1.b(marketplaceInfo.getLogo(), x3.a(companion4, i.j(f12), i.j(f12)), null, null, null, null, null, interfaceC3901qJ, 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            String name = marketplaceInfo.getName();
            if (name == null) {
                interfaceC3901qJ.Y(65673351);
                interfaceC3901qJ.R();
                i15 = 16;
                i14 = i18;
                companion = companion4;
            } else {
                interfaceC3901qJ.Y(65673352);
                companion = companion4;
                i14 = i18;
                i15 = 16;
                C3423nc.o(name, e3.r(companion4, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
                interfaceC3901qJ = interfaceC3901qJ;
                j0 j0Var2 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            String registrationDate = marketplaceInfo.getRegistrationDate();
            if (registrationDate == null) {
                interfaceC3901qJ.Y(66118883);
                interfaceC3901qJ.R();
                i16 = 6;
            } else {
                interfaceC3901qJ.Y(66118884);
                InterfaceC3901q interfaceC3901q4 = interfaceC3901qJ;
                i16 = 6;
                C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.shop_info_registration_label, new Object[]{registrationDate}, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(i15), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q4, 0, 0, 131070);
                interfaceC3901qJ = interfaceC3901q4;
                j0 j0Var3 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            Integer ordersCount = marketplaceInfo.getOrdersCount();
            if (ordersCount == null) {
                interfaceC3901qJ.Y(66563144);
            } else {
                interfaceC3901qJ.Y(66563145);
                InterfaceC3901q interfaceC3901q5 = interfaceC3901qJ;
                C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.shop_info_sold_products, new Object[]{Integer.valueOf(ordersCount.intValue())}, interfaceC3901qJ, i16), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(i15), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q5, 0, 0, 131070);
                interfaceC3901qJ = interfaceC3901q5;
                j0 j0Var4 = j0.f45804a;
            }
            interfaceC3901qJ.R();
            String str = marketplaceInfo.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_DESCRIPTION java.lang.String();
            if (str == null) {
                interfaceC3901qJ.Y(67015620);
            } else {
                interfaceC3901qJ.Y(67015621);
                m mVarR2 = e3.r(companion, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null);
                InterfaceC3901q interfaceC3901q6 = interfaceC3901qJ;
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop_info_description_label, interfaceC3901qJ, i16), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i15), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q6, 48, 0, 131068);
                C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i15), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q6, 0, 0, 131070);
                interfaceC3901qJ = interfaceC3901q6;
                j0 j0Var5 = j0.f45804a;
            }
            interfaceC3901qJ.R();
            String deliveryInformation = marketplaceInfo.getDeliveryInformation();
            if (deliveryInformation == null) {
                interfaceC3901qJ.Y(67850667);
            } else {
                interfaceC3901qJ.Y(67850668);
                String deliveryInfoLabel = marketplaceInfo.getDeliveryInfoLabel();
                if (deliveryInfoLabel == null) {
                    interfaceC3901qJ.Y(-173344292);
                    interfaceC3901qJ.R();
                    interfaceC3901q3 = interfaceC3901qJ;
                } else {
                    interfaceC3901qJ.Y(-173344291);
                    interfaceC3901q3 = interfaceC3901qJ;
                    C3423nc.o(deliveryInfoLabel, e3.r(companion, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i15), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q3, 48, 0, 131068);
                    j0 j0Var6 = j0.f45804a;
                    interfaceC3901q3.R();
                }
                C3423nc.o(deliveryInformation, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i15), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q3, 0, 0, 131070);
                interfaceC3901qJ = interfaceC3901q3;
                j0 j0Var7 = j0.f45804a;
            }
            interfaceC3901qJ.R();
            String returnPolicyLabel = marketplaceInfo.getReturnPolicyLabel();
            if (returnPolicyLabel == null) {
                interfaceC3901qJ.Y(68739003);
                interfaceC3901qJ.R();
                companion2 = companion;
            } else {
                interfaceC3901qJ.Y(68739004);
                InterfaceC3901q interfaceC3901q7 = interfaceC3901qJ;
                companion2 = companion;
                C3423nc.o(returnPolicyLabel, e3.r(companion, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i15), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q7, 48, 0, 131068);
                interfaceC3901qJ = interfaceC3901q7;
                String returnPolicy = marketplaceInfo.getReturnPolicy();
                if (returnPolicy == null) {
                    interfaceC3901qJ.Y(-1776955829);
                } else {
                    interfaceC3901qJ.Y(-1776955828);
                    C3423nc.o(returnPolicy, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(i15), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
                    interfaceC3901qJ = interfaceC3901qJ;
                    j0 j0Var8 = j0.f45804a;
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.R();
            }
            InterfaceC3901q interfaceC3901q8 = interfaceC3901qJ;
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.tooltip_action, interfaceC3901qJ, i16), new TextStyle(ce0.a.s(), x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), e3.p(x3.h(companion2, 0.0f, 1, null), 0.0f, i.j(f11), 1, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onDismiss, interfaceC3901q8, 200064, 0, (i14 << 3) & 7168, 8388560);
            interfaceC3901q2 = interfaceC3901q8;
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
            interfaceC3878m4M.a(new p() { // from class: rc0.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.h(mVar3, marketplaceInfo, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(m mVar, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, marketplaceSellerInfoUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void i(final MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3878m4 interfaceC3878m4M;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1422143747);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(marketplaceSellerInfoUiModel) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1422143747, i12, -1, "nl.kruidvat.customer.app.ui.marketplace.MarketplaceSellerInfoSheet (MarketplaceSellerInfoSheet.kt:35)");
            }
            if (marketplaceSellerInfoUiModel == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new p() { // from class: rc0.a
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return g.j(marketplaceSellerInfoUiModel, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: rc0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return g.k(onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE, null, null, null, null, h4.m.e(480809205, true, new r() { // from class: rc0.c
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return g.l(marketplaceSellerInfoUiModel, (m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 0, 0, 6, 1015807);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            pVar = new p() { // from class: rc0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.n(marketplaceSellerInfoUiModel, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i(marketplaceSellerInfoUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(480809205, i12, -1, "nl.kruidvat.customer.app.ui.marketplace.MarketplaceSellerInfoSheet.<anonymous> (MarketplaceSellerInfoSheet.kt:43)");
            }
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: rc0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return g.m(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            g(modifier, marketplaceSellerInfoUiModel, (z30.a) objE, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i(marketplaceSellerInfoUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
