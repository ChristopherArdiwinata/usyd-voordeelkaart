package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.user.User;
import f70.o0;
import he0.WishListUiState;
import ib0.KVCartUiModel;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.eg;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import n2.j;
import nl.kruidvat.customer.utils.n;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x;
import v2.z0;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: fb0.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u009d\u0004\u00102\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0\u00122\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u00122\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000e0\u00122\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0007¢\u0006\u0004\b2\u00103¨\u0006<²\u0006\f\u00104\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u00105\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lfb0/y5;", "uiState", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "", "Lie0/e0;", "previousPurchases", "Lhe0/c;", "wishListUiState", "Lkotlin/Function3;", "Lib0/j;", "", "Ll30/j0;", "onQuantitySelected", "Lkotlin/Function2;", "onDeleteOnlineEntry", "Lkotlin/Function1;", "Lib0/i;", "onDeleteOfflineEntry", "Lkotlin/Function0;", "onRestoreEntry", "Lfb0/g5;", "onSwitchCartType", "", "Lib0/h;", "onCheck", "onShareItems", "onDeleteAllItems", "onDeleteSelectedItems", "onResetOfflineItems", "onMarketplaceInfoClick", "onDismissMarketplaceInfoDialog", "onAddToWishlist", "", "onAddSuperDealProductToCart", "onErrorConsumed", "onGoToOrderConfirmation", "onMissingPromotionClick", "onGoToCheckout", "onOpenSearch", "onSearchByScan", "onFastlaneInfoClick", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductClick", "onShowProductRemoveModal", "onSearch", "onDismissOutOfStockPopup", "onRefresh", "s", "(Lo4/m;Lfb0/y5;Lnl/kruidvat/customer/utils/n;Ljava/util/List;Lhe0/c;Lz30/q;Lz30/p;Lz30/l;Lz30/a;Lz30/l;Lz30/p;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/p;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/p;Lz30/l;Lz30/a;Lz30/a;Lz3/q;IIIII)V", "showToolbar", "showCartTypeSelector", "showMoreOptionsModal", "quantityMessage", "showQuantityDialog", "showDeleteAllAlert", "showMarketplaceSellerDetailDialog", "isCartTracked", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2016f5 {

    /* JADX INFO: renamed from: fb0.f5$a */
    /* JADX INFO: compiled from: CartScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.CartScreenKt$CartScreen$1$1", f = "CartScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f29004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f29005c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CartUiState cartUiState, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29004b = cartUiState;
            this.f29005c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29004b, this.f29005c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29003a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f29004b.getShopDetail() != null) {
                C2016f5.B(this.f29005c, true);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.f5$b */
    /* JADX INFO: compiled from: CartScreen.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.CartScreenKt$CartScreen$2$1", f = "CartScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f29007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f29008c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CartUiState cartUiState, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29007b = cartUiState;
            this.f29008c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f29007b, this.f29008c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Cart cart;
            q30.b.f();
            if (this.f29006a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            KVCartUiModel cartState = this.f29007b.getCartState();
            if (cartState != null && (cart = cartState.getCart()) != null) {
                InterfaceC3848i2<Boolean> interfaceC3848i2 = this.f29008c;
                if (!C2016f5.C(interfaceC3848i2)) {
                    e90.a.f25306a.a(new l80.b(cart));
                }
                C2016f5.D(interfaceC3848i2, true);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.f5$c */
    /* JADX INFO: compiled from: CartScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29009a;

        static {
            int[] iArr = new int[d3.values().length];
            try {
                iArr[d3.SHARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d3.RESET_OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d3.DELETE_SELECTED_OFFLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d3.DELETE_ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d3.ORDER_CONFIRMATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f29009a = iArr;
        }
    }

    private static final boolean A(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(o4.m mVar, CartUiState cartUiState, n nVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1829334505, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartScreen.<anonymous> (CartScreen.kt:130)");
            }
            o4.m mVarD = j.d(mVar, ce0.a.c(), null, 2, null);
            User user = cartUiState.getUser();
            EnumC2024g5 cartType = cartUiState.getCartType();
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.a() { // from class: fb0.s4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2016f5.F(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: fb0.t4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2016f5.G(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            ob0.n.n(mVarD, cartType, user, aVar, nVar, (z30.a) objE2, interfaceC3901q, 199680, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(InterfaceC3848i2 interfaceC3848i2) {
        W(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(InterfaceC3848i2 interfaceC3848i2) {
        Y(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(final InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(KVScaffold, "$this$KVScaffold");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1135900094, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartScreen.<anonymous> (CartScreen.kt:141)");
            }
            boolean zW = w(interfaceC3848i2);
            String strZ = Z(interfaceC3848i22);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fb0.u4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2016f5.I(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.u(null, strZ, zW, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE, interfaceC3901q, 805306368, 505);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(InterfaceC3848i2 interfaceC3848i2) {
        x(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(CartUiState cartUiState, List list, WishListUiState wishListUiState, z0 z0Var, l lVar, p pVar, q qVar, z30.a aVar, p pVar2, l lVar2, l lVar3, p pVar3, l lVar4, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, l lVar5, p pVar4, l lVar6, z30.a aVar6, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, x KVScaffold, l innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(KVScaffold, "$this$KVScaffold");
        s.i(innerPadding, "innerPadding");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(170004784, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartScreen.<anonymous> (CartScreen.kt:149)");
            }
            m.Companion companion = o4.m.INSTANCE;
            EnumC2024g5 cartType = cartUiState.getCartType();
            boolean zU = u(interfaceC3928t5);
            h3 h3VarE = e3.e(i.j(0));
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: fb0.v4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2016f5.K(interfaceC3848i2, interfaceC3848i22, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C1977b.b(companion, cartType, cartUiState, list, wishListUiState, zU, h3VarE, z0Var, lVar, pVar, qVar, aVar, (l) objE, pVar2, lVar2, lVar3, pVar3, lVar4, aVar2, aVar3, aVar4, aVar5, lVar5, pVar4, lVar6, aVar6, interfaceC3901q, 1572870, 384, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, String it) {
        s.i(it, "it");
        x(interfaceC3848i2, true);
        v(interfaceC3848i22, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(l lVar, EnumC2024g5 it) {
        s.i(it, "it");
        lVar.invoke(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(InterfaceC3848i2 interfaceC3848i2) {
        W(interfaceC3848i2, false);
        return j0.f45804a;
    }

    private static final boolean N(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(InterfaceC3848i2 interfaceC3848i2) {
        Y(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, InterfaceC3848i2 interfaceC3848i2, d3 it) {
        s.i(it, "it");
        int i11 = c.f29009a[it.ordinal()];
        if (i11 == 1) {
            aVar.invoke();
        } else if (i11 == 2) {
            aVar2.invoke();
        } else if (i11 == 3) {
            aVar3.invoke();
        } else if (i11 == 4) {
            z(interfaceC3848i2, true);
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            aVar4.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(InterfaceC3848i2 interfaceC3848i2) {
        z(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        z(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        B(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(o4.m mVar, CartUiState cartUiState, n nVar, List list, WishListUiState wishListUiState, q qVar, p pVar, l lVar, z30.a aVar, l lVar2, p pVar2, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, l lVar3, z30.a aVar6, l lVar4, p pVar3, z30.a aVar7, z30.a aVar8, l lVar5, z30.a aVar9, z30.a aVar10, z30.a aVar11, z30.a aVar12, l lVar6, p pVar4, l lVar7, z30.a aVar13, z30.a aVar14, int i11, int i12, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        s(mVar, cartUiState, nVar, list, wishListUiState, qVar, pVar, lVar, aVar, lVar2, pVar2, aVar2, aVar3, aVar4, aVar5, lVar3, aVar6, lVar4, pVar3, aVar7, aVar8, lVar5, aVar9, aVar10, aVar11, aVar12, lVar6, pVar4, lVar7, aVar13, aVar14, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14), i15);
        return j0.f45804a;
    }

    private static final void W(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean X(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void Y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final String Z(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:466:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(o4.m r46, final kotlin.CartUiState r47, nl.kruidvat.customer.utils.n r48, java.util.List<ie0.ProductUiState> r49, final he0.WishListUiState r50, final z30.q<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, ? super java.lang.Integer, l30.j0> r51, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r52, final z30.l<? super ib0.KVOfflineOrderEntryUiModel, l30.j0> r53, final z30.a<l30.j0> r54, final z30.l<? super kotlin.EnumC2024g5, l30.j0> r55, final z30.p<? super java.lang.Boolean, ? super ib0.h, l30.j0> r56, final z30.a<l30.j0> r57, final z30.a<l30.j0> r58, final z30.a<l30.j0> r59, final z30.a<l30.j0> r60, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r61, final z30.a<l30.j0> r62, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r63, final z30.p<? super java.lang.String, ? super java.lang.String, l30.j0> r64, z30.a<l30.j0> r65, final z30.a<l30.j0> r66, final z30.l<? super java.lang.String, l30.j0> r67, final z30.a<l30.j0> r68, final z30.a<l30.j0> r69, final z30.a<l30.j0> r70, final z30.a<l30.j0> r71, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r72, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r73, final z30.l<? super java.lang.String, l30.j0> r74, z30.a<l30.j0> r75, final z30.a<l30.j0> r76, kotlin.InterfaceC3901q r77, final int r78, final int r79, final int r80, final int r81, final int r82) {
        /*
            Method dump skipped, instruction units count: 2372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2016f5.s(o4.m, fb0.y5, nl.kruidvat.customer.utils.n, java.util.List, he0.c, z30.q, z30.p, z30.l, z30.a, z30.l, z30.p, z30.a, z30.a, z30.a, z30.a, z30.l, z30.a, z30.l, z30.p, z30.a, z30.a, z30.l, z30.a, z30.a, z30.a, z30.a, z30.l, z30.p, z30.l, z30.a, z30.a, z3.q, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(z0 z0Var) {
        return z0Var.y() == 0;
    }

    private static final boolean u(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    private static final void v(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final boolean w(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void x(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean y(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void z(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
