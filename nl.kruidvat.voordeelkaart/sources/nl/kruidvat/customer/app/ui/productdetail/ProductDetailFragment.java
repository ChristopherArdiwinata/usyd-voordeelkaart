package nl.kruidvat.customer.app.ui.productdetail;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.BaseOption;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.VariantOption;
import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import d80.a;
import d90.b;
import da0.CartUpdate;
import da0.j;
import da0.r;
import f70.o0;
import ie0.ProductUiState;
import java.util.List;
import kk0.CMessagesState;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C2911x;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.q;
import l30.v;
import l30.z;
import l9.n0;
import n2.f0;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.app.core.c;
import nl.kruidvat.customer.app.network.powerreviews.Review;
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.productdetail.ProductDetailFragment;
import od0.ProductDetailUIState;
import od0.ProductVariantsUIState;
import od0.ReviewsUIState;
import od0.a6;
import od0.g6;
import pa0.c;
import pc0.z0;
import pd0.ProductImagePage;
import t2.x3;
import td0.PdpReviewUiModel;
import td0.i;
import v4.r1;
import z30.p;

/* JADX INFO: compiled from: ProductDetailFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0017\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0017\u001a\u0004\b1\u00102R \u00108\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u000e048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u0006Q²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u0004\u0018\u00010=8\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020?8\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020A8\nX\u008a\u0084\u0002²\u0006\f\u0010C\u001a\u00020A8\nX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u00020D8\nX\u008a\u0084\u0002²\u0006\u0012\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\nX\u008a\u0084\u0002²\u0006\u0012\u0010I\u001a\b\u0012\u0004\u0012\u00020G0F8\nX\u008a\u0084\u0002²\u0006\u0012\u0010J\u001a\b\u0012\u0004\u0012\u00020G0F8\nX\u008a\u0084\u0002²\u0006\f\u0010L\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\u0010\u0010N\u001a\u0004\u0018\u00010M8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010P\u001a\u00020O8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/productdetail/ProductDetailFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Ll30/j0;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lme0/c;", "b", "Lme0/c;", "binding", "Lod0/g6;", "c", "Ll30/m;", "c0", "()Lod0/g6;", "pdpViewModel", "Ltd0/i;", "d", "d0", "()Ltd0/i;", "productReviewsViewModel", "Lkk0/b;", "e", "b0", "()Lkk0/b;", "messagesViewModel", "Lpc0/z0;", "f", "a0", "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/core/c;", "g", "e0", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lcom/ovolab/criteo/ASWCriteo;", "h", "getAswCriteo", "()Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lkotlin/Function1;", "", "i", "Lz30/l;", "onPromoBannerLinkClicked", "j", "a", "Lod0/b6;", "pdpUiState", "Lod0/i6;", "reviewsUIState", "Lod0/h6;", "variantsUIState", "Lpa0/c$b;", "eventsUiState", "reviewEventsUiState", "Ltd0/i$c;", "reviewsListUiState", "", "Lie0/e0;", "lastViewedProductsUiState", "promotedProducts", "sponsoredProducts", "Lkk0/a;", "messagesState", "", "galleryIndex", "", "isPdpTracked", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductDetailFragment extends pa0.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f54660k = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private me0.c binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m pdpViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m productReviewsViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m messagesViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m mainViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m urlManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m aswCriteo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final z30.l<String, j0> onPromoBannerLinkClicked;

    /* JADX INFO: compiled from: ProductDetailFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailFragment$onViewCreated$1$1$1", f = "ProductDetailFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54669a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return ProductDetailFragment.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54669a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            ProductDetailFragment.this.a0().c0();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductDetailFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ProductDetailFragment$onViewCreated$1$2$1$1", f = "ProductDetailFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<ProductDetailUIState> f54673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f54674d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, InterfaceC3928t5<ProductDetailUIState> interfaceC3928t5, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f54672b = str;
            this.f54673c = interfaceC3928t5;
            this.f54674d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f54672b, this.f54673c, this.f54674d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Product product;
            Product product2;
            q30.b.f();
            if (this.f54671a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            ProductUiState productUiState = ProductDetailFragment.h0(this.f54673c).getProductUiState();
            String name = (productUiState == null || (product2 = productUiState.getProduct()) == null) ? null : product2.getName();
            ProductUiState productUiState2 = ProductDetailFragment.h0(this.f54673c).getProductUiState();
            String defaultSku = (productUiState2 == null || (product = productUiState2.getProduct()) == null) ? null : product.getDefaultSku();
            if (!ProductDetailFragment.m0(this.f54674d) && name != null && name.length() != 0) {
                a aVar = a.f23479a;
                if (defaultSku == null) {
                    defaultSku = this.f54672b;
                }
                aVar.e(new b.ProductDetailPage(null, null, null, this.f54672b, defaultSku, name, 7, null));
                ProductUiState productUiState3 = ProductDetailFragment.h0(this.f54673c).getProductUiState();
                if (productUiState3 != null && productUiState3.getProduct() != null) {
                    InterfaceC3928t5<ProductDetailUIState> interfaceC3928t5 = this.f54673c;
                    e90.a aVar2 = e90.a.f25306a;
                    ProductUiState productUiState4 = ProductDetailFragment.h0(interfaceC3928t5).getProductUiState();
                    Product product3 = productUiState4 != null ? productUiState4.getProduct() : null;
                    s.f(product3);
                    ProductUiState productUiState5 = ProductDetailFragment.h0(interfaceC3928t5).getProductUiState();
                    aVar2.a(new v80.g(product3, null, productUiState5 != null ? kotlin.coroutines.jvm.internal.b.d(productUiState5.getQuantity()) : null));
                }
                ProductDetailFragment.x0(this.f54674d, true);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements p<CriteoPlacementDetail, String, j0> {
        d(Object obj) {
            super(2, obj, le0.b.class, "onViewBeacon", "onViewBeacon(Lcom/ovolab/criteo/model/CriteoPlacementDetail;Ljava/lang/String;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(CriteoPlacementDetail criteoPlacementDetail, String str) {
            m(criteoPlacementDetail, str);
            return j0.f45804a;
        }

        public final void m(CriteoPlacementDetail p02, String p12) {
            s.i(p02, "p0");
            s.i(p12, "p1");
            ((le0.b) this.receiver).d(p02, p12);
        }
    }

    /* JADX INFO: compiled from: ProductDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.l<CartUpdate, j0> {
        e(Object obj) {
            super(1, obj, g6.class, "updateCartQuantity", "updateCartQuantity(Lnl/kruidvat/customer/app/model/CartUpdate;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CartUpdate cartUpdate) {
            m(cartUpdate);
            return j0.f45804a;
        }

        public final void m(CartUpdate p02) {
            s.i(p02, "p0");
            ((g6) this.receiver).E0(p02);
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54675a;

        public f(Fragment fragment) {
            this.f54675a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54675a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54680e;

        public g(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54676a = fragment;
            this.f54677b = aVar;
            this.f54678c = aVar2;
            this.f54679d = aVar3;
            this.f54680e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54676a;
            uj0.a aVar = this.f54677b;
            z30.a aVar2 = this.f54678c;
            z30.a aVar3 = this.f54679d;
            z30.a aVar4 = this.f54680e;
            g1 g1Var = (g1) aVar2.invoke();
            ViewModelStore viewModelStore = g1Var.getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                ComponentActivity componentActivity = g1Var instanceof ComponentActivity ? (ComponentActivity) g1Var : null;
                if (componentActivity != null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(z0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54683c;

        public h(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54681a = componentCallbacks;
            this.f54682b = aVar;
            this.f54683c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54681a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54682b, this.f54683c);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<ASWCriteo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54686c;

        public i(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54684a = componentCallbacks;
            this.f54685b = aVar;
            this.f54686c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.ovolab.criteo.ASWCriteo, java.lang.Object] */
        @Override // z30.a
        public final ASWCriteo invoke() {
            ComponentCallbacks componentCallbacks = this.f54684a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(ASWCriteo.class), this.f54685b, this.f54686c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54687a;

        public j(Fragment fragment) {
            this.f54687a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54687a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.a<g6> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54692e;

        public k(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54688a = fragment;
            this.f54689b = aVar;
            this.f54690c = aVar2;
            this.f54691d = aVar3;
            this.f54692e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, od0.g6] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g6 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54688a;
            uj0.a aVar = this.f54689b;
            z30.a aVar2 = this.f54690c;
            z30.a aVar3 = this.f54691d;
            z30.a aVar4 = this.f54692e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(g6.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54693a;

        public l(Fragment fragment) {
            this.f54693a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54693a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements z30.a<td0.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54698e;

        public m(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54694a = fragment;
            this.f54695b = aVar;
            this.f54696c = aVar2;
            this.f54697d = aVar3;
            this.f54698e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, td0.i] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final td0.i invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54694a;
            uj0.a aVar = this.f54695b;
            z30.a aVar2 = this.f54696c;
            z30.a aVar3 = this.f54697d;
            z30.a aVar4 = this.f54698e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(td0.i.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54699a;

        public n(Fragment fragment) {
            this.f54699a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54699a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.a<kk0.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54704e;

        public o(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54700a = fragment;
            this.f54701b = aVar;
            this.f54702c = aVar2;
            this.f54703d = aVar3;
            this.f54704e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, kk0.b] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kk0.b invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54700a;
            uj0.a aVar = this.f54701b;
            z30.a aVar2 = this.f54702c;
            z30.a aVar3 = this.f54703d;
            z30.a aVar4 = this.f54704e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(kk0.b.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public ProductDetailFragment() {
        super(0, 1, null);
        j jVar = new j(this);
        q qVar = q.NONE;
        this.pdpViewModel = l30.n.a(qVar, new k(this, null, jVar, null, null));
        this.productReviewsViewModel = l30.n.a(qVar, new m(this, null, new l(this), null, null));
        this.messagesViewModel = l30.n.a(qVar, new o(this, null, new n(this), null, null));
        this.mainViewModel = l30.n.a(qVar, new g(this, null, new f(this), null, null));
        q qVar2 = q.SYNCHRONIZED;
        this.urlManager = l30.n.a(qVar2, new h(this, null, null));
        this.aswCriteo = l30.n.a(qVar2, new i(this, null, null));
        this.onPromoBannerLinkClicked = new z30.l() { // from class: od0.k1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ProductDetailFragment.f0(this.f57497a, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A0(ProductDetailFragment productDetailFragment, String str) {
        nl.kruidvat.customer.app.core.c.y(productDetailFragment.e0(), productDetailFragment.getActivity(), str, null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B0(ProductDetailFragment productDetailFragment, InterfaceC3928t5 interfaceC3928t5) {
        u activity = productDetailFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            ProductUiState productUiState = h0(interfaceC3928t5).getProductUiState();
            mainTabActivity.o1(productUiState != null ? productUiState.getProduct() : null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C0(ProductDetailFragment productDetailFragment, InterfaceC3928t5 interfaceC3928t5) {
        Product product;
        g6 g6VarC0 = productDetailFragment.c0();
        ProductUiState productUiState = h0(interfaceC3928t5).getProductUiState();
        g6VarC0.A0((productUiState == null || (product = productUiState.getProduct()) == null) ? null : product.getCode());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D0(ProductDetailFragment productDetailFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(productDetailFragment), nl.kruidvat.voordeelkaart.R.id.registrationFragment, RegistrationFragment.Companion.b(RegistrationFragment.INSTANCE, j.i.f23729a, null, 2, null), null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E0(ProductDetailFragment productDetailFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(productDetailFragment), nl.kruidvat.voordeelkaart.R.id.guestLoyaltyAddToCartFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F0(ProductDetailFragment productDetailFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(productDetailFragment), nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.i.f23729a, null, 2, null), null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G0(InterfaceC3848i2 interfaceC3848i2, ProductImagePage it) {
        s.i(it, "it");
        k0(interfaceC3848i2, Integer.valueOf(it.getIndex()));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H0(ProductDetailFragment productDetailFragment, InterfaceC3928t5 interfaceC3928t5, Product product, Integer num, g80.c cVar) {
        g6 g6VarC0 = productDetailFragment.c0();
        if (product == null) {
            ProductUiState productUiState = h0(interfaceC3928t5).getProductUiState();
            product = productUiState != null ? productUiState.getProduct() : null;
        }
        g6VarC0.C0(product, num, cVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I0(ProductDetailFragment productDetailFragment) {
        androidx.navigation.fragment.a.a(productDetailFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J0(ProductDetailFragment productDetailFragment, c.a event) {
        s.i(event, "event");
        productDetailFragment.c0().B(event.getIdentifier());
        productDetailFragment.d0().B(event.getIdentifier());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K0(ProductDetailFragment productDetailFragment, Product product) {
        s.i(product, "product");
        String code = product.getCode();
        if (code != null) {
            productDetailFragment.c0().z0(code);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L0() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M0(InterfaceC3848i2 interfaceC3848i2) {
        k0(interfaceC3848i2, null);
        return j0.f45804a;
    }

    private static final ProductVariantsUIState N0(InterfaceC3928t5<ProductVariantsUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final c.EventUiState O0(InterfaceC3928t5<c.EventUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final c.EventUiState P0(InterfaceC3928t5<c.EventUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final i.ReviewsDetailsUiState Q0(InterfaceC3928t5<i.ReviewsDetailsUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final List<ProductUiState> R0(InterfaceC3928t5<? extends List<ProductUiState>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final List<ProductUiState> S0(InterfaceC3928t5<? extends List<ProductUiState>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final List<ProductUiState> T0(InterfaceC3928t5<? extends List<ProductUiState>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final CMessagesState U0(InterfaceC3928t5<CMessagesState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z0 a0() {
        return (z0) this.mainViewModel.getValue();
    }

    private final kk0.b b0() {
        return (kk0.b) this.messagesViewModel.getValue();
    }

    private final g6 c0() {
        return (g6) this.pdpViewModel.getValue();
    }

    private final td0.i d0() {
        return (td0.i) this.productReviewsViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c e0() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(ProductDetailFragment productDetailFragment, String url) {
        s.i(url, "url");
        if (productDetailFragment.isAdded()) {
            nl.kruidvat.customer.app.core.c.y(productDetailFragment.e0(), productDetailFragment.requireActivity(), url, null, false, 8, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(final ProductDetailFragment productDetailFragment, final String str, final boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        Product product;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1754513647, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailFragment.onViewCreated.<anonymous> (ProductDetailFragment.kt:99)");
            }
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(productDetailFragment.c0().y0(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(productDetailFragment.c0().w0(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C3 = v8.a.c(productDetailFragment.c0().u0(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C4 = v8.a.c(productDetailFragment.c0().v(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C5 = v8.a.c(productDetailFragment.d0().v(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C6 = v8.a.c(productDetailFragment.d0().U(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5B = v8.a.b(productDetailFragment.c0().q0(), kotlin.collections.u.n(), null, null, null, interfaceC3901q, 48, 14);
            final InterfaceC3928t5 interfaceC3928t5B2 = v8.a.b(productDetailFragment.c0().v0(), kotlin.collections.u.n(), null, null, null, interfaceC3901q, 48, 14);
            final InterfaceC3928t5 interfaceC3928t5B3 = v8.a.b(productDetailFragment.c0().x0(), kotlin.collections.u.n(), null, null, null, interfaceC3901q, 48, 14);
            final InterfaceC3928t5 interfaceC3928t5C7 = v8.a.c(productDetailFragment.b0().y(), null, null, null, interfaceC3901q, 0, 7);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901q.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901q.G(productDetailFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == companion.a()) {
                objE2 = productDetailFragment.new b(null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.f(j0Var, (p) objE2, interfaceC3901q, 6);
            C3881n0.d(new C3877m3[0], h4.m.e(-726683055, true, new p() { // from class: od0.t1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return ProductDetailFragment.l0(interfaceC3928t5C, str, productDetailFragment, z11, interfaceC3928t5C4, interfaceC3928t5C5, interfaceC3928t5C3, interfaceC3928t5C2, interfaceC3928t5B2, interfaceC3928t5B3, interfaceC3928t5C6, interfaceC3928t5B, interfaceC3928t5C7, interfaceC3848i2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 48);
            if (h0(interfaceC3928t5C).getIsInSecondaryProgress()) {
                interfaceC3901q.Y(1046044637);
                product = null;
                o4.m mVarF = x3.f(n2.j.d(o4.m.INSTANCE, r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0.0f, 1, null);
                Object objE3 = interfaceC3901q.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.a() { // from class: od0.u1
                        @Override // z30.a
                        public final Object invoke() {
                            return ProductDetailFragment.L0();
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                C3042h7.b(f0.p(mVarF, false, null, null, null, (z30.a) objE3, 14, null), 0L, l6.i.j(48), l6.i.j(3), interfaceC3901q, 3456, 2);
            } else {
                product = null;
                interfaceC3901q.Y(1031848497);
            }
            interfaceC3901q.R();
            Integer numJ0 = j0(interfaceC3848i2);
            ProductUiState productUiState = h0(interfaceC3928t5C).getProductUiState();
            Product product2 = productUiState != null ? productUiState.getProduct() : product;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: od0.v1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.M0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            C2911x.l(numJ0, product2, (z30.a) objE4, interfaceC3901q, 384, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductDetailUIState h0(InterfaceC3928t5<ProductDetailUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final ReviewsUIState i0(InterfaceC3928t5<ReviewsUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final Integer j0(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void k0(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(final InterfaceC3928t5 interfaceC3928t5, String str, final ProductDetailFragment productDetailFragment, boolean z11, InterfaceC3928t5 interfaceC3928t52, InterfaceC3928t5 interfaceC3928t53, InterfaceC3928t5 interfaceC3928t54, InterfaceC3928t5 interfaceC3928t55, InterfaceC3928t5 interfaceC3928t56, InterfaceC3928t5 interfaceC3928t57, InterfaceC3928t5 interfaceC3928t58, InterfaceC3928t5 interfaceC3928t59, InterfaceC3928t5 interfaceC3928t510, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        List<Integer> listN;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-726683055, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ProductDetailFragment.onViewCreated.<anonymous>.<anonymous> (ProductDetailFragment.kt:125)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            ProductDetailUIState productDetailUIStateH0 = h0(interfaceC3928t5);
            boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(str);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion.a()) {
                objE2 = new c(str, interfaceC3928t5, interfaceC3848i22, null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.f(productDetailUIStateH0, (p) objE2, interfaceC3901q, 0);
            ProductDetailUIState productDetailUIStateH02 = h0(interfaceC3928t5);
            c.EventUiState eventUiStateO0 = O0(interfaceC3928t52);
            c.EventUiState eventUiStateP0 = P0(interfaceC3928t53);
            ProductVariantsUIState productVariantsUIStateN0 = N0(interfaceC3928t54);
            ReviewsUIState reviewsUIStateI0 = i0(interfaceC3928t55);
            boolean hasReview = reviewsUIStateI0 != null ? reviewsUIStateI0.getHasReview() : false;
            double averageReviewRating = i0(interfaceC3928t55) != null ? r11.getAverageReviewRating() : 0.0d;
            ReviewsUIState reviewsUIStateI02 = i0(interfaceC3928t55);
            int totalReviewCount = reviewsUIStateI02 != null ? reviewsUIStateI02.getTotalReviewCount() : 0;
            ReviewsUIState reviewsUIStateI03 = i0(interfaceC3928t55);
            int iE = reviewsUIStateI03 != null ? b40.a.e(reviewsUIStateI03.getRecommendation() * 100) : 0;
            ReviewsUIState reviewsUIStateI04 = i0(interfaceC3928t55);
            if (reviewsUIStateI04 == null || (listN = reviewsUIStateI04.f()) == null) {
                listN = kotlin.collections.u.n();
            }
            ReviewsUIState reviewsUIStateI05 = i0(interfaceC3928t55);
            Float priceRatio = reviewsUIStateI05 != null ? reviewsUIStateI05.getPriceRatio() : null;
            ReviewsUIState reviewsUIStateI06 = i0(interfaceC3928t55);
            Float easeOfUse = reviewsUIStateI06 != null ? reviewsUIStateI06.getEaseOfUse() : null;
            List<ProductUiState> listS0 = S0(interfaceC3928t56);
            List<ProductUiState> listT0 = T0(interfaceC3928t57);
            le0.b criteoProductsUseCase = productDetailFragment.c0().getCriteoProductsUseCase();
            tc0.c modifaceUseCase = productDetailFragment.c0().getModifaceUseCase();
            i70.g<n0<PdpReviewUiModel>> gVarR = productDetailFragment.d0().R();
            Integer totalReviews = Q0(interfaceC3928t58).getTotalReviews();
            String currentSearchTerm = Q0(interfaceC3928t58).getCurrentSearchTerm();
            List<Integer> listH = Q0(interfaceC3928t58).h();
            List<Integer> listE = Q0(interfaceC3928t58).e();
            List<Integer> listF = Q0(interfaceC3928t58).f();
            r currentReviewSorting = Q0(interfaceC3928t58).getCurrentReviewSorting();
            List<ProductUiState> listR0 = R0(interfaceC3928t59);
            le0.b criteoProductsUseCase2 = productDetailFragment.c0().getCriteoProductsUseCase();
            boolean zG = interfaceC3901q.G(criteoProductsUseCase2);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new d(criteoProductsUseCase2);
                interfaceC3901q.w(objE3);
            }
            g40.g gVar = (g40.g) objE3;
            g6 g6VarC0 = productDetailFragment.c0();
            boolean zG2 = interfaceC3901q.G(g6VarC0);
            Object objE4 = interfaceC3901q.E();
            if (zG2 || objE4 == companion.a()) {
                objE4 = new e(g6VarC0);
                interfaceC3901q.w(objE4);
            }
            g40.g gVar2 = (g40.g) objE4;
            a70.c<GandalfUICMessage> cVarB = U0(interfaceC3928t510).b();
            z30.l<String, j0> lVar = productDetailFragment.onPromoBannerLinkClicked;
            boolean zG3 = interfaceC3901q.G(productDetailFragment) | interfaceC3901q.X(interfaceC3928t5);
            Object objE5 = interfaceC3901q.E();
            if (zG3 || objE5 == companion.a()) {
                objE5 = new z30.q() { // from class: od0.w1
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ProductDetailFragment.H0(this.f57824a, interfaceC3928t5, (Product) obj, (Integer) obj2, (g80.c) obj3);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.q qVar = (z30.q) objE5;
            boolean zG4 = interfaceC3901q.G(productDetailFragment);
            Object objE6 = interfaceC3901q.E();
            if (zG4 || objE6 == companion.a()) {
                objE6 = new z30.a() { // from class: od0.g1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.I0(this.f57304a);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.a aVar = (z30.a) objE6;
            z30.l lVar2 = (z30.l) gVar2;
            boolean zG5 = interfaceC3901q.G(productDetailFragment);
            Object objE7 = interfaceC3901q.E();
            if (zG5 || objE7 == companion.a()) {
                objE7 = new z30.l() { // from class: od0.l1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.J0(this.f57514a, (c.a) obj);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            z30.l lVar3 = (z30.l) objE7;
            boolean zG6 = interfaceC3901q.G(productDetailFragment);
            Object objE8 = interfaceC3901q.E();
            if (zG6 || objE8 == companion.a()) {
                objE8 = new z30.l() { // from class: od0.m1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.K0(this.f57533a, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE8);
            }
            z30.l lVar4 = (z30.l) objE8;
            boolean zX2 = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(productDetailFragment);
            Object objE9 = interfaceC3901q.E();
            if (zX2 || objE9 == companion.a()) {
                objE9 = new z30.a() { // from class: od0.n1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.n0(this.f57573a, interfaceC3928t5);
                    }
                };
                interfaceC3901q.w(objE9);
            }
            z30.a aVar2 = (z30.a) objE9;
            boolean zG7 = interfaceC3901q.G(productDetailFragment);
            Object objE10 = interfaceC3901q.E();
            if (zG7 || objE10 == companion.a()) {
                objE10 = new z30.l() { // from class: od0.o1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.o0(this.f57628a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE10);
            }
            z30.l lVar5 = (z30.l) objE10;
            boolean zG8 = interfaceC3901q.G(productDetailFragment);
            Object objE11 = interfaceC3901q.E();
            if (zG8 || objE11 == companion.a()) {
                objE11 = new z30.a() { // from class: od0.p1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.p0(this.f57640a);
                    }
                };
                interfaceC3901q.w(objE11);
            }
            z30.a aVar3 = (z30.a) objE11;
            boolean zG9 = interfaceC3901q.G(productDetailFragment);
            Object objE12 = interfaceC3901q.E();
            if (zG9 || objE12 == companion.a()) {
                objE12 = new z30.l() { // from class: od0.q1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.q0(this.f57658a, (Review) obj);
                    }
                };
                interfaceC3901q.w(objE12);
            }
            z30.l lVar6 = (z30.l) objE12;
            boolean zG10 = interfaceC3901q.G(productDetailFragment);
            Object objE13 = interfaceC3901q.E();
            if (zG10 || objE13 == companion.a()) {
                objE13 = new z30.l() { // from class: od0.r1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.r0(this.f57682a, (Review) obj);
                    }
                };
                interfaceC3901q.w(objE13);
            }
            z30.l lVar7 = (z30.l) objE13;
            boolean zG11 = interfaceC3901q.G(productDetailFragment);
            Object objE14 = interfaceC3901q.E();
            if (zG11 || objE14 == companion.a()) {
                objE14 = new z30.r() { // from class: od0.s1
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return ProductDetailFragment.s0(this.f57695a, (Review) obj, (String) obj2, (da0.q) obj3, (String) obj4);
                    }
                };
                interfaceC3901q.w(objE14);
            }
            z30.r rVar = (z30.r) objE14;
            boolean zG12 = interfaceC3901q.G(productDetailFragment);
            Object objE15 = interfaceC3901q.E();
            if (zG12 || objE15 == companion.a()) {
                objE15 = new z30.a() { // from class: od0.x1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.t0(this.f57838a);
                    }
                };
                interfaceC3901q.w(objE15);
            }
            z30.a aVar4 = (z30.a) objE15;
            Object objE16 = interfaceC3901q.E();
            if (objE16 == companion.a()) {
                objE16 = new z30.a() { // from class: od0.y1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.u0();
                    }
                };
                interfaceC3901q.w(objE16);
            }
            z30.a aVar5 = (z30.a) objE16;
            boolean zG13 = interfaceC3901q.G(productDetailFragment);
            Object objE17 = interfaceC3901q.E();
            if (zG13 || objE17 == companion.a()) {
                objE17 = new z30.l() { // from class: od0.z1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.v0(this.f57885a, (da0.r) obj);
                    }
                };
                interfaceC3901q.w(objE17);
            }
            z30.l lVar8 = (z30.l) objE17;
            boolean zG14 = interfaceC3901q.G(productDetailFragment);
            Object objE18 = interfaceC3901q.E();
            if (zG14 || objE18 == companion.a()) {
                objE18 = new z30.a() { // from class: od0.a2
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.w0(this.f57200a);
                    }
                };
                interfaceC3901q.w(objE18);
            }
            z30.a aVar6 = (z30.a) objE18;
            boolean zG15 = interfaceC3901q.G(productDetailFragment) | interfaceC3901q.X(interfaceC3928t5);
            Object objE19 = interfaceC3901q.E();
            if (zG15 || objE19 == companion.a()) {
                objE19 = new z30.a() { // from class: od0.a1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.y0(this.f57198a, interfaceC3928t5);
                    }
                };
                interfaceC3901q.w(objE19);
            }
            z30.a aVar7 = (z30.a) objE19;
            boolean zG16 = interfaceC3901q.G(productDetailFragment);
            Object objE20 = interfaceC3901q.E();
            if (zG16 || objE20 == companion.a()) {
                objE20 = new z30.l() { // from class: od0.b1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.z0(this.f57238a, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE20);
            }
            z30.l lVar9 = (z30.l) objE20;
            boolean zG17 = interfaceC3901q.G(productDetailFragment);
            Object objE21 = interfaceC3901q.E();
            if (zG17 || objE21 == companion.a()) {
                objE21 = new z30.l() { // from class: od0.c1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.A0(this.f57254a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE21);
            }
            z30.l lVar10 = (z30.l) objE21;
            boolean zG18 = interfaceC3901q.G(productDetailFragment) | interfaceC3901q.X(interfaceC3928t5);
            Object objE22 = interfaceC3901q.E();
            if (zG18 || objE22 == companion.a()) {
                objE22 = new z30.a() { // from class: od0.d1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.B0(this.f57262a, interfaceC3928t5);
                    }
                };
                interfaceC3901q.w(objE22);
            }
            z30.a aVar8 = (z30.a) objE22;
            boolean zG19 = interfaceC3901q.G(productDetailFragment) | interfaceC3901q.X(interfaceC3928t5);
            Object objE23 = interfaceC3901q.E();
            if (zG19 || objE23 == companion.a()) {
                objE23 = new z30.a() { // from class: od0.e1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.C0(this.f57276a, interfaceC3928t5);
                    }
                };
                interfaceC3901q.w(objE23);
            }
            z30.a aVar9 = (z30.a) objE23;
            boolean zG20 = interfaceC3901q.G(productDetailFragment);
            Object objE24 = interfaceC3901q.E();
            if (zG20 || objE24 == companion.a()) {
                objE24 = new z30.a() { // from class: od0.f1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.D0(this.f57292a);
                    }
                };
                interfaceC3901q.w(objE24);
            }
            z30.a aVar10 = (z30.a) objE24;
            boolean zG21 = interfaceC3901q.G(productDetailFragment);
            Object objE25 = interfaceC3901q.E();
            if (zG21 || objE25 == companion.a()) {
                objE25 = new z30.a() { // from class: od0.h1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.E0(this.f57417a);
                    }
                };
                interfaceC3901q.w(objE25);
            }
            z30.a aVar11 = (z30.a) objE25;
            boolean zG22 = interfaceC3901q.G(productDetailFragment);
            Object objE26 = interfaceC3901q.E();
            if (zG22 || objE26 == companion.a()) {
                objE26 = new z30.a() { // from class: od0.i1
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductDetailFragment.F0(this.f57456a);
                    }
                };
                interfaceC3901q.w(objE26);
            }
            z30.a aVar12 = (z30.a) objE26;
            p pVar = (p) gVar;
            Object objE27 = interfaceC3901q.E();
            if (objE27 == companion.a()) {
                objE27 = new z30.l() { // from class: od0.j1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ProductDetailFragment.G0(interfaceC3848i2, (ProductImagePage) obj);
                    }
                };
                interfaceC3901q.w(objE27);
            }
            a6.k1(eventUiStateO0, eventUiStateP0, productDetailUIStateH02, z11, productVariantsUIStateN0, hasReview, averageReviewRating, totalReviewCount, iE, listN, priceRatio, easeOfUse, listS0, qVar, gVarR, totalReviews, currentSearchTerm, listH, listE, listF, currentReviewSorting, listR0, listT0, criteoProductsUseCase, modifaceUseCase, aVar, lVar2, lVar3, lVar4, aVar2, lVar5, aVar3, lVar6, lVar7, rVar, aVar4, aVar5, lVar8, aVar6, aVar7, lVar9, lVar10, aVar8, aVar9, aVar10, aVar11, aVar12, pVar, (z30.l) objE27, cVarB, lVar, interfaceC3901q, 0, 0, 0, 1572864, (GandalfUICMessage.f11447i << 27) | 100663296, 0, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(ProductDetailFragment productDetailFragment, InterfaceC3928t5 interfaceC3928t5) {
        Product product;
        String code;
        ProductUiState productUiState = h0(interfaceC3928t5).getProductUiState();
        if (productUiState != null && (product = productUiState.getProduct()) != null && (code = product.getCode()) != null) {
            productDetailFragment.d0().V(code);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(ProductDetailFragment productDetailFragment, String it) {
        s.i(it, "it");
        productDetailFragment.d0().O(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(ProductDetailFragment productDetailFragment) {
        productDetailFragment.d0().c0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(ProductDetailFragment productDetailFragment, Review it) {
        s.i(it, "it");
        productDetailFragment.d0().f0(it, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(ProductDetailFragment productDetailFragment, Review it) {
        s.i(it, "it");
        productDetailFragment.d0().f0(it, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(ProductDetailFragment productDetailFragment, Review review, String email, da0.q reviewReporting, String str) {
        s.i(review, "review");
        s.i(email, "email");
        s.i(reviewReporting, "reviewReporting");
        productDetailFragment.d0().e0(review, email, reviewReporting, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(ProductDetailFragment productDetailFragment) {
        productDetailFragment.d0().Q();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u0() {
        throw new l30.r("An operation is not implemented: Scrivi recensione");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v0(ProductDetailFragment productDetailFragment, r it) {
        s.i(it, "it");
        productDetailFragment.d0().X(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w0(ProductDetailFragment productDetailFragment) {
        String url;
        Product product;
        String str;
        Product product2;
        Product product3;
        List<BaseOption> baseOptions;
        BaseOption baseOption;
        VariantOption selected;
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.SUBJECT", productDetailFragment.getString(nl.kruidvat.voordeelkaart.R.string.product_detail_share_subject));
        c.Companion companion = nl.kruidvat.customer.app.core.c.INSTANCE;
        ProductUiState productUiState = productDetailFragment.c0().y0().getValue().getProductUiState();
        if (productUiState == null || (product3 = productUiState.getProduct()) == null || (baseOptions = product3.getBaseOptions()) == null || (baseOption = (BaseOption) kotlin.collections.u.u0(baseOptions)) == null || (selected = baseOption.getSelected()) == null || (url = selected.getUrl()) == null) {
            ProductUiState productUiState2 = productDetailFragment.c0().y0().getValue().getProductUiState();
            url = (productUiState2 == null || (product = productUiState2.getProduct()) == null) ? null : product.getUrl();
        }
        String strU = companion.u(url);
        if (strU != null) {
            ProductUiState productUiState3 = productDetailFragment.c0().y0().getValue().getProductUiState();
            str = strU + "\n" + ((productUiState3 == null || (product2 = productUiState3.getProduct()) == null) ? null : product2.getName());
        } else {
            str = null;
        }
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        productDetailFragment.startActivity(Intent.createChooser(intent, null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y0(ProductDetailFragment productDetailFragment, InterfaceC3928t5 interfaceC3928t5) {
        g6 g6VarC0 = productDetailFragment.c0();
        ProductUiState productUiState = h0(interfaceC3928t5).getProductUiState();
        g6VarC0.f0(productUiState != null ? productUiState.getProduct() : null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z0(ProductDetailFragment productDetailFragment, Product product) {
        s.i(product, "product");
        String code = product.getCode();
        if (code != null) {
            C1434o.c(androidx.navigation.fragment.a.a(productDetailFragment), nl.kruidvat.voordeelkaart.R.id.productDetailFragment, j7.c.b(z.a("productCode", code)), null, false, 12, null);
        }
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        me0.c cVarC = me0.c.c(getLayoutInflater());
        s.h(cVarC, "inflate(...)");
        this.binding = cVarC;
        getViewLifecycleOwner().getLifecycle().a(c0().getModifaceUseCase().getModiFaceManager());
        me0.c cVar = this.binding;
        if (cVar == null) {
            s.y("binding");
            cVar = null;
        }
        FrameLayout root = cVar.getRoot();
        s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        final String string;
        s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("productCode")) == null) {
            androidx.navigation.fragment.a.a(this).U();
            return;
        }
        Bundle arguments2 = getArguments();
        final boolean z11 = arguments2 != null ? arguments2.getBoolean("scrollToGSES") : false;
        c0().z0(string);
        KVUtils.d(requireContext(), aa0.a.BaseUrlImages);
        me0.c cVar = this.binding;
        if (cVar == null) {
            s.y("binding");
            cVar = null;
        }
        ComposeView composeView = cVar.f49736b;
        s.h(composeView, "composeView");
        C1424e.e(composeView, h4.m.c(-1754513647, true, new p() { // from class: od0.z0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return ProductDetailFragment.g0(this.f57882a, string, z11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
