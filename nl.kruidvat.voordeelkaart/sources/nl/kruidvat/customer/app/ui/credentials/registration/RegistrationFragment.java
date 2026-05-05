package nl.kruidvat.customer.app.ui.credentials.registration;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.C1408o;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import da0.j;
import f70.o0;
import kc0.a1;
import kc0.d1;
import kotlin.C1424e;
import kotlin.C1890x;
import kotlin.C2220l;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.credentials.login.LoginPasswordFragment;
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import o4.e;
import o4.k;
import o4.m;
import pc0.z0;
import t2.f0;
import t2.x3;
import t2.y;
import wb0.RegistrationFragmentArgs;
import wb0.RegistrationUiState;
import wb0.l;
import wb0.r0;
import z30.a;
import z30.p;

/* JADX INFO: compiled from: RegistrationFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006.²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\u000e\u0010-\u001a\u0004\u0018\u00010,8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/registration/RegistrationFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lwb0/r0;", "b", "Ll30/m;", "I", "()Lwb0/r0;", "registrationViewModel", "Lpc0/z0;", "c", "G", "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/ui/account/mycard/a;", "d", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lnl/kruidvat/customer/app/ui/account/mycard/a;", "myCardViewModel", "Lnl/kruidvat/customer/app/core/c;", "e", "J", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lwb0/v;", "f", "Le9/x;", "F", "()Lwb0/v;", "args", "g", "a", "Lwb0/p0;", "uiState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RegistrationFragment extends pa0.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f53114h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f53115i = "destination";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m registrationViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m myCardViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C1890x args;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RegistrationFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lnl/kruidvat/customer/app/ui/credentials/registration/RegistrationFragment$a;", "", "<init>", "()V", "Lda0/j;", "origin", "destination", "Landroid/os/Bundle;", "a", "(Lda0/j;Lda0/j;)Landroid/os/Bundle;", "", "ARGS_ORIGIN", "Ljava/lang/String;", "ARGS_DESTINATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, da0.j jVar, da0.j jVar2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                jVar = null;
            }
            if ((i11 & 2) != 0) {
                jVar2 = null;
            }
            return companion.a(jVar, jVar2);
        }

        public final Bundle a(da0.j origin, da0.j destination) {
            Bundle bundle = new Bundle();
            if (origin != null) {
                bundle.putParcelable("origin", origin);
            }
            if (destination != null) {
                bundle.putParcelable(RegistrationFragment.f53115i, destination);
            }
            return bundle;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RegistrationFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment$onCreateView$1$1$1$1", f = "RegistrationFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f53122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RegistrationFragment f53123c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z11, RegistrationFragment registrationFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53122b = z11;
            this.f53123c = registrationFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53122b, this.f53123c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53121a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f53122b) {
                this.f53123c.I().P();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53124a;

        public c(Fragment fragment) {
            this.f53124a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53124a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f53128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f53129e;

        public d(Fragment fragment, uj0.a aVar, a aVar2, a aVar3, a aVar4) {
            this.f53125a = fragment;
            this.f53126b = aVar;
            this.f53127c = aVar2;
            this.f53128d = aVar3;
            this.f53129e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53125a;
            uj0.a aVar = this.f53126b;
            a aVar2 = this.f53127c;
            a aVar3 = this.f53128d;
            a aVar4 = this.f53129e;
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

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53132c;

        public e(ComponentCallbacks componentCallbacks, uj0.a aVar, a aVar2) {
            this.f53130a = componentCallbacks;
            this.f53131b = aVar;
            this.f53132c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53130a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f53131b, this.f53132c);
        }
    }

    /* JADX INFO: compiled from: FragmentNavArgsLazy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements a<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53133a;

        public f(Fragment fragment) {
            this.f53133a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.f53133a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f53133a + " has null arguments");
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53134a;

        public g(Fragment fragment) {
            this.f53134a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53134a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements a<r0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f53138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f53139e;

        public h(Fragment fragment, uj0.a aVar, a aVar2, a aVar3, a aVar4) {
            this.f53135a = fragment;
            this.f53136b = aVar;
            this.f53137c = aVar2;
            this.f53138d = aVar3;
            this.f53139e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, wb0.r0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final r0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53135a;
            uj0.a aVar = this.f53136b;
            a aVar2 = this.f53137c;
            a aVar3 = this.f53138d;
            a aVar4 = this.f53139e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(r0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53140a;

        public i(Fragment fragment) {
            this.f53140a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53140a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements a<nl.kruidvat.customer.app.ui.account.mycard.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f53144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f53145e;

        public j(Fragment fragment, uj0.a aVar, a aVar2, a aVar3, a aVar4) {
            this.f53141a = fragment;
            this.f53142b = aVar;
            this.f53143c = aVar2;
            this.f53144d = aVar3;
            this.f53145e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, nl.kruidvat.customer.app.ui.account.mycard.a] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.account.mycard.a invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53141a;
            uj0.a aVar = this.f53142b;
            a aVar2 = this.f53143c;
            a aVar3 = this.f53144d;
            a aVar4 = this.f53145e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.account.mycard.a.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public RegistrationFragment() {
        super(0, 1, null);
        g gVar = new g(this);
        q qVar = q.NONE;
        this.registrationViewModel = n.a(qVar, new h(this, null, gVar, null, null));
        this.mainViewModel = n.a(qVar, new d(this, null, new c(this), null, null));
        this.myCardViewModel = n.a(qVar, new j(this, null, new i(this), null, null));
        this.urlManager = n.a(q.SYNCHRONIZED, new e(this, null, null));
        this.args = new C1890x(kotlin.jvm.internal.o0.c(RegistrationFragmentArgs.class), new f(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RegistrationFragmentArgs F() {
        return (RegistrationFragmentArgs) this.args.getValue();
    }

    private final z0 G() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.ui.account.mycard.a H() {
        return (nl.kruidvat.customer.app.ui.account.mycard.a) this.myCardViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r0 I() {
        return (r0) this.registrationViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c J() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(final RegistrationFragment registrationFragment, boolean z11, final da0.j jVar, final da0.j jVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        LoyaltyInformation loyaltyInformation;
        String cardNumber;
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1881479931, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment.onCreateView.<anonymous>.<anonymous> (RegistrationFragment.kt:69)");
            }
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(registrationFragment.I().K(), null, null, null, interfaceC3901q, 0, 7);
            String str = null;
            InterfaceC3928t5 interfaceC3928t5B = v8.a.b(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, null, null, interfaceC3901q, 48, 14);
            Boolean boolValueOf = Boolean.valueOf(z11);
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.G(registrationFragment);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new b(z11, registrationFragment, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(boolValueOf, (p) objE, interfaceC3901q, 0);
            if (L(interfaceC3928t5C).getIsRegistered()) {
                interfaceC3901q.Y(1845879754);
                User userM = M(interfaceC3928t5B);
                if (userM != null && (loyaltyInformation = userM.getLoyaltyInformation()) != null && (cardNumber = loyaltyInformation.getCardNumber()) != null) {
                    User userM2 = M(interfaceC3928t5B);
                    if (userM2 != null ? s.e(userM2.getLoyalty(), Boolean.TRUE) : false) {
                        str = cardNumber;
                    }
                }
                boolean zG = interfaceC3901q.G(registrationFragment) | interfaceC3901q.X(jVar) | interfaceC3901q.X(jVar2);
                Object objE2 = interfaceC3901q.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new a() { // from class: wb0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return RegistrationFragment.N(this.f83799a, jVar, jVar2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                a aVar = (a) objE2;
                boolean zG2 = interfaceC3901q.G(registrationFragment);
                Object objE3 = interfaceC3901q.E();
                if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new a() { // from class: wb0.o
                        @Override // z30.a
                        public final Object invoke() {
                            return RegistrationFragment.O(this.f83804a);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                l.j(str, aVar, (a) objE3, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                return j0.f45804a;
            }
            interfaceC3901q.Y(1842662791);
            interfaceC3901q.R();
            if (L(interfaceC3928t5C).getIsLoading() || L(interfaceC3928t5C).getErrorMsg() != null) {
                interfaceC3901q.Y(1846686994);
                wb0.o0.s(L(interfaceC3928t5C).getErrorMsg(), interfaceC3901q, 0, 0);
                interfaceC3901q.R();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                return j0.f45804a;
            }
            interfaceC3901q.Y(1842662791);
            interfaceC3901q.R();
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion, 0.0f, 1, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarF);
            g.Companion companion3 = n5.g.INSTANCE;
            a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            y yVar = y.f70889a;
            d1 d1VarI = registrationFragment.I().getFormUseCase();
            boolean z12 = jVar instanceof j.c;
            boolean zG3 = interfaceC3901q.G(registrationFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new a() { // from class: wb0.p
                    @Override // z30.a
                    public final Object invoke() {
                        return RegistrationFragment.P(this.f83806a);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            a aVar2 = (a) objE4;
            boolean zG4 = interfaceC3901q.G(registrationFragment) | interfaceC3901q.X(jVar);
            Object objE5 = interfaceC3901q.E();
            if (zG4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new a() { // from class: wb0.q
                    @Override // z30.a
                    public final Object invoke() {
                        return RegistrationFragment.Q(this.f83811a, jVar);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            a aVar3 = (a) objE5;
            boolean zG5 = interfaceC3901q.G(registrationFragment) | interfaceC3901q.X(jVar);
            Object objE6 = interfaceC3901q.E();
            if (zG5 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new a() { // from class: wb0.r
                    @Override // z30.a
                    public final Object invoke() {
                        return RegistrationFragment.R(this.f83813a, jVar);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            a aVar4 = (a) objE6;
            boolean zG6 = interfaceC3901q.G(registrationFragment);
            Object objE7 = interfaceC3901q.E();
            if (zG6 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new a() { // from class: wb0.s
                    @Override // z30.a
                    public final Object invoke() {
                        return RegistrationFragment.S(this.f83848a);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            a aVar5 = (a) objE7;
            boolean zG7 = interfaceC3901q.G(registrationFragment);
            Object objE8 = interfaceC3901q.E();
            if (zG7 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                objE8 = new z30.l() { // from class: wb0.t
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return RegistrationFragment.T(this.f83856a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE8);
            }
            z30.l lVar = (z30.l) objE8;
            boolean zG8 = interfaceC3901q.G(registrationFragment);
            Object objE9 = interfaceC3901q.E();
            if (zG8 || objE9 == InterfaceC3901q.INSTANCE.a()) {
                objE9 = new z30.l() { // from class: wb0.u
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return RegistrationFragment.U(this.f83858a, (a1) obj);
                    }
                };
                interfaceC3901q.w(objE9);
            }
            wb0.o0.u(i11, null, d1VarI, z12, aVar2, aVar3, aVar4, aVar5, lVar, (z30.l) objE9, interfaceC3901q, 0, 2);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), companion2.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = k.e(interfaceC3901q, companion);
            a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            C2220l.d(t2.j0.f70646a, L(interfaceC3928t5C).getShowPasswordResetConfirmation(), null, null, null, null, wb0.b.f83725a.b(), interfaceC3901q, 1572870, 30);
            interfaceC3901q.y();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final RegistrationUiState L(InterfaceC3928t5<RegistrationUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final User M(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(RegistrationFragment registrationFragment, da0.j jVar, da0.j jVar2) {
        nl.kruidvat.customer.app.ui.main.b loginUseCase = registrationFragment.G().getLoginUseCase();
        if (jVar == null) {
            jVar = j.C0331j.f23731a;
        }
        da0.j jVar3 = jVar;
        if (jVar2 == null) {
            jVar2 = j.f.f23723a;
        }
        nl.kruidvat.customer.app.ui.main.b.s(loginUseCase, jVar3, jVar2, false, null, 8, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(RegistrationFragment registrationFragment) {
        nl.kruidvat.customer.app.ui.account.mycard.a aVarH = registrationFragment.H();
        u uVarRequireActivity = registrationFragment.requireActivity();
        s.h(uVarRequireActivity, "requireActivity(...)");
        aVarH.H(uVarRequireActivity);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(RegistrationFragment registrationFragment) {
        androidx.navigation.fragment.a.a(registrationFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(RegistrationFragment registrationFragment, da0.j jVar) {
        Object objH = registrationFragment.I().getFormUseCase().h("uid");
        String str = objH instanceof String ? (String) objH : null;
        if (str != null) {
            androidx.navigation.fragment.a.a(registrationFragment).K(nl.kruidvat.voordeelkaart.R.id.loginPasswordFragment, LoginPasswordFragment.Companion.b(LoginPasswordFragment.INSTANCE, str, jVar, null, 4, null));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(RegistrationFragment registrationFragment, da0.j jVar) {
        registrationFragment.I().N(jVar instanceof j.c);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(RegistrationFragment registrationFragment) {
        registrationFragment.J().C(registrationFragment.getActivity());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(RegistrationFragment registrationFragment, String it) {
        s.i(it, "it");
        nl.kruidvat.customer.app.core.c.y(registrationFragment.J(), registrationFragment.getActivity(), it, null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(RegistrationFragment registrationFragment, a1 it) {
        s.i(it, "it");
        registrationFragment.I().J(it);
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        G().U();
        Bundle arguments = getArguments();
        final da0.j jVar = arguments != null ? (da0.j) arguments.getParcelable("origin") : null;
        Bundle arguments2 = getArguments();
        final da0.j jVar2 = arguments2 != null ? (da0.j) arguments2.getParcelable(f53115i) : null;
        I().M(jVar instanceof j.c);
        final boolean showPasswordResetConfirmation = F().getShowPasswordResetConfirmation();
        Double d11 = (Double) KVApp.INSTANCE.get().E(aa0.a.RegistrationAgeAlert);
        final int iDoubleValue = d11 != null ? (int) d11.doubleValue() : 16;
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(1881479931, true, new p() { // from class: wb0.m
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return RegistrationFragment.K(this.f83791a, showPasswordResetConfirmation, jVar, jVar2, iDoubleValue, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
