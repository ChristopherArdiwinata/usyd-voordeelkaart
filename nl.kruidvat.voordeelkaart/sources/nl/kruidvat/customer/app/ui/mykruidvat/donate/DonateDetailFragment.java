package nl.kruidvat.customer.app.ui.mykruidvat.donate;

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
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import kotlin.C1424e;
import kotlin.C1890x;
import kotlin.C3020f5;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.mykruidvat.donate.DonateDetailFragment;
import t2.x3;
import yc0.DonateDetailFragmentArgs;
import yc0.DonateUiState;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DonateDetailFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/donate/DonateDetailFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnl/kruidvat/customer/app/core/c;", "a", "Ll30/m;", "getUrlManager", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lyc0/e;", "b", "Le9/x;", "x", "()Lyc0/e;", "navArgs", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DonateDetailFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m urlManager = n.a(q.SYNCHRONIZED, new c(this, null, null));

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C1890x navArgs = new C1890x(o0.c(DonateDetailFragmentArgs.class), new d(this));

    /* JADX INFO: compiled from: DonateDetailFragment.kt */
    @f(c = "nl.kruidvat.customer.app.ui.mykruidvat.donate.DonateDetailFragment$onCreateView$1$1$1$1", f = "DonateDetailFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<f70.o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ yc0.n f54534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DonateDetailFragment f54535c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(yc0.n nVar, DonateDetailFragment donateDetailFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f54534b = nVar;
            this.f54535c = donateDetailFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f54534b, this.f54535c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54533a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f54534b.v(this.f54535c.x().getUrlLink());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54536a;

        public b(Fragment fragment) {
            this.f54536a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54536a;
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54539c;

        public c(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54537a = componentCallbacks;
            this.f54538b = aVar;
            this.f54539c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54537a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f54538b, this.f54539c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54540a;

        public d(Fragment fragment) {
            this.f54540a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f54540a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f54540a + " has null arguments");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(DonateDetailFragment donateDetailFragment) {
        androidx.navigation.fragment.a.a(donateDetailFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(yc0.n nVar, DonateDetailFragment donateDetailFragment, GandalfCMSParagraphComponent it) {
        String strQ;
        s.i(it, "it");
        String strY = nVar.y(it);
        if (strY != null && (strQ = nl.kruidvat.customer.app.core.c.INSTANCE.q(Uri.parse(strY))) != null) {
            u activity = donateDetailFragment.getActivity();
            MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
            if (mainTabActivity != null) {
                MainTabActivity.v1(mainTabActivity, strQ, false, false, 6, null);
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(final yc0.n nVar, final DonateDetailFragment donateDetailFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1995370381, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.donate.DonateDetailFragment.onCreateView.<anonymous>.<anonymous> (DonateDetailFragment.kt:37)");
            }
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(nVar.w(), null, null, null, interfaceC3901q, 0, 7);
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901q.G(nVar) | interfaceC3901q.G(donateDetailFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(nVar, donateDetailFragment, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
            if (((DonateUiState) interfaceC3928t5C.getValue()).getException() != null) {
                interfaceC3901q.Y(-1731373843);
                Throwable exception = ((DonateUiState) interfaceC3928t5C.getValue()).getException();
                String message = exception != null ? exception.getMessage() : null;
                boolean zG2 = interfaceC3901q.G(donateDetailFragment);
                Object objE2 = interfaceC3901q.E();
                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: yc0.b
                        @Override // z30.a
                        public final Object invoke() {
                            return DonateDetailFragment.z(this.f90426a);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                C3020f5.e(message, null, (z30.a) objE2, interfaceC3901q, 0, 2);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1731157246);
                o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
                DonateUiState donateUiState = (DonateUiState) interfaceC3928t5C.getValue();
                boolean zG3 = interfaceC3901q.G(donateDetailFragment);
                Object objE3 = interfaceC3901q.E();
                if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: yc0.c
                        @Override // z30.a
                        public final Object invoke() {
                            return DonateDetailFragment.A(this.f90427a);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                z30.a aVar = (z30.a) objE3;
                boolean zG4 = interfaceC3901q.G(nVar) | interfaceC3901q.G(donateDetailFragment);
                Object objE4 = interfaceC3901q.E();
                if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new l() { // from class: yc0.d
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return DonateDetailFragment.B(nVar, donateDetailFragment, (GandalfCMSParagraphComponent) obj);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                yc0.m.h(mVarF, donateUiState, aVar, (l) objE4, interfaceC3901q, 6, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(DonateDetailFragment donateDetailFragment) {
        androidx.navigation.fragment.a.a(donateDetailFragment).V();
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        ViewModelStore viewModelStore = new b(this).invoke().getViewModelStore();
        CreationExtras defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
        final yc0.n nVar = (yc0.n) dk0.b.c(o0.c(yc0.n.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(this), null, 4, null);
        C1424e.e(composeView, h4.m.c(-1995370381, true, new p() { // from class: yc0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return DonateDetailFragment.y(nVar, this, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DonateDetailFragmentArgs x() {
        return (DonateDetailFragmentArgs) this.navArgs.getValue();
    }
}
