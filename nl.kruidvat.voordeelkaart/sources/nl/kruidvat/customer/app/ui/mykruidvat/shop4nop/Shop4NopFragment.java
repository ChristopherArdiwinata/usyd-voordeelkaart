package nl.kruidvat.customer.app.ui.mykruidvat.shop4nop;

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
import bd0.Shop4NopFragmentArgs;
import bd0.Shop4NopUiState;
import bd0.m0;
import com.adyen.threeds2.R;
import f70.o0;
import ie0.l0;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C1873r2;
import kotlin.C1890x;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.a;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.model.Shop4NopType;
import nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopFragment;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: Shop4NopFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/shop4nop/Shop4NopFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lbd0/p;", "b", "Le9/x;", "x", "()Lbd0/p;", "args", "Lnl/kruidvat/customer/app/core/c;", "c", "Ll30/m;", "getUrlManager", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lbd0/m0;", "d", "y", "()Lbd0/m0;", "shop4NopViewModel", "e", "a", "Lbd0/l0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Shop4NopFragment extends pa0.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f54614f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m shop4NopViewModel;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Shop4NopFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/shop4nop/Shop4NopFragment$a;", "", "<init>", "()V", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "initialShop4NopType", "Landroid/os/Bundle;", "a", "(Lnl/kruidvat/customer/app/model/Shop4NopType;)Landroid/os/Bundle;", "", "ARGS_INITIAL_SELECTED_TAB_INDEX", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle a(Shop4NopType initialShop4NopType) {
            Bundle bundle = new Bundle();
            if (initialShop4NopType == null) {
                initialShop4NopType = Shop4NopType.ONLINE_FREE_PRODUCTS;
            }
            bundle.putSerializable("initialShop4NopType", initialShop4NopType);
            return bundle;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Shop4NopFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopFragment$onCreateView$1$1$1$1", f = "Shop4NopFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54618a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return Shop4NopFragment.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54618a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Shop4NopFragment.this.y().E(Shop4NopFragment.this.x().getInitialShop4NopType());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends a implements z30.a<j0> {
        c(Object obj) {
            super(0, obj, C1851m0.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1851m0) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements l<Shop4NopType, j0> {
        d(Object obj) {
            super(1, obj, m0.class, "setShop4NopType", "setShop4NopType(Lnl/kruidvat/customer/app/model/Shop4NopType;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Shop4NopType shop4NopType) {
            m(shop4NopType);
            return j0.f45804a;
        }

        public final void m(Shop4NopType p02) {
            s.i(p02, "p0");
            ((m0) this.receiver).E(p02);
        }
    }

    /* JADX INFO: compiled from: Shop4NopFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.a<j0> {
        e(Object obj) {
            super(0, obj, m0.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m0) this.receiver).z();
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54622c;

        public f(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54620a = componentCallbacks;
            this.f54621b = aVar;
            this.f54622c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54620a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54621b, this.f54622c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54623a;

        public g(Fragment fragment) {
            this.f54623a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f54623a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f54623a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54624a;

        public h(Fragment fragment) {
            this.f54624a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54624a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<m0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54629e;

        public i(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54625a = fragment;
            this.f54626b = aVar;
            this.f54627c = aVar2;
            this.f54628d = aVar3;
            this.f54629e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, bd0.m0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54625a;
            uj0.a aVar = this.f54626b;
            z30.a aVar2 = this.f54627c;
            z30.a aVar3 = this.f54628d;
            z30.a aVar4 = this.f54629e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(m0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public Shop4NopFragment() {
        super(0, 1, null);
        this.args = new C1890x(kotlin.jvm.internal.o0.c(Shop4NopFragmentArgs.class), new g(this));
        this.urlManager = n.a(q.SYNCHRONIZED, new f(this, null, null));
        this.shop4NopViewModel = n.a(q.NONE, new i(this, null, new h(this), null, null));
    }

    private static final Shop4NopUiState A(InterfaceC3928t5<Shop4NopUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.accountFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m0 y() {
        return (m0) this.shop4NopViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(Shop4NopFragment shop4NopFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1050628305, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopFragment.onCreateView.<anonymous>.<anonymous> (Shop4NopFragment.kt:38)");
            }
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(shop4NopFragment.y().D(), null, null, null, interfaceC3901q, 0, 7);
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901q.G(shop4NopFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = shop4NopFragment.new b(null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
            Shop4NopUiState shop4NopUiStateA = A(interfaceC3928t5C);
            l0 shop4NopOnlineProductsUseCase = shop4NopFragment.y().getShop4NopOnlineProductsUseCase();
            C1851m0 c1851m0A = C1873r2.a(composeView);
            boolean zG2 = interfaceC3901q.G(c1851m0A);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new c(c1851m0A);
                interfaceC3901q.w(objE2);
            }
            z30.a aVar = (z30.a) objE2;
            m0 m0VarY = shop4NopFragment.y();
            boolean zG3 = interfaceC3901q.G(m0VarY);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new d(m0VarY);
                interfaceC3901q.w(objE3);
            }
            g40.g gVar = (g40.g) objE3;
            m0 m0VarY2 = shop4NopFragment.y();
            boolean zG4 = interfaceC3901q.G(m0VarY2);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new e(m0VarY2);
                interfaceC3901q.w(objE4);
            }
            l lVar = (l) gVar;
            z30.a aVar2 = (z30.a) ((g40.g) objE4);
            boolean zG5 = interfaceC3901q.G(composeView);
            Object objE5 = interfaceC3901q.E();
            if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new z30.a() { // from class: bd0.o
                    @Override // z30.a
                    public final Object invoke() {
                        return Shop4NopFragment.B(composeView);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            bd0.j0.s(shop4NopUiStateA, shop4NopOnlineProductsUseCase, lVar, aVar, aVar2, (z30.a) objE5, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-1050628305, true, new p() { // from class: bd0.n
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Shop4NopFragment.z(this.f10270a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Shop4NopFragmentArgs x() {
        return (Shop4NopFragmentArgs) this.args.getValue();
    }
}
