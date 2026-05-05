package sa;

import com.adyen.threeds2.R;
import f70.n;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import l30.u;

/* JADX INFO: compiled from: WorkerWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lsa/b0;", "T", "Ljava/lang/Runnable;", "Lcom/google/common/util/concurrent/f;", "futureToObserve", "Lf70/n;", "continuation", "<init>", "(Lcom/google/common/util/concurrent/f;Lf70/n;)V", "Ll30/j0;", "run", "()V", "a", "Lcom/google/common/util/concurrent/f;", "getFutureToObserve", "()Lcom/google/common/util/concurrent/f;", "b", "Lf70/n;", "getContinuation", "()Lf70/n;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b0<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.google.common.util.concurrent.f<T> futureToObserve;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f70.n<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(com.google.common.util.concurrent.f<T> futureToObserve, f70.n<? super T> continuation) {
        kotlin.jvm.internal.s.i(futureToObserve, "futureToObserve");
        kotlin.jvm.internal.s.i(continuation, "continuation");
        this.futureToObserve = futureToObserve;
        this.continuation = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.futureToObserve.isCancelled()) {
            n.a.a(this.continuation, null, 1, null);
            return;
        }
        try {
            f70.n<T> nVar = this.continuation;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(q1.e(this.futureToObserve)));
        } catch (ExecutionException e11) {
            f70.n<T> nVar2 = this.continuation;
            u.Companion companion2 = l30.u.INSTANCE;
            nVar2.resumeWith(l30.u.b(l30.v.a(q1.f(e11))));
        }
    }
}
