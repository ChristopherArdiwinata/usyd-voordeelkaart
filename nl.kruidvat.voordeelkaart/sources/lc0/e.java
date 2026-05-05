package lc0;

import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C1851m0;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;

/* JADX INFO: compiled from: GandalfHomeContent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a½\u0001\u0010\u0018\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "activity", "Le9/m0;", "navController", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lnl/kruidvat/customer/app/ui/home/d;", "homeViewModel", "Lpc0/z0;", "mainViewModel", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpenLoyaltyCard", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductAddedToCart", "onPromotionUrlOpen", "Lkotlin/Function0;", "onFetchHomePlacements", "onOpenOrderDetails", "La70/c;", "Lbz/b;", "communicationMessages", "onPromoBannerLinkClicked", "c", "(Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Le9/m0;Lnl/kruidvat/customer/app/core/c;Lnl/kruidvat/customer/app/ui/home/d;Lpc0/z0;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;La70/c;Lz30/l;Lz3/q;III)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final void c(final MainTabActivity mainTabActivity, final C1851m0 navController, final nl.kruidvat.customer.app.core.c urlManager, final nl.kruidvat.customer.app.ui.home.d homeViewModel, final pc0.z0 mainViewModel, final z30.l<? super String, l30.j0> onOpenLoyaltyCard, final z30.l<? super Product, l30.j0> onProductAddedToCart, final z30.l<? super String, l30.j0> onPromotionUrlOpen, final z30.a<l30.j0> onFetchHomePlacements, final z30.l<? super String, l30.j0> onOpenOrderDetails, a70.c<GandalfUICMessage> cVar, z30.l<? super String, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        MainTabActivity mainTabActivity2;
        int i14;
        int i15;
        int i16;
        final a70.c<GandalfUICMessage> cVar2;
        InterfaceC3901q interfaceC3901q2;
        final z30.l<? super String, l30.j0> lVar2;
        z30.l<? super String, l30.j0> lVar3;
        kotlin.jvm.internal.s.i(navController, "navController");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        kotlin.jvm.internal.s.i(homeViewModel, "homeViewModel");
        kotlin.jvm.internal.s.i(mainViewModel, "mainViewModel");
        kotlin.jvm.internal.s.i(onOpenLoyaltyCard, "onOpenLoyaltyCard");
        kotlin.jvm.internal.s.i(onProductAddedToCart, "onProductAddedToCart");
        kotlin.jvm.internal.s.i(onPromotionUrlOpen, "onPromotionUrlOpen");
        kotlin.jvm.internal.s.i(onFetchHomePlacements, "onFetchHomePlacements");
        kotlin.jvm.internal.s.i(onOpenOrderDetails, "onOpenOrderDetails");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1094534772);
        if ((i11 & 6) == 0) {
            mainTabActivity2 = mainTabActivity;
            i14 = i11 | (interfaceC3901qJ.G(mainTabActivity2) ? 4 : 2);
        } else {
            mainTabActivity2 = mainTabActivity;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(navController) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(urlManager) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= interfaceC3901qJ.G(homeViewModel) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.G(mainViewModel) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenLoyaltyCard) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onProductAddedToCart) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onPromotionUrlOpen) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onFetchHomePlacements) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenOrderDetails) ? 536870912 : 268435456;
        }
        int i17 = i14;
        int i18 = i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i18 != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i15 = i12 | ((i12 & 8) == 0 ? interfaceC3901qJ.X(cVar) : interfaceC3901qJ.G(cVar) ? 4 : 2);
        } else {
            i15 = i12;
        }
        int i19 = i13 & 2048;
        if (i19 != 0) {
            i15 |= 48;
            i16 = i19;
        } else if ((i12 & 48) == 0) {
            i16 = i19;
            i15 |= interfaceC3901qJ.G(lVar) ? 32 : 16;
        } else {
            i16 = i19;
        }
        int i21 = i15;
        if (interfaceC3901qJ.q(((i17 & 306783379) == 306783378 && (i21 & 19) == 18) ? false : true, i17 & 1)) {
            a70.c<GandalfUICMessage> cVarA = i18 != 0 ? a70.a.a() : cVar;
            if (i16 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: lc0.c
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return e.d((String) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                lVar3 = (z30.l) objE;
            } else {
                lVar3 = lVar;
            }
            if (C3804c0.m()) {
                C3804c0.q(1094534772, i17, i21, "nl.kruidvat.customer.app.ui.gandalf.GandalfHomeContent (GandalfHomeContent.kt:53)");
            }
            nl.kruidvat.customer.app.ui.home.c.L(mainTabActivity2, navController, urlManager, homeViewModel, mainViewModel, onOpenLoyaltyCard, onProductAddedToCart, onPromotionUrlOpen, onFetchHomePlacements, onOpenOrderDetails, cVarA, lVar3, interfaceC3901qJ, 2147483646 & i17, (i21 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | GandalfUICMessage.f11447i | (i21 & 14), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q2 = interfaceC3901qJ;
            lVar2 = lVar3;
            cVar2 = cVarA;
        } else {
            interfaceC3901qJ.N();
            cVar2 = cVar;
            interfaceC3901q2 = interfaceC3901qJ;
            lVar2 = lVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: lc0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.e(mainTabActivity, navController, urlManager, homeViewModel, mainViewModel, onOpenLoyaltyCard, onProductAddedToCart, onPromotionUrlOpen, onFetchHomePlacements, onOpenOrderDetails, cVar2, lVar2, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(MainTabActivity mainTabActivity, C1851m0 c1851m0, nl.kruidvat.customer.app.core.c cVar, nl.kruidvat.customer.app.ui.home.d dVar, pc0.z0 z0Var, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar, z30.l lVar4, a70.c cVar2, z30.l lVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        c(mainTabActivity, c1851m0, cVar, dVar, z0Var, lVar, lVar2, lVar3, aVar, lVar4, cVar2, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }
}
