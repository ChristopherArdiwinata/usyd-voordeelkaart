package nl.kruidvat.customer.app.ui.catalog;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import g40.g;
import id0.ProductListParams;
import ie0.CatalogState;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1873r2;
import kotlin.C1886v1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import nl.kruidvat.customer.app.ui.catalog.CatalogFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.plp.ProductListFragment;
import nl.kruidvat.customer.model.PLPType;
import pc0.z0;
import rb0.CatalogUiState;
import rb0.r;
import z30.l;

/* JADX INFO: compiled from: CatalogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u001b¨\u0006!²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/catalog/CatalogFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lrb0/r;", "b", "Ll30/m;", "E", "()Lrb0/r;", "viewModel", "Lpc0/z0;", "c", "C", "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/core/c;", "d", m20.a.f49006c, "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lrb0/q;", "state", "Lie0/e;", "catalogState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CatalogFragment extends pa0.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: compiled from: CatalogFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements z30.p<Integer, String, String> {
        a(Object obj) {
            super(2, obj, r.class, "getRoute", "getRoute(ILjava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ String invoke(Integer num, String str) {
            return m(num.intValue(), str);
        }

        public final String m(int i11, String p12) {
            s.i(p12, "p1");
            return ((r) this.receiver).F(i11, p12);
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53083a;

        public b(Fragment fragment) {
            this.f53083a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53083a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53087d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53088e;

        public c(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53084a = fragment;
            this.f53085b = aVar;
            this.f53086c = aVar2;
            this.f53087d = aVar3;
            this.f53088e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, rb0.r] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53084a;
            uj0.a aVar = this.f53085b;
            z30.a aVar2 = this.f53086c;
            z30.a aVar3 = this.f53087d;
            z30.a aVar4 = this.f53088e;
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
            return dk0.b.c(o0.c(r.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53089a;

        public d(Fragment fragment) {
            this.f53089a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53089a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53094e;

        public e(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53090a = fragment;
            this.f53091b = aVar;
            this.f53092c = aVar2;
            this.f53093d = aVar3;
            this.f53094e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53090a;
            uj0.a aVar = this.f53091b;
            z30.a aVar2 = this.f53092c;
            z30.a aVar3 = this.f53093d;
            z30.a aVar4 = this.f53094e;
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
            return dk0.b.c(o0.c(z0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53097c;

        public f(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53095a = componentCallbacks;
            this.f53096b = aVar;
            this.f53097c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53095a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f53096b, this.f53097c);
        }
    }

    public CatalogFragment() {
        super(0, 1, null);
        b bVar = new b(this);
        q qVar = q.NONE;
        this.viewModel = n.a(qVar, new c(this, null, bVar, null, null));
        this.mainViewModel = n.a(qVar, new e(this, null, new d(this), null, null));
        this.urlManager = n.a(q.SYNCHRONIZED, new f(this, null, null));
    }

    private final z0 C() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c D() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    private final r E() {
        return (r) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(final CatalogFragment catalogFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1331836053, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CatalogFragment.onCreateView.<anonymous>.<anonymous> (CatalogFragment.kt:40)");
            }
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(catalogFragment.E().G(), null, null, null, interfaceC3901q, 0, 7);
            InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(catalogFragment.E().E(), null, null, null, interfaceC3901q, 0, 7);
            CatalogUiState catalogUiStateG = G(interfaceC3928t5C);
            CatalogState catalogStateH = H(interfaceC3928t5C2);
            r rVarE = catalogFragment.E();
            boolean zG = interfaceC3901q.G(rVarE);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(rVarE);
                interfaceC3901q.w(objE);
            }
            z30.p pVar = (z30.p) ((g) objE);
            boolean zG2 = interfaceC3901q.G(catalogFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: rb0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return CatalogFragment.I(this.f65342a);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar = (z30.a) objE2;
            boolean zG3 = interfaceC3901q.G(composeView) | interfaceC3901q.G(catalogFragment);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new l() { // from class: rb0.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return CatalogFragment.J(composeView, catalogFragment, (NavigationCategoryHierarchy) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            l lVar = (l) objE3;
            boolean zG4 = interfaceC3901q.G(catalogFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new l() { // from class: rb0.d
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return CatalogFragment.K(this.f65353a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            l lVar2 = (l) objE4;
            boolean zG5 = interfaceC3901q.G(catalogFragment);
            Object objE5 = interfaceC3901q.E();
            if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new z30.a() { // from class: rb0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return CatalogFragment.L(this.f65359a);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.a aVar2 = (z30.a) objE5;
            boolean zG6 = interfaceC3901q.G(composeView);
            Object objE6 = interfaceC3901q.E();
            if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new z30.a() { // from class: rb0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return CatalogFragment.M(composeView);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.a aVar3 = (z30.a) objE6;
            boolean zG7 = interfaceC3901q.G(catalogFragment);
            Object objE7 = interfaceC3901q.E();
            if (zG7 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new z30.a() { // from class: rb0.g
                    @Override // z30.a
                    public final Object invoke() {
                        return CatalogFragment.N(this.f65384a);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            z30.a aVar4 = (z30.a) objE7;
            boolean zG8 = interfaceC3901q.G(catalogFragment);
            Object objE8 = interfaceC3901q.E();
            if (zG8 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                objE8 = new z30.a() { // from class: rb0.h
                    @Override // z30.a
                    public final Object invoke() {
                        return CatalogFragment.O(this.f65387a);
                    }
                };
                interfaceC3901q.w(objE8);
            }
            rb0.p.h(null, catalogUiStateG, catalogStateH, pVar, aVar, lVar, lVar2, aVar2, aVar3, aVar4, (z30.a) objE8, interfaceC3901q, 0, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final CatalogUiState G(InterfaceC3928t5<CatalogUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final CatalogState H(InterfaceC3928t5<CatalogState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(CatalogFragment catalogFragment) {
        u activity = catalogFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.C1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(ComposeView composeView, CatalogFragment catalogFragment, NavigationCategoryHierarchy category) {
        s.i(category, "category");
        if (category.getCategoryCode() != null) {
            C1873r2.a(composeView).L(nl.kruidvat.voordeelkaart.R.id.productListFragment, ProductListFragment.INSTANCE.a(new ProductListParams(PLPType.CATEGORY, category, null, null, null, null, false, false, null, 508, null)), C1434o.f(new C1886v1.a().d(true)).a());
        } else {
            nl.kruidvat.customer.app.core.c.y(catalogFragment.D(), catalogFragment.getActivity(), category.getUrl(), null, false, 12, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(CatalogFragment catalogFragment, String url) {
        s.i(url, "url");
        nl.kruidvat.customer.app.core.c.y(catalogFragment.D(), catalogFragment.getActivity(), url, null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(CatalogFragment catalogFragment) {
        u activity = catalogFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS, null, null, null, null, null, false, false, null, 510, null));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.wishlistFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(CatalogFragment catalogFragment) {
        catalogFragment.C().f0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(CatalogFragment catalogFragment) {
        u activity = catalogFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            MainTabActivity.p1(mainTabActivity, null, 1, null);
        }
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-1331836053, true, new z30.p() { // from class: rb0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return CatalogFragment.F(this.f65335a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
