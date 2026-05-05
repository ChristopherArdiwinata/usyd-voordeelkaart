package nl.kruidvat.customer.app.ui.purchased_list;

import aa0.p2;
import ad0.MyKruidvatAllOffersFragmentArgs;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import da0.CartUpdate;
import f70.o0;
import id0.ProductListParams;
import id0.e4;
import ie0.UserOfferUiState;
import java.util.ArrayList;
import java.util.List;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1890x;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.mykruidvat.offers.b;
import nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsFragment;
import nl.kruidvat.customer.model.PLPType;
import t2.x3;
import tj0.DefinitionParameters;
import uc0.MyKvUserPersonalOffer;
import ud0.x;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: PreviousPurchasedProductsFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/purchased_list/PreviousPurchasedProductsFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnl/kruidvat/customer/app/core/c;", "b", "Ll30/m;", m20.a.f49006c, "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lad0/j;", "c", "Le9/x;", "B", "()Lad0/j;", "args", "Lid0/e4;", "d", "C", "()Lid0/e4;", "plpViewModel", "Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;", "uiState", "Lie0/p0;", "offersState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PreviousPurchasedProductsFragment extends pa0.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m plpViewModel;

    /* JADX INFO: compiled from: PreviousPurchasedProductsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f54715a;

        static {
            int[] iArr = new int[p2.values().length];
            try {
                iArr[p2.EXTRA_KORTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p2.BABYVORDEEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f54715a = iArr;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsFragment$onCreateView$1$1$1$1", f = "PreviousPurchasedProductsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nl.kruidvat.customer.app.ui.mykruidvat.offers.b f54717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PreviousPurchasedProductsFragment f54718c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(nl.kruidvat.customer.app.ui.mykruidvat.offers.b bVar, PreviousPurchasedProductsFragment previousPurchasedProductsFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f54717b = bVar;
            this.f54718c = previousPurchasedProductsFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f54717b, this.f54718c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54716a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            nl.kruidvat.customer.app.ui.mykruidvat.offers.b.w(this.f54717b, this.f54718c.B().getIsClubOffers(), this.f54718c.B().getCmsItemId(), false, 4, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.a implements l<CartUpdate, j0> {
        c(Object obj) {
            super(1, obj, e4.class, "updateCartQuantity", "updateCartQuantity(Lnl/kruidvat/customer/app/model/CartUpdate;Ljava/lang/String;)V", 0);
        }

        public final void a(CartUpdate p02) {
            s.i(p02, "p0");
            e4.a1((e4) this.f45098a, p02, null, 2, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CartUpdate cartUpdate) {
            a(cartUpdate);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreviousPurchasedProductsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.s<Product, Integer, g80.c, Boolean, jd0.g, j0> {
        d(Object obj) {
            super(5, obj, e4.class, "toggleWishlist", "toggleWishlist(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILnl/kruidvat/customer/app/analytics/entities/ListId;ZLnl/kruidvat/customer/app/ui/plp/actions/ProductListVisualization;)V", 0);
        }

        public final void m(Product p02, int i11, g80.c p22, boolean z11, jd0.g gVar) {
            s.i(p02, "p0");
            s.i(p22, "p2");
            ((e4) this.receiver).Y0(p02, i11, p22, z11, gVar);
        }

        @Override // z30.s
        public /* bridge */ /* synthetic */ j0 y(Product product, Integer num, g80.c cVar, Boolean bool, jd0.g gVar) {
            m(product, num.intValue(), cVar, bool.booleanValue(), gVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54719a;

        public e(Fragment fragment) {
            this.f54719a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54719a;
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54722c;

        public f(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54720a = componentCallbacks;
            this.f54721b = aVar;
            this.f54722c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54720a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54721b, this.f54722c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54723a;

        public g(Fragment fragment) {
            this.f54723a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f54723a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f54723a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54724a;

        public h(Fragment fragment) {
            this.f54724a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54724a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<e4> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54729e;

        public i(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54725a = fragment;
            this.f54726b = aVar;
            this.f54727c = aVar2;
            this.f54728d = aVar3;
            this.f54729e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, id0.e4] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e4 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54725a;
            uj0.a aVar = this.f54726b;
            z30.a aVar2 = this.f54727c;
            z30.a aVar3 = this.f54728d;
            z30.a aVar4 = this.f54729e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(e4.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public PreviousPurchasedProductsFragment() {
        super(0, 1, null);
        this.urlManager = n.a(q.SYNCHRONIZED, new f(this, null, null));
        this.args = new C1890x(kotlin.jvm.internal.o0.c(MyKruidvatAllOffersFragmentArgs.class), new g(this));
        z30.a aVar = new z30.a() { // from class: ud0.d
            @Override // z30.a
            public final Object invoke() {
                return PreviousPurchasedProductsFragment.M();
            }
        };
        this.plpViewModel = n.a(q.NONE, new i(this, null, new h(this), null, aVar));
    }

    private final e4 C() {
        return (e4) this.plpViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c D() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(final PreviousPurchasedProductsFragment previousPurchasedProductsFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1227552954, i11, -1, "nl.kruidvat.customer.app.ui.purchased_list.PreviousPurchasedProductsFragment.onCreateView.<anonymous>.<anonymous> (PreviousPurchasedProductsFragment.kt:71)");
            }
            ViewModelStore viewModelStore = new e(previousPurchasedProductsFragment).invoke().getViewModelStore();
            CreationExtras defaultViewModelCreationExtras = previousPurchasedProductsFragment.getDefaultViewModelCreationExtras();
            s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            final nl.kruidvat.customer.app.ui.mykruidvat.offers.b bVar = (nl.kruidvat.customer.app.ui.mykruidvat.offers.b) dk0.b.c(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.mykruidvat.offers.b.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(previousPurchasedProductsFragment), null, 4, null);
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901q.G(bVar) | interfaceC3901q.G(previousPurchasedProductsFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new b(bVar, previousPurchasedProductsFragment, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(bVar.z(), null, null, null, interfaceC3901q, 0, 7);
            InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(bVar.y(), null, null, null, interfaceC3901q, 0, 7);
            m9.a aVarB = m9.b.b(previousPurchasedProductsFragment.C().v0(), null, interfaceC3901q, 0, 1);
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            b.UiState uiStateF = F(interfaceC3928t5C);
            List listN = G(interfaceC3928t5C2).c().get(previousPurchasedProductsFragment.B().getCmsItemId());
            if (listN == null) {
                listN = u.n();
            }
            if (previousPurchasedProductsFragment.B().getIsClubOffers()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listN) {
                    if (s.e(((MyKvUserPersonalOffer) obj).getComponentId(), previousPurchasedProductsFragment.B().getCmsItemId())) {
                        arrayList.add(obj);
                    }
                }
                listN = arrayList;
            }
            boolean isLoading = G(interfaceC3928t5C2).getIsLoading();
            Object objC = previousPurchasedProductsFragment.C();
            boolean zG2 = interfaceC3901q.G(objC);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new c(objC);
                interfaceC3901q.w(objE2);
            }
            l lVar = (l) objE2;
            Object objC2 = previousPurchasedProductsFragment.C();
            boolean zG3 = interfaceC3901q.G(objC2);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new d(objC2);
                interfaceC3901q.w(objE3);
            }
            g40.g gVar = (g40.g) objE3;
            boolean zG4 = interfaceC3901q.G(previousPurchasedProductsFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: ud0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return PreviousPurchasedProductsFragment.H(this.f75928a);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.a aVar = (z30.a) objE4;
            boolean zG5 = interfaceC3901q.G(previousPurchasedProductsFragment);
            Object objE5 = interfaceC3901q.E();
            if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new l() { // from class: ud0.f
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return PreviousPurchasedProductsFragment.I(this.f75929a, (Product) obj2);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            l lVar2 = (l) objE5;
            z30.s sVar = (z30.s) gVar;
            boolean zG6 = interfaceC3901q.G(previousPurchasedProductsFragment);
            Object objE6 = interfaceC3901q.E();
            if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new l() { // from class: ud0.g
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return PreviousPurchasedProductsFragment.J(this.f75930a, (String) obj2);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            l lVar3 = (l) objE6;
            boolean zG7 = interfaceC3901q.G(bVar) | interfaceC3901q.G(previousPurchasedProductsFragment);
            Object objE7 = interfaceC3901q.E();
            if (zG7 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new z30.a() { // from class: ud0.h
                    @Override // z30.a
                    public final Object invoke() {
                        return PreviousPurchasedProductsFragment.L(bVar, previousPurchasedProductsFragment);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            x.q(mVarF, uiStateF, listN, isLoading, aVarB, aVar, lVar2, lVar, sVar, lVar3, (z30.a) objE7, interfaceC3901q, 6 | (m9.a.f49656f << 12), 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final b.UiState F(InterfaceC3928t5<b.UiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final UserOfferUiState G(InterfaceC3928t5<UserOfferUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(PreviousPurchasedProductsFragment previousPurchasedProductsFragment) {
        androidx.navigation.fragment.a.a(previousPurchasedProductsFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(PreviousPurchasedProductsFragment previousPurchasedProductsFragment, Product it) {
        s.i(it, "it");
        androidx.fragment.app.u activity = previousPurchasedProductsFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.t1(it);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(final PreviousPurchasedProductsFragment previousPurchasedProductsFragment, String url) {
        s.i(url, "url");
        nl.kruidvat.customer.app.core.c.u(previousPurchasedProductsFragment.D(), previousPurchasedProductsFragment.getActivity(), url, null, new l() { // from class: ud0.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return PreviousPurchasedProductsFragment.K(this.f75933a, (p2) obj);
            }
        }, 4, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(PreviousPurchasedProductsFragment previousPurchasedProductsFragment, p2 it) {
        s.i(it, "it");
        int i11 = a.f54715a[it.ordinal()];
        if (i11 == 1) {
            C1434o.c(androidx.navigation.fragment.a.a(previousPurchasedProductsFragment), nl.kruidvat.voordeelkaart.R.id.action_MyKruidvatAllOffersFragment_to_GratisExtra, null, null, false, 14, null);
        } else if (i11 == 2) {
            C1434o.c(androidx.navigation.fragment.a.a(previousPurchasedProductsFragment), nl.kruidvat.voordeelkaart.R.id.action_MyKruidvatAllOffersFragment_to_BabyClubFragment, null, null, false, 14, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(nl.kruidvat.customer.app.ui.mykruidvat.offers.b bVar, PreviousPurchasedProductsFragment previousPurchasedProductsFragment) {
        nl.kruidvat.customer.app.ui.mykruidvat.offers.b.w(bVar, previousPurchasedProductsFragment.B().getIsClubOffers(), previousPurchasedProductsFragment.B().getCmsItemId(), false, 4, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters M() {
        return new DefinitionParameters(null, null, 3, null).a(new ProductListParams(PLPType.PURCHASED_PRODUCTS_IN_OFFER, null, null, null, null, null, false, false, null, 510, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MyKruidvatAllOffersFragmentArgs B() {
        return (MyKruidvatAllOffersFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(1227552954, true, new p() { // from class: ud0.c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return PreviousPurchasedProductsFragment.E(this.f75927a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
