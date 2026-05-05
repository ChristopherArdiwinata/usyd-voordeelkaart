package lb;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import app.cash.paykit.core.exceptions.CashAppPayIntegrationException;
import app.cash.paykit.core.exceptions.CashAppPayNetworkException;
import app.cash.paykit.core.models.response.AuthFlowTriggers;
import app.cash.paykit.core.models.response.CustomerResponseData;
import app.cash.paykit.core.models.response.CustomerTopLevelResponse;
import app.cash.paykit.core.utils.ThreadPurpose;
import com.adyen.threeds2.R;
import hb.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kotlinx.datetime.Clock;
import kotlinx.datetime.Instant;
import l30.j0;
import nb.a;
import ub.b;

/* JADX INFO: compiled from: CashAppPayImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BY\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J#\u0010'\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00032\n\u0010&\u001a\u00060$j\u0002`%H\u0002¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\u00020)2\u0006\u0010#\u001a\u00020\u00032\n\u0010&\u001a\u00060$j\u0002`%H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u0010\u0019J1\u00105\u001a\u00020\u00172\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\b\u00103\u001a\u0004\u0018\u00010\u00032\b\u00104\u001a\u0004\u0018\u00010\u0003H\u0017¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u0010\u0019J\u0017\u00109\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b9\u0010\"J\u0017\u0010<\u001a\u00020\u00172\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0017H\u0016¢\u0006\u0004\b>\u0010\u0019J\u000f\u0010?\u001a\u00020\u0017H\u0016¢\u0006\u0004\b?\u0010\u0019J\u000f\u0010@\u001a\u00020\u0017H\u0016¢\u0006\u0004\b@\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010AR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010CR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010DR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010ER\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010FR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010 \u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010S\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\u00118\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bO\u0010P\"\u0004\bQ\u0010R\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006T"}, d2 = {"Llb/d;", "Lhb/a;", "Llb/e;", "", "clientId", "Lhb/g;", "networkManager", "Lib/b;", "analyticsEventDispatcher", "Lhb/d;", "payKitLifecycleListener", "", "useSandboxEnvironment", "Lub/b;", "logger", "Ltb/c;", "singleThreadManager", "Lhb/f;", "initialState", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "initialCustomerResponseData", "<init>", "(Ljava/lang/String;Lhb/g;Lib/b;Lhb/d;ZLub/b;Ltb/c;Lhb/f;Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "Ll30/j0;", "n", "()V", "p", "r", "Ly60/b;", "delay", "t", "(J)V", "customerResponseData", "v", "(Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "msg", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "q", "(Ljava/lang/String;Ljava/lang/Exception;)V", "Lhb/f$c;", "y", "(Ljava/lang/String;Ljava/lang/Exception;)Lhb/f$c;", "wasSuccessful", "x", "(Z)V", "z", "", "Lqb/a;", "paymentActions", "redirectUri", "referenceId", "c", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "a", "customerData", "m", "Lhb/e;", "listener", "f", "(Lhb/e;)V", "e", "b", "d", "Ljava/lang/String;", "Lhb/g;", "Lib/b;", "Lhb/d;", "Z", "Lub/b;", "g", "Ltb/c;", "h", "Lhb/e;", "callbackListener", "i", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "value", "j", "Lhb/f;", "w", "(Lhb/f;)V", "currentState", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements hb.a, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String clientId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final hb.g networkManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ib.b analyticsEventDispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final hb.d payKitLifecycleListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean useSandboxEnvironment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ub.b logger;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final tb.c singleThreadManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private hb.e callbackListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private CustomerResponseData customerResponseData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private hb.f currentState;

    /* JADX INFO: compiled from: CashAppPayImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<j0> {
        a() {
            super(0);
        }

        public final void a() {
            if (s.e(d.this.currentState, f.i.f34813a)) {
                d.this.w(new f.c(new CashAppPayNetworkException(kb.a.CONNECTIVITY)));
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CashAppPayImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f47228c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j11) {
            super(0);
            this.f47228c = j11;
        }

        public final void a() {
            d.this.t(this.f47228c);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    public d(String clientId, hb.g networkManager, ib.b analyticsEventDispatcher, hb.d payKitLifecycleListener, boolean z11, ub.b logger, tb.c singleThreadManager, hb.f initialState, CustomerResponseData customerResponseData) {
        s.i(clientId, "clientId");
        s.i(networkManager, "networkManager");
        s.i(analyticsEventDispatcher, "analyticsEventDispatcher");
        s.i(payKitLifecycleListener, "payKitLifecycleListener");
        s.i(logger, "logger");
        s.i(singleThreadManager, "singleThreadManager");
        s.i(initialState, "initialState");
        this.clientId = clientId;
        this.networkManager = networkManager;
        this.analyticsEventDispatcher = analyticsEventDispatcher;
        this.payKitLifecycleListener = payKitLifecycleListener;
        this.useSandboxEnvironment = z11;
        this.logger = logger;
        this.singleThreadManager = singleThreadManager;
        this.customerResponseData = customerResponseData;
        this.currentState = initialState;
        payKitLifecycleListener.a(this);
        analyticsEventDispatcher.g();
    }

    private final void n() {
        this.singleThreadManager.a(ThreadPurpose.REFRESH_AUTH_TOKEN);
        w(f.i.f34813a);
        this.logger.b("CashAppPay", "Will refresh customer request before proceeding with authorization.");
        jb.b.a(this.singleThreadManager.c(ThreadPurpose.DEFERRED_REFRESH, new Runnable() { // from class: lb.c
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                d.o(this.f47215a);
            }
        }), "Error while attempting to run deferred authorization.", this.logger, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(d this$0) throws Exception {
        s.i(this$0, "this$0");
        hb.g gVar = this$0.networkManager;
        String str = this$0.clientId;
        CustomerResponseData customerResponseData = this$0.customerResponseData;
        s.f(customerResponseData);
        nb.a<CustomerTopLevelResponse> aVarB = gVar.b(str, customerResponseData.getId());
        if (aVarB instanceof a.b) {
            a.b bVar = (a.b) aVarB;
            this$0.logger.a("CashAppPay", "Failed to refresh expired auth token customer request.", bVar.getException());
            this$0.w(new f.c(bVar.getException()));
            return;
        }
        this$0.logger.b("CashAppPay", "Refreshed customer request with SUCCESS");
        s.g(aVarB, "null cannot be cast to non-null type app.cash.paykit.core.models.common.NetworkResult.Success<app.cash.paykit.core.models.response.CustomerTopLevelResponse>");
        this$0.customerResponseData = ((CustomerTopLevelResponse) ((a.c) aVarB).a()).getCustomerResponseData();
        if (s.e(this$0.currentState, f.i.f34813a)) {
            CustomerResponseData customerResponseData2 = this$0.customerResponseData;
            s.f(customerResponseData2);
            this$0.m(customerResponseData2);
        }
    }

    private final void p() throws Exception {
        if (this.callbackListener == null) {
            q("No listener registered for state updates.", new CashAppPayIntegrationException("Shouldn't call this function before registering for state updates via `registerForStateUpdates`."));
        }
    }

    private final void q(String msg, Exception exception) throws Exception {
        this.logger.a("CashAppPay", msg, exception);
        if (this.useSandboxEnvironment) {
            throw exception;
        }
    }

    private final void r() {
        jb.b.b(this.singleThreadManager.c(ThreadPurpose.CHECK_APPROVAL_STATUS, new Runnable() { // from class: lb.a
            @Override // java.lang.Runnable
            public final void run() {
                d.s(this.f47212a);
            }
        }), "Could not start checkForApprovalThread.", this.logger, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(d this$0) {
        s.i(this$0, "this$0");
        hb.g gVar = this$0.networkManager;
        String str = this$0.clientId;
        CustomerResponseData customerResponseData = this$0.customerResponseData;
        s.f(customerResponseData);
        nb.a<CustomerTopLevelResponse> aVarB = gVar.b(str, customerResponseData.getId());
        if (aVarB instanceof a.b) {
            this$0.w(new f.c(((a.b) aVarB).getException()));
            return;
        }
        s.g(aVarB, "null cannot be cast to non-null type app.cash.paykit.core.models.common.NetworkResult.Success<app.cash.paykit.core.models.response.CustomerTopLevelResponse>");
        CustomerResponseData customerResponseData2 = ((CustomerTopLevelResponse) ((a.c) aVarB).a()).getCustomerResponseData();
        this$0.customerResponseData = customerResponseData2;
        if (s.e(customerResponseData2 != null ? customerResponseData2.getStatus() : null, "APPROVED")) {
            this$0.x(true);
            return;
        }
        CustomerResponseData customerResponseData3 = this$0.customerResponseData;
        if (!s.e(customerResponseData3 != null ? customerResponseData3.getStatus() : null, "PENDING")) {
            this$0.x(false);
            return;
        }
        try {
            Thread.sleep(500L);
            this$0.r();
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(final long delay) {
        jb.b.a(this.singleThreadManager.c(ThreadPurpose.REFRESH_AUTH_TOKEN, new Runnable() { // from class: lb.b
            @Override // java.lang.Runnable
            public final void run() {
                d.u(delay, this);
            }
        }), "Could not start refreshUnauthorizedThread.", this.logger, new b(delay));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(long j11, d this$0) {
        Instant expiresAt;
        s.i(this$0, "this$0");
        try {
            Thread.sleep(y60.b.w(j11));
            Instant instantNow = Clock.System.INSTANCE.now();
            CustomerResponseData customerResponseData = this$0.customerResponseData;
            if (customerResponseData != null && (expiresAt = customerResponseData.getExpiresAt()) != null && instantNow.compareTo(expiresAt) > 0) {
                b.a.a(this$0.logger, "CashAppPay", "Customer request has expired. Stopping refresh.", null, 4, null);
                return;
            }
            if (!(this$0.currentState instanceof f.h)) {
                this$0.logger.c("CashAppPay", "Not refreshing unauthorized customer request because state is not ReadyToAuthorize");
                return;
            }
            hb.g gVar = this$0.networkManager;
            String str = this$0.clientId;
            CustomerResponseData customerResponseData2 = this$0.customerResponseData;
            s.f(customerResponseData2);
            nb.a<CustomerTopLevelResponse> aVarB = gVar.b(str, customerResponseData2.getId());
            if (aVarB instanceof a.b) {
                this$0.logger.a("CashAppPay", "Failed to refresh expiring auth token customer request.", ((a.b) aVarB).getException());
                this$0.t(j11);
            } else {
                this$0.logger.b("CashAppPay", "Refreshed customer request with SUCCESS");
                s.g(aVarB, "null cannot be cast to non-null type app.cash.paykit.core.models.common.NetworkResult.Success<app.cash.paykit.core.models.response.CustomerTopLevelResponse>");
                this$0.customerResponseData = ((CustomerTopLevelResponse) ((a.c) aVarB).a()).getCustomerResponseData();
                this$0.t(j11);
            }
        } catch (InterruptedException unused) {
        }
    }

    private final void v(CustomerResponseData customerResponseData) {
        AuthFlowTriggers authFlowTriggers = customerResponseData.getAuthFlowTriggers();
        if ((authFlowTriggers != null ? authFlowTriggers.getRefreshesAt() : null) == null) {
            b.a.a(this.logger, "CashAppPay", "Unable to schedule unauthorized customer request refresh. RefreshesAt is null.", null, 4, null);
            return;
        }
        long jZ = y60.b.z(customerResponseData.getAuthFlowTriggers().getRefreshesAt().minus-5sfh64U(customerResponseData.getCreatedAt())) - y60.b.z(hb.b.f34793a.e());
        this.logger.b("CashAppPay", "Scheduling unauthorized customer request refresh in " + jZ + " seconds.");
        t(y60.d.D(jZ, y60.e.SECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(hb.f fVar) {
        j0 j0Var;
        this.currentState = fVar;
        if (fVar instanceof f.a) {
            this.analyticsEventDispatcher.b((f.a) fVar);
        } else if (fVar instanceof f.c) {
            this.analyticsEventDispatcher.c((f.c) fVar, this.customerResponseData);
        } else if (s.e(fVar, f.b.f34806a) || s.e(fVar, f.i.f34813a) || s.e(fVar, f.e.f34809a) || s.e(fVar, f.C0488f.f34810a) || s.e(fVar, f.g.f34811a) || (fVar instanceof f.h) || s.e(fVar, f.j.f34814a)) {
            this.analyticsEventDispatcher.d(fVar, this.customerResponseData);
        } else if (!s.e(fVar, f.d.f34808a)) {
            s.e(fVar, f.k.f34815a);
        }
        hb.e eVar = this.callbackListener;
        if (eVar != null) {
            eVar.h(fVar);
            j0Var = j0.f45804a;
        } else {
            j0Var = null;
        }
        if (j0Var == null) {
            b.a.a(this.logger, "CashAppPay", "State changed to " + fVar.getClass().getSimpleName() + ", but no listeners were notified.Make sure that you've used `registerForStateUpdates` to receive PayKit state updates.", null, 4, null);
            j0 j0Var2 = j0.f45804a;
        }
    }

    private final void x(boolean wasSuccessful) {
        hb.f aVar;
        if (wasSuccessful) {
            CustomerResponseData customerResponseData = this.customerResponseData;
            s.f(customerResponseData);
            aVar = new f.a(customerResponseData);
        } else {
            aVar = f.e.f34809a;
        }
        w(aVar);
    }

    private final f.c y(String msg, Exception exception) throws Exception {
        this.logger.a("CashAppPay", msg, exception);
        if (this.useSandboxEnvironment) {
            throw exception;
        }
        return new f.c(exception);
    }

    private final void z() {
        if (this.currentState instanceof f.b) {
            w(f.g.f34811a);
            r();
        }
    }

    @Override // hb.a
    public void a() throws Exception {
        CustomerResponseData customerResponseData = this.customerResponseData;
        if (customerResponseData == null) {
            q("No customer data found when attempting to authorize.", new CashAppPayIntegrationException("Can't call authorizeCustomerRequest user before calling `createCustomerRequest`. Alternatively provide your own customerData"));
        } else if (!customerResponseData.n()) {
            m(customerResponseData);
        } else {
            this.logger.b("CashAppPay", "Auth token expired when attempting to authenticate, refreshing before proceeding.");
            n();
        }
    }

    @Override // lb.e
    public void b() {
        this.logger.b("CashAppPay", "onApplicationForegrounded");
        z();
    }

    @Override // hb.a
    public void c(List<? extends qb.a> paymentActions, String redirectUri, String referenceId) throws Exception {
        s.i(paymentActions, "paymentActions");
        p();
        if (paymentActions.isEmpty()) {
            w(y("paymentAction should not be empty", new CashAppPayIntegrationException("paymentAction should not be empty")));
            return;
        }
        w(f.d.f34808a);
        nb.a<CustomerTopLevelResponse> aVarA = this.networkManager.a(this.clientId, paymentActions, redirectUri, referenceId);
        if (aVarA instanceof a.b) {
            w(new f.c(((a.b) aVarA).getException()));
        } else if (aVarA instanceof a.c) {
            a.c cVar = (a.c) aVarA;
            this.customerResponseData = ((CustomerTopLevelResponse) cVar.a()).getCustomerResponseData();
            w(new f.h(((CustomerTopLevelResponse) cVar.a()).getCustomerResponseData()));
            v(((CustomerTopLevelResponse) cVar.a()).getCustomerResponseData());
        }
    }

    @Override // lb.e
    public void d() {
        this.logger.b("CashAppPay", "onApplicationBackgrounded");
    }

    @Override // hb.a
    public void e() {
        this.logger.b("CashAppPay", "Unregistering from state updates");
        this.callbackListener = null;
        this.payKitLifecycleListener.b(this);
        this.analyticsEventDispatcher.f();
        this.analyticsEventDispatcher.shutdown();
        this.singleThreadManager.b();
    }

    @Override // hb.a
    public void f(hb.e listener) {
        s.i(listener, "listener");
        this.callbackListener = listener;
        this.analyticsEventDispatcher.e();
    }

    public void m(CustomerResponseData customerData) throws Exception {
        s.i(customerData, "customerData");
        p();
        AuthFlowTriggers authFlowTriggers = customerData.getAuthFlowTriggers();
        String mobileUrl = authFlowTriggers != null ? authFlowTriggers.getMobileUrl() : null;
        if (mobileUrl == null || mobileUrl.length() == 0) {
            throw new IllegalArgumentException("customerData is missing redirect url");
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        try {
            AuthFlowTriggers authFlowTriggers2 = customerData.getAuthFlowTriggers();
            intent.setData(Uri.parse(authFlowTriggers2 != null ? authFlowTriggers2.getMobileUrl() : null));
            this.customerResponseData = customerData;
            if (customerData.n()) {
                this.logger.b("CashAppPay", "Auth token expired when attempting to authenticate, refreshing before proceeding.");
                n();
                return;
            }
            w(f.b.f34806a);
            try {
                jb.a.f41680a.a().startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                AuthFlowTriggers authFlowTriggers3 = customerData.getAuthFlowTriggers();
                w(new f.c(new CashAppPayIntegrationException("Unable to open mobileUrl: " + (authFlowTriggers3 != null ? authFlowTriggers3.getMobileUrl() : null))));
            }
        } catch (NullPointerException unused2) {
            throw new IllegalArgumentException("Cannot parse redirect url");
        }
    }

    public /* synthetic */ d(String str, hb.g gVar, ib.b bVar, hb.d dVar, boolean z11, ub.b bVar2, tb.c cVar, hb.f fVar, CustomerResponseData customerResponseData, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        ub.b bVar3;
        tb.c dVar2;
        boolean z12 = (i11 & 16) != 0 ? false : z11;
        if ((i11 & 64) != 0) {
            bVar3 = bVar2;
            dVar2 = new tb.d(bVar3);
        } else {
            bVar3 = bVar2;
            dVar2 = cVar;
        }
        this(str, gVar, bVar, dVar, z12, bVar3, dVar2, (i11 & 128) != 0 ? f.C0488f.f34810a : fVar, (i11 & 256) != 0 ? null : customerResponseData);
    }
}
