package nl.kruidvat.customer.app.ui.enrollment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.C1408o;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import d90.b;
import da0.j;
import f70.o0;
import fc0.x0;
import kotlin.C1424e;
import kotlin.C1851m0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.enrollment.PromoteClubFragment;
import pc0.z0;
import z30.p;

/* JADX INFO: compiled from: PromoteClubFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001f²\u0006\u000e\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/enrollment/PromoteClubFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Ll30/j0;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpc0/z0;", "b", "Ll30/m;", "y", "()Lpc0/z0;", "mainViewModel", "Lme0/b;", "c", "Lme0/b;", "binding", "d", "a", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PromoteClubFragment extends pa0.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f53227e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private me0.b binding;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.enrollment.PromoteClubFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PromoteClubFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lnl/kruidvat/customer/app/ui/enrollment/PromoteClubFragment$a;", "", "<init>", "()V", "Lda0/j;", "origin", "destination", "Landroid/os/Bundle;", "a", "(Lda0/j;Lda0/j;)Landroid/os/Bundle;", "", "ARGS_ORIGIN", "Ljava/lang/String;", "ARGS_DESTINATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, j jVar, j jVar2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                jVar = null;
            }
            if ((i11 & 2) != 0) {
                jVar2 = null;
            }
            return companion.a(jVar, jVar2);
        }

        public final Bundle a(j origin, j destination) {
            Bundle bundle = new Bundle();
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

    /* JADX INFO: compiled from: PromoteClubFragment.kt */
    @f(c = "nl.kruidvat.customer.app.ui.enrollment.PromoteClubFragment$onViewCreated$1$1$1", f = "PromoteClubFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53230a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return PromoteClubFragment.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53230a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            PromoteClubFragment.this.y().U();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53232a;

        public c(Fragment fragment) {
            this.f53232a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53232a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53237e;

        public d(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53233a = fragment;
            this.f53234b = aVar;
            this.f53235c = aVar2;
            this.f53236d = aVar3;
            this.f53237e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53233a;
            uj0.a aVar = this.f53234b;
            z30.a aVar2 = this.f53235c;
            z30.a aVar3 = this.f53236d;
            z30.a aVar4 = this.f53237e;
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

    public PromoteClubFragment() {
        super(0, 1, null);
        this.mainViewModel = n.a(q.NONE, new d(this, null, new c(this), null, null));
    }

    private static final User A(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(PromoteClubFragment promoteClubFragment, j jVar) {
        C1851m0 c1851m0A = androidx.navigation.fragment.a.a(promoteClubFragment);
        BecomeMemberFragment.Companion companion = BecomeMemberFragment.INSTANCE;
        if (jVar == null) {
            jVar = j.d.f23719a;
        }
        c1851m0A.K(nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(companion, jVar, null, 2, null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(j jVar, PromoteClubFragment promoteClubFragment) {
        if (jVar instanceof j.c) {
            androidx.navigation.fragment.a.a(promoteClubFragment).J(nl.kruidvat.voordeelkaart.R.id.cartFragment);
        } else if (jVar instanceof j.f) {
            androidx.navigation.fragment.a.a(promoteClubFragment).J(nl.kruidvat.voordeelkaart.R.id.homeFragment);
        } else {
            androidx.navigation.fragment.a.a(promoteClubFragment).V();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z0 y() {
        return (z0) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(final PromoteClubFragment promoteClubFragment, final j jVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1201481561, i11, -1, "nl.kruidvat.customer.app.ui.enrollment.PromoteClubFragment.onViewCreated.<anonymous> (PromoteClubFragment.kt:49)");
            }
            InterfaceC3928t5 interfaceC3928t5B = v8.a.b(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, null, null, interfaceC3901q, 48, 14);
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901q.G(promoteClubFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = promoteClubFragment.new b(null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
            User userA = A(interfaceC3928t5B);
            String firstName = userA != null ? userA.getFirstName() : null;
            boolean zG2 = interfaceC3901q.G(promoteClubFragment) | interfaceC3901q.X(jVar);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fc0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return PromoteClubFragment.B(this.f29716a, jVar);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar = (z30.a) objE2;
            boolean zX = interfaceC3901q.X(jVar) | interfaceC3901q.G(promoteClubFragment);
            Object objE3 = interfaceC3901q.E();
            if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: fc0.p0
                    @Override // z30.a
                    public final Object invoke() {
                        return PromoteClubFragment.C(jVar, promoteClubFragment);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            x0.d(firstName, aVar, (z30.a) objE3, interfaceC3901q, 0, 0);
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
        super.onCreateView(inflater, container, savedInstanceState);
        me0.b bVarC = me0.b.c(inflater, container, false);
        s.f(bVarC);
        this.binding = bVarC;
        ConstraintLayout root = bVarC.getRoot();
        s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        me0.b bVar = null;
        final j jVar = arguments != null ? (j) arguments.getParcelable("origin") : null;
        d80.a.f23479a.e(new b.NotMemberLoginPage(null, null, null, 7, null));
        me0.b bVar2 = this.binding;
        if (bVar2 == null) {
            s.y("binding");
        } else {
            bVar = bVar2;
        }
        ComposeView composableContainer = bVar.f49734b;
        s.h(composableContainer, "composableContainer");
        C1424e.e(composableContainer, h4.m.c(1201481561, true, new p() { // from class: fc0.n0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return PromoteClubFragment.z(this.f29711a, jVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
