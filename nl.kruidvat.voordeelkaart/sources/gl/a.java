package gl;

import al.TwintComponentState;
import al.f;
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
import il.TwintComponentParams;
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

/* JADX INFO: compiled from: TwintComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00062 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00072 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#Jg\u00100\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010-\u001a\n\u0018\u00010+j\u0004\u0018\u0001`,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101Jg\u00103\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u00102\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010-\u001a\n\u0018\u00010+j\u0004\u0018\u0001`,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0002052\u0006\u00102\u001a\u00020!H\u0016¢\u0006\u0004\b8\u00109R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lgl/a;", "Lmf/c;", "Lal/d;", "Lal/f;", "Lal/e;", "Ldf/l;", "Lmf/e;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Ldf/i;", "checkoutConfiguration", "Landroidx/lifecycle/s0;", "savedStateHandle", "Landroid/app/Application;", "application", "Lhl/e;", "delegate", "Lef/l;", "componentEventHandler", "k", "(Ldf/i;Landroidx/lifecycle/s0;Landroid/app/Application;Lhl/e;Lef/l;)Lal/d;", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "i", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "j", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "n", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lal/d;", "storedPaymentMethod", "o", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lal/d;", "", "p", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "q", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "twint_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.c<al.d, f, TwintComponentState, l<TwintComponentState>>, e<al.d, f, TwintComponentState, l<TwintComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: gl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TwintComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lal/e;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0457a extends u implements z30.l<s<TwintComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ al.d f32748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<TwintComponentState> f32749c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0457a(al.d dVar, l<TwintComponentState> lVar) {
            super(1);
            this.f32748b = dVar;
            this.f32749c = lVar;
        }

        public final void a(s<TwintComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f32748b.t().r(it, this.f32749c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<TwintComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TwintComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lal/e;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s<TwintComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ al.d f32750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<TwintComponentState> f32751c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(al.d dVar, l<TwintComponentState> lVar) {
            super(1);
            this.f32750b = dVar;
            this.f32751c = lVar;
        }

        public final void a(s<TwintComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f32750b.t().r(it, this.f32751c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<TwintComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TwintComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lal/d;", "a", "(Landroidx/lifecycle/s0;)Lal/d;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<s0, al.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f32752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f32753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f32754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f32755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f32756f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f32752b = iVar;
            this.f32753c = aVar;
            this.f32754d = application;
            this.f32755e = paymentMethod;
            this.f32756f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final al.d invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            TwintComponentParams twintComponentParamsB = new il.b(new h()).b(this.f32752b, this.f32753c.localeProvider.a(this.f32754d), this.f32753c.dropInOverrideParams, null);
            ff.b bVarB = this.f32753c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f32754d;
                String type = this.f32755e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(twintComponentParamsB, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            return this.f32753c.k(this.f32752b, savedStateHandle, this.f32754d, new hl.a(new w(savedStateHandle), bVar, new v(null, 1, null), this.f32755e, this.f32756f, twintComponentParamsB, new mf.b(bVar)), new o());
        }
    }

    /* JADX INFO: compiled from: TwintComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lal/d;", "a", "(Landroidx/lifecycle/s0;)Lal/d;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<s0, al.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f32757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f32758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f32759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ StoredPaymentMethod f32760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f32761f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i iVar, a aVar, Application application, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f32757b = iVar;
            this.f32758c = aVar;
            this.f32759d = application;
            this.f32760e = storedPaymentMethod;
            this.f32761f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final al.d invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            TwintComponentParams twintComponentParamsB = new il.b(new h()).b(this.f32757b, this.f32758c.localeProvider.a(this.f32759d), this.f32758c.dropInOverrideParams, null);
            ff.b bVarB = this.f32758c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f32759d;
                String type = this.f32760e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(twintComponentParamsB, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            return this.f32758c.k(this.f32757b, savedStateHandle, this.f32759d, new hl.c(bVar, new v(null, 1, null), this.f32760e, this.f32761f, twintComponentParamsB, new mf.b(bVar)), new o());
        }
    }

    public a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c localeProvider) {
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.localeProvider = localeProvider;
    }

    private final void i(PaymentMethod paymentMethod) {
        if (p(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    private final void j(StoredPaymentMethod paymentMethod) {
        if (q(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final al.d k(i checkoutConfiguration, s0 savedStateHandle, Application application, hl.e delegate, ef.l<TwintComponentState> componentEventHandler) {
        dd.c cVarE = new cd.b(this.analyticsManager, this.dropInOverrideParams, null, 4, null).e(checkoutConfiguration, savedStateHandle, application);
        return new al.d(delegate, cVarE, new bd.c(cVarE, delegate), componentEventHandler);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public al.d a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<TwintComponentState> lVar, OrderRequest orderRequest, String str) {
        return (al.d) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.e
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public al.d c(Fragment fragment, StoredPaymentMethod storedPaymentMethod, i iVar, l<TwintComponentState> lVar, OrderRequest orderRequest, String str) {
        return (al.d) e.a.a(this, fragment, storedPaymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public al.d d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<TwintComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        i(paymentMethod);
        al.d dVar = (al.d) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new c(checkoutConfiguration, this, application, paymentMethod, order))), key, al.d.class);
        dVar.u(lifecycleOwner, new C0457a(dVar, componentCallback));
        return dVar;
    }

    @Override // mf.e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public al.d b(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, StoredPaymentMethod storedPaymentMethod, i checkoutConfiguration, Application application, l<TwintComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        j(storedPaymentMethod);
        al.d dVar = (al.d) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new d(checkoutConfiguration, this, application, storedPaymentMethod, order))), key, al.d.class);
        dVar.u(lifecycleOwner, new b(dVar, componentCallback));
        return dVar;
    }

    public boolean p(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(al.d.f2430i, paymentMethod.getType());
    }

    public boolean q(StoredPaymentMethod storedPaymentMethod) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        return kotlin.collections.u.h0(al.d.f2430i, storedPaymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
