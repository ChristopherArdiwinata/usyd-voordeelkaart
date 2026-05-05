package vc;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.g1;
import androidx.view.s0;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import df.i;
import df.l;
import ef.o;
import ef.s;
import ef.v;
import ff.f;
import kf.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.c;
import mf.e;
import of.DropInOverrideParams;
import of.h;
import ol.w;
import pf.q;
import tc.ACHDirectDebitComponentState;
import xc.ACHDirectDebitComponentParams;

/* JADX INFO: compiled from: ACHDirectDebitComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00062 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00072 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJG\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019H\u0002¢\u0006\u0004\b \u0010!J=\u0010*\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020,2\u0006\u0010/\u001a\u00020\u001eH\u0002¢\u0006\u0004\b0\u00101Jg\u0010;\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u00192\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<Jg\u0010=\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u0010/\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u00192\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020?2\u0006\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\bB\u0010CR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lvc/a;", "Lmf/c;", "Ltc/b;", "Ltc/d;", "Ltc/c;", "Ldf/l;", "Lmf/e;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lxc/a;", "componentParams", "Ltf/b;", "httpClient", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lwc/d;", "n", "(Lcom/adyen/checkout/components/core/PaymentMethod;Landroidx/lifecycle/s0;Lxc/a;Lff/b;Ltf/b;Lcom/adyen/checkout/components/core/OrderRequest;)Lwc/d;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "Lwc/e;", "o", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lxc/a;Lff/b;Lcom/adyen/checkout/components/core/OrderRequest;)Lwc/e;", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "Lwc/b;", "delegate", "Lef/l;", "componentEventHandler", "m", "(Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;Lwc/b;Lef/l;)Ltc/b;", "Ll30/j0;", "k", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "storedPaymentMethod", "l", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "componentCallback", "", "key", "r", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Ltc/b;", "s", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Ltc/b;", "", "t", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "u", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.c<tc.b, tc.d, ACHDirectDebitComponentState, l<ACHDirectDebitComponentState>>, e<tc.b, tc.d, ACHDirectDebitComponentState, l<ACHDirectDebitComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: vc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ACHDirectDebitComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Ltc/c;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1189a extends u implements z30.l<s<ACHDirectDebitComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tc.b f80489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<ACHDirectDebitComponentState> f80490c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1189a(tc.b bVar, l<ACHDirectDebitComponentState> lVar) {
            super(1);
            this.f80489b = bVar;
            this.f80490c = lVar;
        }

        public final void a(s<ACHDirectDebitComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f80489b.t().r(it, this.f80490c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<ACHDirectDebitComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Ltc/c;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s<ACHDirectDebitComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tc.b f80491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<ACHDirectDebitComponentState> f80492c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(tc.b bVar, l<ACHDirectDebitComponentState> lVar) {
            super(1);
            this.f80491b = bVar;
            this.f80492c = lVar;
        }

        public final void a(s<ACHDirectDebitComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f80491b.t().r(it, this.f80492c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<ACHDirectDebitComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Ltc/b;", "a", "(Landroidx/lifecycle/s0;)Ltc/b;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<s0, tc.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f80493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f80494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f80495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f80496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f80497f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f80493b = iVar;
            this.f80494c = aVar;
            this.f80495d = application;
            this.f80496e = paymentMethod;
            this.f80497f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final tc.b invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ACHDirectDebitComponentParams aCHDirectDebitComponentParamsB = new xc.b(new h()).b(this.f80493b, this.f80494c.localeProvider.a(this.f80495d), this.f80494c.dropInOverrideParams, null);
            tf.b bVarB = tf.d.f73714a.b(aCHDirectDebitComponentParamsB.getEnvironment());
            ff.b bVarB2 = this.f80494c.analyticsManager;
            if (bVarB2 == null) {
                ff.c cVar = new ff.c();
                Application application = this.f80495d;
                String type = this.f80496e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB2 = cVar.b(aCHDirectDebitComponentParamsB, application, new f.PaymentComponent(type), null);
            }
            return this.f80494c.m(this.f80493b, savedStateHandle, this.f80495d, this.f80494c.n(this.f80496e, savedStateHandle, aCHDirectDebitComponentParamsB, bVarB2, bVarB, this.f80497f), new o());
        }
    }

    /* JADX INFO: compiled from: ACHDirectDebitComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Ltc/b;", "a", "(Landroidx/lifecycle/s0;)Ltc/b;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<s0, tc.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f80498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f80499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f80500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ StoredPaymentMethod f80501e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f80502f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i iVar, a aVar, Application application, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f80498b = iVar;
            this.f80499c = aVar;
            this.f80500d = application;
            this.f80501e = storedPaymentMethod;
            this.f80502f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final tc.b invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ACHDirectDebitComponentParams aCHDirectDebitComponentParamsB = new xc.b(new h()).b(this.f80498b, this.f80499c.localeProvider.a(this.f80500d), this.f80499c.dropInOverrideParams, null);
            ff.b bVarB = this.f80499c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f80500d;
                String type = this.f80501e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(aCHDirectDebitComponentParamsB, application, new f.PaymentComponent(type), null);
            }
            return this.f80499c.m(this.f80498b, savedStateHandle, this.f80500d, this.f80499c.o(this.f80501e, aCHDirectDebitComponentParamsB, bVarB, this.f80502f), new o());
        }
    }

    public a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c localeProvider) {
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.localeProvider = localeProvider;
    }

    private final void k(PaymentMethod paymentMethod) {
        if (t(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    private final void l(StoredPaymentMethod storedPaymentMethod) {
        if (u(storedPaymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + storedPaymentMethod.getType(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tc.b m(i checkoutConfiguration, s0 savedStateHandle, Application application, wc.b delegate, ef.l<ACHDirectDebitComponentState> componentEventHandler) {
        dd.c cVarE = new cd.b(this.analyticsManager, this.dropInOverrideParams, null, 4, null).e(checkoutConfiguration, savedStateHandle, application);
        return new tc.b(delegate, cVarE, new bd.c(cVarE, delegate), componentEventHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final wc.d n(PaymentMethod paymentMethod, s0 savedStateHandle, ACHDirectDebitComponentParams componentParams, ff.b analyticsManager, tf.b httpClient, OrderRequest order) {
        return new wc.d(new v(null, 1, null), paymentMethod, analyticsManager, new kf.b(new g(httpClient, null, 2, null)), new nl.c(new nl.b(httpClient, null, 2, null), null, 2, null), new w(savedStateHandle), bg.i.f10357a.a(), componentParams, order, new mf.b(analyticsManager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final wc.e o(StoredPaymentMethod paymentMethod, ACHDirectDebitComponentParams componentParams, ff.b analyticsManager, OrderRequest order) {
        return new wc.e(new v(null, 1, null), paymentMethod, analyticsManager, componentParams, order, new mf.b(analyticsManager));
    }

    @Override // mf.c
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public tc.b a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<ACHDirectDebitComponentState> lVar, OrderRequest orderRequest, String str) {
        return (tc.b) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.e
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public tc.b c(Fragment fragment, StoredPaymentMethod storedPaymentMethod, i iVar, l<ACHDirectDebitComponentState> lVar, OrderRequest orderRequest, String str) {
        return (tc.b) e.a.a(this, fragment, storedPaymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public tc.b d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<ACHDirectDebitComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        k(paymentMethod);
        tc.b bVar = (tc.b) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new c(checkoutConfiguration, this, application, paymentMethod, order))), key, tc.b.class);
        bVar.u(lifecycleOwner, new C1189a(bVar, componentCallback));
        return bVar;
    }

    @Override // mf.e
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public tc.b b(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, StoredPaymentMethod storedPaymentMethod, i checkoutConfiguration, Application application, l<ACHDirectDebitComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        l(storedPaymentMethod);
        tc.b bVar = (tc.b) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new d(checkoutConfiguration, this, application, storedPaymentMethod, order))), key, tc.b.class);
        bVar.u(lifecycleOwner, new b(bVar, componentCallback));
        return bVar;
    }

    public boolean t(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(tc.b.f73464i, paymentMethod.getType());
    }

    public boolean u(StoredPaymentMethod storedPaymentMethod) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        return kotlin.collections.u.h0(tc.b.f73464i, storedPaymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
