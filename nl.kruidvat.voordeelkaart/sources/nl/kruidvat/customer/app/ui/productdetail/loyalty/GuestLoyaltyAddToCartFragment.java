package nl.kruidvat.customer.app.ui.productdetail.loyalty;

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
import d90.b;
import da0.j;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1886v1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import nl.kruidvat.customer.app.ui.productdetail.loyalty.GuestLoyaltyAddToCartFragment;
import pa0.d;
import pc0.z0;
import sd0.j;
import z30.p;

/* JADX INFO: compiled from: GuestLoyaltyAddToCartFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lnl/kruidvat/customer/app/ui/productdetail/loyalty/GuestLoyaltyAddToCartFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lpc0/z0;", "b", "Ll30/m;", "x", "()Lpc0/z0;", "mainViewModel", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GuestLoyaltyAddToCartFragment extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54706a;

        public a(Fragment fragment) {
            this.f54706a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54706a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54711e;

        public b(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54707a = fragment;
            this.f54708b = aVar;
            this.f54709c = aVar2;
            this.f54710d = aVar3;
            this.f54711e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54707a;
            uj0.a aVar = this.f54708b;
            z30.a aVar2 = this.f54709c;
            z30.a aVar3 = this.f54710d;
            z30.a aVar4 = this.f54711e;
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

    public GuestLoyaltyAddToCartFragment() {
        super(0, 1, null);
        this.mainViewModel = n.a(q.NONE, new b(this, null, new a(this), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(GuestLoyaltyAddToCartFragment guestLoyaltyAddToCartFragment) {
        androidx.navigation.fragment.a.a(guestLoyaltyAddToCartFragment).V();
        return j0.f45804a;
    }

    private final z0 x() {
        return (z0) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(final GuestLoyaltyAddToCartFragment guestLoyaltyAddToCartFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1707262990, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.loyalty.GuestLoyaltyAddToCartFragment.onCreateView.<anonymous> (GuestLoyaltyAddToCartFragment.kt:35)");
            }
            boolean zG = interfaceC3901q.G(guestLoyaltyAddToCartFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: sd0.d
                    @Override // z30.a
                    public final Object invoke() {
                        return GuestLoyaltyAddToCartFragment.z(this.f68894a);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            boolean zG2 = interfaceC3901q.G(guestLoyaltyAddToCartFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: sd0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return GuestLoyaltyAddToCartFragment.A(this.f68895a);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            j.e(null, aVar, (z30.a) objE2, interfaceC3901q, 0, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(GuestLoyaltyAddToCartFragment guestLoyaltyAddToCartFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(guestLoyaltyAddToCartFragment), nl.kruidvat.voordeelkaart.R.id.registrationFragment, RegistrationFragment.Companion.b(RegistrationFragment.INSTANCE, j.i.f23729a, null, 2, null), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.guestLoyaltyAddToCartFragment, true, false, 4, null), false, 8, null);
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        x().U();
        d80.a.f23479a.e(new b.WelcomePage(null, null, null, 7, null));
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(1707262990, true, new p() { // from class: sd0.c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return GuestLoyaltyAddToCartFragment.y(this.f68893a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
