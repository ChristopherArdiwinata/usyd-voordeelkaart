package nl.kruidvat.customer.app.ui.onboarding;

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
import dd0.p;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1886v1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import nl.kruidvat.customer.app.ui.main.LoginState;
import nl.kruidvat.customer.app.ui.onboarding.WelcomeFragment;
import pa0.d;
import pc0.z0;

/* JADX INFO: compiled from: WelcomeFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/onboarding/WelcomeFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Ll30/j0;", "onResume", "onStop", "onDestroy", "Lpc0/z0;", "b", "Ll30/m;", "x", "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/ui/main/a;", "loginState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class WelcomeFragment extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54631a;

        public a(Fragment fragment) {
            this.f54631a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54631a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54636e;

        public b(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54632a = fragment;
            this.f54633b = aVar;
            this.f54634c = aVar2;
            this.f54635d = aVar3;
            this.f54636e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54632a;
            uj0.a aVar = this.f54633b;
            z30.a aVar2 = this.f54634c;
            z30.a aVar3 = this.f54635d;
            z30.a aVar4 = this.f54636e;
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

    public WelcomeFragment() {
        super(0, 1, null);
        this.mainViewModel = n.a(q.NONE, new b(this, null, new a(this), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(WelcomeFragment welcomeFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(welcomeFragment), nl.kruidvat.voordeelkaart.R.id.registrationFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(WelcomeFragment welcomeFragment) {
        welcomeFragment.x().getLoginUseCase().v();
        C1434o.c(androidx.navigation.fragment.a.a(welcomeFragment), nl.kruidvat.voordeelkaart.R.id.homeFragment, null, C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.welcomeFragment, true, false, 4, null), false, 8, null);
        return j0.f45804a;
    }

    private final z0 x() {
        return (z0) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(final WelcomeFragment welcomeFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(580921235, i11, -1, "nl.kruidvat.customer.app.ui.onboarding.WelcomeFragment.onCreateView.<anonymous> (WelcomeFragment.kt:33)");
            }
            LoginState loginStateZ = z(v8.a.c(welcomeFragment.x().O(), null, null, null, interfaceC3901q, 0, 7));
            boolean zG = interfaceC3901q.G(welcomeFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: dd0.h
                    @Override // z30.a
                    public final Object invoke() {
                        return WelcomeFragment.A(this.f23962a);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            boolean zG2 = interfaceC3901q.G(welcomeFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: dd0.i
                    @Override // z30.a
                    public final Object invoke() {
                        return WelcomeFragment.B(this.f23963a);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            p.g(null, loginStateZ, false, aVar, (z30.a) objE2, interfaceC3901q, 0, 5);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final LoginState z(InterfaceC3928t5<LoginState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        d80.a.f23479a.e(new b.WelcomePage(null, null, null, 7, null));
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(580921235, true, new z30.p() { // from class: dd0.g
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return WelcomeFragment.y(this.f23961a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        x().c0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        x().U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        x().c0();
    }
}
