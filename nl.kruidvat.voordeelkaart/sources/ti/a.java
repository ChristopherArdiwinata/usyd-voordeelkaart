package ti;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.g1;
import androidx.view.s0;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import df.i;
import df.l;
import df.o;
import ef.s;
import ef.v;
import ff.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.c;
import of.ButtonComponentParams;
import of.DropInOverrideParams;
import of.f;
import of.h;
import ol.w;
import si.a;
import si.b;
import z30.q;

/* JADX INFO: compiled from: OnlineBankingComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0011\b&\u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u0005*\u000e\b\u0003\u0010\b*\b\u0012\u0004\u0012\u00028\u00020\u00072 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\t2 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u000b0\u000bB7\b\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJg\u0010+\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00030\n2\u000e\u0010(\u001a\n\u0018\u00010&j\u0004\u0018\u0001`'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u00028\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H$¢\u0006\u0004\b2\u00103JA\u0010<\u001a\u00028\u00002\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00030:H$¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00028\u0002H$¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020)0@H$¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020)H$¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u0004\u0018\u00018\u00012\u0006\u0010\"\u001a\u00020!H$¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020/2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bG\u0010HR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lti/a;", "Lsi/a;", "ComponentT", "Lsi/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "Lmf/c;", "Ldf/l;", "", "Ljava/lang/Class;", "componentClass", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Ljava/lang/Class;Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "f", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "k", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lsi/a;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "isInputValid", "isReady", "h", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Ldf/o;", "Lui/c;", "delegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "componentEventHandler", "g", "(Lui/c;Ldd/c;Lbd/c;Lef/l;)Lsi/a;", "i", "()Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "", "m", "()Ljava/util/List;", "n", "()Ljava/lang/String;", "l", "(Ldf/i;)Lsi/b;", "o", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "a", "Ljava/lang/Class;", "b", "Lof/k;", "c", "Lff/b;", "d", "Lxf/c;", "online-banking-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a<ComponentT extends si.a<PaymentMethodT, ComponentStateT>, ConfigurationT extends si.b, PaymentMethodT extends IssuerListPaymentMethod, ComponentStateT extends o<PaymentMethodT>> implements c<ComponentT, ConfigurationT, ComponentStateT, l<ComponentStateT>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Class<ComponentT> componentClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: ti.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OnlineBankingComponentProvider.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0005*\u00020\u0004\"\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00030\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lsi/a;", "ComponentT", "Lsi/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "Lef/s;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1109a extends u implements z30.l<s<ComponentStateT>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComponentT f73817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<ComponentStateT> f73818c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1109a(ComponentT componentt, l<ComponentStateT> lVar) {
            super(1);
            this.f73817b = componentt;
            this.f73818c = lVar;
        }

        public final void a(s<ComponentStateT> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f73817b.t().r(it, this.f73818c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Object obj) {
            a((s) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OnlineBankingComponentProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00028\u0000\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0005*\u00020\u0004\"\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lsi/a;", "ComponentT", "Lsi/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "Landroidx/lifecycle/s0;", "savedStateHandle", "a", "(Landroidx/lifecycle/s0;)Lsi/a;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s0, ComponentT> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f73819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<ComponentT, ConfigurationT, PaymentMethodT, ComponentStateT> f73820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f73821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f73822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f73823f;

        /* JADX INFO: renamed from: ti.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OnlineBankingComponentProvider.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00028\u0002\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0005*\u00020\u0004\"\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00020\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lsi/a;", "ComponentT", "Lsi/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "a", "()Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;"}, k = 3, mv = {1, 9, 0})
        static final class C1110a extends u implements z30.a<PaymentMethodT> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a<ComponentT, ConfigurationT, PaymentMethodT, ComponentStateT> f73824b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1110a(a<ComponentT, ConfigurationT, PaymentMethodT, ComponentStateT> aVar) {
                super(0);
                this.f73824b = aVar;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PaymentMethodT invoke() {
                return (PaymentMethodT) this.f73824b.i();
            }
        }

        /* JADX INFO: renamed from: ti.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OnlineBankingComponentProvider.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        /* synthetic */ class C1111b extends p implements q<PaymentComponentData<PaymentMethodT>, Boolean, Boolean, ComponentStateT> {
            C1111b(Object obj) {
                super(3, obj, a.class, "createComponentState", "createComponentState(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Lcom/adyen/checkout/components/core/PaymentComponentState;", 0);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Boolean bool2) {
                return m((PaymentComponentData) obj, bool.booleanValue(), bool2.booleanValue());
            }

            public final ComponentStateT m(PaymentComponentData<PaymentMethodT> p02, boolean z11, boolean z12) {
                kotlin.jvm.internal.s.i(p02, "p0");
                return (ComponentStateT) ((a) this.receiver).h(p02, z11, z12);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i iVar, a<ComponentT, ConfigurationT, PaymentMethodT, ComponentStateT> aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f73819b = iVar;
            this.f73820c = aVar;
            this.f73821d = application;
            this.f73822e = paymentMethod;
            this.f73823f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ComponentT invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ButtonComponentParams buttonComponentParamsA = new f(new h()).a(this.f73819b, ((a) this.f73820c).localeProvider.a(this.f73821d), ((a) this.f73820c).dropInOverrideParams, null, this.f73820c.l(this.f73819b));
            ff.b bVarB = ((a) this.f73820c).analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f73821d;
                String type = this.f73822e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(buttonComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            ui.a aVar = new ui.a(new v(null, 1, null), new rl.i(), this.f73822e, this.f73823f, buttonComponentParamsA, bVar, this.f73820c.n(), new w(savedStateHandle), new C1110a(this.f73820c), new C1111b(this.f73820c), new mf.b(bVar));
            dd.c cVarH = new cd.b(bVar, ((a) this.f73820c).dropInOverrideParams, null, 4, null).e(this.f73819b, savedStateHandle, this.f73821d);
            return (ComponentT) this.f73820c.g(aVar, cVarH, new bd.c(cVarH, aVar), new ef.o());
        }
    }

    public a(Class<ComponentT> componentClass, DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c localeProvider) {
        kotlin.jvm.internal.s.i(componentClass, "componentClass");
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.componentClass = componentClass;
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.localeProvider = localeProvider;
    }

    private final void f(PaymentMethod paymentMethod) {
        if (o(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    protected abstract ComponentT g(ui.c<PaymentMethodT, ComponentStateT> delegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, ef.l<ComponentStateT> componentEventHandler);

    protected abstract ComponentStateT h(PaymentComponentData<PaymentMethodT> data, boolean isInputValid, boolean isReady);

    protected abstract PaymentMethodT i();

    @Override // mf.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ComponentT a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<ComponentStateT> lVar, OrderRequest orderRequest, String str) {
        return (ComponentT) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ComponentT d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<ComponentStateT> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        f(paymentMethod);
        ComponentT componentt = (ComponentT) pf.q.a(new ViewModelProvider(viewModelStoreOwner, pf.q.b(savedStateRegistryOwner, null, new b(checkoutConfiguration, this, application, paymentMethod, order))), key, this.componentClass);
        componentt.u(lifecycleOwner, new C1109a(componentt, componentCallback));
        return componentt;
    }

    protected abstract ConfigurationT l(i checkoutConfiguration);

    protected abstract List<String> m();

    protected abstract String n();

    public boolean o(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(m(), paymentMethod.getType());
    }

    public /* synthetic */ a(Class cls, DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, dropInOverrideParams, (i11 & 4) != 0 ? null : bVar, (i11 & 8) != 0 ? new xf.c() : cVar);
    }
}
