package xj;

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
import of.ButtonComponentParams;
import of.DropInOverrideParams;
import of.f;
import of.h;
import ol.w;
import pf.q;
import vj.PayToComponentState;

/* JADX INFO: compiled from: PayToComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00062 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00072 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jg\u0010)\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*Jg\u0010+\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lxj/a;", "Lmf/c;", "Lvj/a;", "Lvj/c;", "Lvj/b;", "Ldf/l;", "Lmf/e;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "h", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "i", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "l", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lvj/a;", "m", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lvj/a;", "", "n", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "o", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "payto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.c<vj.a, vj.c, PayToComponentState, l<PayToComponentState>>, e<vj.a, vj.c, PayToComponentState, l<PayToComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: xj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayToComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lvj/b;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1295a extends u implements z30.l<s<PayToComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vj.a f87607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<PayToComponentState> f87608c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1295a(vj.a aVar, l<PayToComponentState> lVar) {
            super(1);
            this.f87607b = aVar;
            this.f87608c = lVar;
        }

        public final void a(s<PayToComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f87607b.t().r(it, this.f87608c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<PayToComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lvj/b;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s<PayToComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vj.a f87609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<PayToComponentState> f87610c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(vj.a aVar, l<PayToComponentState> lVar) {
            super(1);
            this.f87609b = aVar;
            this.f87610c = lVar;
        }

        public final void a(s<PayToComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f87609b.t().r(it, this.f87610c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<PayToComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PayToComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lvj/a;", "a", "(Landroidx/lifecycle/s0;)Lvj/a;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<s0, vj.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f87611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f87612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f87613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f87614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f87615f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f87611b = iVar;
            this.f87612c = aVar;
            this.f87613d = application;
            this.f87614e = paymentMethod;
            this.f87615f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final vj.a invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ButtonComponentParams buttonComponentParamsA = new f(new h()).a(this.f87611b, this.f87612c.localeProvider.a(this.f87613d), this.f87612c.dropInOverrideParams, null, vj.d.a(this.f87611b));
            ff.b bVarB = this.f87612c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f87613d;
                String type = this.f87614e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(buttonComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            yj.a aVar = new yj.a(new v(null, 1, null), this.f87614e, this.f87615f, buttonComponentParamsA, bVar, new w(savedStateHandle), new mf.b(bVar));
            dd.c cVarE = new cd.b(bVar, this.f87612c.dropInOverrideParams, null, 4, null).e(this.f87611b, savedStateHandle, this.f87613d);
            return new vj.a(aVar, cVarE, new bd.c(cVarE, aVar), new o());
        }
    }

    /* JADX INFO: compiled from: PayToComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lvj/a;", "a", "(Landroidx/lifecycle/s0;)Lvj/a;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<s0, vj.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f87616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f87617c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f87618d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ StoredPaymentMethod f87619e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f87620f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i iVar, a aVar, Application application, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f87616b = iVar;
            this.f87617c = aVar;
            this.f87618d = application;
            this.f87619e = storedPaymentMethod;
            this.f87620f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final vj.a invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ButtonComponentParams buttonComponentParamsA = new of.f(new h()).a(this.f87616b, this.f87617c.localeProvider.a(this.f87618d), this.f87617c.dropInOverrideParams, null, vj.d.a(this.f87616b));
            ff.b bVarB = this.f87617c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f87618d;
                String type = this.f87619e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(buttonComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            yj.e eVar = new yj.e(new v(null, 1, null), this.f87619e, this.f87620f, buttonComponentParamsA, bVar, new mf.b(bVar));
            dd.c cVarE = new cd.b(bVar, this.f87617c.dropInOverrideParams, null, 4, null).e(this.f87616b, savedStateHandle, this.f87618d);
            return new vj.a(eVar, cVarE, new bd.c(cVarE, eVar), new o());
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
    public vj.a a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<PayToComponentState> lVar, OrderRequest orderRequest, String str) {
        return (vj.a) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public vj.a c(Fragment fragment, StoredPaymentMethod storedPaymentMethod, i iVar, l<PayToComponentState> lVar, OrderRequest orderRequest, String str) {
        return (vj.a) e.a.a(this, fragment, storedPaymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public vj.a d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<PayToComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        h(paymentMethod);
        vj.a aVar = (vj.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new c(checkoutConfiguration, this, application, paymentMethod, order))), key, vj.a.class);
        aVar.u(lifecycleOwner, new C1295a(aVar, componentCallback));
        return aVar;
    }

    @Override // mf.e
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public vj.a b(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, StoredPaymentMethod storedPaymentMethod, i checkoutConfiguration, Application application, l<PayToComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        i(storedPaymentMethod);
        vj.a aVar = (vj.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new d(checkoutConfiguration, this, application, storedPaymentMethod, order))), key, vj.a.class);
        aVar.u(lifecycleOwner, new b(aVar, componentCallback));
        return aVar;
    }

    public boolean n(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(vj.a.f81106i, paymentMethod.getType());
    }

    public boolean o(StoredPaymentMethod storedPaymentMethod) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        return kotlin.collections.u.h0(vj.a.f81106i, storedPaymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
