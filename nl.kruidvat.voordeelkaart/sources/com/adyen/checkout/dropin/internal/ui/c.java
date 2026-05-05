package com.adyen.checkout.dropin.internal.ui;

import android.os.Bundle;
import android.view.View;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.threeds2.R;
import df.l;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;
import sf.b;

/* JADX INFO: compiled from: BaseComponentDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002:\u0002 \"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u001f\u0010\r\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\bJ!\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\t2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0012J\u001b\u0010#\u001a\u00020\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b#\u0010\u000eJ\u0015\u0010$\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u0012R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010\b\"\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010>R\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/c;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "Ldf/l;", "Ldf/o;", "<init>", "()V", "", "N", "()Z", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "componentState", "Q", "(Ldf/o;)V", "Ldf/m;", "componentError", "M", "(Ldf/m;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "B", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "state", "p", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "b", "O", "J", "Lcom/adyen/checkout/components/core/PaymentMethod;", "d", "Lcom/adyen/checkout/components/core/PaymentMethod;", "G", "()Lcom/adyen/checkout/components/core/PaymentMethod;", "setPaymentMethod", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "paymentMethod", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "e", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "setStoredPaymentMethod", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "storedPaymentMethod", "Lef/r;", "f", "Lef/r;", "E", "()Lef/r;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lef/r;)V", "component", "g", "Z", "K", "setStoredPayment", "(Z)V", "isStoredPayment", "h", "navigatedFromPreselected", "Lcom/adyen/checkout/dropin/internal/ui/c$b;", "F", "()Lcom/adyen/checkout/dropin/internal/ui/c$b;", "navigationSource", "Ljg/o;", "I", "()Ljg/o;", "toolbarMode", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c extends f implements df.l<df.o<?>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private PaymentMethod paymentMethod = new PaymentMethod(null, null, null, null, null, null, null, null, null, 511, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private StoredPaymentMethod storedPaymentMethod = new StoredPaymentMethod(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public ef.r component;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isStoredPayment;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean navigatedFromPreselected;

    /* JADX INFO: compiled from: BaseComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/c$a;", "Lcom/adyen/checkout/dropin/internal/ui/c;", "T", "", "Ljava/lang/Class;", "classes", "<init>", "(Ljava/lang/Class;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "a", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Lcom/adyen/checkout/dropin/internal/ui/c;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "", "navigatedFromPreselected", "b", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Z)Lcom/adyen/checkout/dropin/internal/ui/c;", "Ljava/lang/Class;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class a<T extends c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Class<T> classes;

        public a(Class<T> classes) {
            kotlin.jvm.internal.s.i(classes, "classes");
            this.classes = classes;
        }

        public final T a(PaymentMethod paymentMethod) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
            Bundle bundle = new Bundle();
            bundle.putParcelable("PAYMENT_METHOD", paymentMethod);
            T tNewInstance = this.classes.getDeclaredConstructor(null).newInstance(null);
            tNewInstance.setArguments(bundle);
            kotlin.jvm.internal.s.f(tNewInstance);
            return tNewInstance;
        }

        public final T b(StoredPaymentMethod storedPaymentMethod, boolean navigatedFromPreselected) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
            Bundle bundle = new Bundle();
            bundle.putParcelable("STORED_PAYMENT_METHOD", storedPaymentMethod);
            bundle.putBoolean("NAVIGATED_FROM_PRESELECTED", navigatedFromPreselected);
            T tNewInstance = this.classes.getDeclaredConstructor(null).newInstance(null);
            tNewInstance.setArguments(bundle);
            kotlin.jvm.internal.s.f(tNewInstance);
            return tNewInstance;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: BaseComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/c$b;", "", "<init>", "(Ljava/lang/String;I)V", "PRESELECTED_PAYMENT_METHOD", "PAYMENT_METHOD_LIST", "NO_SOURCE", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b PRESELECTED_PAYMENT_METHOD = new b("PRESELECTED_PAYMENT_METHOD", 0);
        public static final b PAYMENT_METHOD_LIST = new b("PAYMENT_METHOD_LIST", 1);
        public static final b NO_SOURCE = new b("NO_SOURCE", 2);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{PRESELECTED_PAYMENT_METHOD, PAYMENT_METHOD_LIST, NO_SOURCE};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class C0223c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13607a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.PRESELECTED_PAYMENT_METHOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.PAYMENT_METHOD_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.NO_SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13607a = iArr;
        }
    }

    /* JADX INFO: compiled from: BaseComponentDialogFragment.kt */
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

    /* JADX INFO: compiled from: BaseComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.a<j0> {
        e(Object obj) {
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

    private final b F() {
        return this.navigatedFromPreselected ? b.PRESELECTED_PAYMENT_METHOD : z().z0() ? b.NO_SOURCE : b.PAYMENT_METHOD_LIST;
    }

    private final void L() {
        try {
        } catch (CheckoutException e11) {
            e = e11;
        }
        try {
            P(this.isStoredPayment ? hg.a.b(this, this.storedPaymentMethod, z().getCheckoutConfiguration(), z().L(), this, z().getAnalyticsManager(), new d(A())) : hg.a.a(this, this.paymentMethod, z().getCheckoutConfiguration(), z().L(), this, z().getAnalyticsManager(), new e(A())));
        } catch (CheckoutException e12) {
            e = e12;
            J(new df.m(e));
        }
    }

    private final void M(df.m componentError) {
        sf.a aVar = sf.a.ERROR;
        CheckoutException exception = componentError.getException();
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "ComponentError", exception);
        }
        J(componentError);
    }

    private final boolean N() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onBackPressed - " + this.navigatedFromPreselected, null);
        }
        int i11 = C0223c.f13607a[F().ordinal()];
        if (i11 == 1) {
            A().r();
        } else if (i11 == 2) {
            A().w();
        } else if (i11 == 3) {
            A().u();
        }
        return true;
    }

    private final void Q(df.o<? extends PaymentMethodDetails> componentState) {
        try {
            if (!componentState.isValid()) {
                throw new CheckoutException("PaymentComponentState are not valid.", null, 2, null);
            }
            O(componentState);
        } catch (CheckoutException e11) {
            J(new df.m(e11));
        }
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        return N();
    }

    public final ef.r E() {
        ef.r rVar = this.component;
        if (rVar != null) {
            return rVar;
        }
        kotlin.jvm.internal.s.y("component");
        return null;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final PaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final StoredPaymentMethod getStoredPaymentMethod() {
        return this.storedPaymentMethod;
    }

    protected final jg.o I() {
        int i11 = C0223c.f13607a[F().ordinal()];
        if (i11 == 1) {
            return jg.o.BACK_BUTTON;
        }
        if (i11 == 2) {
            return jg.o.BACK_BUTTON;
        }
        if (i11 == 3) {
            return jg.o.CLOSE_BUTTON;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void J(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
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

    /* JADX INFO: renamed from: K, reason: from getter */
    protected final boolean getIsStoredPayment() {
        return this.isStoredPayment;
    }

    public void O(df.o<?> componentState) {
        kotlin.jvm.internal.s.i(componentState, "componentState");
        A().i(componentState);
    }

    public final void P(ef.r rVar) {
        kotlin.jvm.internal.s.i(rVar, "<set-?>");
        this.component = rVar;
    }

    @Override // df.l
    public void a(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        throw new IllegalStateException("This event should not be used in drop-in");
    }

    @Override // df.l
    public void b(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        M(componentError);
    }

    @Override // df.l
    public void c(String str, sf.f fVar) {
        l.a.a(this, str, fVar);
    }

    @Override // df.l
    public void j(df.o<?> oVar) {
        l.a.b(this, oVar);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            StoredPaymentMethod storedPaymentMethod = (StoredPaymentMethod) arguments.getParcelable("STORED_PAYMENT_METHOD");
            if (storedPaymentMethod == null) {
                storedPaymentMethod = this.storedPaymentMethod;
            } else {
                kotlin.jvm.internal.s.f(storedPaymentMethod);
            }
            this.storedPaymentMethod = storedPaymentMethod;
            PaymentMethod paymentMethod = (PaymentMethod) arguments.getParcelable("PAYMENT_METHOD");
            if (paymentMethod == null) {
                paymentMethod = this.paymentMethod;
            } else {
                kotlin.jvm.internal.s.f(paymentMethod);
            }
            this.paymentMethod = paymentMethod;
            String type = this.storedPaymentMethod.getType();
            this.isStoredPayment = !(type == null || type.length() == 0);
            this.navigatedFromPreselected = arguments.getBoolean("NAVIGATED_FROM_PRESELECTED", false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        L();
    }

    @Override // df.l
    public void p(df.o<?> state) {
        kotlin.jvm.internal.s.i(state, "state");
        Q(state);
    }
}
