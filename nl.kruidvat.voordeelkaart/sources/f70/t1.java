package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005*\f\b\u0007\u0010\u0007\"\u00020\u00062\u00020\u0006¨\u0006\b"}, d2 = {"Ljava/util/concurrent/Executor;", "Lf70/k0;", "b", "(Ljava/util/concurrent/Executor;)Lf70/k0;", "a", "(Lf70/k0;)Ljava/util/concurrent/Executor;", "Lf70/r1;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t1 {
    public static final Executor a(k0 k0Var) {
        Executor executorX1;
        r1 r1Var = k0Var instanceof r1 ? (r1) k0Var : null;
        return (r1Var == null || (executorX1 = r1Var.getExecutor()) == null) ? new d1(k0Var) : executorX1;
    }

    public static final k0 b(Executor executor) {
        k0 k0Var;
        d1 d1Var = executor instanceof d1 ? (d1) executor : null;
        return (d1Var == null || (k0Var = d1Var.dispatcher) == null) ? new s1(executor) : k0Var;
    }
}
