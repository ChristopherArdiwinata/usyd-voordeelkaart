package nl.kruidvat.customer.app.ui.wishlist;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import da0.CartUpdate;
import f70.o0;
import he0.WishListUiState;
import he0.l0;
import kotlin.C1424e;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.wishlist.WishlistFragment;
import nl.kruidvat.customer.utils.ConnectionUiState;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: WishlistFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/wishlist/WishlistFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lhe0/o0;", "b", "Ll30/m;", m20.a.f49006c, "()Lhe0/o0;", "wishlistViewModel", "Lnl/kruidvat/customer/app/core/c;", "c", "C", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lhe0/c;", "state", "", "isWishlistInCart", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class WishlistFragment extends pa0.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m wishlistViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.wishlist.WishlistFragment$onCreateView$1$1$1", f = "WishlistFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f54755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WishlistFragment f54756c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, WishlistFragment wishlistFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f54755b = z11;
            this.f54756c = wishlistFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f54755b, this.f54756c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54754a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (!this.f54755b) {
                this.f54756c.D().N();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements p<Product, Integer, j0> {
        b(Object obj) {
            super(2, obj, he0.o0.class, "removeWishlistEntry", "removeWishlistEntry(Lcom/ovolab/asw/consumer2/network/model/product/Product;I)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(Product product, Integer num) {
            m(product, num.intValue());
            return j0.f45804a;
        }

        public final void m(Product p02, int i11) {
            s.i(p02, "p0");
            ((he0.o0) this.receiver).O(p02, i11);
        }
    }

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements l<CartUpdate, j0> {
        c(Object obj) {
            super(1, obj, he0.o0.class, "updateCartQuantity", "updateCartQuantity(Lnl/kruidvat/customer/app/model/CartUpdate;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CartUpdate cartUpdate) {
            m(cartUpdate);
            return j0.f45804a;
        }

        public final void m(CartUpdate p02) {
            s.i(p02, "p0");
            ((he0.o0) this.receiver).P(p02);
        }
    }

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.a<j0> {
        d(Object obj) {
            super(0, obj, he0.o0.class, "addWishlistToCart", "addWishlistToCart()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((he0.o0) this.receiver).H();
        }
    }

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.a<j0> {
        e(Object obj) {
            super(0, obj, he0.o0.class, "clearWishlist", "clearWishlist()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((he0.o0) this.receiver).I();
        }
    }

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<j0> {
        f(Object obj) {
            super(0, obj, he0.o0.class, "dismissToast", "dismissToast()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((he0.o0) this.receiver).J();
        }
    }

    /* JADX INFO: compiled from: WishlistFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.a<j0> {
        g(Object obj) {
            super(0, obj, he0.o0.class, "refreshCart", "refreshCart()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((he0.o0) this.receiver).N();
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54759c;

        public h(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54757a = componentCallbacks;
            this.f54758b = aVar;
            this.f54759c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54757a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54758b, this.f54759c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54760a;

        public i(Fragment fragment) {
            this.f54760a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54760a;
        }
    }

    public WishlistFragment() {
        super(0, 1, null);
        this.wishlistViewModel = n.b(new z30.a() { // from class: he0.g
            @Override // z30.a
            public final Object invoke() {
                return WishlistFragment.M(this.f34994a);
            }
        });
        this.urlManager = n.a(q.SYNCHRONIZED, new h(this, null, null));
    }

    private final nl.kruidvat.customer.app.core.c C() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final he0.o0 D() {
        return (he0.o0) this.wishlistViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(final WishlistFragment wishlistFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-404812067, i11, -1, "nl.kruidvat.customer.app.ui.wishlist.WishlistFragment.onCreateView.<anonymous> (WishlistFragment.kt:33)");
            }
            InterfaceC3928t5 interfaceC3928t5B = v8.a.b(wishlistFragment.D().K(), new WishListUiState(null, false, false, null, 0, 0, 63, null), null, null, null, interfaceC3901q, 0, 14);
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(wishlistFragment.D().M(), null, null, null, interfaceC3901q, 0, 7);
            interfaceC3901q.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901q, 0);
            interfaceC3901q.Y(-1633490746);
            boolean zX = interfaceC3901q.X(null) | interfaceC3901q.X(aVarI);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null, 4, null);
                interfaceC3901q.w(objE);
            }
            interfaceC3901q.R();
            interfaceC3901q.R();
            boolean zE = s.e(((ConnectionUiState) v8.a.c(((nl.kruidvat.customer.utils.n) objE).d(), null, null, null, interfaceC3901q, 0, 7).getValue()).getConnectionState(), "DISCONNECTED");
            Boolean bool = Boolean.TRUE;
            boolean zB = interfaceC3901q.b(zE) | interfaceC3901q.G(wishlistFragment);
            Object objE2 = interfaceC3901q.E();
            if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a(zE, wishlistFragment, null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.f(bool, (p) objE2, interfaceC3901q, 6);
            WishListUiState wishListUiStateF = F(interfaceC3928t5B);
            boolean zG = G(interfaceC3928t5C);
            Object objD = wishlistFragment.D();
            boolean zG2 = interfaceC3901q.G(objD);
            Object objE3 = interfaceC3901q.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new b(objD);
                interfaceC3901q.w(objE3);
            }
            g40.g gVar = (g40.g) objE3;
            Object objD2 = wishlistFragment.D();
            boolean zG3 = interfaceC3901q.G(objD2);
            Object objE4 = interfaceC3901q.E();
            if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new c(objD2);
                interfaceC3901q.w(objE4);
            }
            g40.g gVar2 = (g40.g) objE4;
            Object objD3 = wishlistFragment.D();
            boolean zG4 = interfaceC3901q.G(objD3);
            Object objE5 = interfaceC3901q.E();
            if (zG4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new d(objD3);
                interfaceC3901q.w(objE5);
            }
            g40.g gVar3 = (g40.g) objE5;
            Object objD4 = wishlistFragment.D();
            boolean zG5 = interfaceC3901q.G(objD4);
            Object objE6 = interfaceC3901q.E();
            if (zG5 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new e(objD4);
                interfaceC3901q.w(objE6);
            }
            g40.g gVar4 = (g40.g) objE6;
            Object objD5 = wishlistFragment.D();
            boolean zG6 = interfaceC3901q.G(objD5);
            Object objE7 = interfaceC3901q.E();
            if (zG6 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new f(objD5);
                interfaceC3901q.w(objE7);
            }
            g40.g gVar5 = (g40.g) objE7;
            Object objD6 = wishlistFragment.D();
            boolean zG7 = interfaceC3901q.G(objD6);
            Object objE8 = interfaceC3901q.E();
            if (zG7 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                objE8 = new g(objD6);
                interfaceC3901q.w(objE8);
            }
            g40.g gVar6 = (g40.g) objE8;
            boolean zG8 = interfaceC3901q.G(wishlistFragment);
            Object objE9 = interfaceC3901q.E();
            if (zG8 || objE9 == InterfaceC3901q.INSTANCE.a()) {
                objE9 = new l() { // from class: he0.i
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return WishlistFragment.L(this.f35013a, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE9);
            }
            l lVar = (l) objE9;
            p pVar = (p) gVar;
            l lVar2 = (l) gVar2;
            z30.a aVar = (z30.a) gVar3;
            z30.a aVar2 = (z30.a) gVar4;
            boolean zG9 = interfaceC3901q.G(wishlistFragment);
            Object objE10 = interfaceC3901q.E();
            if (zG9 || objE10 == InterfaceC3901q.INSTANCE.a()) {
                objE10 = new z30.a() { // from class: he0.j
                    @Override // z30.a
                    public final Object invoke() {
                        return WishlistFragment.H(this.f35015a);
                    }
                };
                interfaceC3901q.w(objE10);
            }
            z30.a aVar3 = (z30.a) objE10;
            boolean zG10 = interfaceC3901q.G(wishlistFragment);
            Object objE11 = interfaceC3901q.E();
            if (zG10 || objE11 == InterfaceC3901q.INSTANCE.a()) {
                objE11 = new z30.a() { // from class: he0.k
                    @Override // z30.a
                    public final Object invoke() {
                        return WishlistFragment.I(this.f35017a);
                    }
                };
                interfaceC3901q.w(objE11);
            }
            z30.a aVar4 = (z30.a) objE11;
            boolean zG11 = interfaceC3901q.G(wishlistFragment);
            Object objE12 = interfaceC3901q.E();
            if (zG11 || objE12 == InterfaceC3901q.INSTANCE.a()) {
                objE12 = new l() { // from class: he0.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return WishlistFragment.J(this.f35019a, (Product) obj);
                    }
                };
                interfaceC3901q.w(objE12);
            }
            l lVar3 = (l) objE12;
            z30.a aVar5 = (z30.a) gVar5;
            boolean zG12 = interfaceC3901q.G(wishlistFragment);
            Object objE13 = interfaceC3901q.E();
            if (zG12 || objE13 == InterfaceC3901q.INSTANCE.a()) {
                objE13 = new l() { // from class: he0.m
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return WishlistFragment.K(this.f35025a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE13);
            }
            l0.M(wishListUiStateF, zG, lVar, pVar, lVar2, aVar, aVar2, aVar3, aVar4, lVar3, aVar5, (l) objE13, (z30.a) gVar6, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final WishListUiState F(InterfaceC3928t5<WishListUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean G(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(WishlistFragment wishlistFragment) {
        u activity = wishlistFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.B1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(WishlistFragment wishlistFragment) {
        androidx.navigation.fragment.a.a(wishlistFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(WishlistFragment wishlistFragment, Product it) {
        s.i(it, "it");
        wishlistFragment.D().G(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(WishlistFragment wishlistFragment, String str) {
        nl.kruidvat.customer.app.core.c.y(wishlistFragment.C(), wishlistFragment.getActivity(), str, null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(WishlistFragment wishlistFragment, Product product) {
        s.i(product, "product");
        u activity = wishlistFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final he0.o0 M(WishlistFragment wishlistFragment) {
        ViewModelStore viewModelStore = new i(wishlistFragment).invoke().getViewModelStore();
        CreationExtras defaultViewModelCreationExtras = wishlistFragment.getDefaultViewModelCreationExtras();
        s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
        return (he0.o0) dk0.b.c(kotlin.jvm.internal.o0.c(he0.o0.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(wishlistFragment), null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(-404812067, true, new p() { // from class: he0.h
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return WishlistFragment.E(this.f34997a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
