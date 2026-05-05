package nl.kruidvat.customer.app.ui.engagement;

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
import androidx.fragment.app.u0;
import androidx.view.C1418y;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import da0.j;
import ec0.EngagementUiState;
import f70.e1;
import f70.k;
import f70.o0;
import kotlin.C1424e;
import kotlin.C1426g;
import kotlin.C1851m0;
import kotlin.C1873r2;
import kotlin.C3804c0;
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
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import nl.kruidvat.customer.app.ui.engagement.EngagementWebFragment;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import org.json.JSONObject;
import pc0.z0;
import t2.x3;
import x60.r;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: EngagementWebFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001f¨\u0006%²\u0006\f\u0010$\u001a\u00020#8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/engagement/EngagementWebFragment;", "Lpa0/d;", "<init>", "()V", "", "msg", "Le9/m0;", "navController", "Lkotlin/Function0;", "Ll30/j0;", "onUpdateConsent", "C", "(Ljava/lang/String;Le9/m0;Lz30/a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lpc0/z0;", "b", "Ll30/m;", "A", "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/core/c;", "c", "B", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "d", "a", "Lec0/q;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EngagementWebFragment extends pa0.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f53203e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.engagement.EngagementWebFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EngagementWebFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnl/kruidvat/customer/app/ui/engagement/EngagementWebFragment$a;", "", "<init>", "()V", "", "url", "Landroid/os/Bundle;", "a", "(Ljava/lang/String;)Landroid/os/Bundle;", "ARGS_URL", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle a(String url) {
            s.i(url, "url");
            Bundle bundle = new Bundle();
            bundle.putString("URL", url);
            return bundle;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: EngagementWebFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.engagement.EngagementWebFragment$handleReceivedMessage$1", f = "EngagementWebFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EngagementWebFragment f53208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a<j0> f53209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C1851m0 f53210e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, EngagementWebFragment engagementWebFragment, a<j0> aVar, C1851m0 c1851m0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53207b = str;
            this.f53208c = engagementWebFragment;
            this.f53209d = aVar;
            this.f53210e = c1851m0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53207b, this.f53208c, this.f53209d, this.f53210e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53206a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            JSONObject jSONObject = new JSONObject(this.f53207b);
            String string = jSONObject.getString("action");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1263209654:
                        if (string.equals("openPLP")) {
                            Object obj2 = jSONObject.get("params");
                            s.g(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                            Object obj3 = ((JSONObject) obj2).get("promotionCode");
                            if (obj3 != null) {
                                EngagementWebFragment engagementWebFragment = this.f53208c;
                                C1851m0 c1851m0 = this.f53210e;
                                engagementWebFragment.A().getLoginUseCase().u("/a/" + obj3);
                                c1851m0.V();
                            }
                        }
                        break;
                    case -1263204667:
                        if (string.equals("openURL")) {
                            Object obj4 = jSONObject.get("params");
                            s.g(obj4, "null cannot be cast to non-null type org.json.JSONObject");
                            Object obj5 = ((JSONObject) obj4).get("url");
                            if (obj5 != null) {
                                EngagementWebFragment engagementWebFragment2 = this.f53208c;
                                nl.kruidvat.customer.app.core.c.x(engagementWebFragment2.B(), engagementWebFragment2.requireActivity(), Uri.parse(obj5.toString()), null, false, 12, null);
                            }
                        }
                        break;
                    case -912944914:
                        if (string.equals("openEnrollment")) {
                            androidx.navigation.fragment.a.a(this.f53208c).K(nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.e.f23721a, null, 2, null));
                        }
                        break;
                    case -95611554:
                        if (string.equals("openNativeShare")) {
                            String strE = com.adyen.checkout.core.internal.data.model.a.e(jSONObject, OTUXParamsKeys.OT_UX_TITLE);
                            String strE2 = com.adyen.checkout.core.internal.data.model.a.e(jSONObject, "text");
                            String strE3 = com.adyen.checkout.core.internal.data.model.a.e(jSONObject, "url");
                            Context contextRequireContext = this.f53208c.requireContext();
                            if (strE2 == null) {
                                strE2 = "";
                            }
                            if (strE3 == null) {
                                strE3 = "";
                            }
                            C1426g.e(contextRequireContext, strE, r.m1(strE2 + " " + strE3).toString());
                        }
                        break;
                    case -27541942:
                        if (string.equals("changeConsent")) {
                            this.f53209d.invoke();
                        }
                        break;
                    case 1528641343:
                        if (string.equals("openLogin")) {
                            androidx.navigation.fragment.a.a(this.f53208c).K(nl.kruidvat.voordeelkaart.R.id.registrationFragment, RegistrationFragment.Companion.b(RegistrationFragment.INSTANCE, j.e.f23721a, null, 2, null));
                        }
                        break;
                    case 1571682624:
                        if (string.equals("openKruidvatClub")) {
                            u activity = this.f53208c.getActivity();
                            MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
                            if (mainTabActivity != null) {
                                mainTabActivity.m1();
                            }
                        }
                        break;
                }
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {2, 2, 0})
    public static final class c extends kotlin.jvm.internal.u implements a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f53211b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f53211b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return this.f53211b.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {2, 2, 0})
    public static final class d extends kotlin.jvm.internal.u implements a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f53212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f53213c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, Fragment fragment) {
            super(0);
            this.f53212b = aVar;
            this.f53213c = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            a aVar = this.f53212b;
            return (aVar == null || (creationExtras = (CreationExtras) aVar.invoke()) == null) ? this.f53213c.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {2, 2, 0})
    public static final class e extends kotlin.jvm.internal.u implements a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f53214b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.f53214b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            return this.f53214b.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f53217c;

        public f(ComponentCallbacks componentCallbacks, uj0.a aVar, a aVar2) {
            this.f53215a = componentCallbacks;
            this.f53216b = aVar;
            this.f53217c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53215a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f53216b, this.f53217c);
        }
    }

    public EngagementWebFragment() {
        super(0, 1, null);
        this.mainViewModel = u0.b(this, kotlin.jvm.internal.o0.c(z0.class), new c(this), new d(null, this), new e(this));
        this.urlManager = n.a(q.SYNCHRONIZED, new f(this, null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z0 A() {
        return (z0) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nl.kruidvat.customer.app.core.c B() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    private final void C(String msg, C1851m0 navController, a<j0> onUpdateConsent) {
        k.d(C1418y.a(this), e1.c(), null, new b(msg, this, onUpdateConsent, navController, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(final EngagementWebFragment engagementWebFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-237335467, i11, -1, "nl.kruidvat.customer.app.ui.engagement.EngagementWebFragment.onCreateView.<anonymous>.<anonymous> (EngagementWebFragment.kt:47)");
            }
            interfaceC3901q.Y(-1614864554);
            g1 g1VarC = z8.b.f92029a.c(interfaceC3901q, z8.b.f92031c);
            if (g1VarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            d1 d1VarB = dk0.b.b(kotlin.jvm.internal.o0.c(ec0.r.class), g1VarC.getViewModelStore(), null, dk0.a.a(g1VarC), null, ij0.f.i(interfaceC3901q, 0), null);
            interfaceC3901q.R();
            final ec0.r rVar = (ec0.r) d1VarB;
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(rVar.v(), null, null, null, interfaceC3901q, 0, 7);
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            Bundle arguments = engagementWebFragment.getArguments();
            String string = arguments != null ? arguments.getString("URL") : null;
            if (string == null) {
                string = "";
            }
            String str = string;
            EngagementUiState engagementUiStateE = E(interfaceC3928t5C);
            boolean zG = interfaceC3901q.G(engagementWebFragment) | interfaceC3901q.G(composeView) | interfaceC3901q.G(rVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: ec0.t
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return EngagementWebFragment.F(this.f25471a, composeView, rVar, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            l lVar = (l) objE;
            boolean zG2 = interfaceC3901q.G(composeView);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a() { // from class: ec0.u
                    @Override // z30.a
                    public final Object invoke() {
                        return EngagementWebFragment.H(composeView);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            ec0.k.h(mVarF, str, engagementUiStateE, lVar, (a) objE2, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final EngagementUiState E(InterfaceC3928t5<EngagementUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(EngagementWebFragment engagementWebFragment, ComposeView composeView, final ec0.r rVar, String it) {
        s.i(it, "it");
        engagementWebFragment.C(it, C1873r2.a(composeView), new a() { // from class: ec0.v
            @Override // z30.a
            public final Object invoke() {
                return EngagementWebFragment.G(rVar);
            }
        });
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(ec0.r rVar) {
        rVar.w();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        A().U();
        C1424e.e(composeView, h4.m.c(-237335467, true, new p() { // from class: ec0.s
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return EngagementWebFragment.D(this.f25469a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
