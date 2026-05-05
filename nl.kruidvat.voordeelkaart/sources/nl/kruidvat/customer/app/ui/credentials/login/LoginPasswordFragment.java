package nl.kruidvat.customer.app.ui.credentials.login;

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
import da0.j;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1890x;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordFragment;
import nl.kruidvat.customer.app.ui.main.LoginState;
import pc0.z0;
import vb0.LoginPasswordFragmentArgs;
import vb0.d0;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: LoginPasswordFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/login/LoginPasswordFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lpc0/z0;", "b", "Ll30/m;", "A", "()Lpc0/z0;", "mainViewModel", "Lvb0/q;", "c", "Le9/x;", "z", "()Lvb0/q;", "args", "Lnl/kruidvat/customer/app/core/c;", "d", "B", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "e", "a", "Lnl/kruidvat/customer/app/ui/main/a;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LoginPasswordFragment extends pa0.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f53099f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoginPasswordFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/login/LoginPasswordFragment$a;", "", "<init>", "()V", "", "email", "Lda0/j;", "origin", "destination", "Landroid/os/Bundle;", "a", "(Ljava/lang/String;Lda0/j;Lda0/j;)Landroid/os/Bundle;", "ARGS_EMAIL", "Ljava/lang/String;", "ARGS_ORIGIN", "ARGS_DESTINATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, String str, j jVar, j jVar2, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                jVar = null;
            }
            if ((i11 & 4) != 0) {
                jVar2 = null;
            }
            return companion.a(str, jVar, jVar2);
        }

        public final Bundle a(String email, j origin, j destination) {
            s.i(email, "email");
            Bundle bundle = new Bundle();
            bundle.putString("email", email);
            if (origin != null) {
                bundle.putParcelable("origin", origin);
            }
            if (destination != null) {
                bundle.putParcelable("destination", destination);
            }
            return bundle;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53103a;

        public b(Fragment fragment) {
            this.f53103a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53103a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f53107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f53108e;

        public c(Fragment fragment, uj0.a aVar, a aVar2, a aVar3, a aVar4) {
            this.f53104a = fragment;
            this.f53105b = aVar;
            this.f53106c = aVar2;
            this.f53107d = aVar3;
            this.f53108e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53104a;
            uj0.a aVar = this.f53105b;
            a aVar2 = this.f53106c;
            a aVar3 = this.f53107d;
            a aVar4 = this.f53108e;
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
    public static final class d implements a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53111c;

        public d(ComponentCallbacks componentCallbacks, uj0.a aVar, a aVar2) {
            this.f53109a = componentCallbacks;
            this.f53110b = aVar;
            this.f53111c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53109a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f53110b, this.f53111c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53112a;

        public e(Fragment fragment) {
            this.f53112a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f53112a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f53112a + " has null arguments");
        }
    }

    public LoginPasswordFragment() {
        super(0, 1, null);
        this.mainViewModel = n.a(q.NONE, new c(this, null, new b(this), null, null));
        this.args = new C1890x(o0.c(LoginPasswordFragmentArgs.class), new e(this));
        this.urlManager = n.a(q.SYNCHRONIZED, new d(this, null, null));
    }

    private final z0 A() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c B() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(final LoginPasswordFragment loginPasswordFragment, final j jVar, final j jVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1036968023, i11, -1, "nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordFragment.onCreateView.<anonymous>.<anonymous> (LoginPasswordFragment.kt:41)");
            }
            LoginState loginStateD = D(v8.a.c(loginPasswordFragment.A().O(), null, null, null, interfaceC3901q, 0, 7));
            boolean z11 = jVar instanceof j.c;
            boolean zG = interfaceC3901q.G(loginPasswordFragment) | interfaceC3901q.X(jVar) | interfaceC3901q.X(jVar2);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: vb0.m
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return LoginPasswordFragment.E(this.f80462a, jVar, jVar2, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            l lVar = (l) objE;
            boolean zG2 = interfaceC3901q.G(loginPasswordFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a() { // from class: vb0.n
                    @Override // z30.a
                    public final Object invoke() {
                        return LoginPasswordFragment.F(this.f80465a);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            a aVar = (a) objE2;
            boolean zG3 = interfaceC3901q.G(loginPasswordFragment);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new a() { // from class: vb0.o
                    @Override // z30.a
                    public final Object invoke() {
                        return LoginPasswordFragment.G(this.f80466a);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            a aVar2 = (a) objE3;
            boolean zG4 = interfaceC3901q.G(loginPasswordFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new a() { // from class: vb0.p
                    @Override // z30.a
                    public final Object invoke() {
                        return LoginPasswordFragment.H(this.f80467a);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            d0.m(loginStateD, z11, lVar, aVar, aVar2, (a) objE4, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final LoginState D(InterfaceC3928t5<LoginState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(LoginPasswordFragment loginPasswordFragment, j jVar, j jVar2, String password) {
        s.i(password, "password");
        nl.kruidvat.customer.app.ui.main.b loginUseCase = loginPasswordFragment.A().getLoginUseCase();
        String email = loginPasswordFragment.z().getEmail();
        j jVar3 = jVar == null ? j.C0331j.f23731a : jVar;
        if (jVar2 == null) {
            j.f fVar = j.f.f23723a;
            if (jVar != null) {
                fVar = null;
            }
            jVar2 = fVar;
        }
        loginUseCase.m(email, password, true, jVar3, jVar2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(LoginPasswordFragment loginPasswordFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(loginPasswordFragment), nl.kruidvat.voordeelkaart.R.id.resetPasswordFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(LoginPasswordFragment loginPasswordFragment) {
        androidx.navigation.fragment.a.a(loginPasswordFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(LoginPasswordFragment loginPasswordFragment) {
        loginPasswordFragment.B().C(loginPasswordFragment.getActivity());
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final LoginPasswordFragmentArgs z() {
        return (LoginPasswordFragmentArgs) this.args.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Bundle arguments = getArguments();
        final j jVar = arguments != null ? (j) arguments.getParcelable("origin") : null;
        Bundle arguments2 = getArguments();
        final j jVar2 = arguments2 != null ? (j) arguments2.getParcelable("destination") : null;
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-1036968023, true, new p() { // from class: vb0.l
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return LoginPasswordFragment.C(this.f80459a, jVar, jVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
