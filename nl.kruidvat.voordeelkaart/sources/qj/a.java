package qj;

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
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.c;
import mf.e;
import nj.PayByBankUSComponentState;
import of.ButtonComponentParams;
import of.DropInOverrideParams;
import of.f;
import of.h;
import ol.w;
import pf.q;

/* JADX INFO: compiled from: PayByBankUSComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00062 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00072 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jg\u0010)\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*Jg\u0010+\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lqj/a;", "Lmf/c;", "Lnj/a;", "Lnj/c;", "Lnj/b;", "Ldf/l;", "Lmf/e;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "h", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "i", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "l", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lnj/a;", "m", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lnj/a;", "", "n", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "o", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "paybybank-us_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.c<nj.a, nj.c, PayByBankUSComponentState, l<PayByBankUSComponentState>>, e<nj.a, nj.c, PayByBankUSComponentState, l<PayByBankUSComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: qj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayByBankUSComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lnj/b;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0983a extends u implements z30.l<s<PayByBankUSComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nj.a f63297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<PayByBankUSComponentState> f63298c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0983a(nj.a aVar, l<PayByBankUSComponentState> lVar) {
            super(1);
            this.f63297b = aVar;
            this.f63298c = lVar;
        }

        public final void a(s<PayByBankUSComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f63297b.t().r(it, this.f63298c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<PayByBankUSComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayByBankUSComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lnj/b;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s<PayByBankUSComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nj.a f63299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<PayByBankUSComponentState> f63300c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(nj.a aVar, l<PayByBankUSComponentState> lVar) {
            super(1);
            this.f63299b = aVar;
            this.f63300c = lVar;
        }

        public final void a(s<PayByBankUSComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f63299b.t().r(it, this.f63300c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<PayByBankUSComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayByBankUSComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lnj/a;", "a", "(Landroidx/lifecycle/s0;)Lnj/a;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<s0, nj.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f63301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f63302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f63303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f63304e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f63305f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f63301b = iVar;
            this.f63302c = aVar;
            this.f63303d = application;
            this.f63304e = paymentMethod;
            this.f63305f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nj.a invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ButtonComponentParams buttonComponentParamsA = new f(new h()).a(this.f63301b, this.f63302c.localeProvider.a(this.f63303d), this.f63302c.dropInOverrideParams, null, nj.d.a(this.f63301b));
            ff.b bVarB = this.f63302c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f63303d;
                String type = this.f63304e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(buttonComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            pj.a aVar = new pj.a(new v(null, 1, null), this.f63304e, this.f63305f, buttonComponentParamsA, bVar, new w(savedStateHandle), new mf.b(bVar));
            dd.c cVarE = new cd.b(bVar, this.f63302c.dropInOverrideParams, null, 4, null).e(this.f63301b, savedStateHandle, this.f63303d);
            return new nj.a(aVar, cVarE, new bd.c(cVarE, aVar), new o());
        }
    }

    /* JADX INFO: compiled from: PayByBankUSComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lnj/a;", "a", "(Landroidx/lifecycle/s0;)Lnj/a;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<s0, nj.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f63306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f63307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f63308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ StoredPaymentMethod f63309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f63310f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i iVar, a aVar, Application application, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f63306b = iVar;
            this.f63307c = aVar;
            this.f63308d = application;
            this.f63309e = storedPaymentMethod;
            this.f63310f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nj.a invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ButtonComponentParams buttonComponentParamsA = new of.f(new h()).a(this.f63306b, this.f63307c.localeProvider.a(this.f63308d), this.f63307c.dropInOverrideParams, null, nj.d.a(this.f63306b));
            ff.b bVarB = this.f63307c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f63308d;
                String type = this.f63309e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(buttonComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            pj.e eVar = new pj.e(new v(null, 1, null), this.f63309e, this.f63310f, buttonComponentParamsA, bVar, new mf.b(bVar));
            dd.c cVarE = new cd.b(bVar, this.f63307c.dropInOverrideParams, null, 4, null).e(this.f63306b, savedStateHandle, this.f63308d);
            return new nj.a(eVar, cVarE, new bd.c(cVarE, eVar), new o());
        }
    }

    public a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c localeProvider) {
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.localeProvider = localeProvider;
    }

    private final void h(PaymentMethod paymentMethod) {
        if (n(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    private final void i(StoredPaymentMethod storedPaymentMethod) {
        if (o(storedPaymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + storedPaymentMethod.getType(), null, 2, null);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public nj.a a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<PayByBankUSComponentState> lVar, OrderRequest orderRequest, String str) {
        return (nj.a) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public nj.a c(Fragment fragment, StoredPaymentMethod storedPaymentMethod, i iVar, l<PayByBankUSComponentState> lVar, OrderRequest orderRequest, String str) {
        return (nj.a) e.a.a(this, fragment, storedPaymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public nj.a d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<PayByBankUSComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        h(paymentMethod);
        nj.a aVar = (nj.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new c(checkoutConfiguration, this, application, paymentMethod, order))), key, nj.a.class);
        aVar.u(lifecycleOwner, new C0983a(aVar, componentCallback));
        return aVar;
    }

    @Override // mf.e
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public nj.a b(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, StoredPaymentMethod storedPaymentMethod, i checkoutConfiguration, Application application, l<PayByBankUSComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        i(storedPaymentMethod);
        nj.a aVar = (nj.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new d(checkoutConfiguration, this, application, storedPaymentMethod, order))), key, nj.a.class);
        aVar.u(lifecycleOwner, new b(aVar, componentCallback));
        return aVar;
    }

    public boolean n(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(nj.a.f52753i, paymentMethod.getType());
    }

    public boolean o(StoredPaymentMethod storedPaymentMethod) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        return kotlin.collections.u.h0(nj.a.f52753i, storedPaymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
