package tk;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CheckoutSessionResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Ltk/c;", "", "<init>", "()V", "a", "b", "Ltk/c$a;", "Ltk/c$b;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c {

    /* JADX INFO: compiled from: CheckoutSessionResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltk/c$a;", "Ltk/c;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "exception", "<init>", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "a", "Lcom/adyen/checkout/core/exception/CheckoutException;", "getException", "()Lcom/adyen/checkout/core/exception/CheckoutException;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CheckoutException exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CheckoutException exception) {
            super(null);
            s.i(exception, "exception");
            this.exception = exception;
        }
    }

    /* JADX INFO: compiled from: CheckoutSessionResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Ltk/c$b;", "Ltk/c;", "Ltk/a;", "checkoutSession", "<init>", "(Ltk/a;)V", "a", "Ltk/a;", "()Ltk/a;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CheckoutSession checkoutSession;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CheckoutSession checkoutSession) {
            super(null);
            s.i(checkoutSession, "checkoutSession");
            this.checkoutSession = checkoutSession;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CheckoutSession getCheckoutSession() {
            return this.checkoutSession;
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private c() {
    }
}
