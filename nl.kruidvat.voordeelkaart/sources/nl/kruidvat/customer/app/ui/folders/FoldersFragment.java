package nl.kruidvat.customer.app.ui.folders;

import ae0.ProductListerTaxonomyUiState;
import ae0.n1;
import ae0.w;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsTab;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBannerCarouselComponent;
import g9.t;
import java.util.List;
import jc0.FolderDetailUiState;
import jc0.FoldersFragmentArgs;
import jc0.FoldersState;
import jc0.b1;
import jc0.y0;
import kotlin.AbstractC1837i2;
import kotlin.C1424e;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1890x;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.g9;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.folders.FoldersFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.utils.ConnectionUiState;
import o4.m;
import pc0.z0;
import t2.x3;
import z30.l;
import z30.p;
import z30.r;
import zd0.v0;

/* JADX INFO: compiled from: FoldersFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006)²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u00020$8\nX\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u00020$8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/folders/FoldersFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lpc0/z0;", "a", "Ll30/m;", "T", "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/core/c;", "b", "U", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Ljc0/j0;", "c", "Le9/x;", m20.a.f49005b, "()Ljc0/j0;", "args", "", "uiState", "Lnl/kruidvat/customer/utils/m;", "connectionState", "", "showInStoreOnlyDialog", "Ljc0/m;", "detailUiState", "details", "Lae0/v;", "taxonomyUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FoldersFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel = n.a(q.NONE, new d(this, null, new c(this), null, null));

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m urlManager = n.a(q.SYNCHRONIZED, new e(this, null, null));

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1890x args = new C1890x(o0.c(FoldersFragmentArgs.class), new f(this));

    /* JADX INFO: compiled from: FoldersFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersFragment$onCreateView$1$1$1$1$1", f = "FoldersFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<f70.o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f53243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<FolderDetailUiState> f53244c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C1876s1 c1876s1, InterfaceC3928t5<FolderDetailUiState> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53243b = c1876s1;
            this.f53244c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53243b, this.f53244c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53242a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (FoldersFragment.b0(this.f53244c).getDetailComponent() != null) {
                C1851m0.T(this.f53243b, "BANNER_GRID_VIEW", null, null, 6, null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FoldersFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersFragment$onCreateView$1$1$3$1", f = "FoldersFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<f70.o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f53246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0<String> f53247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<ConnectionUiState> f53248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<ProductListerTaxonomyUiState> f53249e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(w wVar, n0<String> n0Var, InterfaceC3928t5<ConnectionUiState> interfaceC3928t5, InterfaceC3928t5<ProductListerTaxonomyUiState> interfaceC3928t52, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53246b = wVar;
            this.f53247c = n0Var;
            this.f53248d = interfaceC3928t5;
            this.f53249e = interfaceC3928t52;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53246b, this.f53247c, this.f53248d, this.f53249e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List<CategoriesPromotionsTab> listI;
            q30.b.f();
            if (this.f53245a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (s.e(FoldersFragment.W(this.f53248d).getConnectionState(), "CONNECTED") && ((listI = FoldersFragment.i0(this.f53249e).i()) == null || listI.isEmpty())) {
                this.f53246b.E(this.f53247c.f45123a);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53250a;

        public c(Fragment fragment) {
            this.f53250a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53250a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53255e;

        public d(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53251a = fragment;
            this.f53252b = aVar;
            this.f53253c = aVar2;
            this.f53254d = aVar3;
            this.f53255e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53251a;
            uj0.a aVar = this.f53252b;
            z30.a aVar2 = this.f53253c;
            z30.a aVar3 = this.f53254d;
            z30.a aVar4 = this.f53255e;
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
    public static final class e implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53258c;

        public e(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53256a = componentCallbacks;
            this.f53257b = aVar;
            this.f53258c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53256a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f53257b, this.f53258c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53259a;

        public f(Fragment fragment) {
            this.f53259a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f53259a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f53259a + " has null arguments");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FoldersFragmentArgs S() {
        return (FoldersFragmentArgs) this.args.getValue();
    }

    private final z0 T() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c U() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(final boolean z11, final FoldersFragment foldersFragment, final String str, final n0 n0Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-980314341, i11, -1, "nl.kruidvat.customer.app.ui.folders.FoldersFragment.onCreateView.<anonymous> (FoldersFragment.kt:71)");
            }
            interfaceC3901q.Y(-1614864554);
            g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
            if (g1VarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            d1 d1VarB = dk0.b.b(o0.c(b1.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
            interfaceC3901q.R();
            final b1 b1Var = (b1) d1VarB;
            v8.a.b(b1Var.B(), new FoldersState(false, 1, null), null, null, null, interfaceC3901q, 0, 14);
            interfaceC3901q.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901q, 0);
            interfaceC3901q.Y(-1633490746);
            boolean zX = interfaceC3901q.X(null) | interfaceC3901q.X(aVarI);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, o0.c(nl.kruidvat.customer.utils.n.class), null, null, 4, null);
                interfaceC3901q.w(objE);
            }
            interfaceC3901q.R();
            interfaceC3901q.R();
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(((nl.kruidvat.customer.utils.n) objE).d(), null, null, null, interfaceC3901q, 0, 7);
            final C1876s1 c1876s1B = t.b(new AbstractC1837i2[0], interfaceC3901q, 0);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            g9.f(c1876s1B, z11 ? "TAXONOMY" : "FOLDERS", x3.f(o4.m.INSTANCE, 0.0f, 1, null), null, null, null, null, null, null, new l() { // from class: jc0.y
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return FoldersFragment.Z(b1Var, c1876s1B, foldersFragment, str, n0Var, z11, interfaceC3928t5C, interfaceC3848i2, (C1864p1) obj);
                }
            }, interfaceC3901q, 384, 504);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConnectionUiState W(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean X(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void Y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(final b1 b1Var, final C1876s1 c1876s1, final FoldersFragment foldersFragment, final String str, final n0 n0Var, final boolean z11, final InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i2, C1864p1 KVNavHost) {
        s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, "FOLDERS", null, null, null, null, null, null, null, h4.m.c(-389317619, true, new r() { // from class: jc0.b0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return FoldersFragment.a0(b1Var, c1876s1, foldersFragment, str, n0Var, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "BANNER_GRID_VIEW", null, null, null, null, null, null, null, h4.m.c(1154490102, true, new r() { // from class: jc0.c0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return FoldersFragment.e0(b1Var, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "TAXONOMY", null, null, null, null, null, null, null, h4.m.c(186529173, true, new r() { // from class: jc0.d0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return FoldersFragment.h0(z11, foldersFragment, c1876s1, interfaceC3928t5, n0Var, interfaceC3848i2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "STORE_FINDER", null, null, null, null, null, null, null, h4.m.c(-781431756, true, new r() { // from class: jc0.e0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return FoldersFragment.u0(c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(final b1 b1Var, final C1876s1 c1876s1, final FoldersFragment foldersFragment, final String str, final n0 n0Var, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-389317619, i11, -1, "nl.kruidvat.customer.app.ui.folders.FoldersFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (FoldersFragment.kt:93)");
        }
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(b1Var.y(), null, null, null, interfaceC3901q, 0, 7);
        GandalfComponent detailComponent = b0(interfaceC3928t5C).getDetailComponent();
        boolean zX = interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(c1876s1, interfaceC3928t5C, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(detailComponent, (p) objE, interfaceC3901q, 0);
        u activity = foldersFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        C1851m0 c1851m0A = androidx.navigation.fragment.a.a(foldersFragment);
        z0 z0VarT = foldersFragment.T();
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        l lVar = new l() { // from class: jc0.i0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return FoldersFragment.c0(str, n0Var, c1876s1, foldersFragment, (String) obj);
            }
        };
        boolean zG = interfaceC3901q.G(b1Var);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new l() { // from class: jc0.o
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return FoldersFragment.d0(b1Var, (GandalfComponent) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        y0.o(mVarF, mainTabActivity, c1851m0A, b1Var, z0VarT, lVar, (l) objE2, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FolderDetailUiState b0(InterfaceC3928t5<FolderDetailUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 c0(String str, n0 n0Var, C1876s1 c1876s1, FoldersFragment foldersFragment, String url) {
        s.i(url, "url");
        if (x60.r.b0(url, str, false, 2, null)) {
            if (n0Var.f45123a == 0) {
                String lastPathSegment = Uri.parse(url).getLastPathSegment();
                T t11 = lastPathSegment;
                if (lastPathSegment == null) {
                    t11 = "";
                }
                n0Var.f45123a = t11;
            }
            C1851m0.T(c1876s1, "TAXONOMY", null, null, 6, null);
        } else {
            nl.kruidvat.customer.app.core.c.y(foldersFragment.U(), foldersFragment.getActivity(), url, null, false, 12, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(b1 b1Var, GandalfComponent component) {
        s.i(component, "component");
        b1Var.C(component);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(final b1 b1Var, final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1154490102, i11, -1, "nl.kruidvat.customer.app.ui.folders.FoldersFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (FoldersFragment.kt:131)");
        }
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(b1Var.y(), null, null, null, interfaceC3901q, 0, 7);
        m.Companion companion = o4.m.INSTANCE;
        GandalfComponent detailComponent = f0(interfaceC3928t5C).getDetailComponent();
        GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent = detailComponent instanceof GandalfExtendedBannerCarouselComponent ? (GandalfExtendedBannerCarouselComponent) detailComponent : null;
        boolean zG = interfaceC3901q.G(b1Var) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: jc0.f0
                @Override // z30.a
                public final Object invoke() {
                    return FoldersFragment.g0(b1Var, c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        jc0.l.i(companion, gandalfExtendedBannerCarouselComponent, (z30.a) objE, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    private static final FolderDetailUiState f0(InterfaceC3928t5<FolderDetailUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(b1 b1Var, C1876s1 c1876s1) {
        b1Var.v();
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h0(final boolean z11, final FoldersFragment foldersFragment, final C1876s1 c1876s1, InterfaceC3928t5 interfaceC3928t5, n0 n0Var, final InterfaceC3848i2 interfaceC3848i2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(186529173, i11, -1, "nl.kruidvat.customer.app.ui.folders.FoldersFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (FoldersFragment.kt:144)");
        }
        interfaceC3901q.Y(-1614864554);
        g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
        if (g1VarC == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        d1 d1VarB = dk0.b.b(o0.c(w.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
        interfaceC3901q.R();
        final w wVar = (w) d1VarB;
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(wVar.H(), null, null, null, interfaceC3901q, 0, 7);
        C3833g1.f(W(interfaceC3928t5), new b(wVar, n0Var, interfaceC3928t5, interfaceC3928t5C, null), interfaceC3901q, 0);
        m.Companion companion = o4.m.INSTANCE;
        ProductListerTaxonomyUiState productListerTaxonomyUiStateI0 = i0(interfaceC3928t5C);
        boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.G(foldersFragment) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: jc0.p
                @Override // z30.a
                public final Object invoke() {
                    return FoldersFragment.j0(z11, foldersFragment, c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar = (z30.a) objE;
        boolean zG = interfaceC3901q.G(wVar);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new p() { // from class: jc0.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return FoldersFragment.k0(wVar, (String) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3901q.w(objE2);
        }
        p pVar = (p) objE2;
        boolean zG2 = interfaceC3901q.G(foldersFragment);
        Object objE3 = interfaceC3901q.E();
        if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new p() { // from class: jc0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return FoldersFragment.l0(this.f41802a, interfaceC3848i2, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            };
            interfaceC3901q.w(objE3);
        }
        p pVar2 = (p) objE3;
        boolean zG3 = interfaceC3901q.G(wVar);
        Object objE4 = interfaceC3901q.E();
        if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new l() { // from class: jc0.s
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return FoldersFragment.m0(wVar, (String) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        l lVar = (l) objE4;
        boolean zG4 = interfaceC3901q.G(wVar);
        Object objE5 = interfaceC3901q.E();
        if (zG4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new z30.a() { // from class: jc0.t
                @Override // z30.a
                public final Object invoke() {
                    return FoldersFragment.n0(wVar);
                }
            };
            interfaceC3901q.w(objE5);
        }
        z30.a aVar2 = (z30.a) objE5;
        boolean zG5 = interfaceC3901q.G(wVar);
        Object objE6 = interfaceC3901q.E();
        if (zG5 || objE6 == InterfaceC3901q.INSTANCE.a()) {
            objE6 = new z30.t() { // from class: jc0.u
                @Override // z30.t
                public final Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    return FoldersFragment.o0(wVar, (String) obj, (String) obj2, ((Integer) obj3).intValue(), (String) obj4, (String) obj5, (d80.b) obj6);
                }
            };
            interfaceC3901q.w(objE6);
        }
        z30.t tVar = (z30.t) objE6;
        boolean zG6 = interfaceC3901q.G(wVar);
        Object objE7 = interfaceC3901q.E();
        if (zG6 || objE7 == InterfaceC3901q.INSTANCE.a()) {
            objE7 = new z30.a() { // from class: jc0.v
                @Override // z30.a
                public final Object invoke() {
                    return FoldersFragment.p0(wVar);
                }
            };
            interfaceC3901q.w(objE7);
        }
        n1.C(companion, productListerTaxonomyUiStateI0, aVar, pVar, pVar2, lVar, aVar2, tVar, (z30.a) objE7, interfaceC3901q, 6, 0);
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (X(interfaceC3848i2)) {
            interfaceC3901q2.Y(-793687324);
            long jC = ce0.a.c();
            Object objE8 = interfaceC3901q2.E();
            if (objE8 == InterfaceC3901q.INSTANCE.a()) {
                objE8 = new z30.a() { // from class: jc0.w
                    @Override // z30.a
                    public final Object invoke() {
                        return FoldersFragment.q0(interfaceC3848i2);
                    }
                };
                interfaceC3901q2.w(objE8);
            }
            a9.p(null, null, null, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE8, null, null, null, null, h4.m.e(1115362914, true, new r() { // from class: jc0.x
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return FoldersFragment.r0(c1876s1, interfaceC3848i2, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q, 24576, 196608, 6, 1015791);
            interfaceC3901q2 = interfaceC3901q;
        } else {
            interfaceC3901q2.Y(-802998515);
        }
        interfaceC3901q2.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductListerTaxonomyUiState i0(InterfaceC3928t5<ProductListerTaxonomyUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(boolean z11, FoldersFragment foldersFragment, C1876s1 c1876s1) {
        if (z11) {
            C1851m0 c1851m0A = androidx.navigation.fragment.a.a(foldersFragment);
            C1840j1 c1840j1U = c1851m0A.u();
            if (c1840j1U != null) {
                int iN = c1840j1U.n();
                c1851m0A.W(iN, true);
                c1851m0A.K(iN, j7.c.a());
            }
        } else {
            c1876s1.V();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(w wVar, String tab, int i11) {
        s.i(tab, "tab");
        wVar.D(tab, i11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(FoldersFragment foldersFragment, InterfaceC3848i2 interfaceC3848i2, boolean z11, String url) {
        s.i(url, "url");
        if (z11) {
            Y(interfaceC3848i2, true);
        } else {
            nl.kruidvat.customer.app.core.c.y(foldersFragment.U(), foldersFragment.getActivity(), url, null, false, 12, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m0(w wVar, String it) {
        s.i(it, "it");
        wVar.F(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(w wVar) {
        wVar.A();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(w wVar, String str, String str2, int i11, String creativeSlotPrefix, String str3, d80.b trackingType) {
        s.i(creativeSlotPrefix, "creativeSlotPrefix");
        s.i(trackingType, "trackingType");
        wVar.J(str, str2, i11, creativeSlotPrefix, str3, trackingType);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(w wVar) {
        wVar.I();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(InterfaceC3848i2 interfaceC3848i2) {
        Y(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(final C1876s1 c1876s1, final InterfaceC3848i2 interfaceC3848i2, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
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
                C3804c0.q(1115362914, i12, -1, "nl.kruidvat.customer.app.ui.folders.FoldersFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FoldersFragment.kt:214)");
            }
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z11 = i13 == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: jc0.z
                    @Override // z30.a
                    public final Object invoke() {
                        return FoldersFragment.s0(aVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean zG = interfaceC3901q.G(c1876s1) | (i13 == 32);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: jc0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return FoldersFragment.t0(aVar, c1876s1, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            jc0.d1.b(mVarH, aVar2, (z30.a) objE2, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        if (aVar != null) {
        }
        Y(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(z30.a aVar, C1876s1 c1876s1, InterfaceC3848i2 interfaceC3848i2) {
        if (aVar != null) {
        }
        Y(interfaceC3848i2, false);
        C1851m0.T(c1876s1, "STORE_FINDER", null, null, 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u0(final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-781431756, i11, -1, "nl.kruidvat.customer.app.ui.folders.FoldersFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (FoldersFragment.kt:231)");
        }
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: jc0.g0
                @Override // z30.a
                public final Object invoke() {
                    return FoldersFragment.v0(c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.a aVar = (z30.a) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: jc0.h0
                @Override // z30.a
                public final Object invoke() {
                    return FoldersFragment.w0();
                }
            };
            interfaceC3901q.w(objE2);
        }
        v0.d0(mVarF, null, true, aVar, (z30.a) objE2, interfaceC3901q, 25014, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v0(C1876s1 c1876s1) {
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w0() {
        return j0.f45804a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        final String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.PromoTaxonomyPath);
        if (strD == null) {
            strD = "";
        }
        final boolean openPtlp = S().getOpenPtlp();
        final n0 n0Var = new n0();
        n0Var.f45123a = S().getSelectedTab();
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(-980314341, true, new p() { // from class: jc0.n
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return FoldersFragment.V(openPtlp, this, strD, n0Var, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
