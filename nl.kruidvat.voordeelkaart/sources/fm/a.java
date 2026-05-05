package fm;

import android.app.Activity;
import android.content.Intent;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.SdkAction;
import com.adyen.checkout.components.core.action.SdkData;
import com.adyen.checkout.components.core.action.WeChatPaySdkData;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.e;
import ef.t;
import ef.x;
import ef.y;
import ff.a;
import g40.l;
import h70.g;
import i70.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import l30.j0;
import of.GenericComponentParams;
import ol.j;
import org.json.JSONException;
import org.json.JSONObject;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: DefaultWeChatDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000É\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0005*\u0001v\b\u0000\u0018\u0000 62\u00020\u00012\u00020\u0002:\u0001OBE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u0010\u0015J\u0017\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0018H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u0010\u0015J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J3\u0010@\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;2\u0006\u00108\u001a\u0002072\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00130=H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u0010\u0015J\u0017\u0010D\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u0016H\u0001¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00132\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020J2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00132\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\bM\u00103J\u000f\u0010N\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010[R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\\R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020,0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010`R \u0010g\u001a\b\u0012\u0004\u0012\u00020,0b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u0002000_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010`R \u0010l\u001a\b\u0012\u0004\u0012\u0002000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010d\u001a\u0004\bk\u0010fR\"\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010m0b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010d\u001a\u0004\bj\u0010fR;\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010\u001fR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lfm/a;", "Lfm/c;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lof/m;", "componentParams", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "iwxApi", "Lgm/b;", "payRequestGenerator", "Lef/t;", "paymentDataRepository", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lof/m;Lcom/tencent/mm/opensdk/openapi/IWXAPI;Lgm/b;Lef/t;Lff/b;)V", "Ll30/j0;", "b0", "()V", "Lcom/tencent/mm/opensdk/modelbase/BaseResp;", "baseResp", "Lorg/json/JSONObject;", "W", "(Lcom/tencent/mm/opensdk/modelbase/BaseResp;)Lorg/json/JSONObject;", "Lcom/adyen/checkout/components/core/action/SdkAction;", "Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;", "action", "J", "(Lcom/adyen/checkout/components/core/action/SdkAction;)V", PaymentMethodDetails.SDK_DATA, "Landroid/app/Activity;", "activity", m20.a.f49005b, "(Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;Landroid/app/Activity;)V", "weChatPaySdkData", "", "activityName", "", i.f21760u, "(Lcom/adyen/checkout/components/core/action/WeChatPaySdkData;Ljava/lang/String;)Z", "details", "Lcom/adyen/checkout/components/core/ActionComponentData;", "y", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/ActionComponentData;", "e0", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", "B", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "A", "(Lorg/json/JSONObject;)V", "o", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "Y", "baseResponse", "T", "(Lcom/tencent/mm/opensdk/modelbase/BaseResp;)V", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)V", "Lcom/adyen/checkout/components/core/action/Action;", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "Z", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lof/m;", i.f21753n, "()Lof/m;", "d", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "Lgm/b;", "Lef/t;", "g", "Lff/b;", "Lh70/g;", "Lh70/g;", "detailsChannel", "Li70/g;", "i", "Li70/g;", "z", "()Li70/g;", "detailsFlow", "j", "exceptionChannel", "k", "w", "exceptionFlow", "Lol/j;", "l", "viewFlow", "<set-?>", "m", "Lef/y;", "E", "()Lcom/adyen/checkout/components/core/action/SdkAction;", "d0", "fm/a$b", "n", "Lfm/a$b;", "eventHandler", "wechatpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements c, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final IWXAPI iwxApi;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final gm.b<?> payRequestGenerator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t paymentDataRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b eventHandler;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f30508p = {o0.f(new z(a.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/SdkAction;", 0))};

    /* JADX INFO: compiled from: DefaultWeChatDelegate.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"fm/a$b", "Lcom/tencent/mm/opensdk/openapi/IWXAPIEventHandler;", "Lcom/tencent/mm/opensdk/modelbase/BaseReq;", "baseReq", "Ll30/j0;", "onReq", "(Lcom/tencent/mm/opensdk/modelbase/BaseReq;)V", "Lcom/tencent/mm/opensdk/modelbase/BaseResp;", "baseResp", "onResp", "(Lcom/tencent/mm/opensdk/modelbase/BaseResp;)V", "wechatpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements IWXAPIEventHandler {
        b() {
        }

        @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
        public void onReq(BaseReq baseReq) {
            s.i(baseReq, "baseReq");
        }

        @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
        public void onResp(BaseResp baseResp) {
            s.i(baseResp, "baseResp");
            a.this.T(baseResp);
        }
    }

    public a(e observerRepository, s0 savedStateHandle, GenericComponentParams componentParams, IWXAPI iwxApi, gm.b<?> payRequestGenerator, t paymentDataRepository, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(iwxApi, "iwxApi");
        s.i(payRequestGenerator, "payRequestGenerator");
        s.i(paymentDataRepository, "paymentDataRepository");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.iwxApi = iwxApi;
        this.payRequestGenerator = payRequestGenerator;
        this.paymentDataRepository = paymentDataRepository;
        this.analyticsManager = bVar;
        g<ActionComponentData> gVarA = pf.c.a();
        this.detailsChannel = gVarA;
        this.detailsFlow = i70.i.S(gVarA);
        g<CheckoutException> gVarA2 = pf.c.a();
        this.exceptionChannel = gVarA2;
        this.exceptionFlow = i70.i.S(gVarA2);
        this.viewFlow = r0.a(fm.b.f30524a);
        this.action = new y("ACTION_KEY");
        this.eventHandler = new b();
    }

    private final void A(JSONObject details) {
        this.detailsChannel.a(y(details));
        o();
    }

    private final void B(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        o();
    }

    private final SdkAction<WeChatPaySdkData> E() {
        return (SdkAction) this.action.getValue(this, f30508p[0]);
    }

    private final void J(SdkAction<WeChatPaySdkData> action) {
        String paymentData = action.getPaymentData();
        this.paymentDataRepository.d(paymentData);
        if (paymentData == null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Payment data is null", null);
            }
            B(new ComponentException("Payment data is null", null, 2, null));
        }
    }

    private final boolean L(WeChatPaySdkData weChatPaySdkData, String activityName) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initiateWeChatPayRedirect", null);
        }
        this.iwxApi.registerApp(weChatPaySdkData.getAppid());
        return this.iwxApi.sendReq(this.payRequestGenerator.a(weChatPaySdkData, activityName));
    }

    private final void S(WeChatPaySdkData sdkData, Activity activity) {
        String name = activity.getClass().getName();
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name2 = a.class.getName();
            s.f(name2);
            String strC1 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name2 = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name2, "handleAction: activity - " + name, null);
        }
        s.f(name);
        if (L(sdkData, name)) {
            return;
        }
        e0();
        B(new ComponentException("Failed to initialize WeChat app", null, 2, null));
    }

    private final JSONObject W(BaseResp baseResp) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(StatusResponse.RESULT_CODE, baseResp.errCode);
            return jSONObject;
        } catch (JSONException e11) {
            B(new CheckoutException("Error parsing result.", e11));
            return null;
        }
    }

    private final void b0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Restoring state", null);
        }
        SdkAction<WeChatPaySdkData> sdkActionE = E();
        if (sdkActionE != null) {
            J(sdkActionE);
        }
    }

    private final void d0(SdkAction<WeChatPaySdkData> sdkAction) {
        this.action.a(this, f30508p[0], sdkAction);
    }

    private final void e0() {
        ff.j jVar = ff.j.f30326a;
        SdkAction<WeChatPaySdkData> sdkActionE = E();
        String paymentMethodType = sdkActionE != null ? sdkActionE.getPaymentMethodType() : null;
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        a.Error errorF = ff.j.f(jVar, paymentMethodType, ff.i.THIRD_PARTY, null, null, 12, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(errorF);
        }
    }

    private final void o() {
        d0(null);
    }

    private final ActionComponentData y(JSONObject details) {
        return new ActionComponentData(this.paymentDataRepository.b(), details);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: H, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if ((action instanceof SdkAction ? (SdkAction) action : null) == null) {
            B(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        SdkAction<WeChatPaySdkData> sdkAction = (SdkAction) action;
        SdkData sdkData = sdkAction.getSdkData();
        if (sdkData == null || !(sdkData instanceof WeChatPaySdkData)) {
            B(new ComponentException("SDK Data is null", null, 2, null));
            return;
        }
        d0(sdkAction);
        ff.j jVar = ff.j.f30326a;
        String paymentMethodType = action.getPaymentMethodType();
        String str = paymentMethodType == null ? "" : paymentMethodType;
        String type = action.getType();
        a.Log logB = ff.j.b(jVar, str, type == null ? "" : type, null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logB);
        }
        J((SdkAction) action);
        S((WeChatPaySdkData) sdkData, activity);
    }

    public final void T(BaseResp baseResponse) {
        s.i(baseResponse, "baseResponse");
        JSONObject jSONObjectW = W(baseResponse);
        if (jSONObjectW != null) {
            A(jSONObjectW);
        }
    }

    public void Y() {
        this.observerRepository.b();
    }

    @Override // nf.a
    public void Z(CheckoutException e11) {
        s.i(e11, "e");
        B(e11);
    }

    @Override // nf.b
    public void f() {
        Y();
    }

    @Override // nf.d
    public void h(Intent intent) {
        s.i(intent, "intent");
        this.iwxApi.handleIntent(intent, this.eventHandler);
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // nf.b
    public void q(f70.o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        b0();
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, f70.o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(z(), w(), null, lifecycleOwner, coroutineScope, callback);
    }

    @Override // nf.a
    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @Override // nf.c
    public i70.g<ActionComponentData> z() {
        return this.detailsFlow;
    }
}
