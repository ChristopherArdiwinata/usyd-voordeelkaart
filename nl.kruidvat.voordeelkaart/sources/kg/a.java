package kg;

import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DropInActivityEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lkg/a;", "", "<init>", "()V", "a", "b", "c", "d", "e", "f", "Lkg/a$a;", "Lkg/a$b;", "Lkg/a$c;", "Lkg/a$d;", "Lkg/a$e;", "Lkg/a$f;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a {

    /* JADX INFO: renamed from: kg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DropInActivityEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkg/a$a;", "Lkg/a;", "<init>", "()V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0636a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0636a f44563a = new C0636a();

        private C0636a() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DropInActivityEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lkg/a$b;", "Lkg/a;", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "", "isDropInCancelledByUser", "<init>", "(Lcom/adyen/checkout/components/core/OrderRequest;Z)V", "a", "Lcom/adyen/checkout/components/core/OrderRequest;", "()Lcom/adyen/checkout/components/core/OrderRequest;", "b", "Z", "()Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final OrderRequest order;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isDropInCancelledByUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OrderRequest order, boolean z11) {
            super(null);
            kotlin.jvm.internal.s.i(order, "order");
            this.order = order;
            this.isDropInCancelledByUser = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OrderRequest getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsDropInCancelledByUser() {
            return this.isDropInCancelledByUser;
        }
    }

    /* JADX INFO: renamed from: kg.a$c, reason: from toString */
    /* JADX INFO: compiled from: DropInActivityEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkg/a$c;", "Lkg/a;", "Ldf/o;", "paymentComponentState", "<init>", "(Ldf/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ldf/o;", "()Ldf/o;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class MakePartialPayment extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final df.o<?> paymentComponentState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MakePartialPayment(df.o<?> paymentComponentState) {
            super(null);
            kotlin.jvm.internal.s.i(paymentComponentState, "paymentComponentState");
            this.paymentComponentState = paymentComponentState;
        }

        public final df.o<?> a() {
            return this.paymentComponentState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MakePartialPayment) && kotlin.jvm.internal.s.e(this.paymentComponentState, ((MakePartialPayment) other).paymentComponentState);
        }

        public int hashCode() {
            return this.paymentComponentState.hashCode();
        }

        public String toString() {
            return "MakePartialPayment(paymentComponentState=" + this.paymentComponentState + ")";
        }
    }

    /* JADX INFO: compiled from: DropInActivityEvent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lkg/a$d;", "Lkg/a;", "Lkg/b;", "destination", "<init>", "(Lkg/b;)V", "a", "Lkg/b;", "()Lkg/b;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final kg.b destination;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kg.b destination) {
            super(null);
            kotlin.jvm.internal.s.i(destination, "destination");
            this.destination = destination;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final kg.b getDestination() {
            return this.destination;
        }
    }

    /* JADX INFO: renamed from: kg.a$e, reason: from toString */
    /* JADX INFO: compiled from: DropInActivityEvent.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, d2 = {"Lkg/a$e;", "Lkg/a;", "Lcom/adyen/checkout/sessions/core/SessionModel;", "sessionModel", "", "clientKey", "Lcom/adyen/checkout/core/Environment;", "environment", "", "isFlowTakenOver", "Lff/b;", "analyticsManager", "<init>", "(Lcom/adyen/checkout/sessions/core/SessionModel;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;ZLff/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/sessions/core/SessionModel;", "d", "()Lcom/adyen/checkout/sessions/core/SessionModel;", "b", "Ljava/lang/String;", "c", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "Z", "e", "()Z", "Lff/b;", "()Lff/b;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class SessionServiceConnected extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SessionModel sessionModel;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String clientKey;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Environment environment;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isFlowTakenOver;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final ff.b analyticsManager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionServiceConnected(SessionModel sessionModel, String clientKey, Environment environment, boolean z11, ff.b analyticsManager) {
            super(null);
            kotlin.jvm.internal.s.i(sessionModel, "sessionModel");
            kotlin.jvm.internal.s.i(clientKey, "clientKey");
            kotlin.jvm.internal.s.i(environment, "environment");
            kotlin.jvm.internal.s.i(analyticsManager, "analyticsManager");
            this.sessionModel = sessionModel;
            this.clientKey = clientKey;
            this.environment = environment;
            this.isFlowTakenOver = z11;
            this.analyticsManager = analyticsManager;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ff.b getAnalyticsManager() {
            return this.analyticsManager;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getClientKey() {
            return this.clientKey;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Environment getEnvironment() {
            return this.environment;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SessionModel getSessionModel() {
            return this.sessionModel;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsFlowTakenOver() {
            return this.isFlowTakenOver;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionServiceConnected)) {
                return false;
            }
            SessionServiceConnected sessionServiceConnected = (SessionServiceConnected) other;
            return kotlin.jvm.internal.s.e(this.sessionModel, sessionServiceConnected.sessionModel) && kotlin.jvm.internal.s.e(this.clientKey, sessionServiceConnected.clientKey) && kotlin.jvm.internal.s.e(this.environment, sessionServiceConnected.environment) && this.isFlowTakenOver == sessionServiceConnected.isFlowTakenOver && kotlin.jvm.internal.s.e(this.analyticsManager, sessionServiceConnected.analyticsManager);
        }

        public int hashCode() {
            return (((((((this.sessionModel.hashCode() * 31) + this.clientKey.hashCode()) * 31) + this.environment.hashCode()) * 31) + Boolean.hashCode(this.isFlowTakenOver)) * 31) + this.analyticsManager.hashCode();
        }

        public String toString() {
            return "SessionServiceConnected(sessionModel=" + this.sessionModel + ", clientKey=" + this.clientKey + ", environment=" + this.environment + ", isFlowTakenOver=" + this.isFlowTakenOver + ", analyticsManager=" + this.analyticsManager + ")";
        }
    }

    /* JADX INFO: compiled from: DropInActivityEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkg/a$f;", "Lkg/a;", "<init>", "()V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f44573a = new f();

        private f() {
            super(null);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private a() {
    }
}
