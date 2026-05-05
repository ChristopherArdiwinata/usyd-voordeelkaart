package ih;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.g1;
import androidx.view.s0;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import df.k;
import df.l;
import ef.o;
import ef.q;
import ef.s;
import ef.u;
import ff.f;
import gh.GooglePayComponentState;
import gh.g;
import gh.i;
import kh.GooglePayComponentParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import lh.e;
import mf.c;
import of.DropInOverrideParams;
import of.h;
import ol.w;
import tr.m;
import tr.v;

/* JADX INFO: compiled from: GooglePayComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00060\u00062\b\u0012\u0004\u0012\u00020\u00030\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014Jg\u0010%\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lih/a;", "Lmf/c;", "Lgh/g;", "Lgh/i;", "Lgh/h;", "Ldf/l;", "", "Lef/u;", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "g", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "i", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lgh/g;", "Ldf/k;", "callback", "b", "(Landroid/app/Application;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Ldf/k;)V", "", "j", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "a", "Lof/k;", "Lff/b;", "c", "Lxf/c;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c<g, i, GooglePayComponentState, l<GooglePayComponentState>>, u<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: ih.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GooglePayComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lgh/h;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0551a extends kotlin.jvm.internal.u implements z30.l<s<GooglePayComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f38423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<GooglePayComponentState> f38424c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0551a(g gVar, l<GooglePayComponentState> lVar) {
            super(1);
            this.f38423b = gVar;
            this.f38424c = lVar;
        }

        public final void a(s<GooglePayComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f38423b.t().r(it, this.f38424c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<GooglePayComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: GooglePayComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lgh/g;", "a", "(Landroidx/lifecycle/s0;)Lgh/g;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<s0, g> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ df.i f38425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f38426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f38427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f38428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f38429f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(df.i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f38425b = iVar;
            this.f38426c = aVar;
            this.f38427d = application;
            this.f38428e = paymentMethod;
            this.f38429f = orderRequest;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            GooglePayComponentParams googlePayComponentParamsG = new kh.b(new h()).g(this.f38425b, this.f38426c.localeProvider.a(this.f38427d), this.f38426c.dropInOverrideParams, null, this.f38428e);
            ff.b bVarB = this.f38426c.analyticsManager;
            q qVar = null;
            Object[] objArr = 0;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f38427d;
                String type = this.f38428e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(googlePayComponentParamsG, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            m mVarA = v.a(this.f38427d, lh.f.f48394a.l(googlePayComponentParamsG));
            kotlin.jvm.internal.s.h(mVarA, "getPaymentsClient(...)");
            jh.b bVar2 = new jh.b(new w(savedStateHandle), new ef.v(qVar, 1, objArr == true ? 1 : 0), this.f38428e, this.f38429f, googlePayComponentParamsG, bVar, mVarA, new e(this.f38427d), new mf.b(bVar));
            dd.c cVarH = new cd.b(bVar, this.f38426c.dropInOverrideParams, null, 4, null).e(this.f38425b, savedStateHandle, this.f38427d);
            return new g(bVar2, cVarH, new bd.c(cVarH, bVar2), new o());
        }
    }

    public a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c localeProvider) {
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.localeProvider = localeProvider;
    }

    private final void g(PaymentMethod paymentMethod) {
        if (j(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    @Override // ef.u
    public void b(Application application, PaymentMethod paymentMethod, df.i checkoutConfiguration, k callback) {
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(callback, "callback");
        new e(application).d(paymentMethod, new kh.b(new h()).g(checkoutConfiguration, this.localeProvider.a(application), this.dropInOverrideParams, null, paymentMethod), callback);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public g a(Fragment fragment, PaymentMethod paymentMethod, df.i iVar, l<GooglePayComponentState> lVar, OrderRequest orderRequest, String str) {
        return (g) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public g d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, df.i checkoutConfiguration, Application application, l<GooglePayComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        g(paymentMethod);
        g gVar = (g) pf.q.a(new ViewModelProvider(viewModelStoreOwner, pf.q.b(savedStateRegistryOwner, null, new b(checkoutConfiguration, this, application, paymentMethod, order))), key, g.class);
        gVar.u(lifecycleOwner, new C0551a(gVar, componentCallback));
        return gVar;
    }

    public boolean j(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(g.f32396i, paymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
