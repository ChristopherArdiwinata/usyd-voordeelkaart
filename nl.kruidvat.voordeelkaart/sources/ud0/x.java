package ud0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import da0.CartUpdate;
import da0.OrderWarning;
import da0.QuantityUpdate;
import ee0.l0;
import f70.o0;
import f70.y0;
import g80.c;
import ie0.ProductUiState;
import j00.r;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.C2416l1;
import kotlin.C3042h7;
import kotlin.C3047i2;
import kotlin.C3156t4;
import kotlin.C3158t6;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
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
import kotlin.coroutines.Continuation;
import kotlin.rg;
import kotlin.yb;
import l30.j0;
import l9.w;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.x5;
import nl.kruidvat.customer.app.ui.mykruidvat.offers.b;
import nl.kruidvat.customer.model.PLPType;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import u5.g0;
import u5.i0;
import uc0.MyKvUserPersonalOffer;
import v2.r0;
import v2.z0;
import v4.r1;
import x5.TextStyle;
import xc0.f1;

/* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u001aË\u0001\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u000f2,\u0010\u0018\u001a(\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\r0\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b \u0010!¨\u0006%²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;", "uiState", "", "Luc0/k1;", "offers", "", "isLoadingOffers", "Lm9/a;", "Lie0/e0;", "purchasedProductsPagingItems", "Lkotlin/Function0;", "Ll30/j0;", "onBackNavigation", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onOpenProduct", "Lda0/f;", "onProductQuantityUpdated", "Lkotlin/Function5;", "", "Lg80/c;", "Ljd0/g;", "onToggleWishlist", "", "onClickUrl", "onRefresh", "q", "(Lo4/m;Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;Ljava/util/List;ZLm9/a;Lz30/a;Lz30/l;Lz30/l;Lz30/s;Lz30/l;Lz30/a;Lz3/q;III)V", OTUXParamsKeys.OT_UX_TITLE, "subTitle", "o", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "showConfettiAnimations", "shortcutsHeaderHeightPx", "isVisibleForTheFirstTime", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreenKt$PreviousPurchasedProductsScreen$1$1", f = "PreviousPurchasedProductsScreen.kt", l = {131}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b.UiState f76016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f76017c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b.UiState uiState, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76016b = uiState;
            this.f76017c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f76016b, this.f76017c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76015a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f76016b.getIsOffersListChanged()) {
                    this.f76015a = 1;
                    if (y0.b(500L, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            x.t(this.f76017c, true);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreenKt$PreviousPurchasedProductsScreen$3$1$1$1$2$1$3$1$1", f = "PreviousPurchasedProductsScreen.kt", l = {176}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f76019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f76020c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z0 z0Var, InterfaceC3848i2<Integer> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f76019b = z0Var;
            this.f76020c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f76019b, this.f76020c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76018a;
            if (i11 == 0) {
                l30.v.b(obj);
                z0 z0Var = this.f76019b;
                int i12 = -x.u(this.f76020c);
                this.f76018a = 1;
                if (z0Var.q(1, i12, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreenKt$PreviousPurchasedProductsScreen$3$1$1$1$2$1$6$1$1", f = "PreviousPurchasedProductsScreen.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f76022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f76023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f76024d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z0 z0Var, int i11, InterfaceC3848i2<Integer> interfaceC3848i2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f76022b = z0Var;
            this.f76023c = i11;
            this.f76024d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f76022b, this.f76023c, this.f76024d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f76021a;
            if (i11 == 0) {
                l30.v.b(obj);
                z0 z0Var = this.f76022b;
                int i12 = this.f76023c;
                int i13 = -x.u(this.f76024d);
                this.f76021a = 1;
                if (z0Var.q(i12, i13, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreenKt$PreviousPurchasedProductsScreen$3$1$1$3$1$1", f = "PreviousPurchasedProductsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ProductUiState f76026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Product f76027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f76028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f76029e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ProductUiState productUiState, Product product, int i11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f76026b = productUiState;
            this.f76027c = product;
            this.f76028d = i11;
            this.f76029e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f76026b, this.f76027c, this.f76028d, this.f76029e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f76025a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (x.H(this.f76029e)) {
                e90.a.f25306a.a(new v80.d(this.f76027c, kotlin.coroutines.jvm.internal.b.d(this.f76028d), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS_IN_OFFER), kotlin.coroutines.jvm.internal.b.a(this.f76026b.getIsSponsored()), jd0.g.SINGLE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<Boolean, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f76030a;

        e(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f76030a = interfaceC3848i2;
        }

        public final void a(boolean z11) {
            if (!x.H(this.f76030a) || z11) {
                return;
            }
            x.I(this.f76030a, false);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            a(bool.booleanValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Product f76031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f76032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<Product, j0> f76033c;

        /* JADX WARN: Multi-variable type inference failed */
        f(Product product, int i11, z30.l<? super Product, j0> lVar) {
            this.f76031a = product;
            this.f76032b = i11;
            this.f76033c = lVar;
        }

        public final void a() {
            d80.a.f23479a.d(new v80.c(this.f76031a, Integer.valueOf(this.f76032b), new c.PurchasedProducts("Eerder gekocht"), null, null, null, 56, null));
            this.f76033c.invoke(this.f76031a);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<QuantityUpdate, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<CartUpdate, j0> f76034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f76035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f76036c;

        /* JADX WARN: Multi-variable type inference failed */
        g(z30.l<? super CartUpdate, j0> lVar, Product product, int i11) {
            this.f76034a = lVar;
            this.f76035b = product;
            this.f76036c = i11;
        }

        public final void a(QuantityUpdate it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f76034a.invoke(new CartUpdate(this.f76035b, Integer.valueOf(this.f76036c), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS_IN_OFFER), it));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(QuantityUpdate quantityUpdate) {
            a(quantityUpdate);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.s<Product, Integer, g80.c, Boolean, jd0.g, j0> f76037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f76038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f76039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ProductUiState f76040d;

        /* JADX WARN: Multi-variable type inference failed */
        h(z30.s<? super Product, ? super Integer, ? super g80.c, ? super Boolean, ? super jd0.g, j0> sVar, Product product, int i11, ProductUiState productUiState) {
            this.f76037a = sVar;
            this.f76038b = product;
            this.f76039c = i11;
            this.f76040d = productUiState;
        }

        public final void a() {
            this.f76037a.y(this.f76038b, Integer.valueOf(this.f76039c), d80.a.f23479a.g(PLPType.PURCHASED_PRODUCTS_IN_OFFER), Boolean.valueOf(this.f76040d.getIsSponsored()), jd0.g.SINGLE);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<OrderWarning, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f76041a = new i();

        i() {
        }

        public final void a(OrderWarning it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(OrderWarning orderWarning) {
            a(orderWarning);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9.w f76044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m9.a<ProductUiState> f76045b;

        l(l9.w wVar, m9.a<ProductUiState> aVar) {
            this.f76044a = wVar;
            this.f76045b = aVar;
        }

        public final void a() {
            if (this.f76044a instanceof w.Error) {
                this.f76045b.k();
                return;
            }
            int iG = this.f76045b.g() - 1;
            if (iG >= 0) {
                this.f76045b.f(iG);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.a<InterfaceC3848i2<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f76046a = new m();

        m() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3848i2<Boolean> invoke() {
            return C3886n5.e(Boolean.TRUE, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f76047a;

        public n(List list) {
            this.f76047a = list;
        }

        public final Object a(int i11) {
            this.f76047a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f76048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f76049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o4.m f76050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l f76051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f76052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.s f76053f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f76054g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List f76055h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f76056i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ t2.x f76057j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f76058k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f76059l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ l9.w f76060m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ m9.a f76061n;

        public o(List list, z0 z0Var, o4.m mVar, z30.l lVar, z30.l lVar2, z30.s sVar, z30.l lVar3, List list2, boolean z11, t2.x xVar, boolean z12, boolean z13, l9.w wVar, m9.a aVar) {
            this.f76048a = list;
            this.f76049b = z0Var;
            this.f76050c = mVar;
            this.f76051d = lVar;
            this.f76052e = lVar2;
            this.f76053f = sVar;
            this.f76054g = lVar3;
            this.f76055h = list2;
            this.f76056i = z11;
            this.f76057j = xVar;
            this.f76058k = z12;
            this.f76059l = z13;
            this.f76060m = wVar;
            this.f76061n = aVar;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            Object dVar;
            int i14;
            ProductUiState productUiState;
            int i15;
            Product product;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            int i16 = i13;
            if (!interfaceC3901q.q((i16 & 147) != 146, i16 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            ProductUiState productUiState2 = (ProductUiState) this.f76048a.get(i11);
            interfaceC3901q.Y(-1095758276);
            Product product2 = productUiState2.getProduct();
            Object[] objArr = {Integer.valueOf(i11)};
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = m.f76046a;
                interfaceC3901q.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) k4.d.f(objArr, (z30.a) objE, interfaceC3901q, 48);
            Boolean boolValueOf = Boolean.valueOf(x.H(interfaceC3848i2));
            Integer numValueOf = Integer.valueOf(i11);
            boolean zX = interfaceC3901q.X(interfaceC3848i2) | interfaceC3901q.G(productUiState2) | interfaceC3901q.G(product2);
            int i17 = i16 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            int i18 = i17 ^ 48;
            boolean z11 = zX | ((i18 > 32 && interfaceC3901q.d(i11)) || (i16 & 48) == 32);
            Object objE2 = interfaceC3901q.E();
            if (z11 || objE2 == companion.a()) {
                i14 = i17;
                dVar = new d(productUiState2, product2, i11, interfaceC3848i2, null);
                productUiState = productUiState2;
                i15 = i11;
                product = product2;
                interfaceC3901q.w(dVar);
            } else {
                productUiState = productUiState2;
                i15 = i11;
                product = product2;
                dVar = objE2;
                i14 = i17;
            }
            C3833g1.e(boolValueOf, numValueOf, (z30.p) dVar, interfaceC3901q, i14);
            boolean zB = this.f76049b.b();
            o4.m mVarG = C3158t6.G(this.f76050c, l6.i.j(1), ce0.a.x(), 0.0f, 4, null);
            boolean zX2 = interfaceC3901q.X(interfaceC3848i2);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == companion.a()) {
                objE3 = new e(interfaceC3848i2);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarV = l0.v(mVarG, 50, null, (z30.l) objE3, 2, null);
            boolean zG = interfaceC3901q.G(product) | ((i18 > 32 && interfaceC3901q.d(i15)) || (i16 & 48) == 32) | interfaceC3901q.X(this.f76051d);
            Object objE4 = interfaceC3901q.E();
            if (zG || objE4 == companion.a()) {
                objE4 = new f(product, i15, this.f76051d);
                interfaceC3901q.w(objE4);
            }
            z30.a aVar = (z30.a) objE4;
            boolean zX3 = interfaceC3901q.X(this.f76052e) | interfaceC3901q.G(product) | ((i18 > 32 && interfaceC3901q.d(i15)) || (i16 & 48) == 32);
            Object objE5 = interfaceC3901q.E();
            if (zX3 || objE5 == companion.a()) {
                objE5 = new g(this.f76052e, product, i15);
                interfaceC3901q.w(objE5);
            }
            z30.l lVar = (z30.l) objE5;
            boolean zX4 = interfaceC3901q.X(this.f76053f) | interfaceC3901q.G(product) | ((i18 > 32 && interfaceC3901q.d(i15)) || (i16 & 48) == 32) | interfaceC3901q.G(productUiState);
            Object objE6 = interfaceC3901q.E();
            if (zX4 || objE6 == companion.a()) {
                objE6 = new h(this.f76053f, product, i15, productUiState);
                interfaceC3901q.w(objE6);
            }
            z30.a aVar2 = (z30.a) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = i.f76041a;
                interfaceC3901q.w(objE7);
            }
            z30.l lVar2 = (z30.l) objE7;
            Object objE8 = interfaceC3901q.E();
            if (objE8 == companion.a()) {
                objE8 = j.f76042a;
                interfaceC3901q.w(objE8);
            }
            z30.a aVar3 = (z30.a) objE8;
            Object objE9 = interfaceC3901q.E();
            if (objE9 == companion.a()) {
                objE9 = k.f76043a;
                interfaceC3901q.w(objE9);
            }
            yb.E(mVarV, productUiState, false, zB, aVar, lVar, aVar2, lVar2, aVar3, (z30.a) objE9, this.f76054g, interfaceC3901q, 918552576, 0, 4);
            if (i11 == kotlin.collections.u.p(this.f76055h)) {
                interfaceC3901q.Y(-1092549498);
                if (this.f76056i) {
                    interfaceC3901q.Y(-1092506780);
                    C3042h7.b(e3.n(this.f76057j.j(x3.h(o4.m.INSTANCE, 0.0f, 1, null), o4.e.INSTANCE.e()), l6.i.j(16)), 0L, k00.a.g(48, interfaceC3901q, 6), k00.a.g(3, interfaceC3901q, 6), interfaceC3901q, 0, 2);
                    interfaceC3901q.R();
                } else {
                    if (!this.f76058k || this.f76059l) {
                        interfaceC3901q.Y(-1092033286);
                        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.previous_purchased_products_button, interfaceC3901q, 6);
                        o4.m mVarN = e3.n(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16));
                        boolean zG2 = interfaceC3901q.G(this.f76060m) | interfaceC3901q.G(this.f76061n);
                        Object objE10 = interfaceC3901q.E();
                        if (zG2 || objE10 == companion.a()) {
                            objE10 = new l(this.f76060m, this.f76061n);
                            interfaceC3901q.w(objE10);
                        }
                        C3047i2.b(strB, mVarN, null, false, null, false, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE10, interfaceC3901q, 48, 0, 1020);
                    } else {
                        interfaceC3901q.Y(-1109900539);
                    }
                    interfaceC3901q.R();
                }
            } else {
                interfaceC3901q.Y(-1109900539);
            }
            interfaceC3901q.R();
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f76062a = new p();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(UserOffer.Category category) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l f76063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f76064b;

        public q(z30.l lVar, List list) {
            this.f76063a = lVar;
            this.f76064b = list;
        }

        public final Object a(int i11) {
            return this.f76063a.invoke(this.f76064b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class r implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f76065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MyKvUserPersonalOffer f76066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l f76067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f76068d;

        public r(List list, MyKvUserPersonalOffer myKvUserPersonalOffer, z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
            this.f76065a = list;
            this.f76066b = myKvUserPersonalOffer;
            this.f76067c = lVar;
            this.f76068d = interfaceC3848i2;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) throws FileNotFoundException {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            UserOffer.Category category = (UserOffer.Category) this.f76065a.get(i11);
            interfaceC3901q.Y(1776045456);
            f1.g(null, category, this.f76066b.getComponentTitle(), x.r(this.f76068d), this.f76067c, interfaceC3901q, 0, 1);
            C3156t4.b(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901q, 6, 14);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) throws FileNotFoundException {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(InterfaceC3848i2 interfaceC3848i2, l6.s sVar) {
        v(interfaceC3848i2, (int) (sVar.getPackedValue() & 4294967295L));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(final o0 o0Var, final z0 z0Var, b.UiState uiState, List list, final int i11, final InterfaceC3848i2 interfaceC3848i2, j00.r RowColumnAccessibility, boolean z11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        boolean z12;
        int i14;
        Object obj;
        kotlin.jvm.internal.s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(RowColumnAccessibility) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901q.b(z11) ? 32 : 16;
        }
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-318175033, i13, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PreviousPurchasedProductsScreen.kt:171)");
            }
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_quicklink_previous_orders, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_quicklink_purchased_products, interfaceC3901q, 6);
            o4.m mVarA = o4.m.INSTANCE;
            o4.m mVarA2 = z11 ? r.a.a(RowColumnAccessibility, mVarA, 0.5f, false, 2, null) : mVarA;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.l() { // from class: ud0.k
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return x.C((i0) obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(mVarA2, false, (z30.l) objE, 1, null);
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: ud0.l
                    @Override // z30.a
                    public final Object invoke() {
                        return x.D(o0Var, z0Var, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            int i15 = z4.c.f91912g;
            x5.h(strB, mVarD, null, cVarC, null, 0.0f, (z30.a) objE2, interfaceC3901q, i15 << 9, 52);
            if (!uiState.getIsClub() || list.isEmpty()) {
                interfaceC3901q.Y(232541659);
            } else {
                interfaceC3901q.Y(241764841);
                z4.c cVarC2 = s5.d.c(2131165746, interfaceC3901q, 6);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_quicklink_club, interfaceC3901q, 6);
                if (z11) {
                    obj = null;
                    i14 = 1;
                    z12 = false;
                    mVarA = r.a.a(RowColumnAccessibility, mVarA, 0.5f, false, 2, null);
                } else {
                    z12 = false;
                    i14 = 1;
                    obj = null;
                }
                Object objE3 = interfaceC3901q.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.l() { // from class: ud0.m
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return x.E((i0) obj2);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                o4.m mVarD2 = u5.w.d(mVarA, z12, (z30.l) objE3, i14, obj);
                boolean zG2 = interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var) | interfaceC3901q.d(i11);
                Object objE4 = interfaceC3901q.E();
                if (zG2 || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: ud0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return x.F(o0Var, z0Var, i11, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                x5.h(strB2, mVarD2, null, cVarC2, null, 0.0f, (z30.a) objE4, interfaceC3901q, i15 << 9, 52);
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(o0 o0Var, z0 z0Var, InterfaceC3848i2 interfaceC3848i2) {
        e90.a.f25306a.a(new n80.a("eerder gekocht, nu in de actie", null, null, 6, null));
        f70.k.d(o0Var, null, null, new b(z0Var, interfaceC3848i2, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(o0 o0Var, z0 z0Var, int i11, InterfaceC3848i2 interfaceC3848i2) {
        e90.a.f25306a.a(new n80.a("clubacties", null, null, 6, null));
        f70.k.d(o0Var, null, null, new c(z0Var, i11, interfaceC3848i2, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(o4.m mVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1036066342, i11, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PreviousPurchasedProductsScreen.kt:264)");
            }
            o4.m mVarN = e3.n(x3.h(mVar, 0.0f, 1, null), l6.i.j(32));
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.g(), interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarN);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            float f11 = 16;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_empty_basket_club, interfaceC3901q, 6), "empty basket icon", e3.r(x3.r(companion2, l6.i.j(170)), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_empty_description, interfaceC3901q, 6), e3.p(companion2, l6.i.j(f11), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(18), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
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
    public static final boolean H(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(o4.m mVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(35632283, i11, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PreviousPurchasedProductsScreen.kt:397)");
            }
            o(e3.p(mVar, l6.i.j(16), 0.0f, 2, null), s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_club_title, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.personal_offers_club_subtitle, interfaceC3901q, 6), interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final void o(o4.m mVar, final String str, final String str2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-58830042);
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
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-58830042, i13, -1, "nl.kruidvat.customer.app.ui.purchased_list.PersonalOfferDescription (PreviousPurchasedProductsScreen.kt:425)");
            }
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVar5 = mVar4;
            String str3 = str == null ? "" : str;
            interfaceC3901q2 = interfaceC3901qJ;
            mVar3 = mVar5;
            C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.d(), new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.i(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.n(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
            String str4 = str2 == null ? "" : str2;
            C3423nc.o(str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), ce0.b.a(), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.k(), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ud0.u
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return x.p(mVar3, str, str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(o4.m r32, final nl.kruidvat.customer.app.ui.mykruidvat.offers.b.UiState r33, final java.util.List<uc0.MyKvUserPersonalOffer> r34, final boolean r35, final m9.a<ie0.ProductUiState> r36, final z30.a<l30.j0> r37, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r38, final z30.l<? super da0.CartUpdate, l30.j0> r39, final z30.s<? super com.ovolab.asw.consumer2.network.model.product.Product, ? super java.lang.Integer, ? super g80.c, ? super java.lang.Boolean, ? super jd0.g, l30.j0> r40, final z30.l<? super java.lang.String, l30.j0> r41, final z30.a<l30.j0> r42, kotlin.InterfaceC3901q r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ud0.x.q(o4.m, nl.kruidvat.customer.app.ui.mykruidvat.offers.b$a, java.util.List, boolean, m9.a, z30.a, z30.l, z30.l, z30.s, z30.l, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(o4.m mVar, b.UiState uiState, List list, boolean z11, m9.a aVar, z30.a aVar2, z30.l lVar, z30.l lVar2, z30.s sVar, z30.l lVar3, z30.a aVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        q(mVar, uiState, list, z11, aVar, aVar2, lVar, lVar2, sVar, lVar3, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue().intValue();
    }

    private static final void v(InterfaceC3848i2<Integer> interfaceC3848i2, int i11) {
        interfaceC3848i2.setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-677142804, i11, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreen.<anonymous> (PreviousPurchasedProductsScreen.kt:137)");
            }
            rg.h(null, ce0.a.v(), false, null, null, null, null, 0L, null, false, null, aVar, interfaceC3901q, 432, 0, 2041);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(final z0 z0Var, final o0 o0Var, final b.UiState uiState, final List list, final int i11, final boolean z11, final List list2, final o4.m mVar, final z30.l lVar, final z30.l lVar2, final z30.s sVar, final z30.l lVar3, final boolean z12, final boolean z13, final boolean z14, final l9.w wVar, final m9.a aVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final t2.x KVScaffold, z30.l innerPadding, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(KVScaffold) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 131) != 130, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1466710395, i13, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreen.<anonymous> (PreviousPurchasedProductsScreen.kt:150)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zG = ((i13 & 14) == 4) | interfaceC3901q.G(o0Var) | interfaceC3901q.X(z0Var) | interfaceC3901q.X(uiState) | interfaceC3901q.G(list) | interfaceC3901q.d(i11) | interfaceC3901q.b(z11) | interfaceC3901q.G(list2) | interfaceC3901q.X(mVar) | interfaceC3901q.X(lVar) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(sVar) | interfaceC3901q.X(lVar3) | interfaceC3901q.b(z12) | interfaceC3901q.b(z13) | interfaceC3901q.b(z14) | interfaceC3901q.G(wVar) | interfaceC3901q.G(aVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ud0.q
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return x.y(z11, list2, list, interfaceC3848i2, o0Var, z0Var, uiState, i11, mVar, lVar, lVar2, sVar, lVar3, z12, KVScaffold, z13, z14, wVar, aVar, interfaceC3848i22, (r0) obj);
                    }
                };
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.w(objE);
            } else {
                interfaceC3901q2 = interfaceC3901q;
            }
            v2.e.d(mVarF, z0Var, null, false, fVarR, null, null, false, null, (z30.l) objE, interfaceC3901q2, 24582, 492);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    public static final j0 y(boolean z11, List list, final List list2, final InterfaceC3848i2 interfaceC3848i2, final o0 o0Var, final z0 z0Var, final b.UiState uiState, final int i11, final o4.m mVar, z30.l lVar, z30.l lVar2, z30.s sVar, z30.l lVar3, boolean z12, t2.x xVar, boolean z13, boolean z14, l9.w wVar, m9.a aVar, InterfaceC3848i2 interfaceC3848i22, r0 LazyColumn) {
        r0 r0Var;
        z30.l<? super Integer, ? extends Object> lVar4;
        MyKvUserPersonalOffer myKvUserPersonalOffer;
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        r0.e(LazyColumn, null, null, h4.m.c(-667131132, true, new z30.r() { // from class: ud0.r
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return x.z(interfaceC3848i2, o0Var, z0Var, uiState, list2, i11, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 3, null);
        if (z11) {
            r0Var = LazyColumn;
            lVar4 = null;
        } else {
            r0.g(LazyColumn, null, null, ud0.b.f75925a.b(), 3, null);
            if (list.isEmpty()) {
                r0.g(LazyColumn, null, null, h4.m.c(-1036066342, true, new z30.q() { // from class: ud0.s
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return x.G(mVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, null);
                r0Var = LazyColumn;
                lVar4 = null;
            } else {
                r0Var = LazyColumn;
                lVar4 = null;
                r0Var.c(list.size(), null, new n(list), h4.m.c(2039820996, true, new o(list, z0Var, mVar, lVar, lVar2, sVar, lVar3, list, z12, xVar, z13, z14, wVar, aVar)));
            }
        }
        ?? r02 = (!uiState.getIsClub() || list2.isEmpty()) ? lVar4 : list2;
        if (r02 != 0 && (myKvUserPersonalOffer = (MyKvUserPersonalOffer) kotlin.collections.u.u0(r02)) != null) {
            r0.g(r0Var, null, null, h4.m.c(35632283, true, new z30.q() { // from class: ud0.t
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return x.J(mVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            List<UserOffer.Category> listF = myKvUserPersonalOffer.f();
            if (listF == null) {
                listF = kotlin.collections.u.n();
            }
            r0Var.c(listF.size(), lVar4, new q(p.f76062a, listF), h4.m.c(802480018, true, new r(listF, myKvUserPersonalOffer, lVar3, interfaceC3848i22)));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(InterfaceC3848i2 interfaceC3848i2, final o0 o0Var, final z0 z0Var, final b.UiState uiState, final List list, final int i11, v2.f stickyHeader, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        final InterfaceC3848i2 interfaceC3848i22;
        kotlin.jvm.internal.s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i13 & 129) != 128, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-667131132, i13, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PreviousPurchasedProductsScreen.kt:157)");
            }
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                interfaceC3848i22 = interfaceC3848i2;
                objE = new z30.l() { // from class: ud0.v
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return x.A(interfaceC3848i22, (l6.s) obj);
                    }
                };
                interfaceC3901q.w(objE);
            } else {
                interfaceC3848i22 = interfaceC3848i2;
            }
            o4.m mVarA = C2416l1.a(companion, (z30.l) objE);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarA);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 16;
            final InterfaceC3848i2 interfaceC3848i23 = interfaceC3848i22;
            j00.q.q(e3.r(e3.p(n2.j.d(x3.h(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(f11), 5, null), null, companion2.i(), jVar.r(l6.i.j(f11)), jVar.r(l6.i.j(8)), null, h4.m.e(-318175033, true, new z30.r() { // from class: ud0.w
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return x.B(o0Var, z0Var, uiState, list, i11, interfaceC3848i23, (j00.r) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1600902, 34);
            C3353j2.h(x3.h(companion, 0.0f, 1, null), l6.i.j(1), ce0.a.j(), interfaceC3901q, 438, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f76042a = new j();

        j() {
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f76043a = new k();

        k() {
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }
}
