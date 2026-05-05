package yd;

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
import kf.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import mf.c;
import ne.CardComponentState;
import of.DropInOverrideParams;
import of.h;
import ol.n;
import ol.w;
import pf.q;
import tf.d;
import ue.CardComponentParams;

/* JADX INFO: compiled from: BcmcComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002(\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u00060\u00012(\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u00070\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014Jk\u0010%\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u00062\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lyd/a;", "Lmf/c;", "Lxd/a;", "Lxd/b;", "Lne/d;", "Lcom/adyen/checkout/bcmc/BcmcComponentState;", "Ldf/l;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "f", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "h", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lxd/a;", "", "i", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "bcmc_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c<xd.a, xd.b, CardComponentState, l<CardComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: yd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BcmcComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lne/d;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1324a extends u implements z30.l<s<CardComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xd.a f90491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<CardComponentState> f90492c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1324a(xd.a aVar, l<CardComponentState> lVar) {
            super(1);
            this.f90491b = aVar;
            this.f90492c = lVar;
        }

        public final void a(s<CardComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f90491b.C().r(it, this.f90492c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<CardComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BcmcComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lxd/a;", "a", "(Landroidx/lifecycle/s0;)Lxd/a;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s0, xd.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f90493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f90494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f90495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f90496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f90497f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f90493b = iVar;
            this.f90494c = aVar;
            this.f90495d = application;
            this.f90496e = paymentMethod;
            this.f90497f = orderRequest;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final xd.a invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            CardComponentParams cardComponentParamsC = new zd.a(new h()).c(this.f90493b, this.f90494c.localeProvider.a(this.f90495d), this.f90494c.dropInOverrideParams, null, this.f90496e);
            tf.b bVarB = d.f73714a.b(cardComponentParamsC.getEnvironment());
            kf.b bVar = new kf.b(new g(bVarB, null, 2, null));
            te.d dVar = new te.d();
            bg.b bVarA = bg.d.f10350a.a();
            bg.c cVarA = bg.i.f10357a.a();
            nl.c cVar = new nl.c(new nl.b(bVarB, null, 2, null), null, 2, 0 == true ? 1 : 0);
            qe.b bVar2 = new qe.b(bVarA, new qe.a(bVarB, null, 2, null));
            ff.b bVarB2 = this.f90494c.analyticsManager;
            if (bVarB2 == null) {
                ff.c cVar2 = new ff.c();
                Application application = this.f90495d;
                String type = this.f90496e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB2 = cVar2.b(cardComponentParamsC, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar3 = bVarB2;
            te.f fVar = new te.f(new v(null, 1, null), bVar, cardComponentParamsC, this.f90496e, this.f90497f, bVar3, cVar, bVar2, dVar, bVarA, cVarA, new w(savedStateHandle), new n(cVar, cardComponentParamsC.getShopperLocale()), new te.b(), new we.i(cardComponentParamsC.getEnvironment()), new mf.b(bVar3));
            dd.c cVarE = new cd.b(bVar3, this.f90494c.dropInOverrideParams, null, 4, null).e(this.f90493b, savedStateHandle, this.f90495d);
            return new xd.a(fVar, cVarE, new bd.c(cVarE, fVar), new o());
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
    public xd.a a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<CardComponentState> lVar, OrderRequest orderRequest, String str) {
        return (xd.a) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public xd.a d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<CardComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        f(paymentMethod);
        xd.a aVar = (xd.a) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new b(checkoutConfiguration, this, application, paymentMethod, order))), key, xd.a.class);
        aVar.v(lifecycleOwner, new C1324a(aVar, componentCallback));
        return aVar;
    }

    public boolean i(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(xd.a.f87171m, paymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
