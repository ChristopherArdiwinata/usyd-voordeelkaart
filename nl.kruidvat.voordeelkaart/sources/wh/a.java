package wh;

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
import ef.v;
import ff.f;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.c;
import of.DropInOverrideParams;
import of.h;
import ol.w;
import vh.a;
import vh.b;
import yh.IssuerListComponentParams;
import z30.q;

/* JADX INFO: compiled from: IssuerListComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0011\b&\u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0001*\b\b\u0001\u0010\u0004*\u00020\u0003*\b\b\u0002\u0010\u0006*\u00020\u0005*\u000e\b\u0003\u0010\b*\b\u0012\u0004\u0012\u00028\u00020\u00072 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\t2 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u000b0\u000bBA\b\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JS\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030#2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(Je\u00106\u001a\u00028\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00030\n2\u000e\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J-\u0010<\u001a\u00028\u00032\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u0002082\u0006\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0012H$¢\u0006\u0004\b<\u0010=JA\u0010F\u001a\u00028\u00002\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00030DH$¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00028\u0002H$¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\b\u0012\u0004\u0012\u0002040JH$¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u0004\u0018\u00018\u00012\u0006\u00100\u001a\u00020/H$¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bO\u0010PR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lwh/a;", "Lvh/a;", "ComponentT", "Lvh/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "Lmf/c;", "Ldf/l;", "", "Ljava/lang/Class;", "componentClass", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "", "hideIssuerLogosDefaultValue", "Lxf/c;", "localeProvider", "<init>", "(Ljava/lang/Class;Lof/k;Lff/b;ZLxf/c;)V", "Lyh/a;", "componentParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lmf/d;", "sdkDataProvider", "Lxh/a;", "k", "(Lyh/a;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Landroidx/lifecycle/s0;Lff/b;Lmf/d;)Lxh/a;", "Ll30/j0;", "h", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "", "key", "n", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lvh/a;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "isInputValid", "isReady", "j", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Ldf/o;", "Lxh/c;", "delegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "componentEventHandler", "i", "(Lxh/c;Ldd/c;Lbd/c;Lef/l;)Lvh/a;", "l", "()Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "", "p", "()Ljava/util/List;", "o", "(Ldf/i;)Lvh/b;", "q", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "a", "Ljava/lang/Class;", "b", "Lof/k;", "c", "Lff/b;", "d", "Z", "e", "Lxf/c;", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a<ComponentT extends vh.a<PaymentMethodT, ComponentStateT>, ConfigurationT extends vh.b, PaymentMethodT extends IssuerListPaymentMethod, ComponentStateT extends o<PaymentMethodT>> implements mf.c<ComponentT, ConfigurationT, ComponentStateT, l<ComponentStateT>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Class<ComponentT> componentClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean hideIssuerLogosDefaultValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: wh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IssuerListComponentProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class C1252a extends p implements z30.a<PaymentMethodT> {
        C1252a(Object obj) {
            super(0, obj, a.class, "createPaymentMethod", "createPaymentMethod()Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final PaymentMethodT invoke() {
            return (PaymentMethodT) ((a) this.receiver).l();
        }
    }

    /* JADX INFO: compiled from: IssuerListComponentProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends p implements q<PaymentComponentData<PaymentMethodT>, Boolean, Boolean, ComponentStateT> {
        b(Object obj) {
            super(3, obj, a.class, "createComponentState", "createComponentState(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Lcom/adyen/checkout/components/core/PaymentComponentState;", 0);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Boolean bool2) {
            return m((PaymentComponentData) obj, bool.booleanValue(), bool2.booleanValue());
        }

        public final ComponentStateT m(PaymentComponentData<PaymentMethodT> p02, boolean z11, boolean z12) {
            s.i(p02, "p0");
            return (ComponentStateT) ((a) this.receiver).j(p02, z11, z12);
        }
    }

    /* JADX INFO: compiled from: IssuerListComponentProvider.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0005*\u00020\u0004\"\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00030\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lvh/a;", "ComponentT", "Lvh/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "Lef/s;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<ef.s<ComponentStateT>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComponentT f84230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<ComponentStateT> f84231c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ComponentT componentt, l<ComponentStateT> lVar) {
            super(1);
            this.f84230b = componentt;
            this.f84231c = lVar;
        }

        public final void a(ef.s<ComponentStateT> it) {
            s.i(it, "it");
            this.f84230b.t().r(it, this.f84231c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Object obj) {
            a((ef.s) obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: IssuerListComponentProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00028\u0000\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0005*\u00020\u0004\"\u000e\b\u0003\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lvh/a;", "ComponentT", "Lvh/b;", "ConfigurationT", "Lcom/adyen/checkout/components/core/paymentmethod/IssuerListPaymentMethod;", "PaymentMethodT", "Ldf/o;", "ComponentStateT", "Landroidx/lifecycle/s0;", "savedStateHandle", "a", "(Landroidx/lifecycle/s0;)Lvh/a;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<s0, ComponentT> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<ComponentT, ConfigurationT, PaymentMethodT, ComponentStateT> f84232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Application f84233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f84234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f84235e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f84236f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a<ComponentT, ConfigurationT, PaymentMethodT, ComponentStateT> aVar, Application application, i iVar, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f84232b = aVar;
            this.f84233c = application;
            this.f84234d = iVar;
            this.f84235e = paymentMethod;
            this.f84236f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ComponentT invoke(s0 savedStateHandle) {
            s.i(savedStateHandle, "savedStateHandle");
            yh.b bVar = new yh.b(new h());
            Locale localeA = ((a) this.f84232b).localeProvider.a(this.f84233c);
            DropInOverrideParams dropInOverrideParams = ((a) this.f84232b).dropInOverrideParams;
            boolean z11 = ((a) this.f84232b).hideIssuerLogosDefaultValue;
            IssuerListComponentParams issuerListComponentParamsA = bVar.a(this.f84234d, localeA, dropInOverrideParams, null, this.f84232b.o(this.f84234d), z11);
            ff.b bVarB = ((a) this.f84232b).analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f84233c;
                String type = this.f84235e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(issuerListComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar2 = bVarB;
            xh.a aVarK = this.f84232b.k(issuerListComponentParamsA, this.f84235e, this.f84236f, savedStateHandle, bVar2, new mf.b(bVar2));
            dd.c cVarH = new cd.b(bVar2, ((a) this.f84232b).dropInOverrideParams, null, 4, null).e(this.f84234d, savedStateHandle, this.f84233c);
            return (ComponentT) this.f84232b.i(aVarK, cVarH, new bd.c(cVarH, aVarK), new ef.o());
        }
    }

    public a(Class<ComponentT> componentClass, DropInOverrideParams dropInOverrideParams, ff.b bVar, boolean z11, xf.c localeProvider) {
        s.i(componentClass, "componentClass");
        s.i(localeProvider, "localeProvider");
        this.componentClass = componentClass;
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.hideIssuerLogosDefaultValue = z11;
        this.localeProvider = localeProvider;
    }

    private final void h(PaymentMethod paymentMethod) {
        if (q(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final xh.a<PaymentMethodT, ComponentStateT> k(IssuerListComponentParams componentParams, PaymentMethod paymentMethod, OrderRequest order, s0 savedStateHandle, ff.b analyticsManager, mf.d sdkDataProvider) {
        return new xh.a<>(new v(null, 1, null), componentParams, paymentMethod, order, analyticsManager, new w(savedStateHandle), new C1252a(this), new b(this), sdkDataProvider);
    }

    protected abstract ComponentT i(xh.c<PaymentMethodT, ComponentStateT> delegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, ef.l<ComponentStateT> componentEventHandler);

    protected abstract ComponentStateT j(PaymentComponentData<PaymentMethodT> data, boolean isInputValid, boolean isReady);

    protected abstract PaymentMethodT l();

    @Override // mf.c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ComponentT a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<ComponentStateT> lVar, OrderRequest orderRequest, String str) {
        return (ComponentT) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final ComponentT d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<ComponentStateT> componentCallback, OrderRequest order, String key) {
        s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        s.i(viewModelStoreOwner, "viewModelStoreOwner");
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(paymentMethod, "paymentMethod");
        s.i(checkoutConfiguration, "checkoutConfiguration");
        s.i(application, "application");
        s.i(componentCallback, "componentCallback");
        h(paymentMethod);
        ComponentT componentt = (ComponentT) pf.q.a(new ViewModelProvider(viewModelStoreOwner, pf.q.b(savedStateRegistryOwner, null, new d(this, application, checkoutConfiguration, paymentMethod, order))), key, this.componentClass);
        componentt.u(lifecycleOwner, new c(componentt, componentCallback));
        return componentt;
    }

    protected abstract ConfigurationT o(i checkoutConfiguration);

    protected abstract List<String> p();

    public final boolean q(PaymentMethod paymentMethod) {
        s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(p(), paymentMethod.getType());
    }

    public /* synthetic */ a(Class cls, DropInOverrideParams dropInOverrideParams, ff.b bVar, boolean z11, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, dropInOverrideParams, (i11 & 4) != 0 ? null : bVar, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? new xf.c() : cVar);
    }
}
