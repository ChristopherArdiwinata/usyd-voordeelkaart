package ib;

import app.cash.paykit.core.exceptions.CashAppPayApiNetworkException;
import app.cash.paykit.core.models.analytics.EventStream2Event;
import app.cash.paykit.core.models.analytics.EventStream2Response;
import app.cash.paykit.core.models.analytics.payloads.AnalyticsCustomerRequestPayload;
import app.cash.paykit.core.models.analytics.payloads.AnalyticsEventListenerPayload;
import app.cash.paykit.core.models.analytics.payloads.AnalyticsInitializationPayload;
import app.cash.paykit.core.models.common.Action;
import app.cash.paykit.core.models.response.AuthFlowTriggers;
import app.cash.paykit.core.models.response.CustomerProfile;
import app.cash.paykit.core.models.response.CustomerResponseData;
import app.cash.paykit.core.models.response.Grant;
import app.cash.paykit.core.models.response.Origin;
import com.adyen.checkout.components.core.action.RedirectAction;
import com.adyen.threeds2.R;
import db.d;
import fb.AnalyticEntry;
import g40.r;
import hb.f;
import hb.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import kotlinx.datetime.Instant;
import nb.a;
import p10.q;
import tb.e;

/* JADX INFO: compiled from: PayKitAnalyticsEventDispatcherImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010'J5\u0010*\u001a\u00020%2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020%2\u0006\u0010,\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020%2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020%2\u0006\u00104\u001a\u0002032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020%H\u0016¢\u0006\u0004\b7\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00108R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00108R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00108R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00108R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00109R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010:R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010@¨\u0006B"}, d2 = {"Lib/c;", "Lib/b;", "", "sdkVersion", "clientId", "userAgent", "sdkEnvironment", "Ldb/d;", "payKitAnalytics", "Lhb/g;", "networkManager", "Lp10/q;", "moshi", "Ltb/e;", "uuidManager", "Ltb/a;", "clock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldb/d;Lhb/g;Lp10/q;Ltb/e;Ltb/a;)V", "", "Lqb/a;", "paymentKitActions", "Lapp/cash/paykit/core/models/common/Action;", "apiActions", "requestId", "redirectUri", "Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "i", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "customerResponseData", "j", "(Lapp/cash/paykit/core/models/response/CustomerResponseData;)Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "Lhb/f;", "state", "k", "(Lhb/f;)Ljava/lang/String;", "Ll30/j0;", "g", "()V", "e", "f", "a", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "cashAppPayState", "d", "(Lhb/f;Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "Lhb/f$a;", "approved", "b", "(Lhb/f$a;)V", "Lhb/f$c;", "payKitExceptionState", "c", "(Lhb/f$c;Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "shutdown", "Ljava/lang/String;", "Ldb/d;", "Lhb/g;", "Lp10/q;", "h", "Ltb/e;", "Ltb/a;", "Leb/b;", "Leb/b;", "eventStreamDeliverHandler", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String sdkVersion;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clientId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String userAgent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String sdkEnvironment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final d payKitAnalytics;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final g networkManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final q moshi;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final e uuidManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final tb.a clock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private eb.b eventStreamDeliverHandler;

    /* JADX INFO: compiled from: PayKitAnalyticsEventDispatcherImpl.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"ib/c$a", "Leb/b;", "", "Lfb/a;", "entries", "Leb/c;", "deliveryListener", "Ll30/j0;", "b", "(Ljava/util/List;Leb/c;)V", "", "e", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "deliverableType", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends eb.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final String deliverableType = "AnalyticsEventStream2Event";

        a() {
        }

        @Override // eb.b
        public void b(List<AnalyticEntry> entries, eb.c deliveryListener) {
            s.i(entries, "entries");
            s.i(deliveryListener, "deliveryListener");
            ArrayList arrayList = new ArrayList(u.y(entries, 10));
            Iterator<T> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(((AnalyticEntry) it.next()).getContent());
            }
            nb.a<EventStream2Response> aVarC = c.this.networkManager.c(arrayList);
            if (aVarC instanceof a.b) {
                deliveryListener.a(entries);
            } else if (aVarC instanceof a.c) {
                deliveryListener.b(entries);
            }
        }

        @Override // eb.b
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getDeliverableType() {
            return this.deliverableType;
        }
    }

    public c(String sdkVersion, String clientId, String userAgent, String sdkEnvironment, d payKitAnalytics, g networkManager, q moshi, e uuidManager, tb.a clock) {
        s.i(sdkVersion, "sdkVersion");
        s.i(clientId, "clientId");
        s.i(userAgent, "userAgent");
        s.i(sdkEnvironment, "sdkEnvironment");
        s.i(payKitAnalytics, "payKitAnalytics");
        s.i(networkManager, "networkManager");
        s.i(moshi, "moshi");
        s.i(uuidManager, "uuidManager");
        s.i(clock, "clock");
        this.sdkVersion = sdkVersion;
        this.clientId = clientId;
        this.userAgent = userAgent;
        this.sdkEnvironment = sdkEnvironment;
        this.payKitAnalytics = payKitAnalytics;
        this.networkManager = networkManager;
        this.moshi = moshi;
        this.uuidManager = uuidManager;
        this.clock = clock;
        a aVar = new a();
        this.eventStreamDeliverHandler = aVar;
        payKitAnalytics.j(aVar);
    }

    private final AnalyticsCustomerRequestPayload i(List<? extends qb.a> paymentKitActions, List<Action> apiActions, String requestId, String redirectUri) {
        f fVar = requestId != null ? f.k.f34815a : f.d.f34808a;
        String strF = p10.u.a(this.moshi, o0.m(List.class, r.INSTANCE.d(o0.l(Action.class)))).f(apiActions);
        s.h(strF, "moshiAdapter.toJson(apiActions)");
        return new AnalyticsCustomerRequestPayload(this.sdkVersion, this.userAgent, "android", this.clientId, this.sdkEnvironment, k(fVar), strF, "IN_APP", redirectUri != null ? new ob.a(redirectUri) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -512, 7, null);
    }

    private final AnalyticsCustomerRequestPayload j(CustomerResponseData customerResponseData) {
        CustomerProfile customerProfile;
        CustomerProfile customerProfile2;
        Origin origin;
        Origin origin2;
        Instant createdAt;
        Instant updatedAt;
        AuthFlowTriggers authFlowTriggers;
        String strF = (customerResponseData != null ? customerResponseData.g() : null) != null ? p10.u.a(this.moshi, o0.m(List.class, r.INSTANCE.d(o0.l(Grant.class)))).f(customerResponseData.g()) : null;
        String str = this.sdkVersion;
        String str2 = this.userAgent;
        String str3 = this.clientId;
        String status = customerResponseData != null ? customerResponseData.getStatus() : null;
        String mobileUrl = (customerResponseData == null || (authFlowTriggers = customerResponseData.getAuthFlowTriggers()) == null) ? null : authFlowTriggers.getMobileUrl();
        Long lValueOf = (customerResponseData == null || (updatedAt = customerResponseData.getUpdatedAt()) == null) ? null : Long.valueOf(updatedAt.toEpochMilliseconds());
        Long lValueOf2 = (customerResponseData == null || (createdAt = customerResponseData.getCreatedAt()) == null) ? null : Long.valueOf(createdAt.toEpochMilliseconds());
        String type = (customerResponseData == null || (origin2 = customerResponseData.getOrigin()) == null) ? null : origin2.getType();
        return new AnalyticsCustomerRequestPayload(str, str2, "android", str3, this.sdkEnvironment, null, null, null, null, null, null, status, "IN_APP", customerResponseData != null ? customerResponseData.getId() : null, null, mobileUrl, null, lValueOf2, lValueOf, (customerResponseData == null || (origin = customerResponseData.getOrigin()) == null) ? null : origin.getId(), type, null, null, null, (customerResponseData == null || (customerProfile2 = customerResponseData.getCustomerProfile()) == null) ? null : customerProfile2.getId(), (customerResponseData == null || (customerProfile = customerResponseData.getCustomerProfile()) == null) ? null : customerProfile.getCashTag(), null, null, null, null, strF, null, null, null, null, -1126086688, 7, null);
    }

    private final String k(f state) {
        if (state instanceof f.a) {
            return "approved";
        }
        if (s.e(state, f.b.f34806a)) {
            return RedirectAction.ACTION_TYPE;
        }
        if (s.e(state, f.i.f34813a)) {
            return "refreshing";
        }
        if (s.e(state, f.d.f34808a)) {
            return "create";
        }
        if (s.e(state, f.e.f34809a)) {
            return "declined";
        }
        if (s.e(state, f.C0488f.f34810a)) {
            return "not_started";
        }
        if (state instanceof f.c) {
            return "paykit_exception";
        }
        if (s.e(state, f.g.f34811a)) {
            return "polling";
        }
        if (state instanceof f.h) {
            return "ready_to_authorize";
        }
        if (s.e(state, f.j.f34814a)) {
            return "retrieve_existing_customer_request";
        }
        if (s.e(state, f.k.f34815a)) {
            return "update";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ib.b
    public void a(List<? extends qb.a> paymentKitActions, List<Action> apiActions, String redirectUri) {
        s.i(paymentKitActions, "paymentKitActions");
        s.i(apiActions, "apiActions");
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsCustomerRequestPayload.class)).f(i(paymentKitActions, apiActions, null, redirectUri));
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_customer_request", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void b(f.a approved) {
        s.i(approved, "approved");
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsCustomerRequestPayload.class)).f(AnalyticsCustomerRequestPayload.e(j(approved.getResponseData()), null, null, null, null, null, k(approved), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -33, 7, null));
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_customer_request", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void c(f.c payKitExceptionState, CustomerResponseData customerResponseData) {
        AnalyticsCustomerRequestPayload analyticsCustomerRequestPayloadE;
        s.i(payKitExceptionState, "payKitExceptionState");
        AnalyticsCustomerRequestPayload analyticsCustomerRequestPayloadE2 = AnalyticsCustomerRequestPayload.e(j(customerResponseData), null, null, null, null, null, k(payKitExceptionState), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -33, 7, null);
        if (payKitExceptionState.getException() instanceof CashAppPayApiNetworkException) {
            CashAppPayApiNetworkException cashAppPayApiNetworkException = (CashAppPayApiNetworkException) payKitExceptionState.getException();
            analyticsCustomerRequestPayloadE = AnalyticsCustomerRequestPayload.e(analyticsCustomerRequestPayloadE2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, cashAppPayApiNetworkException.getCategory(), cashAppPayApiNetworkException.getCode(), cashAppPayApiNetworkException.getDetail(), cashAppPayApiNetworkException.getField_value(), Integer.MAX_VALUE, 0, null);
        } else {
            Throwable cause = payKitExceptionState.getException().getCause();
            analyticsCustomerRequestPayloadE = AnalyticsCustomerRequestPayload.e(analyticsCustomerRequestPayloadE2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, cause != null ? cause.toString() : null, payKitExceptionState.getException().getMessage(), null, -1, 4, null);
        }
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsCustomerRequestPayload.class)).f(analyticsCustomerRequestPayloadE);
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_customer_request", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void d(f cashAppPayState, CustomerResponseData customerResponseData) {
        s.i(cashAppPayState, "cashAppPayState");
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsCustomerRequestPayload.class)).f(AnalyticsCustomerRequestPayload.e(j(customerResponseData), null, null, null, null, null, k(cashAppPayState), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -33, 7, null));
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_customer_request", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void e() {
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsEventListenerPayload.class)).f(new AnalyticsEventListenerPayload(this.sdkVersion, this.userAgent, "android", this.clientId, this.sdkEnvironment, true));
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_event_listener", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void f() {
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsEventListenerPayload.class)).f(new AnalyticsEventListenerPayload(this.sdkVersion, this.userAgent, "android", this.clientId, this.sdkEnvironment, false));
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_event_listener", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void g() {
        String strF = p10.u.a(this.moshi, o0.l(AnalyticsInitializationPayload.class)).f(new AnalyticsInitializationPayload(this.sdkVersion, this.userAgent, "android", this.clientId, this.sdkEnvironment));
        s.h(strF, "moshiAdapter.toJson(payload)");
        String strF2 = p10.u.a(this.moshi, o0.l(EventStream2Event.class)).f(new EventStream2Event("paykitsdk-android", "mobile_cap_pk_initialization", strF, this.clock.a(), this.uuidManager.a()));
        s.h(strF2, "es2EventAdapter.toJson(eventStream2Event)");
        this.payKitAnalytics.k(new AnalyticsEventStream2Event(strF2));
    }

    @Override // ib.b
    public void shutdown() {
        this.payKitAnalytics.m();
    }

    public /* synthetic */ c(String str, String str2, String str3, String str4, d dVar, g gVar, q qVar, e eVar, tb.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, dVar, gVar, (i11 & 64) != 0 ? rb.a.f65328a.a(true) : qVar, (i11 & 128) != 0 ? new tb.f() : eVar, (i11 & 256) != 0 ? new tb.b() : aVar);
    }
}
