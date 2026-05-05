package nl.kruidvat.customer.app.ui.digital_saving;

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
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.aswgandalf.model.GandalfAdditionalInformation;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.ovolab.aswgandalf.model.GandalfMapping;
import com.ovolab.aswgandalf.model.GandalfTemplate;
import da0.CartUpdate;
import f70.o0;
import g9.t;
import ie0.DigitalSavingsBalancesState;
import ie0.ProductUiState;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC1895y1;
import kotlin.AbstractC2194c0;
import kotlin.C1424e;
import kotlin.C1803a0;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1878t;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.g9;
import kotlin.jg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.a;
import kotlin.jvm.internal.s;
import kotlin.pd;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import l30.z;
import nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import pc0.z0;
import t2.x3;
import tj0.DefinitionParameters;
import z30.l;
import z30.p;
import z30.r;
import zb0.DigitalSavingsOverviewUiState;
import zb0.DigitalSavingsProductDetailsState;
import zb0.DigitalSavingsUiState;
import zb0.j2;
import zb0.n2;
import zb0.r1;

/* JADX INFO: compiled from: DigitalSavingsFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!¨\u00064²\u0006\u000e\u0010&\u001a\u0004\u0018\u00010%8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020-8\nX\u008a\u0084\u0002²\u0006\u0012\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/digital_saving/DigitalSavingsFragment;", "Lpa0/d;", "<init>", "()V", "Le9/s1;", "navHostController", "Ll30/j0;", "I", "(Le9/s1;)V", "onResume", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lpc0/z0;", "b", "Ll30/m;", "M", "()Lpc0/z0;", "mainViewModel", "Lzb0/n2;", "c", "K", "()Lzb0/n2;", "digitalSavingsViewModel", "Lna0/p;", "d", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Lna0/p;", "gandalfMappingRepository", "e", "a", "Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "startDestination", "Lzb0/s1;", "overviewUiState", "Lie0/p;", "campaignsState", "Lcom/ovolab/asw/consumer2/UserState;", "user", "Lzb0/l2;", "uiState", "", "Lie0/e0;", "productsState", "Lzb0/u1;", "productDetails", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DigitalSavingsFragment extends pa0.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f53181f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m digitalSavingsViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m gandalfMappingRepository;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DigitalSavingsFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lnl/kruidvat/customer/app/ui/digital_saving/DigitalSavingsFragment$a;", "", "<init>", "()V", "", "url", "Landroid/os/Bundle;", "a", "(Ljava/lang/String;)Landroid/os/Bundle;", "ARG_URL", "Ljava/lang/String;", "OVERLAY_EVENT_TERMS_CONDITION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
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

    /* JADX INFO: compiled from: DigitalSavingsFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment$onCreateView$1$1$1$1$3$1$1", f = "DigitalSavingsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1876s1 f53186b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C1876s1 c1876s1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53186b = c1876s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53186b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53185a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f53186b.j(GandalfTemplate.DIGITAL_SAVINGS_OVERVIEW.getCode());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends a implements z30.a<j0> {
        c(Object obj) {
            super(0, obj, C1851m0.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1851m0) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.a<j0> {
        d(Object obj) {
            super(0, obj, n2.class, "refresh", "refresh()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((n2) this.receiver).N();
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.a<j0> {
        e(Object obj) {
            super(0, obj, n2.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((n2) this.receiver).F();
        }
    }

    /* JADX INFO: compiled from: DigitalSavingsFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements p<CartUpdate, GandalfAdditionalInformation, j0> {
        f(Object obj) {
            super(2, obj, n2.class, "updateCart", "updateCart(Lnl/kruidvat/customer/app/model/CartUpdate;Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(CartUpdate cartUpdate, GandalfAdditionalInformation gandalfAdditionalInformation) {
            m(cartUpdate, gandalfAdditionalInformation);
            return j0.f45804a;
        }

        public final void m(CartUpdate p02, GandalfAdditionalInformation gandalfAdditionalInformation) {
            s.i(p02, "p0");
            ((n2) this.receiver).P(p02, gandalfAdditionalInformation);
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53187a;

        public g(Fragment fragment) {
            this.f53187a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53187a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53192e;

        public h(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53188a = fragment;
            this.f53189b = aVar;
            this.f53190c = aVar2;
            this.f53191d = aVar3;
            this.f53192e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53188a;
            uj0.a aVar = this.f53189b;
            z30.a aVar2 = this.f53190c;
            z30.a aVar3 = this.f53191d;
            z30.a aVar4 = this.f53192e;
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
    public static final class i implements z30.a<na0.p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53195c;

        public i(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53193a = componentCallbacks;
            this.f53194b = aVar;
            this.f53195c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, na0.p] */
        @Override // z30.a
        public final na0.p invoke() {
            ComponentCallbacks componentCallbacks = this.f53193a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(na0.p.class), this.f53194b, this.f53195c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53196a;

        public j(Fragment fragment) {
            this.f53196a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53196a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.a<n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53201e;

        public k(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53197a = fragment;
            this.f53198b = aVar;
            this.f53199c = aVar2;
            this.f53200d = aVar3;
            this.f53201e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, zb0.n2] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n2 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53197a;
            uj0.a aVar = this.f53198b;
            z30.a aVar2 = this.f53199c;
            z30.a aVar3 = this.f53200d;
            z30.a aVar4 = this.f53201e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(n2.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public DigitalSavingsFragment() {
        super(0, 1, null);
        g gVar = new g(this);
        q qVar = q.NONE;
        this.mainViewModel = n.a(qVar, new h(this, null, gVar, null, null));
        this.digitalSavingsViewModel = n.a(qVar, new k(this, null, new j(this), null, new z30.a() { // from class: zb0.i0
            @Override // z30.a
            public final Object invoke() {
                return DigitalSavingsFragment.J(this.f92620a);
            }
        }));
        this.gandalfMappingRepository = n.a(q.SYNCHRONIZED, new i(this, null, null));
    }

    private final void I(C1876s1 navHostController) {
        String pageName;
        String strO;
        if (L().b(GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN).size() <= 1) {
            androidx.navigation.fragment.a.a(this).V();
            return;
        }
        na0.p pVarL = L();
        GandalfTemplate gandalfTemplate = GandalfTemplate.DIGITAL_SAVINGS_OVERVIEW;
        GandalfMapping gandalfMappingA = pVarL.a(gandalfTemplate);
        if (gandalfMappingA == null || (pageName = gandalfMappingA.getPageName()) == null || (strO = nl.kruidvat.customer.app.core.c.INSTANCE.o(pageName)) == null) {
            androidx.navigation.fragment.a.a(this).V();
            return;
        }
        K().E(strO);
        C1851m0.T(navHostController, gandalfTemplate.getCode() + "?reverseAnim=true", null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters J(DigitalSavingsFragment digitalSavingsFragment) {
        Bundle arguments = digitalSavingsFragment.getArguments();
        String string = arguments != null ? arguments.getString("args_gandalf_url") : null;
        if (string == null) {
            string = "";
        }
        return new DefinitionParameters(null, null, 3, null).a(string);
    }

    private final n2 K() {
        return (n2) this.digitalSavingsViewModel.getValue();
    }

    private final na0.p L() {
        return (na0.p) this.gandalfMappingRepository.getValue();
    }

    private final z0 M() {
        return (z0) this.mainViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(final DigitalSavingsFragment digitalSavingsFragment, InterfaceC3901q interfaceC3901q, int i11) {
        j0 j0Var;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-851861535, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment.onCreateView.<anonymous> (DigitalSavingsFragment.kt:67)");
            }
            GandalfTemplate gandalfTemplateO = O(v8.a.b(digitalSavingsFragment.K().L(), null, null, null, null, interfaceC3901q2, 48, 14));
            if (gandalfTemplateO == null) {
                interfaceC3901q2.Y(1155064417);
                interfaceC3901q2.R();
                j0Var = null;
            } else {
                interfaceC3901q2.Y(1155064418);
                final C1876s1 c1876s1B = t.b(new AbstractC1837i2[0], interfaceC3901q2, 0);
                String code = gandalfTemplateO.getCode();
                boolean zG = interfaceC3901q2.G(digitalSavingsFragment) | interfaceC3901q2.G(c1876s1B);
                Object objE = interfaceC3901q2.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new l() { // from class: zb0.o0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return DigitalSavingsFragment.P(this.f92795a, c1876s1B, (C1864p1) obj);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                g9.f(c1876s1B, code, null, null, null, null, null, null, null, (l) objE, interfaceC3901q, 0, 508);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.R();
                j0Var = j0.f45804a;
            }
            if (j0Var == null) {
                interfaceC3901q2.Y(1159451073);
                pd.k(x3.f(o4.m.INSTANCE, 0.0f, 1, null), h4.m.e(-2143848679, true, new p() { // from class: zb0.p0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return DigitalSavingsFragment.f0(this.f92806a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q2, 54), null, null, null, 0, ce0.a.c(), 0L, null, false, false, false, null, null, null, null, null, null, null, zb0.b.f92516a.b(), interfaceC3901q, 1572918, 805306368, 524220);
                interfaceC3901q.R();
            } else {
                interfaceC3901q2.Y(1699828118);
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    private static final GandalfTemplate O(InterfaceC3928t5<? extends GandalfTemplate> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(final DigitalSavingsFragment digitalSavingsFragment, final C1876s1 c1876s1, C1864p1 KVNavHost) {
        s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, GandalfTemplate.DIGITAL_SAVINGS_OVERVIEW.getCode() + "?reverseAnim={reverseAnim}", kotlin.collections.u.e(C1878t.a("reverseAnim", new l() { // from class: zb0.r0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return DigitalSavingsFragment.Q((C1803a0) obj);
            }
        })), null, new l() { // from class: zb0.s0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return DigitalSavingsFragment.R((InterfaceC2211i) obj);
            }
        }, null, null, null, null, h4.m.c(1019994698, true, new r() { // from class: zb0.t0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return DigitalSavingsFragment.S(this.f92855a, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 244, null);
        g9.s.c(KVNavHost, GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN.getCode(), null, null, null, null, null, null, null, h4.m.c(-2139994509, true, new r() { // from class: zb0.u0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return DigitalSavingsFragment.Y(this.f92883a, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(C1803a0 navArgument) {
        s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25282n);
        navArgument.b(Boolean.FALSE);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC2194c0 R(InterfaceC2211i composable) {
        s.i(composable, "$this$composable");
        Bundle bundleB = ((C1815d0) composable.c()).b();
        return bundleB != null ? bundleB.getBoolean("reverseAnim") : false ? InterfaceC2211i.f(composable, InterfaceC2211i.a.INSTANCE.d(), i2.l.l(300, 0, null, 6, null), null, 4, null) : InterfaceC2211i.f(composable, InterfaceC2211i.a.INSTANCE.c(), i2.l.l(300, 0, null, 6, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(final DigitalSavingsFragment digitalSavingsFragment, final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(1019994698, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsFragment.kt:100)");
        }
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(digitalSavingsFragment.K().J(), null, null, null, interfaceC3901q, 0, 7);
        InterfaceC3928t5 interfaceC3928t5B = v8.a.b(digitalSavingsFragment.K().getDigitalSavingsUseCase().c(), new DigitalSavingsBalancesState(null, 1, null), null, null, null, interfaceC3901q, 0, 14);
        InterfaceC3928t5 interfaceC3928t5B2 = v8.a.b(UserRepository.INSTANCE.getUserState(), UserState.Loading.INSTANCE, null, null, null, interfaceC3901q, 0, 14);
        j0 j0Var = j0.f45804a;
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new b(c1876s1, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(j0Var, (p) objE, interfaceC3901q, 6);
        boolean zG2 = interfaceC3901q.G(digitalSavingsFragment);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: zb0.l0
                @Override // z30.a
                public final Object invoke() {
                    return DigitalSavingsFragment.W(this.f92664a);
                }
            };
            interfaceC3901q.w(objE2);
        }
        d0.d.a(false, (z30.a) objE2, interfaceC3901q, 0, 1);
        DigitalSavingsOverviewUiState digitalSavingsOverviewUiStateT = T(interfaceC3928t5C);
        DigitalSavingsBalancesState digitalSavingsBalancesStateU = U(interfaceC3928t5B);
        UserState userStateV = V(interfaceC3928t5B2);
        C1851m0 c1851m0A = androidx.navigation.fragment.a.a(digitalSavingsFragment);
        boolean zG3 = interfaceC3901q.G(c1851m0A);
        Object objE3 = interfaceC3901q.E();
        if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new c(c1851m0A);
            interfaceC3901q.w(objE3);
        }
        z30.a aVar = (z30.a) objE3;
        boolean zG4 = interfaceC3901q.G(digitalSavingsFragment) | interfaceC3901q.G(c1876s1);
        Object objE4 = interfaceC3901q.E();
        if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new l() { // from class: zb0.m0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return DigitalSavingsFragment.X(this.f92682a, c1876s1, (GandalfDigitalSavingsComponent) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        r1.t(digitalSavingsOverviewUiStateT, digitalSavingsBalancesStateU, userStateV, aVar, (l) objE4, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    private static final DigitalSavingsOverviewUiState T(InterfaceC3928t5<DigitalSavingsOverviewUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final DigitalSavingsBalancesState U(InterfaceC3928t5<DigitalSavingsBalancesState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final UserState V(InterfaceC3928t5<? extends UserState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(DigitalSavingsFragment digitalSavingsFragment) {
        androidx.navigation.fragment.a.a(digitalSavingsFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(DigitalSavingsFragment digitalSavingsFragment, C1876s1 c1876s1, GandalfDigitalSavingsComponent it) {
        String pageId;
        String strO;
        s.i(it, "it");
        GandalfDigitalSavings gandalfPageEntity = it.getGandalfPageEntity();
        if (gandalfPageEntity != null && (pageId = gandalfPageEntity.getPageId()) != null && (strO = nl.kruidvat.customer.app.core.c.INSTANCE.o(pageId)) != null) {
            digitalSavingsFragment.K().E(strO);
            C1851m0.T(c1876s1, GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN.getCode(), null, null, 6, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(final DigitalSavingsFragment digitalSavingsFragment, final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-2139994509, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsFragment.kt:131)");
        }
        InterfaceC3928t5 interfaceC3928t5B = v8.a.b(digitalSavingsFragment.K().G(), new DigitalSavingsUiState(false, null, null, null, null, null, null, null, null, null, null, 2047, null), null, null, null, interfaceC3901q, 0, 14);
        InterfaceC3928t5 interfaceC3928t5B2 = v8.a.b(digitalSavingsFragment.K().H(), kotlin.collections.u.n(), null, null, null, interfaceC3901q, 48, 14);
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(digitalSavingsFragment.K().K(), null, null, null, interfaceC3901q, 0, 7);
        boolean zG = interfaceC3901q.G(digitalSavingsFragment) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: zb0.v0
                @Override // z30.a
                public final Object invoke() {
                    return DigitalSavingsFragment.c0(this.f92901a, c1876s1);
                }
            };
            interfaceC3901q.w(objE);
        }
        d0.d.a(false, (z30.a) objE, interfaceC3901q, 0, 1);
        DigitalSavingsUiState digitalSavingsUiStateZ = Z(interfaceC3928t5B);
        List<ProductUiState> listA0 = a0(interfaceC3928t5B2);
        DigitalSavingsProductDetailsState digitalSavingsProductDetailsStateB0 = b0(interfaceC3928t5C);
        n2 n2VarK = digitalSavingsFragment.K();
        boolean zG2 = interfaceC3901q.G(n2VarK);
        Object objE2 = interfaceC3901q.E();
        if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new d(n2VarK);
            interfaceC3901q.w(objE2);
        }
        g40.g gVar = (g40.g) objE2;
        n2 n2VarK2 = digitalSavingsFragment.K();
        boolean zG3 = interfaceC3901q.G(n2VarK2);
        Object objE3 = interfaceC3901q.E();
        if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new e(n2VarK2);
            interfaceC3901q.w(objE3);
        }
        g40.g gVar2 = (g40.g) objE3;
        n2 n2VarK3 = digitalSavingsFragment.K();
        boolean zG4 = interfaceC3901q.G(n2VarK3);
        Object objE4 = interfaceC3901q.E();
        if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new f(n2VarK3);
            interfaceC3901q.w(objE4);
        }
        g40.g gVar3 = (g40.g) objE4;
        z30.a aVar = (z30.a) gVar;
        boolean zG5 = interfaceC3901q.G(digitalSavingsFragment) | interfaceC3901q.G(c1876s1);
        Object objE5 = interfaceC3901q.E();
        if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new z30.a() { // from class: zb0.j0
                @Override // z30.a
                public final Object invoke() {
                    return DigitalSavingsFragment.d0(this.f92635a, c1876s1);
                }
            };
            interfaceC3901q.w(objE5);
        }
        z30.a aVar2 = (z30.a) objE5;
        p pVar = (p) gVar3;
        z30.a aVar3 = (z30.a) gVar2;
        boolean zG6 = interfaceC3901q.G(digitalSavingsFragment);
        Object objE6 = interfaceC3901q.E();
        if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
            objE6 = new z30.a() { // from class: zb0.k0
                @Override // z30.a
                public final Object invoke() {
                    return DigitalSavingsFragment.e0(this.f92650a);
                }
            };
            interfaceC3901q.w(objE6);
        }
        j2.q(digitalSavingsUiStateZ, listA0, aVar, digitalSavingsProductDetailsStateB0, aVar2, pVar, aVar3, (z30.a) objE6, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    private static final DigitalSavingsUiState Z(InterfaceC3928t5<DigitalSavingsUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final List<ProductUiState> a0(InterfaceC3928t5<? extends List<ProductUiState>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final DigitalSavingsProductDetailsState b0(InterfaceC3928t5<DigitalSavingsProductDetailsState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(DigitalSavingsFragment digitalSavingsFragment, C1876s1 c1876s1) {
        digitalSavingsFragment.I(c1876s1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(DigitalSavingsFragment digitalSavingsFragment, C1876s1 c1876s1) {
        digitalSavingsFragment.I(c1876s1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(DigitalSavingsFragment digitalSavingsFragment) {
        androidx.navigation.fragment.a.a(digitalSavingsFragment).V();
        u activity = digitalSavingsFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.m1();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(final DigitalSavingsFragment digitalSavingsFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2143848679, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsFragment.kt:162)");
            }
            boolean zG = interfaceC3901q.G(digitalSavingsFragment);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: zb0.q0
                    @Override // z30.a
                    public final Object invoke() {
                        return DigitalSavingsFragment.g0(this.f92825a);
                    }
                };
                interfaceC3901q.w(objE);
            }
            jg.b(false, false, true, null, null, (z30.a) objE, interfaceC3901q, 384, 27);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(DigitalSavingsFragment digitalSavingsFragment) {
        androidx.navigation.fragment.a.a(digitalSavingsFragment).V();
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(-851861535, true, new p() { // from class: zb0.n0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return DigitalSavingsFragment.N(this.f92692a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        M().c0();
    }
}
