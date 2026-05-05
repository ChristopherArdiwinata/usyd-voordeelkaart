package nl.kruidvat.customer.app.ui.cart;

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
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import da0.j;
import he0.WishListUiState;
import ib0.KVOnlineOrderEntryUiModel;
import id0.ProductListParams;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1873r2;
import kotlin.C1886v1;
import kotlin.C1890x;
import kotlin.C3886n5;
import kotlin.CartFragmentArgs;
import kotlin.InterfaceC3848i2;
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
import nl.kruidvat.customer.app.ui.cart.CartFragment;
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import pc0.z0;
import wd0.j;

/* JADX INFO: compiled from: CartFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006,²\u0006\u0010\u0010)\u001a\u0004\u0018\u00010(8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/cart/CartFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lhe0/o0;", "a", "Ll30/m;", "T", "()Lhe0/o0;", "wishListViewModel", "Lpc0/z0;", "b", "R", "()Lpc0/z0;", "mainViewModel", "Lwd0/j;", "c", "Q", "()Lwd0/j;", "barcodeScanViewModel", "Lnl/kruidvat/customer/app/core/c;", "d", m20.a.f49005b, "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lfb0/b0;", "e", "Le9/x;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Lfb0/b0;", "args", "Lid0/r0;", "plpParams", "Lhe0/c;", "wishListUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CartFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m wishListViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m barcodeScanViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: compiled from: CartFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements z30.a<j0> {
        a(Object obj) {
            super(0, obj, z0.class, "showBottomNav", "showBottomNav()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((z0) this.receiver).c0();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53039a;

        public b(Fragment fragment) {
            this.f53039a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53039a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53044e;

        public c(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53040a = fragment;
            this.f53041b = aVar;
            this.f53042c = aVar2;
            this.f53043d = aVar3;
            this.f53044e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53040a;
            uj0.a aVar = this.f53041b;
            z30.a aVar2 = this.f53042c;
            z30.a aVar3 = this.f53043d;
            z30.a aVar4 = this.f53044e;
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

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53045a;

        public d(Fragment fragment) {
            this.f53045a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53045a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53050e;

        public e(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53046a = fragment;
            this.f53047b = aVar;
            this.f53048c = aVar2;
            this.f53049d = aVar3;
            this.f53050e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, wd0.j] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53046a;
            uj0.a aVar = this.f53047b;
            z30.a aVar2 = this.f53048c;
            z30.a aVar3 = this.f53049d;
            z30.a aVar4 = this.f53050e;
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
            return dk0.b.c(o0.c(j.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53053c;

        public f(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53051a = componentCallbacks;
            this.f53052b = aVar;
            this.f53053c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53051a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f53052b, this.f53053c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53054a;

        public g(Fragment fragment) {
            this.f53054a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f53054a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f53054a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53055a;

        public h(Fragment fragment) {
            this.f53055a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53055a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<he0.o0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53060e;

        public i(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53056a = fragment;
            this.f53057b = aVar;
            this.f53058c = aVar2;
            this.f53059d = aVar3;
            this.f53060e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, he0.o0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final he0.o0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53056a;
            uj0.a aVar = this.f53057b;
            z30.a aVar2 = this.f53058c;
            z30.a aVar3 = this.f53059d;
            z30.a aVar4 = this.f53060e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(he0.o0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public CartFragment() {
        h hVar = new h(this);
        q qVar = q.NONE;
        this.wishListViewModel = n.a(qVar, new i(this, null, hVar, null, null));
        this.mainViewModel = n.a(qVar, new c(this, null, new b(this), null, null));
        this.barcodeScanViewModel = n.a(qVar, new e(this, null, new d(this), null, null));
        this.urlManager = n.a(q.SYNCHRONIZED, new f(this, null, null));
        this.args = new C1890x(o0.c(CartFragmentArgs.class), new g(this));
    }

    private final j Q() {
        return (j) this.barcodeScanViewModel.getValue();
    }

    private final z0 R() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c S() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    private final he0.o0 T() {
        return (he0.o0) this.wishListViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 U(final nl.kruidvat.customer.app.ui.cart.CartFragment r31, final androidx.compose.ui.platform.ComposeView r32, java.lang.String r33, kotlin.InterfaceC3901q r34, int r35) {
        /*
            Method dump skipped, instruction units count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.cart.CartFragment.U(nl.kruidvat.customer.app.ui.cart.CartFragment, androidx.compose.ui.platform.ComposeView, java.lang.String, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3848i2 V() {
        return C3886n5.e(null, null, 2, null);
    }

    private static final ProductListParams W(InterfaceC3848i2<ProductListParams> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(ComposeView composeView) {
        C1873r2.a(composeView).K(nl.kruidvat.voordeelkaart.R.id.registrationFragment, RegistrationFragment.Companion.b(RegistrationFragment.INSTANCE, j.c.f23717a, null, 2, null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(CartFragment cartFragment) {
        cartFragment.R().U();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(CartFragment cartFragment, ComposeView composeView) {
        cartFragment.R().c0();
        C1873r2.a(composeView).L(nl.kruidvat.voordeelkaart.R.id.homeFragment, j7.c.a(), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.cartFragment, true, false, 4, null).a());
        u activity = cartFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.l1(true);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(CartFragment cartFragment) {
        u activity = cartFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.m1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(CartFragment cartFragment) {
        u activity = cartFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.C1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(CartFragment cartFragment) {
        cartFragment.R().f0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(CartFragment cartFragment) {
        u activity = cartFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            MainTabActivity.p1(mainTabActivity, null, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(CartFragment cartFragment, String it) {
        s.i(it, "it");
        u activity = cartFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.D1(it);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(CartFragment cartFragment, String it) {
        s.i(it, "it");
        nl.kruidvat.customer.app.core.c.y(cartFragment.S(), cartFragment.getActivity(), it, null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(CartFragment cartFragment) {
        cartFragment.Q().H();
        return j0.f45804a;
    }

    private static final void h0(InterfaceC3848i2<ProductListParams> interfaceC3848i2, ProductListParams productListParams) {
        interfaceC3848i2.setValue(productListParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(CartFragment cartFragment) {
        cartFragment.R().f0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.wishlistFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(CartFragment cartFragment) {
        u activity = cartFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS, null, null, null, null, null, false, false, null, 510, null));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(InterfaceC3848i2 interfaceC3848i2) {
        h0(interfaceC3848i2, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m0(CartFragment cartFragment) {
        cartFragment.R().d0(false);
        return j0.f45804a;
    }

    private static final WishListUiState n0(InterfaceC3928t5<WishListUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(ComposeView composeView, CartFragment cartFragment, User user, KVOnlineOrderEntryUiModel entry) {
        s.i(entry, "entry");
        if (user == null) {
            C1873r2.a(composeView).L(nl.kruidvat.voordeelkaart.R.id.registrationFragment, j7.c.a(), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.cartFragment, true, false, 4, null).a());
        } else {
            cartFragment.T().L(entry);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(ComposeView composeView) {
        C1873r2.a(composeView).L(nl.kruidvat.voordeelkaart.R.id.orderConfirmationFragment, j7.c.a(), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.homeFragment, false, false, 4, null).a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(CartFragment cartFragment, InterfaceC3848i2 interfaceC3848i2, String it) {
        s.i(it, "it");
        ProductListParams productListParamsQ = cartFragment.S().q(Uri.parse(it));
        if (productListParamsQ != null) {
            h0(interfaceC3848i2, productListParamsQ);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(CartFragment cartFragment) {
        cartFragment.S().C(cartFragment.getActivity());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(CartFragment cartFragment) {
        cartFragment.S().D(cartFragment.getActivity());
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CartFragmentArgs P() {
        return (CartFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        final String addToCartUrl = P().getAddToCartUrl();
        if (addToCartUrl == null) {
            addToCartUrl = "";
        }
        C1424e.e(composeView, h4.m.c(-1032598714, true, new z30.p() { // from class: fb0.f
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return CartFragment.U(this.f28989a, composeView, addToCartUrl, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
