package k70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;

/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lp30/h;", "context", "", "exception", "Ll30/j0;", "a", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final void a(p30.h hVar, Throwable th2) {
        Iterator<f70.l0> it = f.a().iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(hVar, th2);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th3) {
                f.b(f70.m0.b(th2, th3));
            }
        }
        try {
            l30.g.a(th2, new DiagnosticCoroutineContextException(hVar));
        } catch (Throwable unused2) {
        }
        f.b(th2);
    }
}
