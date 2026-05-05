package tk;

import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionSetupResponse;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: tk.a, reason: from toString */
/* JADX INFO: compiled from: CheckoutSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\u000e¨\u0006\""}, d2 = {"Ltk/a;", "", "Lcom/adyen/checkout/sessions/core/SessionSetupResponse;", "sessionSetupResponse", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "<init>", "(Lcom/adyen/checkout/sessions/core/SessionSetupResponse;Lcom/adyen/checkout/components/core/OrderRequest;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/sessions/core/SessionSetupResponse;", "c", "()Lcom/adyen/checkout/sessions/core/SessionSetupResponse;", "b", "Lcom/adyen/checkout/components/core/OrderRequest;", "getOrder", "()Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "d", "Ljava/lang/String;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CheckoutSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final SessionSetupResponse sessionSetupResponse;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final OrderRequest order;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientKey;

    public CheckoutSession(SessionSetupResponse sessionSetupResponse, OrderRequest orderRequest, Environment environment, String clientKey) {
        s.i(sessionSetupResponse, "sessionSetupResponse");
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        this.sessionSetupResponse = sessionSetupResponse;
        this.order = orderRequest;
        this.environment = environment;
        this.clientKey = clientKey;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SessionSetupResponse getSessionSetupResponse() {
        return this.sessionSetupResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutSession)) {
            return false;
        }
        CheckoutSession checkoutSession = (CheckoutSession) other;
        return s.e(this.sessionSetupResponse, checkoutSession.sessionSetupResponse) && s.e(this.order, checkoutSession.order) && s.e(this.environment, checkoutSession.environment) && s.e(this.clientKey, checkoutSession.clientKey);
    }

    public int hashCode() {
        int iHashCode = this.sessionSetupResponse.hashCode() * 31;
        OrderRequest orderRequest = this.order;
        return ((((iHashCode + (orderRequest == null ? 0 : orderRequest.hashCode())) * 31) + this.environment.hashCode()) * 31) + this.clientKey.hashCode();
    }

    public String toString() {
        return "CheckoutSession(sessionSetupResponse=" + this.sessionSetupResponse + ", order=" + this.order + ", environment=" + this.environment + ", clientKey=" + this.clientKey + ")";
    }
}
