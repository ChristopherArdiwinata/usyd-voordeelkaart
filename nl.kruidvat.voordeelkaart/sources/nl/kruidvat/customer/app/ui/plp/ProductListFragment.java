package nl.kruidvat.customer.app.ui.plp;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.C1418y;
import androidx.view.ComponentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.q0;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import f70.k;
import f70.o0;
import i70.h;
import i70.p0;
import id0.ProductListParams;
import id0.e4;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import l30.z;
import m20.a;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.plp.ProductListFragment;
import nl.kruidvat.customer.model.PLPType;
import pa0.c;
import pc0.z0;
import z30.p;

/* JADX INFO: compiled from: ProductListFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lnl/kruidvat/customer/app/ui/plp/ProductListFragment;", "Lpa0/d;", "<init>", "()V", "Lpa0/c$b;", "uiState", "Ll30/j0;", "F", "(Lpa0/c$b;)V", "onResume", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpc0/z0;", "b", "Ll30/m;", a.f49006c, "()Lpc0/z0;", "mainViewModel", "Lid0/e4;", "c", "E", "()Lid0/e4;", "plpViewModel", "", "", "d", "Ljava/util/Set;", "userViewedItems", "e", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductListFragment extends pa0.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f54638f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m plpViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Set<String> userViewedItems;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.plp.ProductListFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnl/kruidvat/customer/app/ui/plp/ProductListFragment$a;", "", "<init>", "()V", "Lid0/r0;", "params", "Landroid/os/Bundle;", "a", "(Lid0/r0;)Landroid/os/Bundle;", "", "ARGS_PLP_PARAMS", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle a(ProductListParams params) {
            s.i(params, "params");
            return j7.c.b(z.a("ARGS_PLP_PARAMS", params));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListFragment$onViewCreated$1", f = "ProductListFragment.kt", l = {103}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54642a;

        /* JADX INFO: compiled from: ProductListFragment.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListFragment$onViewCreated$1$1", f = "ProductListFragment.kt", l = {104}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54644a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ProductListFragment f54645b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.plp.ProductListFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProductListFragment.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0859a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ ProductListFragment f54646a;

                C0859a(ProductListFragment productListFragment) {
                    this.f54646a = productListFragment;
                }

                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object emit(c.EventUiState eventUiState, Continuation<? super j0> continuation) {
                    this.f54646a.F(eventUiState);
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ProductListFragment productListFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54645b = productListFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54645b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54644a;
                if (i11 == 0) {
                    v.b(obj);
                    p0<c.EventUiState> p0VarV = this.f54645b.E().v();
                    C0859a c0859a = new C0859a(this.f54645b);
                    this.f54644a = 1;
                    if (p0VarV.collect(c0859a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return ProductListFragment.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54642a;
            if (i11 == 0) {
                v.b(obj);
                ProductListFragment productListFragment = ProductListFragment.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                a aVar = new a(productListFragment, null);
                this.f54642a = 1;
                if (q0.b(productListFragment, state, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54647a;

        public c(Fragment fragment) {
            this.f54647a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54647a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54652e;

        public d(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54648a = fragment;
            this.f54649b = aVar;
            this.f54650c = aVar2;
            this.f54651d = aVar3;
            this.f54652e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54648a;
            uj0.a aVar = this.f54649b;
            z30.a aVar2 = this.f54650c;
            z30.a aVar3 = this.f54651d;
            z30.a aVar4 = this.f54652e;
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

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54653a;

        public e(Fragment fragment) {
            this.f54653a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54653a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<e4> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54657d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54658e;

        public f(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54654a = fragment;
            this.f54655b = aVar;
            this.f54656c = aVar2;
            this.f54657d = aVar3;
            this.f54658e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, id0.e4] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e4 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54654a;
            uj0.a aVar = this.f54655b;
            z30.a aVar2 = this.f54656c;
            z30.a aVar3 = this.f54657d;
            z30.a aVar4 = this.f54658e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(e4.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public ProductListFragment() {
        super(0, 1, null);
        c cVar = new c(this);
        q qVar = q.NONE;
        this.mainViewModel = n.a(qVar, new d(this, null, cVar, null, null));
        this.plpViewModel = n.a(qVar, new f(this, null, new e(this), null, new z30.a() { // from class: id0.r
            @Override // z30.a
            public final Object invoke() {
                return ProductListFragment.M(this.f37880a);
            }
        }));
        this.userViewedItems = new LinkedHashSet();
    }

    private final z0 D() {
        return (z0) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e4 E() {
        return (e4) this.plpViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(c.EventUiState uiState) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(final ProductListFragment productListFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1658400182, i11, -1, "nl.kruidvat.customer.app.ui.plp.ProductListFragment.onCreateView.<anonymous> (ProductListFragment.kt:72)");
            }
            e4 e4VarE = productListFragment.E();
            boolean zG = interfaceC3901q.G(productListFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: id0.t
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductListFragment.H(this.f37900a);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            boolean zG2 = interfaceC3901q.G(productListFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: id0.u
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductListFragment.I(this.f37906a);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar2 = (z30.a) objE2;
            boolean zG3 = interfaceC3901q.G(productListFragment);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: id0.v
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductListFragment.J(this.f37932a);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.a aVar3 = (z30.a) objE3;
            boolean zG4 = interfaceC3901q.G(productListFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: id0.w
                    @Override // z30.a
                    public final Object invoke() {
                        return ProductListFragment.K(this.f37942a);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            z30.a aVar4 = (z30.a) objE4;
            boolean zG5 = interfaceC3901q.G(productListFragment);
            Object objE5 = interfaceC3901q.E();
            if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new p() { // from class: id0.x
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return ProductListFragment.L(this.f37947a, (Product) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3901q.w(objE5);
            }
            id0.q0.s(null, e4VarE, aVar, aVar2, aVar3, aVar4, (p) objE5, interfaceC3901q, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(ProductListFragment productListFragment) {
        androidx.navigation.fragment.a.a(productListFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(ProductListFragment productListFragment) {
        productListFragment.D().f0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(ProductListFragment productListFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(productListFragment), nl.kruidvat.voordeelkaart.R.id.wishlistFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(ProductListFragment productListFragment) {
        u activity = productListFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS, null, null, null, null, null, false, false, null, 510, null));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(ProductListFragment productListFragment, Product product, boolean z11) {
        u activity = productListFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            MainTabActivity.v1(mainTabActivity, product != null ? product.getCode() : null, z11, false, 4, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final tj0.DefinitionParameters M(nl.kruidvat.customer.app.ui.plp.ProductListFragment r16) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            java.lang.String r2 = "ARGS_PLP_PARAMS"
            r3 = 0
            if (r0 < r1) goto L1a
            android.os.Bundle r0 = r16.getArguments()
            if (r0 == 0) goto L18
            java.lang.Class<id0.r0> r1 = id0.ProductListParams.class
            java.lang.Object r0 = r0.getParcelable(r2, r1)
            id0.r0 r0 = (id0.ProductListParams) r0
            goto L26
        L18:
            r0 = r3
            goto L26
        L1a:
            android.os.Bundle r0 = r16.getArguments()
            if (r0 == 0) goto L18
            android.os.Parcelable r0 = r0.getParcelable(r2)
            id0.r0 r0 = (id0.ProductListParams) r0
        L26:
            if (r0 != 0) goto L3b
            id0.r0 r4 = new id0.r0
            nl.kruidvat.customer.model.PLPType r5 = nl.kruidvat.customer.model.PLPType.CATEGORY
            r14 = 510(0x1fe, float:7.15E-43)
            r15 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r4
        L3b:
            tj0.a r1 = new tj0.a
            r2 = 3
            r1.<init>(r3, r3, r2, r3)
            tj0.a r0 = r1.a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.plp.ProductListFragment.M(nl.kruidvat.customer.app.ui.plp.ProductListFragment):tj0.a");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        this.userViewedItems.clear();
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(-1658400182, true, new p() { // from class: id0.s
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return ProductListFragment.G(this.f37895a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        D().c0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        k.d(C1418y.a(viewLifecycleOwner), null, null, new b(null), 3, null);
    }
}
