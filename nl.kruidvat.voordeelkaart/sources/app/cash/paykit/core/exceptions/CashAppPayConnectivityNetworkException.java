package app.cash.paykit.core.exceptions;

import com.adyen.threeds2.R;
import kb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppPayConnectivityNetworkException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lapp/cash/paykit/core/exceptions/CashAppPayConnectivityNetworkException;", "Lapp/cash/paykit/core/exceptions/CashAppPayNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "<init>", "(Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Exception;", "getE", "()Ljava/lang/Exception;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CashAppPayConnectivityNetworkException extends CashAppPayNetworkException {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CashAppPayConnectivityNetworkException(Exception e11) {
        super(a.CONNECTIVITY);
        s.i(e11, "e");
        this.e = e11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CashAppPayConnectivityNetworkException) && s.e(this.e, ((CashAppPayConnectivityNetworkException) other).e);
    }

    public int hashCode() {
        return this.e.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CashAppPayConnectivityNetworkException(e=" + this.e + ")";
    }
}
