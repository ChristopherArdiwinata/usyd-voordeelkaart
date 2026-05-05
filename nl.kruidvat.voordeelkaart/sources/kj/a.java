package kj;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.InputDetail;
import com.adyen.checkout.components.core.Issuer;
import com.adyen.checkout.components.core.Item;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayByBankPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import hj.PayByBankComponentState;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import lj.PayByBankOutputData;
import mf.d;
import of.GenericComponentParams;
import ol.j;
import ol.u;
import ol.w;
import sf.b;
import x60.r;
import yh.IssuerModel;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultPayByBankDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020\u000e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\b\u0012\u0004\u0012\u00020'0\u001eH\u0002¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001eH\u0002¢\u0006\u0004\b+\u0010)J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0,H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u0010\u0018J9\u00105\u001a\u00020\u00162\u0006\u00101\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u00104\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e03\u0012\u0004\u0012\u00020\u001602H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J#\u0010=\u001a\u00020\u00162\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u001602H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001bH\u0001¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\bA\u0010!J\u000f\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010\u001aJ\u000f\u0010C\u001a\u00020\u0016H\u0016¢\u0006\u0004\bC\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010OR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010PR\u0014\u0010S\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001b0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR \u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bG\u0010.R\u001a\u0010$\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010\u001dR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000e0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010VR \u0010a\u001a\b\u0012\u0004\u0012\u00020\u000e0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010Y\u001a\u0004\b`\u0010.R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010VR\"\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010Y\u001a\u0004\b[\u0010.R \u0010i\u001a\b\u0012\u0004\u0012\u00020\u000e0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bg\u0010Y\u001a\u0004\bh\u0010.R \u0010l\u001a\b\u0012\u0004\u0012\u00020j0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010Y\u001a\u0004\bk\u0010.R \u0010o\u001a\b\u0012\u0004\u0012\u00020m0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010Y\u001a\u0004\bn\u0010.¨\u0006p"}, d2 = {"Lkj/a;", "Lkj/c;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lof/m;", "componentParams", "Lff/b;", "analyticsManager", "Lol/w;", "Lhj/b;", "submitHandler", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lof/m;Lff/b;Lol/w;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "b0", "(Lf70/o0;)V", "e0", "()V", "Llj/b;", "B", "()Llj/b;", "", "Lyh/e;", i.f21753n, "()Ljava/util/List;", "E", "()Lhj/b;", "outputData", "y", "(Llj/b;)Lhj/b;", "Lcom/adyen/checkout/components/core/Issuer;", "d0", "(Ljava/util/List;)Ljava/util/List;", "Lcom/adyen/checkout/components/core/InputDetail;", m20.a.f49005b, "Li70/g;", "Y", "()Li70/g;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "f0", "", "X", "()Ljava/lang/String;", "Llj/a;", "update", "a", "(Lz30/l;)V", "g0", "(Llj/b;)V", "g", "l", "f", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/PaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lof/m;", "J", "()Lof/m;", "e", "Lff/b;", "Lol/w;", "Lmf/d;", "h", "Llj/a;", "inputData", "Li70/b0;", "i", "Li70/b0;", "_outputDataFlow", "j", "Li70/g;", "outputDataFlow", "k", "Llj/b;", "T", "_componentStateFlow", "m", i.f21760u, "componentStateFlow", "Lol/j;", "n", "_viewFlow", "o", "viewFlow", "p", "W", "submitFlow", "Lol/v;", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "paybybank_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final w<PayByBankComponentState> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final lj.a inputData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<PayByBankOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<PayByBankOutputData> outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final PayByBankOutputData outputData;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final b0<PayByBankComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g<PayByBankComponentState> componentStateFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<PayByBankComponentState> submitFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: renamed from: kj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultPayByBankDelegate.kt */
    @f(c = "com.adyen.checkout.paybybank.internal.ui.DefaultPayByBankDelegate$getTrackedSubmitFlow$1", f = "DefaultPayByBankDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhj/b;", "it", "Ll30/j0;", "<anonymous>", "(Lhj/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0638a extends m implements p<PayByBankComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44758a;

        C0638a(Continuation<? super C0638a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PayByBankComponentState payByBankComponentState, Continuation<? super j0> continuation) {
            return ((C0638a) create(payByBankComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0638a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f44758a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = a.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            a.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    public a(v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, GenericComponentParams componentParams, ff.b analyticsManager, w<PayByBankComponentState> submitHandler, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(submitHandler, "submitHandler");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.submitHandler = submitHandler;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new lj.a(null, null, 3, null);
        b0<PayByBankOutputData> b0VarA = r0.a(B());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        this.outputData = b0VarA.getValue();
        b0<PayByBankComponentState> b0VarA2 = r0.a(A(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(null);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = Y();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
        if (paymentMethod.getIssuers() != null && (!r3.isEmpty())) {
            b0VarA3.a(b.f44760a);
            return;
        }
        PayByBankComponentState payByBankComponentStateE = E();
        b0VarA2.a(payByBankComponentStateE);
        submitHandler.i(payByBankComponentStateE);
    }

    static /* synthetic */ PayByBankComponentState A(a aVar, PayByBankOutputData payByBankOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            payByBankOutputData = aVar.getOutputData();
        }
        return aVar.y(payByBankOutputData);
    }

    private final PayByBankOutputData B() {
        return new PayByBankOutputData(this.inputData.getSelectedIssuer(), H());
    }

    private final PayByBankComponentState E() {
        return y(null);
    }

    private final List<IssuerModel> H() {
        String query = this.inputData.getQuery();
        if (query == null) {
            return g();
        }
        List<IssuerModel> listG = g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (r.Z(((IssuerModel) obj).getName(), query, true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<IssuerModel> S(List<InputDetail> list) {
        if (list == null) {
            list = kotlin.collections.u.n();
        }
        ArrayList<Item> arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<Item> items = ((InputDetail) it.next()).getItems();
            if (items == null) {
                items = kotlin.collections.u.n();
            }
            kotlin.collections.u.D(arrayList, items);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Item item : arrayList) {
            String id2 = item.getId();
            String name = item.getName();
            IssuerModel issuerModel = (id2 == null || name == null) ? null : new IssuerModel(id2, name, getComponentParams().getEnvironment());
            if (issuerModel != null) {
                arrayList2.add(issuerModel);
            }
        }
        return arrayList2;
    }

    private final g<PayByBankComponentState> Y() {
        return i70.i.P(this.submitHandler.d(), new C0638a(null));
    }

    private final void b0(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
        }
        this.analyticsManager.d(this, coroutineScope);
        ff.j jVar = ff.j.f30326a;
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, null, null, null, 14, null));
    }

    private final List<IssuerModel> d0(List<Issuer> list) {
        ArrayList arrayList = new ArrayList();
        for (Issuer issuer : list) {
            String id2 = issuer.getId();
            String name = issuer.getName();
            IssuerModel issuerModel = (issuer.getIsDisabled() || id2 == null || name == null) ? null : new IssuerModel(id2, name, getComponentParams().getEnvironment());
            if (issuerModel != null) {
                arrayList.add(issuerModel);
            }
        }
        return arrayList;
    }

    private final void e0() {
        PayByBankOutputData payByBankOutputDataB = B();
        this._outputDataFlow.a(payByBankOutputDataB);
        g0(payByBankOutputDataB);
    }

    private final PayByBankComponentState y(PayByBankOutputData outputData) {
        IssuerModel selectedIssuer;
        String strX = X();
        String strA = this.analyticsManager.a();
        String id2 = null;
        String strA2 = d.a.a(this.sdkDataProvider, null, 1, null);
        if (outputData != null && (selectedIssuer = outputData.getSelectedIssuer()) != null) {
            id2 = selectedIssuer.getId();
        }
        return new PayByBankComponentState(new PaymentComponentData(new PayByBankPaymentMethod(strX, strA, strA2, id2), this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData != null ? outputData.getIsValid() : true, true);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: J, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    public g<PayByBankComponentState> L() {
        return this.componentStateFlow;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public PayByBankOutputData getOutputData() {
        return this.outputData;
    }

    public g<PayByBankComponentState> W() {
        return this.submitFlow;
    }

    @Override // nf.e
    public String X() {
        String type = this.paymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    @Override // kj.c
    public void a(l<? super lj.a, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        e0();
    }

    @Override // kj.c
    public g<PayByBankOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    public void f() {
        f0();
        this.analyticsManager.c(this);
    }

    public void f0() {
        this.observerRepository.b();
    }

    @Override // kj.c
    public List<IssuerModel> g() {
        List<IssuerModel> listD0;
        List<Issuer> issuers = this.paymentMethod.getIssuers();
        return (issuers == null || (listD0 = d0(issuers)) == null) ? S(this.paymentMethod.getDetails()) : listD0;
    }

    public final void g0(PayByBankOutputData outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a(y(outputData));
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // kj.c
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this.submitHandler.g(coroutineScope, L());
        b0(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<PayByBankComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(L(), null, W(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // ol.b0
    public g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.b0
    public g<ol.v> z() {
        return this.uiStateFlow;
    }
}
