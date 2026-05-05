package lc0;

import android.net.Uri;
import b6.FontWeight;
import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfPageProperty;
import da0.OrderWarning;
import java.util.List;
import kotlin.C1421b;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.eg;
import kotlin.fe;
import kotlin.rg;
import n5.g;
import na0.GandalfUIState;
import nc0.HomeUIState;
import o4.e;
import o4.m;
import t2.j;
import t2.x3;
import vz.GandalfUIMultipleHP;
import x5.TextStyle;

/* JADX INFO: compiled from: GandalfPageScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a×\u0006\u0010K\u001a\u00020\u001c2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001e\b\u0002\u0010#\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020\u001c0 2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0$2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0$2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0$2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0$2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0$2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001c0$2\u0014\b\u0002\u00103\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001c0$2\u0014\b\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001c0$2\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0$2\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u001c0$2\u0018\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0 2\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000e\b\u0002\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0$2\u0014\u0010@\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020\u001c0$2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c0$2\b\b\u0002\u0010C\u001a\u00020B2\u000e\b\u0002\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\b\u0002\u0010F\u001a\u0014\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0 2\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G2\u0014\b\u0002\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0$H\u0007¢\u0006\u0004\bK\u0010L¨\u0006R²\u0006\u000e\u0010M\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010N\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010O\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010Q\u001a\u0004\u0018\u00010P8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Llc0/k3;", "uiState", "Lna0/q;", "gandalfState", "Llc0/b3;", "gandalfPageUseCase", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Llc0/m3;", "loyaltySignUpState", "", "Llb0/b;", "consignments", "Llc0/q3;", "nearestStoreState", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "toolbarColor", "toolbarIconTint", "Ltb0/jh;", "icons", "", "showLogo", "showSearchBar", "isQuickLinkShortcut", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "onOpenSearch", "onSearchByScan", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "onClickUrl", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductSelect", "onOpenProductFromList", "onProductAddedToCart", "onProgress", "onRefreshCart", "onOpenClub", "onOpenLoyaltyCard", "onRemoveEnrollmentCard", "onOpenFolderTab", "onFetchStore", "onOpenSettings", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "onOpenStore", "onCallStore", "onToggleFavoriteStore", "onFetchLastOrder", "onOpenOrders", "onOpenOrder", "onOpenPickupOrderPage", "onOpenPurchasedProductsInOfferList", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "onComponentButtonClick", "onShowAllOffers", "offlineContent", "onOfflineModalDismiss", "onOpenOrderDetails", "onOpenDigitalSavings", "onHide", "Lnc0/t0;", "homeState", "onTabRefresh", "", "onTabSelected", "La70/c;", "Lbz/b;", "communicationMessages", "onPromoBannerLinkClicked", "X", "(Lo4/m;Llc0/k3;Lna0/q;Llc0/b3;Lcom/ovolab/asw/consumer2/network/model/user/User;Llc0/m3;Ljava/util/List;Llc0/q3;JJJLjava/util/List;ZZZLz30/a;Lz30/a;Lz30/a;Lz30/p;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/p;Lz30/p;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lnc0/t0;Lz30/a;Lz30/p;La70/c;Lz30/l;Lz3/q;IIIIIII)V", "showCopyConfirmationToast", "showNoteConfirmationToast", "showOrderWarning", "Lda0/k;", "orderWarning", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z2 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A0(long j11, boolean z11, long j12, List list, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1183349860, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous> (GandalfPageScreen.kt:126)");
            }
            rg.h(null, j11, z11, null, null, null, null, j12, list, false, null, aVar, interfaceC3901q, 0, 0, 1657);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B0(b3 b3Var) {
        if (b3Var != null) {
            b3Var.C();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C0(Product product) {
        kotlin.jvm.internal.s.i(product, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D0(b3 b3Var) {
        if (b3Var != null) {
            b3Var.C();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E0(final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String str;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(438041795, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous> (GandalfPageScreen.kt:139)");
            }
            boolean zR0 = r0(interfaceC3848i2);
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarH = x3.h(KVScaffold.j(companion, companion2.m()), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = new z30.a() { // from class: lc0.b2
                    @Override // z30.a
                    public final Object invoke() {
                        return z2.F0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.o(mVarH, zR0, 0L, nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q, 3072, 48, 2036);
            boolean zU0 = u0(interfaceC3848i22);
            o4.m mVarH2 = x3.h(KVScaffold.j(companion, companion2.o()), 0.0f, 1, null);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion3.a()) {
                objE2 = new z30.a() { // from class: lc0.c2
                    @Override // z30.a
                    public final Object invoke() {
                        return z2.G0(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            eg.o(mVarH2, zU0, 0L, nl.kruidvat.voordeelkaart.R.string.product_note_add_confirmation_title, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE2, interfaceC3901q, 3072, 48, 2036);
            boolean zW0 = w0(interfaceC3848i23);
            OrderWarning orderWarningY0 = y0(interfaceC3848i24);
            if (orderWarningY0 == null) {
                interfaceC3901q.Y(1593049205);
                interfaceC3901q.R();
                str = null;
            } else {
                interfaceC3901q.Y(51388684);
                String strA = da0.l.a(orderWarningY0, interfaceC3901q, 0);
                interfaceC3901q.R();
                str = strA;
            }
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion3.a()) {
                objE3 = new z30.a() { // from class: lc0.d2
                    @Override // z30.a
                    public final Object invoke() {
                        return z2.H0(interfaceC3848i23, interfaceC3848i24);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            eg.u(null, str, zW0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE3, interfaceC3901q, 805306368, 505);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F0(InterfaceC3848i2 interfaceC3848i2) {
        s0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G0(InterfaceC3848i2 interfaceC3848i2) {
        v0(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        x0(interfaceC3848i2, false);
        z0(interfaceC3848i22, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I0(final boolean z11, final long j11, final z30.a aVar, final z30.a aVar2, final GandalfUIState gandalfUIState, final HomeUIState homeUIState, final z30.a aVar3, final z30.p pVar, final User user, final LoyaltySignUpState loyaltySignUpState, final List list, final StoreState storeState, final b3 b3Var, final boolean z12, final z30.p pVar2, final z30.l lVar, final z30.l lVar2, final z30.l lVar3, final z30.l lVar4, final z30.a aVar4, final z30.a aVar5, final z30.l lVar5, final z30.a aVar6, final z30.a aVar7, final z30.a aVar8, final z30.a aVar9, final z30.l lVar6, final z30.l lVar7, final z30.l lVar8, final z30.a aVar10, final z30.a aVar11, final z30.l lVar9, final z30.a aVar12, final z30.a aVar13, final z30.l lVar10, final z30.l lVar11, final z30.l lVar12, final z30.p pVar3, final z30.l lVar13, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, a70.c cVar, z30.l lVar14, t2.x KVScaffold, z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        Object obj;
        Object obj2;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2086908619, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous> (GandalfPageScreen.kt:178)");
            }
            final v2.z0 z0VarC = v2.c1.c(0, 0, interfaceC3901q, 0, 3);
            j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new z30.l() { // from class: lc0.e2
                    @Override // z30.l
                    public final Object invoke(Object obj3) {
                        return z2.J0((u5.i0) obj3);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(companion, false, (z30.l) objE, 1, null);
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.e(j11) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2) | interfaceC3901q.G(gandalfUIState) | interfaceC3901q.G(homeUIState) | interfaceC3901q.X(aVar3) | interfaceC3901q.X(pVar) | interfaceC3901q.X(z0VarC) | interfaceC3901q.G(user) | interfaceC3901q.X(loyaltySignUpState) | interfaceC3901q.G(list) | interfaceC3901q.G(storeState) | interfaceC3901q.G(b3Var) | interfaceC3901q.b(z12) | interfaceC3901q.X(pVar2) | interfaceC3901q.X(lVar) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(lVar3) | interfaceC3901q.X(lVar4) | interfaceC3901q.X(aVar4) | interfaceC3901q.X(aVar5) | interfaceC3901q.X(lVar5) | interfaceC3901q.X(aVar6) | interfaceC3901q.X(aVar7) | interfaceC3901q.X(aVar8) | interfaceC3901q.X(aVar9) | interfaceC3901q.X(lVar6) | interfaceC3901q.X(lVar7) | interfaceC3901q.X(lVar8) | interfaceC3901q.X(aVar10) | interfaceC3901q.X(aVar11) | interfaceC3901q.X(lVar9) | interfaceC3901q.X(aVar12) | interfaceC3901q.X(aVar13) | interfaceC3901q.X(lVar10) | interfaceC3901q.X(lVar11) | interfaceC3901q.X(lVar12) | interfaceC3901q.X(pVar3) | interfaceC3901q.X(lVar13);
            Object objE2 = interfaceC3901q.E();
            if (zB || objE2 == companion2.a()) {
                obj2 = null;
                obj = new z30.l() { // from class: lc0.f2
                    @Override // z30.l
                    public final Object invoke(Object obj3) {
                        return z2.K0(z11, gandalfUIState, j11, aVar, aVar2, homeUIState, aVar3, pVar, z0VarC, user, loyaltySignUpState, list, storeState, b3Var, z12, pVar2, lVar, lVar2, lVar3, lVar4, aVar4, aVar5, lVar5, aVar6, aVar7, aVar8, aVar9, lVar6, lVar7, lVar8, aVar10, aVar11, lVar9, aVar12, aVar13, lVar10, lVar11, lVar12, pVar3, lVar13, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, interfaceC3848i24, (v2.r0) obj3);
                    }
                };
                interfaceC3901q.w(obj);
            } else {
                obj = objE2;
                obj2 = null;
            }
            v2.e.d(mVarD, z0VarC, null, false, fVarR, null, null, false, null, (z30.l) obj, interfaceC3901q, 24576, 492);
            o4.m mVarH = x3.h(companion, 0.0f, 1, obj2);
            e.Companion companion3 = o4.e.INSTANCE;
            o4.m mVarJ = KVScaffold.j(mVarH, companion3.b());
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarJ);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.y yVar = t2.y.f70889a;
            b00.b.b(cVar, bz.e.homepage, true, false, true, lVar14, null, interfaceC3901q, GandalfUICMessage.f11447i | 28080, 64);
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
    public static final l30.j0 J0(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.E0(semantics, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K0(boolean z11, GandalfUIState gandalfUIState, final long j11, final z30.a aVar, final z30.a aVar2, final HomeUIState homeUIState, final z30.a aVar3, final z30.p pVar, final v2.z0 z0Var, final User user, final LoyaltySignUpState loyaltySignUpState, final List list, final StoreState storeState, final b3 b3Var, final boolean z12, final z30.p pVar2, final z30.l lVar, final z30.l lVar2, final z30.l lVar3, final z30.l lVar4, final z30.a aVar4, final z30.a aVar5, final z30.l lVar5, final z30.a aVar6, final z30.a aVar7, final z30.a aVar8, final z30.a aVar9, final z30.l lVar6, final z30.l lVar7, final z30.l lVar8, final z30.a aVar10, final z30.a aVar11, final z30.l lVar9, final z30.a aVar12, final z30.a aVar13, final z30.l lVar10, final z30.l lVar11, final z30.l lVar12, final z30.p pVar3, final z30.l lVar13, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, v2.r0 LazyColumn) {
        final GandalfUIState gandalfUIState2;
        final String pageTitle;
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        if (z11) {
            v2.r0.e(LazyColumn, null, null, h4.m.c(1070206329, true, new z30.r() { // from class: lc0.g2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return z2.L0(j11, aVar, aVar2, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }), 3, null);
        }
        GandalfPageProperty pageProperties = gandalfUIState.getPageProperties();
        if (pageProperties == null || (pageTitle = pageProperties.getPageTitle()) == null) {
            gandalfUIState2 = gandalfUIState;
        } else {
            gandalfUIState2 = gandalfUIState;
            v2.r0.e(LazyColumn, null, null, h4.m.c(-1570928532, true, new z30.r() { // from class: lc0.h2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return z2.M0(gandalfUIState2, pageTitle, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }), 3, null);
        }
        v2.r0.g(LazyColumn, null, null, h4.m.c(1665500992, true, new z30.q() { // from class: lc0.i2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return z2.N0(homeUIState, aVar3, pVar, gandalfUIState2, z0Var, user, loyaltySignUpState, list, storeState, b3Var, z12, pVar2, lVar, lVar2, lVar3, lVar4, aVar4, aVar5, lVar5, aVar6, aVar7, aVar8, aVar9, lVar6, lVar7, lVar8, aVar10, aVar11, lVar9, aVar12, aVar13, lVar10, lVar11, lVar12, pVar3, lVar13, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, interfaceC3848i24, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L0(long j11, z30.a aVar, z30.a aVar2, v2.f stickyHeader, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1070206329, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GandalfPageScreen.kt:190)");
            }
            fe.p(t2.e3.p(n2.j.d(o4.m.INSTANCE, j11, null, 2, null), l6.i.j(16), 0.0f, 2, null), null, false, false, false, 0L, s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_products_home, interfaceC3901q, 6), false, aVar, aVar2, null, null, null, interfaceC3901q, 384, 0, 7354);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M0(GandalfUIState gandalfUIState, String str, v2.f stickyHeader, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        String backgroundColor;
        kotlin.jvm.internal.s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1570928532, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GandalfPageScreen.kt:204)");
            }
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(32), null, null, null, 0, 0, null, 16645976, null);
            o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            GandalfPageProperty pageProperties = gandalfUIState.getPageProperties();
            C3423nc.o(str, t2.e3.r(t2.e3.p(n2.j.d(mVarH, (pageProperties == null || (backgroundColor = pageProperties.getBackgroundColor()) == null) ? ce0.a.c() : C1421b.a(backgroundColor), null, 2, null), l6.i.j(16), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(8), 7, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r46v0 */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static final l30.j0 N0(HomeUIState homeUIState, z30.a aVar, z30.p pVar, final GandalfUIState gandalfUIState, final v2.z0 z0Var, final User user, final LoyaltySignUpState loyaltySignUpState, final List list, final StoreState storeState, final b3 b3Var, final boolean z11, final z30.p pVar2, final z30.l lVar, final z30.l lVar2, final z30.l lVar3, final z30.l lVar4, final z30.a aVar2, final z30.a aVar3, final z30.l lVar5, final z30.a aVar4, final z30.a aVar5, final z30.a aVar6, final z30.a aVar7, final z30.l lVar6, final z30.l lVar7, final z30.l lVar8, final z30.a aVar8, final z30.a aVar9, final z30.l lVar9, final z30.a aVar10, final z30.a aVar11, final z30.l lVar10, final z30.l lVar11, final z30.l lVar12, final z30.p pVar3, final z30.l lVar13, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(item, "$this$item");
        int i12 = 1;
        ?? r52 = 0;
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1665500992, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GandalfPageScreen.kt:230)");
            }
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, companion);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            float f11 = 0.0f;
            Object obj = null;
            if (!homeUIState.getUseMultipleHP() || homeUIState.getGandalfUIMultipleHP() == null) {
                final b3 b3Var2 = b3Var;
                interfaceC3901q2.Y(1805317488);
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.r(l6.i.j(8)), companion2.k(), interfaceC3901q2, 6);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, companion);
                z30.a<n5.g> aVarB2 = companion3.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                C3970z5.g(interfaceC3901qC2, companion3.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
                t2.j0 j0Var = t2.j0.f70646a;
                interfaceC3901q2.Y(1177889272);
                final int i13 = 0;
                for (Object obj2 : gandalfUIState.c()) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        kotlin.collections.u.x();
                    }
                    GandalfComponent gandalfComponent = (GandalfComponent) obj2;
                    o4.m mVarH = x3.h(o4.m.INSTANCE, f11, i12, obj);
                    boolean zD = interfaceC3901q2.d(i13);
                    Object objE = interfaceC3901q2.E();
                    if (zD || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.l() { // from class: lc0.l2
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return z2.T0(i13, (u5.i0) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE);
                    }
                    o4.m mVarD = u5.w.d(mVarH, r52, (z30.l) objE, i12, obj);
                    InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, r52);
                    int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, r52));
                    InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                    o4.m mVarE3 = o4.k.e(interfaceC3901q2, mVarD);
                    g.Companion companion4 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB3 = companion4.b();
                    if (interfaceC3901q2.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q2.J();
                    if (interfaceC3901q2.getInserting()) {
                        interfaceC3901q2.M(aVarB3);
                    } else {
                        interfaceC3901q2.u();
                    }
                    InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q2);
                    C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion4.d());
                    C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
                    C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
                    C3970z5.g(interfaceC3901qC3, companion4.a());
                    C3970z5.i(interfaceC3901qC3, mVarE3, companion4.e());
                    t2.j0 j0Var2 = t2.j0.f70646a;
                    float f12 = f11;
                    boolean zB = z0Var.b();
                    Object objE2 = interfaceC3901q2.E();
                    InterfaceC3901q.Companion companion5 = InterfaceC3901q.INSTANCE;
                    if (objE2 == companion5.a()) {
                        objE2 = new z30.l() { // from class: lc0.m2
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return z2.U0(interfaceC3848i2, interfaceC3848i22, (OrderWarning) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE2);
                    }
                    z30.l lVar14 = (z30.l) objE2;
                    boolean zG = interfaceC3901q2.G(b3Var2);
                    Object objE3 = interfaceC3901q2.E();
                    if (zG || objE3 == companion5.a()) {
                        objE3 = new z30.l() { // from class: lc0.n2
                            @Override // z30.l
                            public final Object invoke(Object obj3) {
                                return z2.V0(b3Var2, interfaceC3848i23, (Product) obj3);
                            }
                        };
                        interfaceC3901q2.w(objE3);
                    }
                    z30.l lVar15 = (z30.l) objE3;
                    Object objE4 = interfaceC3901q2.E();
                    if (objE4 == companion5.a()) {
                        objE4 = new z30.a() { // from class: lc0.o2
                            @Override // z30.a
                            public final Object invoke() {
                                return z2.W0(interfaceC3848i24);
                            }
                        };
                        interfaceC3901q2.w(objE4);
                    }
                    b1.x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var2, z11, zB, pVar2, lVar, lVar2, lVar3, lVar4, aVar2, lVar14, aVar3, lVar5, aVar4, aVar5, aVar6, aVar7, lVar6, lVar7, lVar8, aVar8, aVar9, lVar9, aVar10, lVar15, aVar11, lVar10, lVar11, lVar12, pVar3, lVar13, (z30.a) objE4, interfaceC3901q2, 0, 24576, 0, 196608);
                    interfaceC3901q.y();
                    b3Var2 = b3Var;
                    interfaceC3901q2 = interfaceC3901q;
                    i13 = i14;
                    f11 = f12;
                    obj = obj;
                    i12 = i12;
                    r52 = r52 == true ? 1 : 0;
                }
                interfaceC3901q.R();
                interfaceC3901q.y();
                interfaceC3901q.R();
            } else {
                interfaceC3901q2.Y(1802688006);
                o4.m mVarF = x3.f(companion, 0.0f, 1, null);
                GandalfUIMultipleHP gandalfUIMultipleHP = homeUIState.getGandalfUIMultipleHP();
                kotlin.jvm.internal.s.f(gandalfUIMultipleHP);
                h00.r.d(mVarF, null, gandalfUIMultipleHP, true, homeUIState.getIsRefreshing(), homeUIState.getSelectedTabIndex(), aVar, pVar, h4.m.e(-1208354900, true, new z30.p() { // from class: lc0.k2
                    @Override // z30.p
                    public final Object invoke(Object obj3, Object obj4) {
                        return z2.O0(gandalfUIState, z0Var, user, loyaltySignUpState, list, storeState, b3Var, z11, pVar2, lVar, lVar2, lVar3, lVar4, aVar2, aVar3, lVar5, aVar4, aVar5, aVar6, aVar7, lVar6, lVar7, lVar8, aVar8, aVar9, lVar9, aVar10, aVar11, lVar10, lVar11, lVar12, pVar3, lVar13, interfaceC3848i2, interfaceC3848i22, interfaceC3848i23, interfaceC3848i24, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, (GandalfUIMultipleHP.f82070c << 6) | 100666374, 2);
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final l30.j0 O0(GandalfUIState gandalfUIState, v2.z0 z0Var, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.a aVar2, z30.l lVar5, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar6, z30.l lVar7, z30.l lVar8, z30.a aVar7, z30.a aVar8, z30.l lVar9, z30.a aVar9, z30.a aVar10, z30.l lVar10, z30.l lVar11, z30.l lVar12, z30.p pVar2, z30.l lVar13, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, InterfaceC3901q interfaceC3901q, int i11) {
        final b3 b3Var2 = b3Var;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        int i12 = 1;
        ?? r62 = 0;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1208354900, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GandalfPageScreen.kt:241)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q2, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            interfaceC3901q2.Y(-882558022);
            final int i13 = 0;
            for (Object obj : gandalfUIState.c()) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    kotlin.collections.u.x();
                }
                GandalfComponent gandalfComponent = (GandalfComponent) obj;
                o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, i12, null);
                boolean zD = interfaceC3901q2.d(i13);
                Object objE = interfaceC3901q2.E();
                if (zD || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: lc0.p2
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return z2.P0(i13, (u5.i0) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarD = u5.w.d(mVarH, r62, (z30.l) objE, i12, null);
                InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, r62);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, r62));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarD);
                g.Companion companion3 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB2 = companion3.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion3.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                C3970z5.g(interfaceC3901qC2, companion3.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
                t2.j0 j0Var2 = t2.j0.f70646a;
                boolean zB = z0Var.b();
                Object objE2 = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                if (objE2 == companion4.a()) {
                    objE2 = new z30.l() { // from class: lc0.q2
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return z2.Q0(interfaceC3848i2, interfaceC3848i22, (OrderWarning) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                z30.l lVar14 = (z30.l) objE2;
                boolean zG = interfaceC3901q2.G(b3Var2);
                Object objE3 = interfaceC3901q2.E();
                if (zG || objE3 == companion4.a()) {
                    objE3 = new z30.l() { // from class: lc0.r2
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return z2.R0(b3Var2, interfaceC3848i23, (Product) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                z30.l lVar15 = (z30.l) objE3;
                Object objE4 = interfaceC3901q2.E();
                if (objE4 == companion4.a()) {
                    objE4 = new z30.a() { // from class: lc0.s2
                        @Override // z30.a
                        public final Object invoke() {
                            return z2.S0(interfaceC3848i24);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                b1.x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var2, z11, zB, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar14, aVar2, lVar5, aVar3, aVar4, aVar5, aVar6, lVar6, lVar7, lVar8, aVar7, aVar8, lVar9, aVar9, lVar15, aVar10, lVar10, lVar11, lVar12, pVar2, lVar13, (z30.a) objE4, interfaceC3901q2, 0, 24576, 0, 196608);
                interfaceC3901q.y();
                b3Var2 = b3Var;
                interfaceC3901q2 = interfaceC3901q;
                i13 = i14;
                i12 = i12;
                r62 = r62 == true ? 1 : 0;
            }
            interfaceC3901q.R();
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
    public static final l30.j0 P0(int i11, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, i11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z0(interfaceC3848i2, it);
        x0(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R0(b3 b3Var, InterfaceC3848i2 interfaceC3848i2, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        if (b3Var != null) {
            b3Var.m(product);
        }
        v0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S0(InterfaceC3848i2 interfaceC3848i2) {
        s0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T0(int i11, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.F0(semantics, i11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, OrderWarning it) {
        kotlin.jvm.internal.s.i(it, "it");
        z0(interfaceC3848i2, it);
        x0(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V0(b3 b3Var, InterfaceC3848i2 interfaceC3848i2, Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        if (b3Var != null) {
            b3Var.m(product);
        }
        v0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W0(InterfaceC3848i2 interfaceC3848i2) {
        s0(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0d72  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0dcd  */
    /* JADX WARN: Removed duplicated region for block: B:792:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void X(o4.m r78, final lc0.LoadingState r79, final na0.GandalfUIState r80, final lc0.b3 r81, final com.ovolab.asw.consumer2.network.model.user.User r82, lc0.LoyaltySignUpState r83, java.util.List<lb0.KVConsignmentUiModel> r84, lc0.StoreState r85, long r86, long r88, long r90, java.util.List<kotlin.ToolbarItem> r92, boolean r93, boolean r94, boolean r95, z30.a<l30.j0> r96, z30.a<l30.j0> r97, z30.a<l30.j0> r98, z30.p<? super android.net.Uri, ? super java.lang.String, l30.j0> r99, z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r100, z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r101, z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r102, z30.l<? super java.lang.Boolean, l30.j0> r103, z30.a<l30.j0> r104, z30.a<l30.j0> r105, z30.l<? super java.lang.String, l30.j0> r106, z30.a<l30.j0> r107, z30.a<l30.j0> r108, z30.a<l30.j0> r109, z30.a<l30.j0> r110, z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r111, z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r112, z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r113, z30.a<l30.j0> r114, z30.a<l30.j0> r115, z30.l<? super java.lang.String, l30.j0> r116, z30.a<l30.j0> r117, final z30.a<l30.j0> r118, z30.l<? super com.ovolab.aswgandalf.model.GandalfComponent, l30.j0> r119, final z30.p<? super java.lang.String, ? super java.lang.Boolean, l30.j0> r120, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r121, z30.a<l30.j0> r122, final z30.l<? super java.lang.String, l30.j0> r123, final z30.l<? super java.lang.String, l30.j0> r124, final z30.l<? super lb0.KVConsignmentUiModel, l30.j0> r125, nc0.HomeUIState r126, z30.a<l30.j0> r127, z30.p<? super java.lang.Integer, ? super java.lang.String, l30.j0> r128, a70.c<bz.GandalfUICMessage> r129, z30.l<? super java.lang.String, l30.j0> r130, kotlin.InterfaceC3901q r131, final int r132, final int r133, final int r134, final int r135, final int r136, final int r137, final int r138) {
        /*
            Method dump skipped, instruction units count: 3579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lc0.z2.X(o4.m, lc0.k3, na0.q, lc0.b3, com.ovolab.asw.consumer2.network.model.user.User, lc0.m3, java.util.List, lc0.q3, long, long, long, java.util.List, boolean, boolean, boolean, z30.a, z30.a, z30.a, z30.p, z30.l, z30.l, z30.l, z30.l, z30.a, z30.a, z30.l, z30.a, z30.a, z30.a, z30.a, z30.l, z30.l, z30.l, z30.a, z30.a, z30.l, z30.a, z30.a, z30.l, z30.p, z30.p, z30.a, z30.l, z30.l, z30.l, nc0.t0, z30.a, z30.p, a70.c, z30.l, z3.q, int, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X0(o4.m mVar, LoadingState loadingState, GandalfUIState gandalfUIState, b3 b3Var, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, long j11, long j12, long j13, List list2, boolean z11, boolean z12, boolean z13, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar4, z30.a aVar5, z30.l lVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, z30.a aVar9, z30.l lVar6, z30.l lVar7, z30.l lVar8, z30.a aVar10, z30.a aVar11, z30.l lVar9, z30.a aVar12, z30.a aVar13, z30.l lVar10, z30.p pVar2, z30.p pVar3, z30.a aVar14, z30.l lVar11, z30.l lVar12, z30.l lVar13, HomeUIState homeUIState, z30.a aVar15, z30.p pVar4, a70.c cVar, z30.l lVar14, int i11, int i12, int i13, int i14, int i15, int i16, int i17, InterfaceC3901q interfaceC3901q, int i18) {
        X(mVar, loadingState, gandalfUIState, b3Var, user, loyaltySignUpState, list, storeState, j11, j12, j13, list2, z11, z12, z13, aVar, aVar2, aVar3, pVar, lVar, lVar2, lVar3, lVar4, aVar4, aVar5, lVar5, aVar6, aVar7, aVar8, aVar9, lVar6, lVar7, lVar8, aVar10, aVar11, lVar9, aVar12, aVar13, lVar10, pVar2, pVar3, aVar14, lVar11, lVar12, lVar13, homeUIState, aVar15, pVar4, cVar, lVar14, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14), C3905q3.a(i15), i16, i17);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y0(Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z0(boolean z11) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a1() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b1() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c1(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(StoreStock it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f0(StoreStock it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0(StoreStock it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k0(Uri uri, String str) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m0(GandalfComponent it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p0(int i11, String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q0(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    private static final boolean r0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void s0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t0(Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    private static final boolean u0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void v0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean w0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void x0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final OrderWarning y0(InterfaceC3848i2<OrderWarning> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void z0(InterfaceC3848i2<OrderWarning> interfaceC3848i2, OrderWarning orderWarning) {
        interfaceC3848i2.setValue(orderWarning);
    }
}
