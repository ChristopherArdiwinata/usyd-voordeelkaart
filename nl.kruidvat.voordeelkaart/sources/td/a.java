package td;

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
import of.ButtonComponentParams;
import of.DropInOverrideParams;
import of.f;
import of.h;
import ol.w;
import pf.q;
import rd.BacsDirectDebitComponentState;
import rd.d;
import ud.e;

/* JADX INFO: compiled from: BacsDirectDebitComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00060\u0006B+\b\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jg\u0010$\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010!\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Ltd/a;", "Lmf/c;", "Lrd/a;", "Lrd/c;", "Lrd/b;", "Ldf/l;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "f", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "h", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lrd/a;", "", "i", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "bacs_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c<rd.a, rd.c, BacsDirectDebitComponentState, l<BacsDirectDebitComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: td.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BacsDirectDebitComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lrd/b;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1095a extends u implements z30.l<s<BacsDirectDebitComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ rd.a f73522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<BacsDirectDebitComponentState> f73523c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1095a(rd.a aVar, l<BacsDirectDebitComponentState> lVar) {
            super(1);
            this.f73522b = aVar;
            this.f73523c = lVar;
        }

        public final void a(s<BacsDirectDebitComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f73522b.t().r(it, this.f73523c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<BacsDirectDebitComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BacsDirectDebitComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lrd/a;", "a", "(Landroidx/lifecycle/s0;)Lrd/a;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s0, rd.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f73524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f73525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f73526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f73527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f73528f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f73524b = iVar;
            this.f73525c = aVar;
            this.f73526d = application;
            this.f73527e = paymentMethod;
            this.f73528f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final rd.a invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            ButtonComponentParams buttonComponentParamsA = new f(new h()).a(this.f73524b, this.f73525c.localeProvider.a(this.f73526d), this.f73525c.dropInOverrideParams, null, d.a(this.f73524b));
            ff.b bVarB = this.f73525c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f73526d;
                String type = this.f73527e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(buttonComponentParamsA, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar = bVarB;
            e eVar = new e(new v(null, 1, null), buttonComponentParamsA, this.f73527e, this.f73528f, bVar, new w(savedStateHandle), new mf.b(bVar));
            dd.c cVarE = new cd.b(bVar, this.f73525c.dropInOverrideParams, null, 4, null).e(this.f73524b, savedStateHandle, this.f73526d);
            return new rd.a(eVar, cVarE, new bd.c(cVarE, eVar), new o());
        }
    }

    public a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c localeProvider) {
        kotlin.jvm.internal.s.i(localeProvider, "localeProvider");
        this.dropInOverrideParams = dropInOverrideParams;
        this.analyticsManager = bVar;
        this.localeProvider = localeProvider;
    }

    private final void f(PaymentMethod paymentMethod) {
        if (i(paymentMethod)) {
            return;
        }
        throw new ComponentException("Unsupported payment method " + paymentMethod.getType(), null, 2, null);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public rd.a a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<BacsDirectDebitComponentState> lVar, OrderRequest orderRequest, String str) {
        return (rd.a) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public rd.a d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<BacsDirectDebitComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        f(paymentMethod);
        rd.a aVar = (rd.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new b(checkoutConfiguration, this, application, paymentMethod, order))), key, rd.a.class);
        aVar.v(lifecycleOwner, new C1095a(aVar, componentCallback));
        return aVar;
    }

    public boolean i(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(rd.a.f65606i, paymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
