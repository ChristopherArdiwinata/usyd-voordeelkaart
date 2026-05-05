package kotlin;

import android.content.Context;
import android.content.Intent;
import android.text.Html;
import androidx.view.d1;
import androidx.view.g1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import f70.o0;
import he0.WishListUiState;
import i2.g0;
import ib0.KVCartUiModel;
import ib0.KVOfflineOrderEntryUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import ib0.h;
import id0.ProductListParams;
import id0.e4;
import id0.q0;
import ie0.ProductUiState;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1424e;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C2188a0;
import kotlin.C3185w5;
import kotlin.C3430o4;
import kotlin.C3493s7;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3941v4;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.gh;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import nl.kruidvat.customer.utils.ConnectionUiState;
import nl.kruidvat.customer.utils.h0;
import o4.m;
import sb0.i3;
import t2.x;
import t2.x3;
import tj0.DefinitionParameters;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: fb0.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartHostScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0087\u0003\u0010%\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u001a\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00112\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b%\u0010&¨\u00067²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\u0014\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+8\nX\u008a\u0084\u0002²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020.8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020.8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020.8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00103\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00105\u001a\u0004\u0018\u0001048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u0002048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Le9/m0;", "appNavController", "", "addToCartUrl", "Lhe0/c;", "wishListUiState", "Lid0/r0;", "plpParams", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "Lib0/j;", "Ll30/j0;", "onAddToWishlist", "Lkotlin/Function0;", "onGoToOrderConfirmation", "Lkotlin/Function1;", "onMissingPromotionClick", "onOpenCustomerService", "onOpenCustomerServiceForgottenEmail", "onGoToLogin", "onHideBottomNav", "onShowBottomNav", "onOrderConfirmationClose", "onOpenAccountTab", "onOpenSearch", "onSearchByScan", "onMedGuideClick", "onMagnify", "onClickLink", "onClearScan", "showSearchByScan", "onGoToWishList", "onGoToPurchasedProducts", "onPlpDismiss", "onBenefitsClick", "h0", "(Lo4/m;Le9/m0;Ljava/lang/String;Lhe0/c;Lid0/r0;Lz30/p;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;IIII)V", "Lnl/kruidvat/customer/utils/m;", "connectionState", "Lfb0/y5;", "uiState", "", "Lie0/e0;", "previousPurchases", "", "showCheckoutWithOfflineItemsWarning", "showFastlaneModal", "showForbiddenProductModal", "showRemoveEntryModal", "entryToRemove", "", "entryToRemoveIndex", "currentPageIndex", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2077n2 {

    /* JADX INFO: renamed from: fb0.n2$a */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$1$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CartUiState> f29256c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C2009e6 c2009e6, InterfaceC3928t5<CartUiState> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29255b = c2009e6;
            this.f29256c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29255b, this.f29256c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29254a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (C2077n2.q0(this.f29256c).getCartState() == null && !C2077n2.q0(this.f29256c).getIsSigninIn()) {
                C2009e6.B0(this.f29255b, false, false, 3, null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$b */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$10$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29258b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C2009e6 c2009e6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29258b = c2009e6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f29258b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29257a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f29258b.U();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$c */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.a<j0> {
        c(Object obj) {
            super(0, obj, C2009e6.class, "restore", "restore()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((C2009e6) this.receiver).v0();
        }
    }

    /* JADX INFO: renamed from: fb0.n2$d */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<EnumC2024g5, j0> {
        d(Object obj) {
            super(1, obj, C2009e6.class, "switchCartType", "switchCartType(Lnl/kruidvat/customer/app/ui/cart/CartType;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(EnumC2024g5 enumC2024g5) {
            m(enumC2024g5);
            return j0.f45804a;
        }

        public final void m(EnumC2024g5 p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((C2009e6) this.receiver).E0(p02);
        }
    }

    /* JADX INFO: renamed from: fb0.n2$e */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$11$24$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f29260b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(z30.a<j0> aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f29260b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f29260b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29259a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f29260b.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$f */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<j0> {
        f(Object obj) {
            super(0, obj, C2009e6.class, "shareShoppingList", "shareShoppingList()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((C2009e6) this.receiver).y0();
        }
    }

    /* JADX INFO: renamed from: fb0.n2$g */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.a<j0> {
        g(Object obj) {
            super(0, obj, C2009e6.class, "clearMarketplaceSellerInfo", "clearMarketplaceSellerInfo()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((C2009e6) this.receiver).X();
        }
    }

    /* JADX INFO: renamed from: fb0.n2$h */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.a<j0> {
        h(Object obj) {
            super(0, obj, C2009e6.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((C2009e6) this.receiver).V();
        }
    }

    /* JADX INFO: renamed from: fb0.n2$i */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$16$1$1", f = "CartHostScreen.kt", l = {470}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f29262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29263c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C3493s7 c3493s7, C2009e6 c2009e6, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f29262b = c3493s7;
            this.f29263c = c2009e6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new i(this.f29262b, this.f29263c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29261a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f29262b;
                this.f29261a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f29263c.u0();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$j */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$3$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29266c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, C2009e6 c2009e6, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f29265b = str;
            this.f29266c = c2009e6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f29265b, this.f29266c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29264a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f29265b.length() > 0) {
                this.f29266c.Q(this.f29265b);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$k */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$4$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f29268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CartUiState> f29270d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, C2009e6 c2009e6, InterfaceC3928t5<CartUiState> interfaceC3928t5, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f29268b = context;
            this.f29269c = c2009e6;
            this.f29270d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f29268b, this.f29269c, this.f29270d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29267a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String shoppingList = C2077n2.q0(this.f29270d).getShoppingList();
            if (shoppingList != null && shoppingList.length() != 0) {
                String string = Html.fromHtml(C2077n2.q0(this.f29270d).getShoppingList(), 63).toString();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", string);
                this.f29268b.startActivity(Intent.createChooser(intent, "Mijn winkelmandje"));
                this.f29269c.d0();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$l */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$5$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f29272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CartUiState> f29273c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(C1876s1 c1876s1, InterfaceC3928t5<CartUiState> interfaceC3928t5, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f29272b = c1876s1;
            this.f29273c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new l(this.f29272b, this.f29273c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            KVCartUiModel cartState;
            q30.b.f();
            if (this.f29271a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (C2077n2.q0(this.f29273c).getForbiddenEntriesDeleted() && (cartState = C2077n2.q0(this.f29273c).getCartState()) != null && !cartState.getIsCheckoutBlocked()) {
                C1851m0.T(this.f29272b, "CHECKOUT", null, null, 6, null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$m */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$6$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f29276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CartUiState> f29277d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(C2009e6 c2009e6, C1876s1 c1876s1, InterfaceC3928t5<CartUiState> interfaceC3928t5, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f29275b = c2009e6;
            this.f29276c = c1876s1;
            this.f29277d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new m(this.f29275b, this.f29276c, this.f29277d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29274a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (C2077n2.q0(this.f29277d).getGoToCheckoutAfterUpsell()) {
                this.f29275b.u0();
                h0.a(this.f29276c, "CHECKOUT");
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$n */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$7$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.q<User, Boolean, Boolean, j0> f29279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CartUiState> f29281d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(z30.q<? super User, ? super Boolean, ? super Boolean, j0> qVar, C2009e6 c2009e6, InterfaceC3928t5<CartUiState> interfaceC3928t5, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f29279b = qVar;
            this.f29280c = c2009e6;
            this.f29281d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new n(this.f29279b, this.f29280c, this.f29281d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((n) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29278a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            User user = C2077n2.q0(this.f29281d).getUser();
            if (C2077n2.q0(this.f29281d).getIsSigninIn()) {
                if (user != null) {
                    this.f29279b.invoke(user, kotlin.coroutines.jvm.internal.b.a(true), kotlin.coroutines.jvm.internal.b.a(true));
                }
                this.f29280c.x0(false);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$o */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$1$8$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class o extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f29283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<CartUiState> f29284c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(C1876s1 c1876s1, InterfaceC3928t5<CartUiState> interfaceC3928t5, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f29283b = c1876s1;
            this.f29284c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new o(this.f29283b, this.f29284c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((o) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29282a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (C2077n2.q0(this.f29284c).getCartMerge()) {
                h0.a(this.f29283b, "CHECKOUT");
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$p */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class p extends kotlin.jvm.internal.a implements z30.a<j0> {
        p(Object obj) {
            super(0, obj, C1876s1.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1876s1) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$q */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class q extends kotlin.jvm.internal.a implements z30.a<j0> {
        q(Object obj) {
            super(0, obj, C1876s1.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1876s1) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$r */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartHostScreenKt$CartHostScreen$6$1$2$3$1", f = "CartHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class r extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f29286b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(z30.a<j0> aVar, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f29286b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new r(this.f29286b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((r) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f29285a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f29286b.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.n2$s */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"fb0/n2$s", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class s implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29287a;

        public s(C2009e6 c2009e6) {
            this.f29287a = c2009e6;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f29287a.C0();
        }
    }

    /* JADX INFO: renamed from: fb0.n2$t */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"fb0/n2$t", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class t implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2009e6 f29288a;

        public t(C2009e6 c2009e6) {
            this.f29288a = c2009e6;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f29288a.w0();
        }
    }

    /* JADX INFO: renamed from: fb0.n2$u */
    /* JADX INFO: compiled from: CartHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29289a;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.BRAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PLPType.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PLPType.PROMOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PLPType.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f29289a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 A0(kotlin.C2009e6 r4, kotlin.C1876s1 r5, kotlin.InterfaceC3928t5 r6, kotlin.InterfaceC3848i2 r7, kotlin.InterfaceC3848i2 r8, kotlin.InterfaceC3848i2 r9, com.ovolab.asw.consumer2.network.model.user.User r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2077n2.A0(fb0.e6, e9.s1, z3.t5, z3.i2, z3.i2, z3.i2, com.ovolab.asw.consumer2.network.model.user.User, boolean, boolean):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A1(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 B0(C2009e6 c2009e6, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new t(c2009e6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B1(z30.a aVar, z30.a aVar2, z30.a aVar3) {
        if (aVar != null) {
        }
        aVar2.invoke();
        aVar3.invoke();
        return j0.f45804a;
    }

    private static final boolean C0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C1(z30.a aVar, z30.a aVar2) {
        if (aVar != null) {
        }
        aVar2.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D0(final C2009e6 c2009e6, WishListUiState wishListUiState, final boolean z11, final z30.p pVar, final InterfaceC3928t5 interfaceC3928t5, final z30.a aVar, z30.l lVar, final z30.q qVar, final z30.a aVar2, z30.a aVar3, z30.a aVar4, final Context context, final InterfaceC3928t5 interfaceC3928t52, final z30.l lVar2, z30.a aVar5, InterfaceC3928t5 interfaceC3928t53, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, final InterfaceC3848i2 interfaceC3848i24, final C1876s1 c1876s1, final x KVTooltipScreen, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        final InterfaceC3848i2 interfaceC3848i25;
        final InterfaceC3848i2 interfaceC3848i26;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVTooltipScreen) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(onTooltip) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-658340618, i13, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:266)");
            }
            CartUiState cartUiStateQ0 = q0(interfaceC3928t5);
            List<ProductUiState> listR0 = r0(interfaceC3928t53);
            boolean zG = interfaceC3901q.G(c2009e6);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new c(c2009e6);
                interfaceC3901q.w(objE);
            }
            g40.g gVar = (g40.g) objE;
            boolean zG2 = interfaceC3901q.G(c2009e6);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new d(c2009e6);
                interfaceC3901q.w(objE2);
            }
            g40.g gVar2 = (g40.g) objE2;
            boolean zG3 = interfaceC3901q.G(c2009e6);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new f(c2009e6);
                interfaceC3901q.w(objE3);
            }
            g40.g gVar3 = (g40.g) objE3;
            boolean zG4 = interfaceC3901q.G(c2009e6);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new g(c2009e6);
                interfaceC3901q.w(objE4);
            }
            g40.g gVar4 = (g40.g) objE4;
            boolean zG5 = interfaceC3901q.G(c2009e6);
            Object objE5 = interfaceC3901q.E();
            if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new h(c2009e6);
                interfaceC3901q.w(objE5);
            }
            g40.g gVar5 = (g40.g) objE5;
            boolean zG6 = interfaceC3901q.G(c2009e6);
            Object objE6 = interfaceC3901q.E();
            if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new z30.q() { // from class: fb0.i1
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C2077n2.X0(c2009e6, (KVOnlineOrderEntryUiModel) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.q qVar2 = (z30.q) objE6;
            boolean zG7 = interfaceC3901q.G(c2009e6) | interfaceC3901q.b(z11);
            Object objE7 = interfaceC3901q.E();
            if (zG7 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new z30.p() { // from class: fb0.u1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2077n2.Y0(c2009e6, z11, (KVOnlineOrderEntryUiModel) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3901q.w(objE7);
            }
            z30.p pVar2 = (z30.p) objE7;
            boolean zG8 = interfaceC3901q.G(c2009e6);
            Object objE8 = interfaceC3901q.E();
            if (zG8 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                objE8 = new z30.l() { // from class: fb0.x1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2077n2.Z0(c2009e6, (KVOfflineOrderEntryUiModel) obj);
                    }
                };
                interfaceC3901q.w(objE8);
            }
            z30.l lVar3 = (z30.l) objE8;
            z30.a aVar6 = (z30.a) gVar;
            z30.l lVar4 = (z30.l) gVar2;
            boolean zG9 = interfaceC3901q.G(c2009e6);
            Object objE9 = interfaceC3901q.E();
            if (zG9 || objE9 == InterfaceC3901q.INSTANCE.a()) {
                objE9 = new z30.p() { // from class: fb0.z1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2077n2.a1(c2009e6, ((Boolean) obj).booleanValue(), (h) obj2);
                    }
                };
                interfaceC3901q.w(objE9);
            }
            z30.p pVar3 = (z30.p) objE9;
            z30.a aVar7 = (z30.a) gVar3;
            boolean zG10 = interfaceC3901q.G(c2009e6);
            Object objE10 = interfaceC3901q.E();
            if (zG10 || objE10 == InterfaceC3901q.INSTANCE.a()) {
                objE10 = new z30.a() { // from class: fb0.a2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.b1(c2009e6);
                    }
                };
                interfaceC3901q.w(objE10);
            }
            z30.a aVar8 = (z30.a) objE10;
            boolean zG11 = interfaceC3901q.G(c2009e6);
            Object objE11 = interfaceC3901q.E();
            if (zG11 || objE11 == InterfaceC3901q.INSTANCE.a()) {
                objE11 = new z30.a() { // from class: fb0.b2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.E0(c2009e6);
                    }
                };
                interfaceC3901q.w(objE11);
            }
            z30.a aVar9 = (z30.a) objE11;
            boolean zG12 = interfaceC3901q.G(c2009e6);
            Object objE12 = interfaceC3901q.E();
            if (zG12 || objE12 == InterfaceC3901q.INSTANCE.a()) {
                objE12 = new z30.a() { // from class: fb0.c2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.F0(c2009e6);
                    }
                };
                interfaceC3901q.w(objE12);
            }
            z30.a aVar10 = (z30.a) objE12;
            boolean zG13 = interfaceC3901q.G(c2009e6);
            Object objE13 = interfaceC3901q.E();
            if (zG13 || objE13 == InterfaceC3901q.INSTANCE.a()) {
                objE13 = new z30.l() { // from class: fb0.d2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2077n2.G0(c2009e6, (KVOnlineOrderEntryUiModel) obj);
                    }
                };
                interfaceC3901q.w(objE13);
            }
            z30.l lVar5 = (z30.l) objE13;
            z30.a aVar11 = (z30.a) gVar4;
            boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.X(interfaceC3928t5);
            Object objE14 = interfaceC3901q.E();
            if (zX || objE14 == InterfaceC3901q.INSTANCE.a()) {
                objE14 = new z30.l() { // from class: fb0.e2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2077n2.H0(pVar, interfaceC3928t5, (KVOnlineOrderEntryUiModel) obj);
                    }
                };
                interfaceC3901q.w(objE14);
            }
            z30.l lVar6 = (z30.l) objE14;
            boolean zG14 = interfaceC3901q.G(c2009e6);
            Object objE15 = interfaceC3901q.E();
            if (zG14 || objE15 == InterfaceC3901q.INSTANCE.a()) {
                objE15 = new z30.p() { // from class: fb0.f2
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2077n2.I0(c2009e6, (String) obj, (String) obj2);
                    }
                };
                interfaceC3901q.w(objE15);
            }
            z30.p pVar4 = (z30.p) objE15;
            z30.a aVar12 = (z30.a) gVar5;
            boolean zX2 = interfaceC3901q.X(aVar);
            Object objE16 = interfaceC3901q.E();
            if (zX2 || objE16 == InterfaceC3901q.INSTANCE.a()) {
                objE16 = new z30.a() { // from class: fb0.j1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.J0(aVar);
                    }
                };
                interfaceC3901q.w(objE16);
            }
            z30.a aVar13 = (z30.a) objE16;
            boolean zX3 = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(qVar) | ((i13 & 14) == 4) | interfaceC3901q.G(c2009e6) | interfaceC3901q.X(aVar2);
            Object objE17 = interfaceC3901q.E();
            if (zX3 || objE17 == InterfaceC3901q.INSTANCE.a()) {
                z30.a aVar14 = new z30.a() { // from class: fb0.k1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.K0(KVTooltipScreen, interfaceC3928t5, qVar, c2009e6, aVar2);
                    }
                };
                interfaceC3901q.w(aVar14);
                objE17 = aVar14;
            }
            z30.a aVar15 = (z30.a) objE17;
            boolean zG15 = ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q.G(context);
            Object objE18 = interfaceC3901q.E();
            if (zG15 || objE18 == InterfaceC3901q.INSTANCE.a()) {
                objE18 = new z30.a() { // from class: fb0.l1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.L0(onTooltip, context);
                    }
                };
                interfaceC3901q.w(objE18);
            }
            z30.a aVar16 = (z30.a) objE18;
            boolean zX4 = interfaceC3901q.X(interfaceC3928t52) | interfaceC3901q.G(context);
            Object objE19 = interfaceC3901q.E();
            if (zX4 || objE19 == InterfaceC3901q.INSTANCE.a()) {
                objE19 = new z30.l() { // from class: fb0.m1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2077n2.M0(context, interfaceC3928t52, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE19);
            }
            z30.l lVar7 = (z30.l) objE19;
            Object objE20 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE20 == companion.a()) {
                interfaceC3848i25 = interfaceC3848i2;
                interfaceC3848i26 = interfaceC3848i22;
                objE20 = new z30.p() { // from class: fb0.o1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2077n2.N0(interfaceC3848i25, interfaceC3848i26, interfaceC3848i23, (KVOnlineOrderEntryUiModel) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3901q.w(objE20);
            } else {
                interfaceC3848i25 = interfaceC3848i2;
                interfaceC3848i26 = interfaceC3848i22;
            }
            z30.p pVar5 = (z30.p) objE20;
            boolean zX5 = interfaceC3901q.X(lVar2);
            Object objE21 = interfaceC3901q.E();
            if (zX5 || objE21 == companion.a()) {
                objE21 = new z30.l() { // from class: fb0.p1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2077n2.O0(lVar2, (String) obj);
                    }
                };
                interfaceC3901q.w(objE21);
            }
            z30.l lVar8 = (z30.l) objE21;
            boolean zG16 = interfaceC3901q.G(c2009e6);
            Object objE22 = interfaceC3901q.E();
            if (zG16 || objE22 == companion.a()) {
                objE22 = new z30.a() { // from class: fb0.q1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.P0(c2009e6);
                    }
                };
                interfaceC3901q.w(objE22);
            }
            z30.a aVar17 = (z30.a) objE22;
            boolean zG17 = interfaceC3901q.G(c2009e6);
            Object objE23 = interfaceC3901q.E();
            if (zG17 || objE23 == companion.a()) {
                objE23 = new z30.a() { // from class: fb0.r1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.Q0(c2009e6);
                    }
                };
                interfaceC3901q.w(objE23);
            }
            C2016f5.s(null, cartUiStateQ0, null, listR0, wishListUiState, qVar2, pVar2, lVar3, aVar6, lVar4, pVar3, aVar7, aVar8, aVar9, aVar10, lVar5, aVar11, lVar6, pVar4, aVar12, aVar13, lVar, aVar15, aVar3, aVar4, aVar16, lVar7, pVar5, lVar8, aVar17, (z30.a) objE23, interfaceC3901q, 0, 0, 12582912, 0, 5);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            j0 j0Var = j0.f45804a;
            boolean zX6 = interfaceC3901q2.X(aVar5);
            Object objE24 = interfaceC3901q2.E();
            if (zX6 || objE24 == companion.a()) {
                objE24 = new e(aVar5, null);
                interfaceC3901q2.w(objE24);
            }
            C3833g1.f(j0Var, (z30.p) objE24, interfaceC3901q2, 6);
            if (u1(interfaceC3848i24)) {
                interfaceC3901q2.Y(-1800440623);
                long jC = ce0.a.c();
                Object objE25 = interfaceC3901q2.E();
                if (objE25 == companion.a()) {
                    objE25 = new z30.a() { // from class: fb0.s1
                        @Override // z30.a
                        public final Object invoke() {
                            return C2077n2.R0(interfaceC3848i24);
                        }
                    };
                    interfaceC3901q2.w(objE25);
                }
                a9.p(null, null, null, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE25, null, null, null, null, h4.m.e(-1946653117, true, new z30.r() { // from class: fb0.t1
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return C2077n2.S0(c1876s1, (m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, 24576, 196608, 6, 1015791);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(-1814948468);
            }
            interfaceC3901q2.R();
            if (t0(interfaceC3848i23)) {
                interfaceC3901q2.Y(-1799721981);
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModelV0 = v0(interfaceC3848i25);
                String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.entry_remove_modal_title, new Object[]{Integer.valueOf(kVOnlineOrderEntryUiModelV0 != null ? kVOnlineOrderEntryUiModelV0.getQuantity() : 0)}, interfaceC3901q2, 6);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_remove_modal_subtitle, interfaceC3901q2, 6);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_remove_modal_positive_button, interfaceC3901q2, 6);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_remove_modal_negative_button, interfaceC3901q2, 6);
                Object objE26 = interfaceC3901q2.E();
                if (objE26 == companion.a()) {
                    objE26 = new z30.a() { // from class: fb0.v1
                        @Override // z30.a
                        public final Object invoke() {
                            return C2077n2.V0(interfaceC3848i23);
                        }
                    };
                    interfaceC3901q2.w(objE26);
                }
                z30.a aVar18 = (z30.a) objE26;
                boolean zG18 = interfaceC3901q2.G(c2009e6) | interfaceC3901q2.b(z11);
                Object objE27 = interfaceC3901q2.E();
                if (zG18 || objE27 == companion.a()) {
                    final InterfaceC3848i2 interfaceC3848i27 = interfaceC3848i25;
                    final InterfaceC3848i2 interfaceC3848i28 = interfaceC3848i26;
                    objE27 = new z30.a() { // from class: fb0.w1
                        @Override // z30.a
                        public final Object invoke() {
                            return C2077n2.W0(interfaceC3848i27, interfaceC3848i28, c2009e6, z11, interfaceC3848i23);
                        }
                    };
                    interfaceC3901q2.w(objE27);
                }
                C3185w5.h(null, strC, strB, strB2, strB3, 0L, 0L, 0L, 0L, 0L, aVar18, (z30.a) objE27, interfaceC3901q2, 0, 6, 993);
            } else {
                interfaceC3901q2.Y(-1814948468);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D1(z30.a aVar, z30.a aVar2) {
        if (aVar != null) {
        }
        aVar2.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E0(C2009e6 c2009e6) {
        c2009e6.c0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E1(Context context, Product product, boolean z11) {
        MainTabActivity mainTabActivity = context instanceof MainTabActivity ? (MainTabActivity) context : null;
        if (mainTabActivity != null) {
            MainTabActivity.v1(mainTabActivity, product != null ? product.getCode() : null, z11, false, 4, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F0(C2009e6 c2009e6) {
        c2009e6.t0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F1(o4.m mVar, C1851m0 c1851m0, String str, WishListUiState wishListUiState, ProductListParams productListParams, z30.p pVar, z30.a aVar, z30.l lVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, z30.a aVar8, z30.a aVar9, z30.a aVar10, z30.a aVar11, z30.l lVar2, z30.l lVar3, z30.a aVar12, z30.a aVar13, z30.a aVar14, z30.a aVar15, z30.a aVar16, z30.a aVar17, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        h0(mVar, c1851m0, str, wishListUiState, productListParams, pVar, aVar, lVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, lVar2, lVar3, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G0(C2009e6 c2009e6, KVOnlineOrderEntryUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        c2009e6.f0(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H0(z30.p pVar, InterfaceC3928t5 interfaceC3928t5, KVOnlineOrderEntryUiModel it) {
        kotlin.jvm.internal.s.i(it, "it");
        pVar.invoke(q0(interfaceC3928t5).getUser(), it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I0(C2009e6 c2009e6, String productCode, String quantityString) {
        kotlin.jvm.internal.s.i(productCode, "productCode");
        kotlin.jvm.internal.s.i(quantityString, "quantityString");
        c2009e6.P(productCode, quantityString);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J0(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K0(x xVar, InterfaceC3928t5 interfaceC3928t5, z30.q qVar, C2009e6 c2009e6, z30.a aVar) {
        User user = q0(interfaceC3928t5).getUser();
        if (user != null) {
            qVar.invoke(user, Boolean.FALSE, Boolean.TRUE);
        } else {
            c2009e6.x0(true);
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L0(z30.l lVar, Context context) {
        lVar.invoke(new Tooltip(context.getString(nl.kruidvat.voordeelkaart.R.string.fastlane_tooltip_title), context.getString(nl.kruidvat.voordeelkaart.R.string.fastlane_tooltip_subtitle), null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_kruidvat_truck), null, null, null, R.styleable.AppCompatTheme_viewInflaterClass, null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M0(Context context, InterfaceC3928t5 interfaceC3928t5, Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (kotlin.jvm.internal.s.e(j0(interfaceC3928t5).getConnectionState(), "CONNECTED")) {
            MainTabActivity mainTabActivity = context instanceof MainTabActivity ? (MainTabActivity) context : null;
            if (mainTabActivity != null) {
                mainTabActivity.t1(it);
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23, KVOnlineOrderEntryUiModel entry, int i11) {
        kotlin.jvm.internal.s.i(entry, "entry");
        w0(interfaceC3848i2, entry);
        y0(interfaceC3848i22, Integer.valueOf(i11));
        u0(interfaceC3848i23, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O0(z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P0(C2009e6 c2009e6) {
        c2009e6.Y();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q0(C2009e6 c2009e6) {
        C2009e6.B0(c2009e6, false, true, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R0(InterfaceC3848i2 interfaceC3848i2) {
        v1(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S0(final C1876s1 c1876s1, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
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
                C3804c0.q(-1946653117, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:363)");
            }
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fb0.g2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.T0(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean zG = interfaceC3901q.G(c1876s1);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fb0.h2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.U0(c1876s1);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            hb0.b.b(mVarH, aVar2, (z30.a) objE2, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T0(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U0(C1876s1 c1876s1) {
        C1851m0.T(c1876s1, "CHECKOUT", null, null, 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V0(InterfaceC3848i2 interfaceC3848i2) {
        u0(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W0(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, C2009e6 c2009e6, boolean z11, InterfaceC3848i2 interfaceC3848i23) {
        KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModelV0 = v0(interfaceC3848i2);
        Integer numX0 = x0(interfaceC3848i22);
        if (kVOnlineOrderEntryUiModelV0 != null && numX0 != null) {
            c2009e6.a0(kVOnlineOrderEntryUiModelV0, numX0.intValue(), z11);
            w0(interfaceC3848i2, null);
            y0(interfaceC3848i22, null);
        }
        u0(interfaceC3848i23, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X0(C2009e6 c2009e6, KVOnlineOrderEntryUiModel entry, int i11, int i12) {
        kotlin.jvm.internal.s.i(entry, "entry");
        c2009e6.F0(i11, entry, i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y0(C2009e6 c2009e6, boolean z11, KVOnlineOrderEntryUiModel entry, int i11) {
        kotlin.jvm.internal.s.i(entry, "entry");
        c2009e6.a0(entry, i11, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z0(C2009e6 c2009e6, KVOfflineOrderEntryUiModel entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        c2009e6.s0(entry);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a1(C2009e6 c2009e6, boolean z11, ib0.h entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        c2009e6.o0(z11, entry);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b1(C2009e6 c2009e6) {
        c2009e6.Z();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c1(InterfaceC3848i2 interfaceC3848i2) {
        s0(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d1(final C2009e6 c2009e6, final InterfaceC3848i2 interfaceC3848i2, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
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
                C3804c0.q(636038328, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:403)");
            }
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z11 = i13 == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fb0.e1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.e1(aVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean zG = interfaceC3901q.G(c2009e6) | (i13 == 32);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fb0.f1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.f1(c2009e6, aVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            mb0.b.b(mVarH, aVar2, (z30.a) objE2, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e1(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (aVar != null) {
        }
        s0(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f1(C2009e6 c2009e6, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        c2009e6.b0();
        if (aVar != null) {
        }
        s0(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g1(InterfaceC3848i2 interfaceC3848i2) {
        n1(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:336:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h0(o4.m r46, final kotlin.C1851m0 r47, java.lang.String r48, final he0.WishListUiState r49, id0.ProductListParams r50, final z30.p<? super com.ovolab.asw.consumer2.network.model.user.User, ? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r51, final z30.a<l30.j0> r52, final z30.l<? super java.lang.String, l30.j0> r53, final z30.a<l30.j0> r54, final z30.a<l30.j0> r55, final z30.a<l30.j0> r56, final z30.a<l30.j0> r57, final z30.a<l30.j0> r58, final z30.a<l30.j0> r59, final z30.a<l30.j0> r60, final z30.a<l30.j0> r61, final z30.a<l30.j0> r62, final z30.a<l30.j0> r63, final z30.l<? super java.lang.String, l30.j0> r64, z30.l<? super java.lang.String, l30.j0> r65, final z30.a<l30.j0> r66, final z30.a<l30.j0> r67, final z30.a<l30.j0> r68, final z30.a<l30.j0> r69, final z30.a<l30.j0> r70, final z30.a<l30.j0> r71, kotlin.InterfaceC3901q r72, final int r73, final int r74, final int r75, final int r76) {
        /*
            Method dump skipped, instruction units count: 1766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2077n2.h0(o4.m, e9.m0, java.lang.String, he0.c, id0.r0, z30.p, z30.a, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z30.l, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z30.a, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h1(final C2009e6 c2009e6, final InterfaceC3928t5 interfaceC3928t5, final z30.q qVar, final InterfaceC2205g interfaceC2205g, final z30.a aVar, InterfaceC3848i2 interfaceC3848i2, o4.m modifier, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        final InterfaceC3848i2 interfaceC3848i22;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar2) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1468641361, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:424)");
            }
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z11 = i13 == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                interfaceC3848i22 = interfaceC3848i2;
                objE = new z30.a() { // from class: fb0.g1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.i1(aVar2, interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE);
            } else {
                interfaceC3848i22 = interfaceC3848i2;
            }
            z30.a aVar3 = (z30.a) objE;
            boolean zG = interfaceC3901q.G(c2009e6) | (i13 == 32) | interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(qVar) | interfaceC3901q.G(interfaceC2205g) | interfaceC3901q.X(aVar);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                final InterfaceC3848i2 interfaceC3848i23 = interfaceC3848i22;
                z30.a aVar4 = new z30.a() { // from class: fb0.h1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.j1(c2009e6, aVar2, interfaceC2205g, interfaceC3848i23, interfaceC3928t5, qVar, aVar);
                    }
                };
                interfaceC3901q.w(aVar4);
                objE2 = aVar4;
            }
            jb0.b.b(mVarH, aVar3, (z30.a) objE2, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i1(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (aVar != null) {
        }
        n1(interfaceC3848i2, false);
        return j0.f45804a;
    }

    private static final ConnectionUiState j0(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j1(C2009e6 c2009e6, z30.a aVar, InterfaceC2205g interfaceC2205g, InterfaceC3848i2 interfaceC3848i2, InterfaceC3928t5 interfaceC3928t5, z30.q qVar, z30.a aVar2) {
        c2009e6.r0();
        if (aVar != null) {
        }
        n1(interfaceC3848i2, false);
        User user = q0(interfaceC3928t5).getUser();
        if (user != null) {
            Boolean bool = Boolean.FALSE;
            qVar.invoke(user, bool, bool);
        } else {
            c2009e6.x0(true);
            aVar2.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 k0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return InterfaceC2211i.f(NavHost, InterfaceC2211i.a.INSTANCE.c(), i2.l.l(200, 0, g0.e(), 2, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k1(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 l0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return C2188a0.q(i2.l.l(200, 0, g0.e(), 2, null), 0.0f, 2, null);
    }

    private static final int l1(InterfaceC3834g2 interfaceC3834g2) {
        return interfaceC3834g2.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 m0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return C2188a0.o(i2.l.l(200, 0, g0.e(), 2, null), 0.0f, 2, null);
    }

    private static final void m1(InterfaceC3834g2 interfaceC3834g2, int i11) {
        interfaceC3834g2.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 n0(InterfaceC2211i NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        return InterfaceC2211i.d(NavHost, InterfaceC2211i.a.INSTANCE.d(), i2.l.l(200, 0, g0.e(), 2, null), null, 4, null);
    }

    private static final void n1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(final String str, final Context context, final C1876s1 c1876s1, final WishListUiState wishListUiState, final z30.p pVar, final z30.a aVar, final z30.l lVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final InterfaceC3928t5 interfaceC3928t5, final z30.l lVar2, final z30.a aVar5, final C1851m0 c1851m0, final z30.a aVar6, final z30.a aVar7, final z30.a aVar8, final z30.a aVar9, final z30.l lVar3, final z30.a aVar10, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        g9.s.c(NavHost, "CART", null, null, null, null, null, null, null, h4.m.c(-932269339, true, new z30.r() { // from class: fb0.m2
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C2077n2.p0(str, context, c1876s1, wishListUiState, pVar, aVar, lVar, aVar2, aVar3, aVar4, interfaceC3928t5, lVar2, aVar5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "CHECKOUT", null, null, null, null, null, null, null, h4.m.c(-835303332, true, new z30.r() { // from class: fb0.h0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C2077n2.x1(c1876s1, c1851m0, aVar6, lVar, aVar7, aVar8, aVar9, lVar3, aVar10, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o1(C1876s1 c1876s1) {
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(String str, final Context context, final C1876s1 c1876s1, final WishListUiState wishListUiState, final z30.p pVar, final z30.a aVar, final z30.l lVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final InterfaceC3928t5 interfaceC3928t5, final z30.l lVar2, final z30.a aVar5, final InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        Object obj;
        final InterfaceC3928t5 interfaceC3928t52;
        C2009e6 c2009e6;
        int i12;
        int i13;
        C2009e6 c2009e62;
        final InterfaceC3848i2 interfaceC3848i2;
        final InterfaceC3848i2 interfaceC3848i22;
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-932269339, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:133)");
        }
        interfaceC3901q.Y(-1614864554);
        g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
        if (g1VarC == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(C2009e6.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        final C2009e6 c2009e63 = (C2009e6) d1VarB;
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(c2009e63.l0(), null, null, null, interfaceC3901q, 0, 7);
        final InterfaceC3928t5 interfaceC3928t5B = v8.a.b(c2009e63.h0(), null, null, null, null, interfaceC3901q, 48, 14);
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE);
        }
        final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE2);
        }
        final InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE2;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE3);
        }
        final InterfaceC3848i2 interfaceC3848i25 = (InterfaceC3848i2) objE3;
        Object objE4 = interfaceC3901q.E();
        if (objE4 == companion.a()) {
            objE4 = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE4);
        }
        final InterfaceC3848i2 interfaceC3848i26 = (InterfaceC3848i2) objE4;
        Object objE5 = interfaceC3901q.E();
        if (objE5 == companion.a()) {
            objE5 = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE5);
        }
        final InterfaceC3848i2 interfaceC3848i27 = (InterfaceC3848i2) objE5;
        Object objE6 = interfaceC3901q.E();
        if (objE6 == companion.a()) {
            objE6 = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE6);
        }
        final InterfaceC3848i2 interfaceC3848i28 = (InterfaceC3848i2) objE6;
        final boolean zB = qa0.a.b(interfaceC3901q, 0);
        KVCartUiModel cartState = q0(interfaceC3928t5C).getCartState();
        boolean zX = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c2009e63);
        Object objE7 = interfaceC3901q.E();
        if (zX || objE7 == companion.a()) {
            objE7 = new a(c2009e63, interfaceC3928t5C, null);
            interfaceC3901q.w(objE7);
        }
        C3833g1.f(cartState, (z30.p) objE7, interfaceC3901q, 0);
        j0 j0Var = j0.f45804a;
        boolean zG = interfaceC3901q.G(c2009e63);
        Object objE8 = interfaceC3901q.E();
        if (zG || objE8 == companion.a()) {
            objE8 = new z30.l() { // from class: fb0.n0
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return C2077n2.z0(c2009e63, (C3812d1) obj2);
                }
            };
            interfaceC3901q.w(objE8);
        }
        C3833g1.c(j0Var, (z30.l) objE8, interfaceC3901q, 6);
        boolean zX2 = interfaceC3901q.X(str) | interfaceC3901q.G(c2009e63);
        Object objE9 = interfaceC3901q.E();
        if (zX2 || objE9 == companion.a()) {
            objE9 = new j(str, c2009e63, null);
            interfaceC3901q.w(objE9);
        }
        C3833g1.f(j0Var, (z30.p) objE9, interfaceC3901q, 6);
        String shoppingList = q0(interfaceC3928t5C).getShoppingList();
        boolean zX3 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(context) | interfaceC3901q.G(c2009e63);
        Object objE10 = interfaceC3901q.E();
        if (zX3 || objE10 == companion.a()) {
            objE10 = new k(context, c2009e63, interfaceC3928t5C, null);
            interfaceC3901q.w(objE10);
        }
        C3833g1.f(shoppingList, (z30.p) objE10, interfaceC3901q, 0);
        Boolean boolValueOf = Boolean.valueOf(q0(interfaceC3928t5C).getForbiddenEntriesDeleted());
        boolean zX4 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c1876s1);
        Object objE11 = interfaceC3901q.E();
        if (zX4 || objE11 == companion.a()) {
            objE11 = new l(c1876s1, interfaceC3928t5C, null);
            interfaceC3901q.w(objE11);
        }
        C3833g1.f(boolValueOf, (z30.p) objE11, interfaceC3901q, 0);
        boolean zX5 = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c2009e63) | interfaceC3901q.G(c1876s1);
        Object objE12 = interfaceC3901q.E();
        if (zX5 || objE12 == companion.a()) {
            interfaceC3928t52 = interfaceC3928t5C;
            obj = new z30.q() { // from class: fb0.q0
                @Override // z30.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return C2077n2.A0(c2009e63, c1876s1, interfaceC3928t52, interfaceC3848i25, interfaceC3848i24, interfaceC3848i23, (User) obj2, ((Boolean) obj3).booleanValue(), ((Boolean) obj4).booleanValue());
                }
            };
            interfaceC3901q.w(obj);
        } else {
            obj = objE12;
            interfaceC3928t52 = interfaceC3928t5C;
        }
        final z30.q qVar = (z30.q) obj;
        Boolean boolValueOf2 = Boolean.valueOf(q0(interfaceC3928t52).getGoToCheckoutAfterUpsell());
        boolean zX6 = interfaceC3901q.X(interfaceC3928t52) | interfaceC3901q.G(c2009e63) | interfaceC3901q.G(c1876s1);
        Object objE13 = interfaceC3901q.E();
        if (zX6 || objE13 == companion.a()) {
            objE13 = new m(c2009e63, c1876s1, interfaceC3928t52, null);
            interfaceC3901q.w(objE13);
        }
        C3833g1.f(boolValueOf2, (z30.p) objE13, interfaceC3901q, 0);
        User user = q0(interfaceC3928t52).getUser();
        boolean zX7 = interfaceC3901q.X(interfaceC3928t52) | interfaceC3901q.X(qVar) | interfaceC3901q.G(c2009e63);
        Object objE14 = interfaceC3901q.E();
        if (zX7 || objE14 == companion.a()) {
            objE14 = new n(qVar, c2009e63, interfaceC3928t52, null);
            interfaceC3901q.w(objE14);
        }
        C3833g1.f(user, (z30.p) objE14, interfaceC3901q, 0);
        Boolean boolValueOf3 = Boolean.valueOf(q0(interfaceC3928t52).getCartMerge());
        boolean zX8 = interfaceC3901q.X(interfaceC3928t52) | interfaceC3901q.G(c1876s1);
        Object objE15 = interfaceC3901q.E();
        if (zX8 || objE15 == companion.a()) {
            objE15 = new o(c1876s1, interfaceC3928t52, null);
            interfaceC3901q.w(objE15);
        }
        C3833g1.f(boolValueOf3, (z30.p) objE15, interfaceC3901q, 0);
        boolean zG2 = interfaceC3901q.G(c2009e63);
        Object objE16 = interfaceC3901q.E();
        if (zG2 || objE16 == companion.a()) {
            objE16 = new z30.l() { // from class: fb0.s0
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return C2077n2.B0(c2009e63, (C3812d1) obj2);
                }
            };
            interfaceC3901q.w(objE16);
        }
        C3833g1.c(j0Var, (z30.l) objE16, interfaceC3901q, 6);
        boolean zG3 = interfaceC3901q.G(c2009e63);
        Object objE17 = interfaceC3901q.E();
        if (zG3 || objE17 == companion.a()) {
            objE17 = new b(c2009e63, null);
            interfaceC3901q.w(objE17);
        }
        C1424e.c(null, (z30.p) objE17, interfaceC3901q, 0, 1);
        final InterfaceC3928t5 interfaceC3928t53 = interfaceC3928t52;
        final InterfaceC3928t5 interfaceC3928t54 = interfaceC3928t53;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        gh.h(null, null, h4.m.e(-658340618, true, new z30.r() { // from class: fb0.t0
            @Override // z30.r
            public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                return C2077n2.D0(c2009e63, wishListUiState, zB, pVar, interfaceC3928t53, aVar, lVar, qVar, aVar2, aVar3, aVar4, context, interfaceC3928t5, lVar2, aVar5, interfaceC3928t5B, interfaceC3848i27, interfaceC3848i28, interfaceC3848i26, interfaceC3848i24, c1876s1, (x) obj2, (l) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
            }
        }, interfaceC3901q2, 54), interfaceC3901q2, 384, 3);
        if (w1(interfaceC3848i25)) {
            interfaceC3901q2.Y(-1966390872);
            long jC = ce0.a.c();
            Object objE18 = interfaceC3901q2.E();
            if (objE18 == companion.a()) {
                interfaceC3848i22 = interfaceC3848i25;
                objE18 = new z30.a() { // from class: fb0.u0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.c1(interfaceC3848i22);
                    }
                };
                interfaceC3901q2.w(objE18);
            } else {
                interfaceC3848i22 = interfaceC3848i25;
            }
            c2009e6 = c2009e63;
            a9.p(null, null, null, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE18, null, null, null, null, h4.m.e(636038328, true, new z30.r() { // from class: fb0.v0
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return C2077n2.d1(c2009e63, interfaceC3848i22, (m) obj2, (a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q, 24576, 196608, 6, 1015791);
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.R();
            i12 = -1982757539;
        } else {
            c2009e6 = c2009e63;
            i12 = -1982757539;
            interfaceC3901q2.Y(-1982757539);
            interfaceC3901q2.R();
        }
        if (C0(interfaceC3848i23)) {
            interfaceC3901q2.Y(-1965482293);
            long jC2 = ce0.a.c();
            Object objE19 = interfaceC3901q2.E();
            if (objE19 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i23;
                objE19 = new z30.a() { // from class: fb0.w0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.g1(interfaceC3848i2);
                    }
                };
                interfaceC3901q2.w(objE19);
            } else {
                interfaceC3848i2 = interfaceC3848i23;
            }
            final InterfaceC3848i2 interfaceC3848i29 = interfaceC3848i2;
            final C2009e6 c2009e64 = c2009e6;
            h4.f fVarE = h4.m.e(-1468641361, true, new z30.r() { // from class: fb0.x0
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return C2077n2.h1(c2009e64, interfaceC3928t54, qVar, composable, aVar2, interfaceC3848i29, (m) obj2, (a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901q2, 54);
            interfaceC3928t54 = interfaceC3928t54;
            c2009e62 = c2009e64;
            a9.p(null, null, null, null, jC2, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE19, null, null, null, null, fVarE, interfaceC3901q, 24576, 196608, 6, 1015791);
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.R();
            i13 = -1982757539;
        } else {
            i13 = i12;
            c2009e62 = c2009e6;
            interfaceC3901q2.Y(i13);
            interfaceC3901q2.R();
        }
        if (q0(interfaceC3928t54).getShowUpsell()) {
            interfaceC3901q2.Y(-1964322955);
            Object objE20 = interfaceC3901q2.E();
            if (objE20 == companion.a()) {
                objE20 = new z30.l() { // from class: fb0.y0
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(C2077n2.k1((EnumC3523u7) obj2));
                    }
                };
                interfaceC3901q2.w(objE20);
            }
            final C3493s7 c3493s7T = C3430o4.T(true, (z30.l) objE20, interfaceC3901q2, 54, 0);
            Object objE21 = interfaceC3901q2.E();
            if (objE21 == companion.a()) {
                objE21 = C3941v4.a(0);
                interfaceC3901q2.w(objE21);
            }
            final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) objE21;
            Object objE22 = interfaceC3901q2.E();
            if (objE22 == companion.a()) {
                objE22 = C3833g1.j(p30.i.f60821a, interfaceC3901q2);
                interfaceC3901q2.w(objE22);
            }
            final o0 o0Var = (o0) objE22;
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901q2, 0);
            boolean zG4 = interfaceC3901q2.G(c1876s1B);
            Object objE23 = interfaceC3901q2.E();
            if (zG4 || objE23 == companion.a()) {
                objE23 = new z30.a() { // from class: fb0.z0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.o1(c1876s1B);
                    }
                };
                interfaceC3901q2.w(objE23);
            }
            z30.a aVar6 = (z30.a) objE23;
            long jC3 = ce0.a.c();
            z30.a aVar7 = l1(interfaceC3834g2) > 0 ? aVar6 : null;
            z4.c cVarC = s5.d.c(2131165682, interfaceC3901q2, 6);
            final C2009e6 c2009e65 = c2009e62;
            boolean zG5 = interfaceC3901q2.G(o0Var) | interfaceC3901q2.X(c3493s7T) | interfaceC3901q2.G(c2009e65);
            Object objE24 = interfaceC3901q2.E();
            if (zG5 || objE24 == companion.a()) {
                objE24 = new z30.a() { // from class: fb0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.p1(o0Var, c3493s7T, c2009e65);
                    }
                };
                interfaceC3901q2.w(objE24);
            }
            final InterfaceC3928t5 interfaceC3928t55 = interfaceC3928t54;
            a9.p(null, c3493s7T, null, null, jC3, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, aVar7, (z30.a) objE24, null, cVarC, null, null, h4.m.e(1121695088, true, new z30.r() { // from class: fb0.p0
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return C2077n2.q1(c1876s1B, c2009e65, interfaceC3928t55, interfaceC3834g2, (m) obj2, (a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q, 24576, z4.c.f91912g << 21, 6, 868333);
            interfaceC3901q2 = interfaceC3901q;
        } else {
            interfaceC3901q2.Y(i13);
        }
        interfaceC3901q2.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p1(o0 o0Var, C3493s7 c3493s7, C2009e6 c2009e6) {
        f70.k.d(o0Var, null, null, new i(c3493s7, c2009e6, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CartUiState q0(InterfaceC3928t5<CartUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q1(C1876s1 c1876s1, final C2009e6 c2009e6, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3834g2 interfaceC3834g2, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1121695088, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:475)");
            }
            List<MissedPromotion> listQ = q0(interfaceC3928t5).q();
            String upsellDestination = q0(interfaceC3928t5).getUpsellDestination();
            if (upsellDestination == null) {
                upsellDestination = "";
            }
            String str = upsellDestination;
            boolean zG = interfaceC3901q.G(c2009e6);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.p() { // from class: fb0.a1
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2077n2.r1(c2009e6, (Product) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.p pVar = (z30.p) objE;
            boolean zG2 = interfaceC3901q.G(c2009e6);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fb0.b1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.s1(c2009e6);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar2 = (z30.a) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.l() { // from class: fb0.d1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2077n2.t1(interfaceC3834g2, ((Integer) obj).intValue());
                    }
                };
                interfaceC3901q.w(objE3);
            }
            pb0.l.k(modifier, listQ, str, c1876s1, pVar, aVar2, (z30.l) objE3, interfaceC3901q, (i12 & 14) | 1572864, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final List<ProductUiState> r0(InterfaceC3928t5<? extends List<ProductUiState>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r1(C2009e6 c2009e6, Product product, int i11) {
        kotlin.jvm.internal.s.i(product, "product");
        c2009e6.G0(i11, product);
        return j0.f45804a;
    }

    private static final void s0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s1(C2009e6 c2009e6) {
        c2009e6.q0();
        return j0.f45804a;
    }

    private static final boolean t0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t1(InterfaceC3834g2 interfaceC3834g2, int i11) {
        m1(interfaceC3834g2, i11);
        return j0.f45804a;
    }

    private static final void u0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean u1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final KVOnlineOrderEntryUiModel v0(InterfaceC3848i2<KVOnlineOrderEntryUiModel> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void v1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final void w0(InterfaceC3848i2<KVOnlineOrderEntryUiModel> interfaceC3848i2, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        interfaceC3848i2.setValue(kVOnlineOrderEntryUiModel);
    }

    private static final boolean w1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final Integer x0(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x1(C1876s1 c1876s1, C1851m0 c1851m0, z30.a aVar, z30.l lVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.l lVar2, z30.a aVar5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-835303332, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous>.<anonymous> (CartHostScreen.kt:496)");
        }
        o4.m mVarF = x3.f(n2.j.d(o4.m.INSTANCE, ce0.a.c(), null, 2, null), 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new p(c1876s1);
            interfaceC3901q.w(objE);
        }
        z30.a aVar6 = (z30.a) objE;
        boolean zG2 = interfaceC3901q.G(c1876s1);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new q(c1876s1);
            interfaceC3901q.w(objE2);
        }
        i3.r0(mVarF, c1851m0, c1876s1, aVar6, aVar, lVar, aVar2, aVar3, aVar4, lVar2, (z30.a) objE2, interfaceC3901q, 6, 0, 0);
        j0 j0Var = j0.f45804a;
        boolean zX = interfaceC3901q.X(aVar5);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new r(aVar5, null);
            interfaceC3901q.w(objE3);
        }
        C3833g1.f(j0Var, (z30.p) objE3, interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    private static final void y0(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters y1(ProductListParams productListParams) {
        return new DefinitionParameters(null, null, 3, null).a(ProductListParams.e(productListParams, null, null, null, null, null, null, true, false, null, 447, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 z0(C2009e6 c2009e6, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        return new s(c2009e6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z1(e4 e4Var, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final Context context, o4.m modifier, final z30.a aVar5, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar5) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1529483800, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartHostScreen.<anonymous>.<anonymous> (CartHostScreen.kt:543)");
            }
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z11 = i13 == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fb0.i0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.A1(aVar5);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar6 = (z30.a) objE;
            boolean zX = (i13 == 32) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fb0.j0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.B1(aVar5, aVar, aVar2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar7 = (z30.a) objE2;
            boolean zX2 = (i13 == 32) | interfaceC3901q.X(aVar3);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: fb0.k0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.C1(aVar5, aVar3);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.a aVar8 = (z30.a) objE3;
            boolean zX3 = interfaceC3901q.X(aVar4) | (i13 == 32);
            Object objE4 = interfaceC3901q.E();
            if (zX3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: fb0.l0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2077n2.D1(aVar5, aVar4);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.a aVar9 = (z30.a) objE4;
            boolean zG = interfaceC3901q.G(context);
            Object objE5 = interfaceC3901q.E();
            if (zG || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new z30.p() { // from class: fb0.m0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2077n2.E1(context, (Product) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3901q.w(objE5);
            }
            q0.s(modifier, e4Var, aVar6, aVar7, aVar8, aVar9, (z30.p) objE5, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
