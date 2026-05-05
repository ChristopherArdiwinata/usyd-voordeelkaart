package nl.kruidvat.customer.app.ui.gandalf;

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
import androidx.view.C1408o;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfTemplate;
import f70.o0;
import g9.s0;
import g9.t;
import id0.ProductListParams;
import kotlin.AbstractC1837i2;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1815d0;
import kotlin.C1864p1;
import kotlin.C1873r2;
import kotlin.C1876s1;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC2205g;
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
import l30.z;
import lb0.KVConsignmentUiModel;
import lc0.LoadingState;
import lc0.b3;
import lc0.d3;
import lc0.z2;
import m20.a;
import na0.GandalfUIState;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import pc0.z0;
import t2.x3;
import tj0.DefinitionParameters;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: GandalfPageFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 ¨\u0006*²\u0006\f\u0010%\u001a\u00020$8\nX\u008a\u0084\u0002²\u0006\u000e\u0010'\u001a\u0004\u0018\u00010&8\nX\u008a\u0084\u0002²\u0006\u000e\u0010)\u001a\u0004\u0018\u00010(8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/GandalfPageFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "component", "Ll30/j0;", "T", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;)V", "Lpc0/z0;", "b", "Ll30/m;", "R", "()Lpc0/z0;", "mainViewModel", "Llc0/d3;", "c", "Q", "()Llc0/d3;", "gandalfViewModel", "Lnl/kruidvat/customer/app/core/c;", "d", a.f49005b, "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "e", "a", "Lna0/q;", "gandalfUiState", "Llc0/k3;", "uiState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class GandalfPageFragment extends pa0.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f53261f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m gandalfViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GandalfPageFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnl/kruidvat/customer/app/ui/gandalf/GandalfPageFragment$a;", "", "<init>", "()V", "", "url", "Landroid/os/Bundle;", "a", "(Ljava/lang/String;)Landroid/os/Bundle;", "ARG_URL", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle a(String url) {
            s.i(url, "url");
            return j7.c.b(z.a("args_gandalf_url", url));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: GandalfPageFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment$onCreateView$1$1$1$1$1$1$1", f = "GandalfPageFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53265a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return GandalfPageFragment.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53265a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            GandalfPageFragment.this.R().U();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment$onCreateView$1$1$1$1$2$1$1", f = "GandalfPageFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53267a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return GandalfPageFragment.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53267a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            GandalfPageFragment.this.R().c0();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GandalfPageFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements l<Boolean, j0> {
        d(Object obj) {
            super(1, obj, d3.class, "updateLoading", "updateLoading(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return j0.f45804a;
        }

        public final void m(boolean z11) {
            ((d3) this.receiver).J(z11);
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53269a;

        public e(Fragment fragment) {
            this.f53269a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53269a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53274e;

        public f(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53270a = fragment;
            this.f53271b = aVar;
            this.f53272c = aVar2;
            this.f53273d = aVar3;
            this.f53274e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53270a;
            uj0.a aVar = this.f53271b;
            z30.a aVar2 = this.f53272c;
            z30.a aVar3 = this.f53273d;
            z30.a aVar4 = this.f53274e;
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
    public static final class g implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53277c;

        public g(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53275a = componentCallbacks;
            this.f53276b = aVar;
            this.f53277c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53275a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f53276b, this.f53277c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53278a;

        public h(Fragment fragment) {
            this.f53278a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53278a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<d3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53283e;

        public i(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53279a = fragment;
            this.f53280b = aVar;
            this.f53281c = aVar2;
            this.f53282d = aVar3;
            this.f53283e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, lc0.d3] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d3 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53279a;
            uj0.a aVar = this.f53280b;
            z30.a aVar2 = this.f53281c;
            z30.a aVar3 = this.f53282d;
            z30.a aVar4 = this.f53283e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(d3.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public GandalfPageFragment() {
        super(0, 1, null);
        e eVar = new e(this);
        q qVar = q.NONE;
        this.mainViewModel = n.a(qVar, new f(this, null, eVar, null, null));
        this.gandalfViewModel = n.a(qVar, new i(this, null, new h(this), null, new z30.a() { // from class: lc0.j
            @Override // z30.a
            public final Object invoke() {
                return GandalfPageFragment.P(this.f47707a);
            }
        }));
        this.urlManager = n.a(q.SYNCHRONIZED, new g(this, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters P(GandalfPageFragment gandalfPageFragment) {
        Bundle arguments = gandalfPageFragment.getArguments();
        String string = arguments != null ? arguments.getString("args_gandalf_url") : null;
        if (string == null) {
            string = "";
        }
        return new DefinitionParameters(null, null, 3, null).a(string);
    }

    private final d3 Q() {
        return (d3) this.gandalfViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z0 R() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c S() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(final GandalfPageFragment gandalfPageFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-861714627, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment.onCreateView.<anonymous>.<anonymous> (GandalfPageFragment.kt:60)");
            }
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(gandalfPageFragment.Q().H(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5B = v8.a.b(gandalfPageFragment.Q().I(), null, null, null, null, interfaceC3901q, 48, 14);
            final InterfaceC3928t5 interfaceC3928t5B2 = v8.a.b(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, null, null, interfaceC3901q, 48, 14);
            final C1876s1 c1876s1B = t.b(new AbstractC1837i2[0], interfaceC3901q, 0);
            String code = V(interfaceC3928t5C).e().getCode();
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(gandalfPageFragment) | interfaceC3901q.X(interfaceC3928t5C) | interfaceC3901q.G(c1876s1B) | interfaceC3901q.G(composeView) | interfaceC3901q.X(interfaceC3928t5B) | interfaceC3901q.X(interfaceC3928t5B2);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                Object obj = new l() { // from class: lc0.v
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return GandalfPageFragment.Y(this.f47977a, interfaceC3928t5C, c1876s1B, composeView, interfaceC3928t5B, interfaceC3928t5B2, (C1864p1) obj2);
                    }
                };
                interfaceC3901q.w(obj);
                objE = obj;
            }
            s0.v(c1876s1B, code, mVarF, null, null, null, null, null, null, null, (l) objE, interfaceC3901q, 384, 0, 1016);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final GandalfUIState V(InterfaceC3928t5<GandalfUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final LoadingState W(InterfaceC3928t5<LoadingState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final User X(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(final GandalfPageFragment gandalfPageFragment, final InterfaceC3928t5 interfaceC3928t5, final C1876s1 c1876s1, final ComposeView composeView, final InterfaceC3928t5 interfaceC3928t52, final InterfaceC3928t5 interfaceC3928t53, C1864p1 NavHost) {
        s.i(NavHost, "$this$NavHost");
        g9.s.c(NavHost, GandalfTemplate.LANDING_PAGE.getCode(), null, null, null, null, null, null, null, h4.m.c(1598748090, true, new r() { // from class: lc0.w
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return GandalfPageFragment.Z(this.f47987a, interfaceC3928t5, c1876s1, composeView, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, GandalfTemplate.DEFAULT_PAGE.getCode(), null, null, null, null, null, null, null, h4.m.c(794325859, true, new r() { // from class: lc0.x
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return GandalfPageFragment.c0(this.f47993a, composeView, interfaceC3928t5, interfaceC3928t52, interfaceC3928t53, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 Z(final nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment r12, kotlin.InterfaceC3928t5 r13, final kotlin.C1876s1 r14, final androidx.compose.ui.platform.ComposeView r15, kotlin.InterfaceC2205g r16, kotlin.C1815d0 r17, kotlin.InterfaceC3901q r18, int r19) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment.Z(nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment, z3.t5, e9.s1, androidx.compose.ui.platform.ComposeView, h2.g, e9.d0, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 a0(com.ovolab.aswgandalf.model.GandalfPromoBannerComponent r13, nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment r14, kotlin.C1876s1 r15) {
        /*
            java.lang.String r0 = r13.getGandalfPageLink()
            if (r0 == 0) goto L3c
            boolean r1 = x60.r.q0(r0)
            if (r1 != 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L3c
            lc0.d3 r13 = r14.Q()
            r13.E(r0)
            com.ovolab.aswgandalf.model.GandalfTemplate r13 = com.ovolab.aswgandalf.model.GandalfTemplate.DEFAULT_PAGE
            java.lang.String r1 = r13.getCode()
            e9.v1$a r2 = new e9.v1$a
            r2.<init>()
            com.ovolab.aswgandalf.model.GandalfTemplate r13 = com.ovolab.aswgandalf.model.GandalfTemplate.LANDING_PAGE
            java.lang.String r3 = r13.getCode()
            r6 = 4
            r7 = 0
            r4 = 1
            r5 = 0
            e9.v1$a r13 = kotlin.C1886v1.a.l(r2, r3, r4, r5, r6, r7)
            e9.v1 r2 = r13.a()
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r15
            kotlin.C1851m0.T(r0, r1, r2, r3, r4, r5)
            goto L57
        L3c:
            nl.kruidvat.customer.app.core.c r6 = r14.S()
            androidx.fragment.app.u r7 = r14.getActivity()
            java.lang.String r14 = r13.getLocalizedURLLink()
            if (r14 != 0) goto L4e
            java.lang.String r14 = r13.getUrlLink()
        L4e:
            r8 = r14
            r11 = 12
            r12 = 0
            r9 = 0
            r10 = 0
            nl.kruidvat.customer.app.core.c.y(r6, r7, r8, r9, r10, r11, r12)
        L57:
            l30.j0 r13 = l30.j0.f45804a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment.a0(com.ovolab.aswgandalf.model.GandalfPromoBannerComponent, nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment, e9.s1):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(final GandalfPageFragment gandalfPageFragment, final ComposeView composeView, InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, InterfaceC3928t5 interfaceC3928t53, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(794325859, i11, -1, "nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GandalfPageFragment.kt:118)");
        }
        j0 j0Var = j0.f45804a;
        boolean zG = interfaceC3901q.G(gandalfPageFragment);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = gandalfPageFragment.new c(null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
        o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        GandalfUIState gandalfUIStateV = V(interfaceC3928t5);
        LoadingState loadingStateW = W(interfaceC3928t52);
        User userX = X(interfaceC3928t53);
        b3 b3VarG = gandalfPageFragment.Q().G();
        d3 d3VarQ = gandalfPageFragment.Q();
        boolean zG2 = interfaceC3901q.G(d3VarQ);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new d(d3VarQ);
            interfaceC3901q.w(objE2);
        }
        g40.g gVar = (g40.g) objE2;
        boolean zG3 = interfaceC3901q.G(composeView);
        Object objE3 = interfaceC3901q.E();
        if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.a() { // from class: lc0.y
                @Override // z30.a
                public final Object invoke() {
                    return GandalfPageFragment.i0(composeView);
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.a aVar = (z30.a) objE3;
        boolean zG4 = interfaceC3901q.G(gandalfPageFragment);
        Object objE4 = interfaceC3901q.E();
        if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new p() { // from class: lc0.c0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return GandalfPageFragment.j0(this.f47532a, (Uri) obj, (String) obj2);
                }
            };
            interfaceC3901q.w(objE4);
        }
        p pVar = (p) objE4;
        boolean zG5 = interfaceC3901q.G(gandalfPageFragment);
        Object objE5 = interfaceC3901q.E();
        if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new l() { // from class: lc0.k
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return GandalfPageFragment.k0(this.f47711a, (Product) obj);
                }
            };
            interfaceC3901q.w(objE5);
        }
        l lVar = (l) objE5;
        boolean zG6 = interfaceC3901q.G(gandalfPageFragment);
        Object objE6 = interfaceC3901q.E();
        if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
            objE6 = new l() { // from class: lc0.l
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return GandalfPageFragment.l0(this.f47737a, (Product) obj);
                }
            };
            interfaceC3901q.w(objE6);
        }
        l lVar2 = (l) objE6;
        l lVar3 = (l) gVar;
        boolean zG7 = interfaceC3901q.G(gandalfPageFragment);
        Object objE7 = interfaceC3901q.E();
        if (zG7 || objE7 == InterfaceC3901q.INSTANCE.a()) {
            objE7 = new z30.a() { // from class: lc0.m
                @Override // z30.a
                public final Object invoke() {
                    return GandalfPageFragment.m0(this.f47770a);
                }
            };
            interfaceC3901q.w(objE7);
        }
        z30.a aVar2 = (z30.a) objE7;
        boolean zG8 = interfaceC3901q.G(gandalfPageFragment);
        Object objE8 = interfaceC3901q.E();
        if (zG8 || objE8 == InterfaceC3901q.INSTANCE.a()) {
            objE8 = new z30.a() { // from class: lc0.n
                @Override // z30.a
                public final Object invoke() {
                    return GandalfPageFragment.n0(this.f47776a);
                }
            };
            interfaceC3901q.w(objE8);
        }
        z30.a aVar3 = (z30.a) objE8;
        boolean zG9 = interfaceC3901q.G(gandalfPageFragment);
        Object objE9 = interfaceC3901q.E();
        if (zG9 || objE9 == InterfaceC3901q.INSTANCE.a()) {
            objE9 = new z30.a() { // from class: lc0.o
                @Override // z30.a
                public final Object invoke() {
                    return GandalfPageFragment.o0(this.f47780a);
                }
            };
            interfaceC3901q.w(objE9);
        }
        z30.a aVar4 = (z30.a) objE9;
        boolean zG10 = interfaceC3901q.G(gandalfPageFragment);
        Object objE10 = interfaceC3901q.E();
        if (zG10 || objE10 == InterfaceC3901q.INSTANCE.a()) {
            objE10 = new z30.a() { // from class: lc0.p
                @Override // z30.a
                public final Object invoke() {
                    return GandalfPageFragment.p0(this.f47810a);
                }
            };
            interfaceC3901q.w(objE10);
        }
        z30.a aVar5 = (z30.a) objE10;
        boolean zG11 = interfaceC3901q.G(gandalfPageFragment);
        Object objE11 = interfaceC3901q.E();
        if (zG11 || objE11 == InterfaceC3901q.INSTANCE.a()) {
            objE11 = new l() { // from class: lc0.q
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return GandalfPageFragment.d0(this.f47840a, (GandalfComponent) obj);
                }
            };
            interfaceC3901q.w(objE11);
        }
        l lVar4 = (l) objE11;
        boolean zG12 = interfaceC3901q.G(composeView);
        Object objE12 = interfaceC3901q.E();
        if (zG12 || objE12 == InterfaceC3901q.INSTANCE.a()) {
            objE12 = new p() { // from class: lc0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return GandalfPageFragment.e0(composeView, (String) obj, ((Boolean) obj2).booleanValue());
                }
            };
            interfaceC3901q.w(objE12);
        }
        p pVar2 = (p) objE12;
        boolean zG13 = interfaceC3901q.G(composeView);
        Object objE13 = interfaceC3901q.E();
        if (zG13 || objE13 == InterfaceC3901q.INSTANCE.a()) {
            objE13 = new l() { // from class: lc0.z
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return GandalfPageFragment.f0(composeView, (String) obj);
                }
            };
            interfaceC3901q.w(objE13);
        }
        l lVar5 = (l) objE13;
        boolean zG14 = interfaceC3901q.G(gandalfPageFragment);
        Object objE14 = interfaceC3901q.E();
        if (zG14 || objE14 == InterfaceC3901q.INSTANCE.a()) {
            objE14 = new l() { // from class: lc0.a0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return GandalfPageFragment.g0(this.f47436a, (String) obj);
                }
            };
            interfaceC3901q.w(objE14);
        }
        l lVar6 = (l) objE14;
        Object objE15 = interfaceC3901q.E();
        if (objE15 == InterfaceC3901q.INSTANCE.a()) {
            objE15 = new l() { // from class: lc0.b0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return GandalfPageFragment.h0((KVConsignmentUiModel) obj);
                }
            };
            interfaceC3901q.w(objE15);
        }
        z2.X(mVarF, loadingStateW, gandalfUIStateV, b3VarG, userX, null, null, null, 0L, 0L, 0L, null, false, false, false, aVar, null, null, pVar, lVar, lVar2, null, lVar3, aVar2, aVar3, null, null, aVar4, null, null, null, null, null, null, null, null, null, aVar5, lVar4, pVar2, null, null, lVar5, lVar6, (l) objE15, null, null, null, null, null, interfaceC3901q, 6, 0, 0, 0, 24576, 1982037984, 509503);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(GandalfPageFragment gandalfPageFragment, GandalfComponent it) {
        s.i(it, "it");
        gandalfPageFragment.T(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(ComposeView composeView, String cmsId, boolean z11) {
        s.i(cmsId, "cmsId");
        C1873r2.a(composeView).O(b80.a.INSTANCE.a(cmsId, z11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(ComposeView composeView, String it) {
        s.i(it, "it");
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.accountFragment, j7.c.b(z.a("custom_action", "order_details"), z.a("orderCode", it)), null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(GandalfPageFragment gandalfPageFragment, String str) {
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.e1(str);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h0(KVConsignmentUiModel it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(GandalfPageFragment gandalfPageFragment, Uri uri, String str) {
        nl.kruidvat.customer.app.core.c.x(gandalfPageFragment.S(), gandalfPageFragment.getActivity(), uri, str, false, 8, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(GandalfPageFragment gandalfPageFragment, Product product) {
        s.i(product, "product");
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(GandalfPageFragment gandalfPageFragment, Product product) {
        s.i(product, "product");
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.t1(product);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m0(GandalfPageFragment gandalfPageFragment) {
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.I1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(GandalfPageFragment gandalfPageFragment) {
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.m1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(GandalfPageFragment gandalfPageFragment) {
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            MainTabActivity.i1(mainTabActivity, null, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(GandalfPageFragment gandalfPageFragment) {
        u activity = gandalfPageFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.w1(new ProductListParams(PLPType.PURCHASED_PRODUCTS_IN_OFFER, null, null, null, null, null, false, false, null, 510, null));
        }
        return j0.f45804a;
    }

    public void T(GandalfComponent component) {
        s.i(component, "component");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-861714627, true, new p() { // from class: lc0.u
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return GandalfPageFragment.U(this.f47951a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
