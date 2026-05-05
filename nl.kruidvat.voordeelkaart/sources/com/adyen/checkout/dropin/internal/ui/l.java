package com.adyen.checkout.dropin.internal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u0;
import androidx.view.C1406m;
import androidx.view.C1418y;
import androidx.view.InterfaceC1410q;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.ui.core.AdyenComponentView;
import com.adyen.threeds2.R;
import df.l;
import gh.GooglePayComponentState;
import jg.a0;
import jg.b0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import l30.j0;
import sf.b;

/* JADX INFO: compiled from: GooglePayComponentDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 E2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010\u0010J\u000f\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010\u0013J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/l;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "Ldf/l;", "Lgh/h;", "<init>", "()V", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "N", "Ljg/a0;", "event", "K", "(Ljg/a0;)V", "Ldf/m;", "componentError", "J", "(Ldf/m;)V", "", "R", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "state", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lgh/h;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "b", "B", "onDestroyView", "Lfg/i;", "d", "Lfg/i;", "_binding", "Ljg/b0;", "e", "Ll30/m;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Ljg/b0;", "googlePayViewModel", "Lcom/adyen/checkout/components/core/PaymentMethod;", "f", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lgh/g;", "g", "Lgh/g;", "component", "G", "()Lfg/i;", "binding", "Ljg/o;", "I", "()Ljg/o;", "toolbarMode", "h", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l extends com.adyen.checkout.dropin.internal.ui.f implements df.l<GooglePayComponentState> {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private fg.i _binding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m googlePayViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private gh.g component;

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GooglePayComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/l$a;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/dropin/internal/ui/l;", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Lcom/adyen/checkout/dropin/internal/ui/l;", "", "PAYMENT_METHOD", "Ljava/lang/String;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a(PaymentMethod paymentMethod) {
            kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
            Bundle bundle = new Bundle();
            bundle.putParcelable("PAYMENT_METHOD", paymentMethod);
            l lVar = new l();
            lVar.setArguments(bundle);
            return lVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: GooglePayComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<j0> {
        b(Object obj) {
            super(0, obj, f.a.class, "onRedirect", "onRedirect()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((f.a) this.receiver).p();
        }
    }

    /* JADX INFO: compiled from: GooglePayComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class c extends kotlin.jvm.internal.a implements z30.p<jg.a0, Continuation<? super j0>, Object> {
        c(Object obj) {
            super(2, obj, l.class, "handleEvent", "handleEvent(Lcom/adyen/checkout/dropin/internal/ui/GooglePayFragmentEvent;)V", 4);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jg.a0 a0Var, Continuation<? super j0> continuation) {
            return l.Q((l) this.f45098a, a0Var, continuation);
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 9, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13694b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f13694b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f13694b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "a", "()Landroidx/lifecycle/g1;"}, k = 3, mv = {1, 9, 0})
    public static final class e extends kotlin.jvm.internal.u implements z30.a<g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13695b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(z30.a aVar) {
            super(0);
            this.f13695b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g1 invoke() {
            return (g1) this.f13695b.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {1, 9, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l30.m f13696b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(l30.m mVar) {
            super(0);
            this.f13696b = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return u0.c(this.f13696b).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {1, 9, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f13698c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(z30.a aVar, l30.m mVar) {
            super(0);
            this.f13697b = aVar;
            this.f13698c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f13697b;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            g1 g1VarC = u0.c(this.f13698c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {1, 9, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f13700c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment, l30.m mVar) {
            super(0);
            this.f13699b = fragment;
            this.f13700c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            g1 g1VarC = u0.c(this.f13700c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return (interfaceC1410q == null || (defaultViewModelProviderFactory = interfaceC1410q.getDefaultViewModelProviderFactory()) == null) ? this.f13699b.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public l() {
        l30.m mVarA = l30.n.a(l30.q.NONE, new e(new d(this)));
        this.googlePayViewModel = u0.b(this, o0.c(b0.class), new f(mVarA), new g(null, mVarA), new h(this, mVarA));
    }

    private final fg.i G() {
        fg.i iVar = this._binding;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final b0 H() {
        return (b0) this.googlePayViewModel.getValue();
    }

    private final jg.o I() {
        return z().z0() ? jg.o.CLOSE_BUTTON : jg.o.BACK_BUTTON;
    }

    private final void J(df.m componentError) {
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = l.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, componentError.a(), null);
        }
        R();
    }

    private final void K(jg.a0 event) {
        if (event instanceof a0.a) {
            gh.g gVar = this.component;
            if (gVar == null) {
                kotlin.jvm.internal.s.y("component");
                gVar = null;
            }
            gVar.v();
        }
    }

    private final void L() {
        DropInBottomSheetToolbar dropInBottomSheetToolbar = G().f30388b;
        PaymentMethod paymentMethod = this.paymentMethod;
        if (paymentMethod == null) {
            kotlin.jvm.internal.s.y("paymentMethod");
            paymentMethod = null;
        }
        dropInBottomSheetToolbar.setTitle(paymentMethod.getName());
        dropInBottomSheetToolbar.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.l.M(this.f42157a, view);
            }
        });
        dropInBottomSheetToolbar.setMode(I());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(l this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.B();
    }

    private final void N() {
        PaymentMethod paymentMethod;
        try {
            PaymentMethod paymentMethod2 = this.paymentMethod;
            if (paymentMethod2 == null) {
                kotlin.jvm.internal.s.y("paymentMethod");
                paymentMethod = null;
            } else {
                paymentMethod = paymentMethod2;
            }
            try {
                ef.r rVarA = hg.a.a(this, paymentMethod, z().getCheckoutConfiguration(), z().L(), this, z().getAnalyticsManager(), new b(A()));
                kotlin.jvm.internal.s.g(rVarA, "null cannot be cast to non-null type com.adyen.checkout.googlepay.GooglePayComponent");
                this.component = (gh.g) rVarA;
            } catch (CheckoutException e11) {
                e = e11;
                J(new df.m(e));
            } catch (ClassCastException unused) {
                throw new CheckoutException("Component is not GooglePayComponent", null, 2, null);
            }
        } catch (CheckoutException e12) {
            e = e12;
        } catch (ClassCastException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object Q(l lVar, jg.a0 a0Var, Continuation continuation) {
        lVar.K(a0Var);
        return j0.f45804a;
    }

    private final boolean R() {
        if (z().z0()) {
            A().u();
            return true;
        }
        A().w();
        return true;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = l.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onBackPressed", null);
        }
        return R();
    }

    @Override // df.l
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void j(GooglePayComponentState googlePayComponentState) {
        l.a.b(this, googlePayComponentState);
    }

    @Override // df.l
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void p(GooglePayComponentState state) {
        kotlin.jvm.internal.s.i(state, "state");
        A().i(state);
    }

    @Override // df.l
    public void a(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        throw new IllegalStateException("This event should not be used in drop-in");
    }

    @Override // df.l
    public void b(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        J(componentError);
    }

    @Override // df.l
    public void c(String str, sf.f fVar) {
        l.a.a(this, str, fVar);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = l.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCreate", null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            PaymentMethod paymentMethod = (PaymentMethod) arguments.getParcelable("PAYMENT_METHOD");
            if (paymentMethod == null) {
                throw new IllegalArgumentException("Payment method is null");
            }
            kotlin.jvm.internal.s.f(paymentMethod);
            this.paymentMethod = paymentMethod;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = l.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCreateView", null);
        }
        this._binding = fg.i.c(inflater, container, false);
        LinearLayout root = G().getRoot();
        kotlin.jvm.internal.s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = l.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onViewCreated", null);
        }
        L();
        N();
        AdyenComponentView adyenComponentView = G().f30389c;
        gh.g gVar = this.component;
        if (gVar == null) {
            kotlin.jvm.internal.s.y("component");
            gVar = null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        adyenComponentView.g(gVar, viewLifecycleOwner);
        H().v();
        i70.g gVarB = C1406m.b(i70.i.P(H().t(), new c(this)), getViewLifecycleOwner().getLifecycle(), null, 2, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        i70.i.K(gVarB, C1418y.a(viewLifecycleOwner2));
    }
}
