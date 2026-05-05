package kg;

import com.adyen.checkout.dropin.SessionDropInService;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import tk.CheckoutSession;

/* JADX INFO: renamed from: kg.p, reason: from toString */
/* JADX INFO: compiled from: SessionDropInResultContractParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lkg/p;", "", "Ldf/i;", "checkoutConfiguration", "Ltk/a;", "checkoutSession", "Ljava/lang/Class;", "Lcom/adyen/checkout/dropin/SessionDropInService;", "serviceClass", "<init>", "(Ldf/i;Ltk/a;Ljava/lang/Class;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ldf/i;", "()Ldf/i;", "b", "Ltk/a;", "()Ltk/a;", "c", "Ljava/lang/Class;", "()Ljava/lang/Class;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SessionDropInResultContractParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final df.i checkoutConfiguration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final CheckoutSession checkoutSession;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Class<? extends SessionDropInService> serviceClass;

    public SessionDropInResultContractParams(df.i checkoutConfiguration, CheckoutSession checkoutSession, Class<? extends SessionDropInService> serviceClass) {
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(checkoutSession, "checkoutSession");
        kotlin.jvm.internal.s.i(serviceClass, "serviceClass");
        this.checkoutConfiguration = checkoutConfiguration;
        this.checkoutSession = checkoutSession;
        this.serviceClass = serviceClass;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final df.i getCheckoutConfiguration() {
        return this.checkoutConfiguration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CheckoutSession getCheckoutSession() {
        return this.checkoutSession;
    }

    public final Class<? extends SessionDropInService> c() {
        return this.serviceClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionDropInResultContractParams)) {
            return false;
        }
        SessionDropInResultContractParams sessionDropInResultContractParams = (SessionDropInResultContractParams) other;
        return kotlin.jvm.internal.s.e(this.checkoutConfiguration, sessionDropInResultContractParams.checkoutConfiguration) && kotlin.jvm.internal.s.e(this.checkoutSession, sessionDropInResultContractParams.checkoutSession) && kotlin.jvm.internal.s.e(this.serviceClass, sessionDropInResultContractParams.serviceClass);
    }

    public int hashCode() {
        return (((this.checkoutConfiguration.hashCode() * 31) + this.checkoutSession.hashCode()) * 31) + this.serviceClass.hashCode();
    }

    public String toString() {
        return "SessionDropInResultContractParams(checkoutConfiguration=" + this.checkoutConfiguration + ", checkoutSession=" + this.checkoutSession + ", serviceClass=" + this.serviceClass + ")";
    }
}
