package lc0;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfCountdownComponent;
import com.ovolab.aswgandalf.model.GandalfFeaturedComponent;
import com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import da0.CartUpdate;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import lc0.b1;
import nl.kruidvat.customer.app.ui.gandalf.composable.h6;
import nl.kruidvat.customer.app.ui.gandalf.composable.m6;
import uc0.AccountOffersState;

/* JADX INFO: compiled from: GandalfPageRenderer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aá\u0004\u00105\u001a\u00020\u00132\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u001c\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00130\u00152\u0018\u00102\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00102\u0014\u00103\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u00152\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0007¢\u0006\u0004\b5\u00106\u001aE\u0010;\u001a\u00020\u00132\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\u001c\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u0010H\u0003¢\u0006\u0004\b;\u0010<\u001a\u0015\u0010>\u001a\u00020\u0012*\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b>\u0010?¨\u0006H²\u0006\u0014\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010@8\nX\u008a\u0084\u0002²\u0006\u0010\u0010B\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002²\u0006\u001e\u0010G\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u00060E8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponent;", "component", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Llc0/m3;", "loyaltySignUpState", "", "Llb0/b;", "consignments", "Llc0/q3;", "nearestStoreState", "Llc0/b3;", "gandalfPageUseCase", "", "isQuickLinkShortCut", "isScrollingPage", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "Ll30/j0;", "onClickUrl", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductSelect", "onOpenProductFromList", "onProductAddedToCart", "onProgress", "Lkotlin/Function0;", "onRefreshCart", "Lda0/k;", "onOrderWarning", "onOpenClub", "onOpenLoyaltyCard", "onRemoveEnrollmentCard", "onOpenFolderTab", "onFetchStore", "onOpenSettings", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "onOpenStore", "onCallStore", "onToggleFavoriteStore", "onFetchLastOrder", "onOpenOrders", "onOpenOrder", "onOpenPickupOrderPage", "onAddNote", "onOpenPurchasedProductsInOfferList", "onComponentButtonClick", "onOpenOrderDetails", "onHide", "onShowAllOffers", "onOpenDigitalSavings", "onCardNumberCopied", "x", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;Lcom/ovolab/asw/consumer2/network/model/user/User;Llc0/m3;Ljava/util/List;Llc0/q3;Llc0/b3;ZZLz30/p;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/p;Lz30/l;Lz30/a;Lz3/q;IIII)V", "Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;", "componentQuickLinks", "Lcom/ovolab/aswgandalf/model/GandalfFeaturedComponent;", "componentFeatured", "Z", "(Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;Lcom/ovolab/aswgandalf/model/GandalfFeaturedComponent;Lz30/p;Lz3/q;II)V", "Llc0/a3;", "d0", "(Llc0/a3;)Ljava/lang/String;", "", "notificationsGroups", "notificationGroupWaitingForPermission", "Luc0/a;", "accountOffers", "", "Lcom/ovolab/aswgandalf/model/GandalfPersonalOffersComponent;", "componentsOffers", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b1 {

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageRendererKt$GandalfComponentRenderer$13$1", f = "GandalfPageRenderer.kt", l = {317}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lp.a f47441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f47442c;

        /* JADX INFO: renamed from: lc0.b1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GandalfPageRenderer.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0696a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.a<l30.j0> f47443a;

            C0696a(z30.a<l30.j0> aVar) {
                this.f47443a = aVar;
            }

            public final Object c(boolean z11, Continuation<? super l30.j0> continuation) {
                if (z11) {
                    this.f47443a.invoke();
                }
                return l30.j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lp.a aVar, z30.a<l30.j0> aVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47441b = aVar;
            this.f47442c = aVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean l(lp.a aVar) {
            return aVar.getAllPermissionsGranted();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47441b, this.f47442c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47440a;
            if (i11 == 0) {
                l30.v.b(obj);
                final lp.a aVar = this.f47441b;
                i70.g gVarQ = C3837g5.q(new z30.a() { // from class: lc0.a1
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(b1.a.l(aVar));
                    }
                });
                C0696a c0696a = new C0696a(this.f47442c);
                this.f47440a = 1;
                if (gVarQ.collect(c0696a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageRendererKt$GandalfComponentRenderer$16$1", f = "GandalfPageRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f47445b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z30.a<l30.j0> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f47445b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f47445b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f47444a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f47445b.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageRendererKt$GandalfComponentRenderer$19$1", f = "GandalfPageRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lp.t f47447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f47448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b3 f47449d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(lp.t tVar, InterfaceC3848i2<String> interfaceC3848i2, b3 b3Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f47447b = tVar;
            this.f47448c = interfaceC3848i2;
            this.f47449d = b3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f47447b, this.f47448c, this.f47449d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            lp.x status;
            String strH;
            q30.b.f();
            if (this.f47446a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            lp.t tVar = this.f47447b;
            if (tVar != null && (status = tVar.getStatus()) != null && lp.e0.r(status) && (strH = b1.H(this.f47448c)) != null) {
                b3 b3Var = this.f47449d;
                InterfaceC3848i2<String> interfaceC3848i2 = this.f47448c;
                b3Var.D(strH);
                b1.I(interfaceC3848i2, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<CartUpdate, l30.j0> {
        d(Object obj) {
            super(1, obj, b3.class, "onCartUpdate", "onCartUpdate(Lnl/kruidvat/customer/app/model/CartUpdate;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(CartUpdate cartUpdate) {
            m(cartUpdate);
            return l30.j0.f45804a;
        }

        public final void m(CartUpdate p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((b3) this.receiver).B(p02);
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.q<Product, Integer, g80.c, l30.j0> {
        e(Object obj) {
            super(3, obj, b3.class, "toggleWishlist", "toggleWishlist(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILnl/kruidvat/customer/app/analytics/entities/ListId;)V", 0);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product, Integer num, g80.c cVar) {
            m(product, num.intValue(), cVar);
            return l30.j0.f45804a;
        }

        public final void m(Product p02, int i11, g80.c p22) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p22, "p2");
            ((b3) this.receiver).E(p02, i11, p22);
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageRendererKt$GandalfComponentRenderer$27$1", f = "GandalfPageRenderer.kt", l = {548}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b3 f47451b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(b3 b3Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f47451b = b3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f47451b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ie0.z loyaltyUseCase;
            Object objF = q30.b.f();
            int i11 = this.f47450a;
            if (i11 == 0) {
                l30.v.b(obj);
                b3 b3Var = this.f47451b;
                if (b3Var != null && (loyaltyUseCase = b3Var.getLoyaltyUseCase()) != null) {
                    this.f47450a = 1;
                    obj = loyaltyUseCase.c(this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageRendererKt$GandalfComponentRenderer$4$1", f = "GandalfPageRenderer.kt", l = {182}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b3 f47453b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b3 b3Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f47453b = b3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f47453b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ie0.z loyaltyUseCase;
            Object objF = q30.b.f();
            int i11 = this.f47452a;
            if (i11 == 0) {
                l30.v.b(obj);
                b3 b3Var = this.f47453b;
                if (b3Var != null && (loyaltyUseCase = b3Var.getLoyaltyUseCase()) != null) {
                    this.f47452a = 1;
                    if (ie0.z.b(loyaltyUseCase, false, this, 1, null) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.l<CartUpdate, l30.j0> {
        h(Object obj) {
            super(1, obj, b3.class, "onCartUpdate", "onCartUpdate(Lnl/kruidvat/customer/app/model/CartUpdate;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(CartUpdate cartUpdate) {
            m(cartUpdate);
            return l30.j0.f45804a;
        }

        public final void m(CartUpdate p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((b3) this.receiver).B(p02);
        }
    }

    /* JADX INFO: compiled from: GandalfPageRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47454a;

        static {
            int[] iArr = new int[a3.values().length];
            try {
                iArr[a3.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a3.FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a3.PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47454a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(lp.a aVar) {
        if (!aVar.getAllPermissionsGranted()) {
            aVar.b();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(lp.a aVar, z30.a aVar2) {
        if (aVar.getShouldShowRationale()) {
            aVar.b();
        } else {
            aVar2.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(StoreState storeState, z30.l lVar) {
        StoreStock nearestStore = storeState.getNearestStore();
        if (nearestStore != null) {
            lVar.invoke(nearestStore);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    private static final Set<String> G(InterfaceC3928t5<? extends Set<String>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String H(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(GandalfComponent gandalfComponent, lp.t tVar, b3 b3Var, InterfaceC3848i2 interfaceC3848i2) {
        lp.x status;
        String gandalfGroups = ((GandalfCountdownComponent) gandalfComponent).getGandalfGroups();
        if (gandalfGroups != null) {
            if (tVar == null || (status = tVar.getStatus()) == null || lp.e0.r(status)) {
                b3Var.D(gandalfGroups);
            } else {
                I(interfaceC3848i2, gandalfGroups);
                tVar.b();
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(z30.l lVar, GandalfComponent gandalfComponent) {
        lVar.invoke(gandalfComponent);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(z30.p pVar, Uri uri) {
        pVar.invoke(uri, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(z30.a aVar, Cart cart) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(z30.p pVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        pVar.invoke(Uri.parse(it), null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(z30.l lVar) {
        lVar.invoke(null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    private static final AccountOffersState R(InterfaceC3928t5<AccountOffersState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final Map<String, List<GandalfPersonalOffersComponent>> S(InterfaceC3928t5<? extends Map<String, List<GandalfPersonalOffersComponent>>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(b3 b3Var, GandalfComponent gandalfComponent, z30.p pVar, boolean z11) {
        b3Var.n();
        String gandalfCategoryOffersComponentId = ((GandalfAccountPersonalOffersComponent) gandalfComponent).getGandalfCategoryOffersComponentId();
        if (gandalfCategoryOffersComponentId != null) {
            pVar.invoke(gandalfCategoryOffersComponentId, Boolean.valueOf(z11));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(String str, String str2, int i11, String creativeSlotPrefix, String str3) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(z30.p pVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        pVar.invoke(Uri.parse(it), null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(z30.p pVar, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        pVar.invoke(Uri.parse(url), null);
        return l30.j0.f45804a;
    }

    private static final void Z(GandalfQuickLinksComponent gandalfQuickLinksComponent, GandalfFeaturedComponent gandalfFeaturedComponent, final z30.p<? super Uri, ? super String, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final GandalfQuickLinksComponent gandalfQuickLinksComponent2;
        final GandalfFeaturedComponent gandalfFeaturedComponent2;
        GandalfFeaturedComponent gandalfFeaturedComponent3;
        String layout;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(425245663);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(gandalfQuickLinksComponent) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i15 = i12 & 2;
        if (i15 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(gandalfFeaturedComponent) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            String lowerCase = null;
            GandalfQuickLinksComponent gandalfQuickLinksComponent3 = i14 != 0 ? null : gandalfQuickLinksComponent;
            if (i15 != 0) {
                gandalfFeaturedComponent = null;
            }
            if (C3804c0.m()) {
                C3804c0.q(425245663, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.QuickLinks (GandalfPageRenderer.kt:609)");
            }
            if (gandalfQuickLinksComponent3 != null && (layout = gandalfQuickLinksComponent3.getLayout()) != null) {
                lowerCase = layout.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            }
            if (kotlin.jvm.internal.s.e(lowerCase, "boxed")) {
                interfaceC3901qJ.Y(-1659696463);
                h6.e(gandalfQuickLinksComponent3, pVar, interfaceC3901qJ, (i13 & 14) | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 0);
                interfaceC3901qJ.R();
                gandalfFeaturedComponent3 = gandalfFeaturedComponent;
            } else {
                interfaceC3901qJ.Y(-1659543943);
                gandalfFeaturedComponent3 = gandalfFeaturedComponent;
                m6.e(gandalfQuickLinksComponent3, gandalfFeaturedComponent3, pVar, interfaceC3901qJ, i13 & 1022, 0);
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            gandalfQuickLinksComponent2 = gandalfQuickLinksComponent3;
            gandalfFeaturedComponent2 = gandalfFeaturedComponent3;
        } else {
            interfaceC3901qJ.N();
            gandalfQuickLinksComponent2 = gandalfQuickLinksComponent;
            gandalfFeaturedComponent2 = gandalfFeaturedComponent;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: lc0.d0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b1.a0(gandalfQuickLinksComponent2, gandalfFeaturedComponent2, pVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(GandalfQuickLinksComponent gandalfQuickLinksComponent, GandalfFeaturedComponent gandalfFeaturedComponent, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        Z(gandalfQuickLinksComponent, gandalfFeaturedComponent, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final String d0(a3 a3Var) {
        int i11 = a3Var == null ? -1 : i.f47454a[a3Var.ordinal()];
        if (i11 == -1) {
            return "";
        }
        if (i11 == 1) {
            return "promotion_banner";
        }
        if (i11 == 2 || i11 == 3) {
            return "promotion";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:486:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x115e  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x1391  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x1393  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x1398 A[LOOP:3: B:804:0x1354->B:823:0x1398, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:830:0x13a9  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x1441  */
    /* JADX WARN: Removed duplicated region for block: B:867:0x139c A[EDGE_INSN: B:867:0x139c->B:825:0x139c BREAK  A[LOOP:3: B:804:0x1354->B:823:0x1398], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v191 */
    /* JADX WARN: Type inference failed for: r0v192 */
    /* JADX WARN: Type inference failed for: r0v205 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r3v198 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void x(final com.ovolab.aswgandalf.model.GandalfComponent r49, final com.ovolab.asw.consumer2.network.model.user.User r50, final lc0.LoyaltySignUpState r51, final java.util.List<lb0.KVConsignmentUiModel> r52, final lc0.StoreState r53, final lc0.b3 r54, final boolean r55, final boolean r56, final z30.p<? super android.net.Uri, ? super java.lang.String, l30.j0> r57, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r58, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r59, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r60, final z30.l<? super java.lang.Boolean, l30.j0> r61, final z30.a<l30.j0> r62, final z30.l<? super da0.OrderWarning, l30.j0> r63, final z30.a<l30.j0> r64, final z30.l<? super java.lang.String, l30.j0> r65, final z30.a<l30.j0> r66, final z30.a<l30.j0> r67, final z30.a<l30.j0> r68, final z30.a<l30.j0> r69, final z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r70, final z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r71, final z30.l<? super com.ovolab.asw.consumer2.network.model.store.StoreStock, l30.j0> r72, final z30.a<l30.j0> r73, final z30.a<l30.j0> r74, final z30.l<? super java.lang.String, l30.j0> r75, final z30.a<l30.j0> r76, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r77, final z30.a<l30.j0> r78, final z30.l<? super com.ovolab.aswgandalf.model.GandalfComponent, l30.j0> r79, final z30.l<? super java.lang.String, l30.j0> r80, final z30.l<? super lb0.KVConsignmentUiModel, l30.j0> r81, final z30.p<? super java.lang.String, ? super java.lang.Boolean, l30.j0> r82, final z30.l<? super java.lang.String, l30.j0> r83, final z30.a<l30.j0> r84, kotlin.InterfaceC3901q r85, final int r86, final int r87, final int r88, final int r89) {
        /*
            Method dump skipped, instruction units count: 5296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lc0.b1.x(com.ovolab.aswgandalf.model.GandalfComponent, com.ovolab.asw.consumer2.network.model.user.User, lc0.m3, java.util.List, lc0.q3, lc0.b3, boolean, boolean, z30.p, z30.l, z30.l, z30.l, z30.l, z30.a, z30.l, z30.a, z30.l, z30.a, z30.a, z30.a, z30.a, z30.l, z30.l, z30.l, z30.a, z30.a, z30.l, z30.a, z30.l, z30.a, z30.l, z30.l, z30.l, z30.p, z30.l, z30.a, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(GandalfComponent gandalfComponent, User user, LoyaltySignUpState loyaltySignUpState, List list, StoreState storeState, b3 b3Var, boolean z11, boolean z12, z30.p pVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.a aVar, z30.l lVar5, z30.a aVar2, z30.l lVar6, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.l lVar7, z30.l lVar8, z30.l lVar9, z30.a aVar7, z30.a aVar8, z30.l lVar10, z30.a aVar9, z30.l lVar11, z30.a aVar10, z30.l lVar12, z30.l lVar13, z30.l lVar14, z30.p pVar2, z30.l lVar15, z30.a aVar11, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        x(gandalfComponent, user, loyaltySignUpState, list, storeState, b3Var, z11, z12, pVar, lVar, lVar2, lVar3, lVar4, aVar, lVar5, aVar2, lVar6, aVar3, aVar4, aVar5, aVar6, lVar7, lVar8, lVar9, aVar7, aVar8, lVar10, aVar9, lVar11, aVar10, lVar12, lVar13, lVar14, pVar2, lVar15, aVar11, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), C3905q3.a(i14));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(z30.p pVar, String str) {
        String strU = nl.kruidvat.customer.app.core.c.INSTANCE.u(str);
        if (strU != null) {
            pVar.invoke(Uri.parse(strU), null);
        }
        return l30.j0.f45804a;
    }
}
