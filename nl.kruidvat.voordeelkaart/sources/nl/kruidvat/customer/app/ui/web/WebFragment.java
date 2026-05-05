package nl.kruidvat.customer.app.ui.web;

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
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge0.h0;
import kotlin.C1424e;
import kotlin.C3804c0;
import kotlin.C3837g5;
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
import l30.z;
import na0.h;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.web.WebFragment;
import pc0.z0;
import v4.r1;
import v4.t1;
import wd0.j;
import z30.a;
import z30.p;

/* JADX INFO: compiled from: WebFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u001b¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/web/WebFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnl/kruidvat/customer/app/core/c;", "a", "Ll30/m;", "w", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lpc0/z0;", "b", "v", "()Lpc0/z0;", "mainViewModel", "Lwd0/j;", "c", "u", "()Lwd0/j;", "barcodeScanViewModel", "d", "Lna0/h;", "cartState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class WebFragment extends Fragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f54733e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m urlManager = n.a(q.SYNCHRONIZED, new f(this, null, null));

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m barcodeScanViewModel;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.web.WebFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WebFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lnl/kruidvat/customer/app/ui/web/WebFragment$a;", "", "<init>", "()V", "", "url", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", "titleColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Landroid/os/Bundle;", "a", "(Ljava/lang/String;Ljava/lang/String;Lv4/r1;Lv4/r1;)Landroid/os/Bundle;", "ARGS_URL", "Ljava/lang/String;", "ARGS_TITLE", "ARGS_TITLE_COLOR", "ARGS_BACKGROUND_COLOR", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, String str, String str2, r1 r1Var, r1 r1Var2, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            if ((i11 & 4) != 0) {
                r1Var = null;
            }
            if ((i11 & 8) != 0) {
                r1Var2 = null;
            }
            return companion.a(str, str2, r1Var, r1Var2);
        }

        public final Bundle a(String url, String title, r1 titleColor, r1 backgroundColor) {
            s.i(url, "url");
            return j7.c.b(z.a("URL", url), z.a("TITLE", title), z.a("TITLE_COLOR", titleColor != null ? Integer.valueOf(t1.j(titleColor.getValue())) : null), z.a("BACKGROUND_COLOR", backgroundColor != null ? Integer.valueOf(t1.j(backgroundColor.getValue())) : null));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54737a;

        public b(Fragment fragment) {
            this.f54737a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54737a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f54740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f54741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f54742e;

        public c(Fragment fragment, uj0.a aVar, a aVar2, a aVar3, a aVar4) {
            this.f54738a = fragment;
            this.f54739b = aVar;
            this.f54740c = aVar2;
            this.f54741d = aVar3;
            this.f54742e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54738a;
            uj0.a aVar = this.f54739b;
            a aVar2 = this.f54740c;
            a aVar3 = this.f54741d;
            a aVar4 = this.f54742e;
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
    public static final class d implements a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54743a;

        public d(Fragment fragment) {
            this.f54743a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54743a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements a<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f54746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f54747d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f54748e;

        public e(Fragment fragment, uj0.a aVar, a aVar2, a aVar3, a aVar4) {
            this.f54744a = fragment;
            this.f54745b = aVar;
            this.f54746c = aVar2;
            this.f54747d = aVar3;
            this.f54748e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, wd0.j] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54744a;
            uj0.a aVar = this.f54745b;
            a aVar2 = this.f54746c;
            a aVar3 = this.f54747d;
            a aVar4 = this.f54748e;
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
    public static final class f implements a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f54751c;

        public f(ComponentCallbacks componentCallbacks, uj0.a aVar, a aVar2) {
            this.f54749a = componentCallbacks;
            this.f54750b = aVar;
            this.f54751c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54749a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f54750b, this.f54751c);
        }
    }

    public WebFragment() {
        b bVar = new b(this);
        q qVar = q.NONE;
        this.mainViewModel = n.a(qVar, new c(this, null, bVar, null, null));
        this.barcodeScanViewModel = n.a(qVar, new e(this, null, new d(this), null, null));
    }

    private final j u() {
        return (j) this.barcodeScanViewModel.getValue();
    }

    private final z0 v() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c w() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(WebFragment webFragment, Bundle bundle, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(748801354, i11, -1, "nl.kruidvat.customer.app.ui.web.WebFragment.onCreateView.<anonymous> (WebFragment.kt:38)");
            }
            InterfaceC3928t5 interfaceC3928t5B = C3837g5.b(webFragment.v().getCartRepository().M(), null, interfaceC3901q, 0, 1);
            String string = bundle != null ? bundle.getString("URL") : null;
            if (string == null) {
                string = "";
            }
            String string2 = bundle != null ? bundle.getString("TITLE") : null;
            r1 r1VarJ = bundle != null ? r1.j(t1.b(bundle.getInt("TITLE_COLOR", t1.j(ce0.a.u0())))) : null;
            r1 r1VarJ2 = bundle != null ? r1.j(t1.b(bundle.getInt("BACKGROUND_COLOR", t1.j(ce0.a.c())))) : null;
            String str = string;
            r1 r1Var = r1VarJ;
            nl.kruidvat.customer.app.core.c cVarW = webFragment.w();
            u activity = webFragment.getActivity();
            h0.q(str, string2, r1Var, r1VarJ2, cVarW, activity instanceof MainTabActivity ? (MainTabActivity) activity : null, androidx.navigation.fragment.a.a(webFragment), webFragment.v(), webFragment.u(), y(interfaceC3928t5B), interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final h y(InterfaceC3928t5<? extends h> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        final Bundle arguments = getArguments();
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(748801354, true, new p() { // from class: ge0.c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return WebFragment.x(this.f32196a, arguments, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
