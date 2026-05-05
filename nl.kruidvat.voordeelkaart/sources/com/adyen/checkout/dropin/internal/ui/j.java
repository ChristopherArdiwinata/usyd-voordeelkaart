package com.adyen.checkout.dropin.internal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.ui.core.AdyenComponentView;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import ol.e0;
import sf.b;
import xg.GiftCardComponentState;
import xg.c;

/* JADX INFO: compiled from: GiftCardComponentDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002,.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u001b\u0010$\u001a\u00020\u00052\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010\u000fJ\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0012J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/j;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "Lxg/c;", "<init>", "()V", "Ll30/j0;", "J", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lef/r;", "component", "F", "(Lef/r;)V", "Ldf/m;", "componentError", "I", "(Ldf/m;)V", "", "O", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "q", "Ldf/o;", "paymentComponentState", "r", "(Ldf/o;)V", "Lxg/d;", "state", "N", "(Lxg/d;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "b", "B", "onDestroyView", "Lfg/h;", "d", "Lfg/h;", "_binding", "Lcom/adyen/checkout/components/core/PaymentMethod;", "e", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lxg/b;", "f", "Lxg/b;", "giftCardComponent", "G", "()Lfg/h;", "binding", "Lcom/adyen/checkout/dropin/internal/ui/j$b;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lcom/adyen/checkout/dropin/internal/ui/j$b;", "navigationSource", "g", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends f implements xg.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private fg.h _binding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private xg.b giftCardComponent;

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GiftCardComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/j$a;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/dropin/internal/ui/j;", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Lcom/adyen/checkout/dropin/internal/ui/j;", "", "PAYMENT_METHOD", "Ljava/lang/String;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a(PaymentMethod paymentMethod) {
            kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
            Bundle bundle = new Bundle();
            bundle.putParcelable("PAYMENT_METHOD", paymentMethod);
            j jVar = new j();
            jVar.setArguments(bundle);
            return jVar;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: GiftCardComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/j$b;", "", "<init>", "(Ljava/lang/String;I)V", "PAYMENT_METHOD_LIST", "NO_SOURCE", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b PAYMENT_METHOD_LIST = new b("PAYMENT_METHOD_LIST", 0);
        public static final b NO_SOURCE = new b("NO_SOURCE", 1);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{PAYMENT_METHOD_LIST, NO_SOURCE};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: GiftCardComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13684a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.PAYMENT_METHOD_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.NO_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13684a = iArr;
        }
    }

    /* JADX INFO: compiled from: GiftCardComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.a<j0> {
        d(Object obj) {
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

    private final void F(ef.r component) {
        xg.b bVar = null;
        if (!(component instanceof e0)) {
            throw new CheckoutException("Attached component is not viewable", null, 2, null);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        G().f30386c.g((e0) component, viewLifecycleOwner);
        xg.b bVar2 = this.giftCardComponent;
        if (bVar2 == null) {
            kotlin.jvm.internal.s.y("giftCardComponent");
        } else {
            bVar = bVar2;
        }
        if (bVar.o()) {
            AdyenComponentView giftCardView = G().f30386c;
            kotlin.jvm.internal.s.h(giftCardView, "giftCardView");
            rl.m.f(giftCardView);
        }
    }

    private final fg.h G() {
        fg.h hVar = this._binding;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final b H() {
        return z().z0() ? b.NO_SOURCE : b.PAYMENT_METHOD_LIST;
    }

    private final void I(df.m componentError) {
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, componentError.a(), null);
        }
        f.a aVarA = A();
        String string = getString(kl.h.f44852f);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        aVarA.s(null, string, componentError.a(), true);
    }

    private final void J() {
        jg.o oVar;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = G().f30385b;
        PaymentMethod paymentMethod = this.paymentMethod;
        if (paymentMethod == null) {
            kotlin.jvm.internal.s.y("paymentMethod");
            paymentMethod = null;
        }
        dropInBottomSheetToolbar.setTitle(paymentMethod.getName());
        dropInBottomSheetToolbar.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.j.K(this.f42153a, view);
            }
        });
        int i11 = c.f13684a[H().ordinal()];
        if (i11 == 1) {
            oVar = jg.o.BACK_BUTTON;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            oVar = jg.o.CLOSE_BUTTON;
        }
        dropInBottomSheetToolbar.setMode(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(j this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.O();
    }

    private final void L() {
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
                ef.r rVarA = hg.a.a(this, paymentMethod, z().getCheckoutConfiguration(), z().L(), this, z().getAnalyticsManager(), new d(A()));
                kotlin.jvm.internal.s.g(rVarA, "null cannot be cast to non-null type com.adyen.checkout.giftcard.GiftCardComponent");
                this.giftCardComponent = (xg.b) rVarA;
            } catch (CheckoutException e11) {
                e = e11;
                I(new df.m(e));
            } catch (ClassCastException unused) {
                throw new CheckoutException("Component is not GiftCardComponent", null, 2, null);
            }
        } catch (CheckoutException e12) {
            e = e12;
        } catch (ClassCastException unused2) {
        }
    }

    private final boolean O() {
        int i11 = c.f13684a[H().ordinal()];
        if (i11 == 1) {
            A().w();
        } else if (i11 == 2) {
            A().u();
        }
        return true;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        return O();
    }

    @Override // df.l
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void j(GiftCardComponentState giftCardComponentState) {
        c.a.b(this, giftCardComponentState);
    }

    @Override // df.l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void p(GiftCardComponentState state) {
        kotlin.jvm.internal.s.i(state, "state");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onSubmit", null);
        }
    }

    @Override // df.l
    public void a(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onAdditionalDetails", null);
        }
    }

    @Override // df.l
    public void b(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onError", null);
        }
        I(componentError);
    }

    @Override // df.l
    public void c(String str, sf.f fVar) {
        c.a.a(this, str, fVar);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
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
            this.paymentMethod = paymentMethod;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        this._binding = fg.h.c(inflater, container, false);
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
        xg.b bVar = null;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onViewCreated", null);
        }
        J();
        try {
            L();
            xg.b bVar2 = this.giftCardComponent;
            if (bVar2 == null) {
                kotlin.jvm.internal.s.y("giftCardComponent");
            } else {
                bVar = bVar2;
            }
            F(bVar);
        } catch (CheckoutException e11) {
            I(new df.m(e11));
        }
    }

    @Override // xg.c
    public void q() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onRequestOrder", null);
        }
    }

    @Override // xg.c
    public void r(df.o<?> paymentComponentState) {
        kotlin.jvm.internal.s.i(paymentComponentState, "paymentComponentState");
        if (!(paymentComponentState instanceof GiftCardComponentState)) {
            throw new CheckoutException("paymentComponentState is not an instance of GiftCardComponentState.", null, 2, null);
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = j.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onBalanceCheck", null);
        }
        A().v((GiftCardComponentState) paymentComponentState);
    }
}
