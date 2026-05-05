package app.cash.paykit.core.exceptions;

import com.adyen.threeds2.R;
import kb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppPayNetworkException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lapp/cash/paykit/core/exceptions/CashAppPayNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkb/a;", "errorType", "<init>", "(Lkb/a;)V", "a", "Lkb/a;", "getErrorType", "()Lkb/a;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class CashAppPayNetworkException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a errorType;

    public CashAppPayNetworkException(a errorType) {
        s.i(errorType, "errorType");
        this.errorType = errorType;
    }
}
