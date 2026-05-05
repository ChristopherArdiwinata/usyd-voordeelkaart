package se;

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
import ne.CardComponentState;
import ne.e;
import of.DropInOverrideParams;
import of.h;
import ol.w;
import pf.q;
import ue.CardComponentParams;
import ue.n;

/* JADX INFO: compiled from: CardComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00062 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00072 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u0007B+\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jg\u0010)\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*Jg\u0010+\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00052\u000e\u0010&\u001a\n\u0018\u00010$j\u0004\u0018\u0001`%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lse/a;", "Lmf/c;", "Lne/c;", "Lne/e;", "Lne/d;", "Ldf/l;", "Lmf/e;", "", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "Lxf/c;", "localeProvider", "<init>", "(Lof/k;Lff/b;Lxf/c;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Ll30/j0;", "h", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "i", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "Lba/h;", "savedStateRegistryOwner", "Landroidx/lifecycle/g1;", "viewModelStoreOwner", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Ldf/i;", "checkoutConfiguration", "Landroid/app/Application;", "application", "componentCallback", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "", "key", "l", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/PaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lne/c;", "m", "(Lba/h;Landroidx/lifecycle/g1;Landroidx/lifecycle/LifecycleOwner;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Ldf/i;Landroid/app/Application;Ldf/l;Lcom/adyen/checkout/components/core/OrderRequest;Ljava/lang/String;)Lne/c;", "", "n", "(Lcom/adyen/checkout/components/core/PaymentMethod;)Z", "o", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Z", "a", "Lof/k;", "b", "Lff/b;", "c", "Lxf/c;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements mf.c<ne.c, e, CardComponentState, l<CardComponentState>>, mf.e<ne.c, e, CardComponentState, l<CardComponentState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final xf.c localeProvider;

    /* JADX INFO: renamed from: se.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CardComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lne/d;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1054a extends u implements z30.l<s<CardComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ne.c f68954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<CardComponentState> f68955c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1054a(ne.c cVar, l<CardComponentState> lVar) {
            super(1);
            this.f68954b = cVar;
            this.f68955c = lVar;
        }

        public final void a(s<CardComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f68954b.t().r(it, this.f68955c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<CardComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lef/s;", "Lne/d;", "it", "Ll30/j0;", "a", "(Lef/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<s<CardComponentState>, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ne.c f68956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<CardComponentState> f68957c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ne.c cVar, l<CardComponentState> lVar) {
            super(1);
            this.f68956b = cVar;
            this.f68957c = lVar;
        }

        public final void a(s<CardComponentState> it) {
            kotlin.jvm.internal.s.i(it, "it");
            this.f68956b.t().r(it, this.f68957c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(s<CardComponentState> sVar) {
            a(sVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CardComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lne/c;", "a", "(Landroidx/lifecycle/s0;)Lne/c;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<s0, ne.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f68958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f68959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f68960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f68961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f68962f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, a aVar, Application application, PaymentMethod paymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f68958b = iVar;
            this.f68959c = aVar;
            this.f68960d = application;
            this.f68961e = paymentMethod;
            this.f68962f = orderRequest;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ne.c invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            CardComponentParams cardComponentParamsF = new ue.e(new h(), new n()).f(this.f68958b, this.f68959c.localeProvider.a(this.f68960d), this.f68959c.dropInOverrideParams, null, this.f68961e);
            tf.b bVarB = tf.d.f73714a.b(cardComponentParamsF.getEnvironment());
            bg.c cVarA = bg.i.f10357a.a();
            bg.b bVarA = bg.d.f10350a.a();
            int i11 = 2;
            qe.b bVar = new qe.b(bVarA, new qe.a(bVarB, null, 2, null));
            kf.b bVar2 = new kf.b(new g(bVarB, null, 2, null));
            nl.c cVar = new nl.c(new nl.b(bVarB, null, 2, null), null, i11, 0 == true ? 1 : 0);
            te.d dVar = new te.d();
            ff.b bVarB2 = this.f68959c.analyticsManager;
            if (bVarB2 == null) {
                ff.c cVar2 = new ff.c();
                Application application = this.f68960d;
                String type = this.f68961e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB2 = cVar2.b(cardComponentParamsF, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar3 = bVarB2;
            te.f fVar = new te.f(new v(null, 1, null), bVar2, cardComponentParamsF, this.f68961e, this.f68962f, bVar3, cVar, bVar, dVar, bVarA, cVarA, new w(savedStateHandle), new ol.n(new nl.c(new nl.b(bVarB, null, 2, null), null, i11, 0 == true ? 1 : 0), cardComponentParamsF.getShopperLocale()), new te.b(), new we.i(cardComponentParamsF.getEnvironment()), new mf.b(bVar3));
            dd.c cVarE = new cd.b(bVar3, this.f68959c.dropInOverrideParams, null, 4, null).e(this.f68958b, savedStateHandle, this.f68960d);
            return new ne.c(fVar, cVarE, new bd.c(cVarE, fVar), new o());
        }
    }

    /* JADX INFO: compiled from: CardComponentProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/s0;", "savedStateHandle", "Lne/c;", "a", "(Landroidx/lifecycle/s0;)Lne/c;"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<s0, ne.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f68963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f68964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Application f68965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ StoredPaymentMethod f68966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ OrderRequest f68967f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i iVar, a aVar, Application application, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest) {
            super(1);
            this.f68963b = iVar;
            this.f68964c = aVar;
            this.f68965d = application;
            this.f68966e = storedPaymentMethod;
            this.f68967f = orderRequest;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ne.c invoke(s0 savedStateHandle) {
            kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
            CardComponentParams cardComponentParamsG = new ue.e(new h(), new n()).g(this.f68963b, this.f68964c.localeProvider.a(this.f68965d), this.f68964c.dropInOverrideParams, null, this.f68966e);
            kf.b bVar = new kf.b(new g(tf.d.f73714a.b(cardComponentParamsG.getEnvironment()), null, 2, null));
            bg.b bVarA = bg.d.f10350a.a();
            ff.b bVarB = this.f68964c.analyticsManager;
            if (bVarB == null) {
                ff.c cVar = new ff.c();
                Application application = this.f68965d;
                String type = this.f68966e.getType();
                if (type == null) {
                    type = "";
                }
                bVarB = cVar.b(cardComponentParamsG, application, new f.PaymentComponent(type), null);
            }
            ff.b bVar2 = bVarB;
            te.g gVar = new te.g(new v(null, 1, null), this.f68966e, this.f68967f, cardComponentParamsG, bVar2, bVarA, bVar, new w(savedStateHandle), new te.b(), new te.d(), new mf.b(bVar2));
            dd.c cVarE = new cd.b(bVar2, this.f68964c.dropInOverrideParams, null, 4, null).e(this.f68963b, savedStateHandle, this.f68965d);
            return new ne.c(gVar, cVarE, new bd.c(cVarE, gVar), new o());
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
    public ne.c a(Fragment fragment, PaymentMethod paymentMethod, i iVar, l<CardComponentState> lVar, OrderRequest orderRequest, String str) {
        return (ne.c) c.a.a(this, fragment, paymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ne.c c(Fragment fragment, StoredPaymentMethod storedPaymentMethod, i iVar, l<CardComponentState> lVar, OrderRequest orderRequest, String str) {
        return (ne.c) e.a.a(this, fragment, storedPaymentMethod, iVar, lVar, orderRequest, str);
    }

    @Override // mf.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ne.c d(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, PaymentMethod paymentMethod, i checkoutConfiguration, Application application, l<CardComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        h(paymentMethod);
        ne.c cVar = (ne.c) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new c(checkoutConfiguration, this, application, paymentMethod, order))), key, ne.c.class);
        cVar.v(lifecycleOwner, new C1054a(cVar, componentCallback));
        return cVar;
    }

    @Override // mf.e
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ne.c b(ba.h savedStateRegistryOwner, g1 viewModelStoreOwner, LifecycleOwner lifecycleOwner, StoredPaymentMethod storedPaymentMethod, i checkoutConfiguration, Application application, l<CardComponentState> componentCallback, OrderRequest order, String key) {
        kotlin.jvm.internal.s.i(savedStateRegistryOwner, "savedStateRegistryOwner");
        kotlin.jvm.internal.s.i(viewModelStoreOwner, "viewModelStoreOwner");
        kotlin.jvm.internal.s.i(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        i(storedPaymentMethod);
        ne.c cVar = (ne.c) q.a(new ViewModelProvider(viewModelStoreOwner, q.b(savedStateRegistryOwner, null, new d(checkoutConfiguration, this, application, storedPaymentMethod, order))), key, ne.c.class);
        cVar.v(lifecycleOwner, new b(cVar, componentCallback));
        return cVar;
    }

    public boolean n(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        return kotlin.collections.u.h0(ne.c.f52487i, paymentMethod.getType());
    }

    public boolean o(StoredPaymentMethod storedPaymentMethod) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        return kotlin.collections.u.h0(ne.c.f52487i, storedPaymentMethod.getType());
    }

    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, ff.b bVar, xf.c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar, (i11 & 4) != 0 ? new xf.c() : cVar);
    }
}
