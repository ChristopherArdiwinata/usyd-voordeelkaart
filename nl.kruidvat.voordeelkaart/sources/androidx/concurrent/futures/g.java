package androidx.concurrent.futures;

import f70.n;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.u;
import l30.v;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/concurrent/futures/g;", "T", "Ljava/lang/Runnable;", "Lcom/google/common/util/concurrent/f;", "futureToObserve", "Lf70/n;", "continuation", "<init>", "(Lcom/google/common/util/concurrent/f;Lf70/n;)V", "Ll30/j0;", "run", "()V", "a", "Lcom/google/common/util/concurrent/f;", "getFutureToObserve", "()Lcom/google/common/util/concurrent/f;", "b", "Lf70/n;", "getContinuation", "()Lf70/n;", "concurrent-futures-ktx"}, k = 1, mv = {1, 4, 0})
final class g<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.google.common.util.concurrent.f<T> futureToObserve;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public g(com.google.common.util.concurrent.f<T> futureToObserve, n<? super T> continuation) {
        s.j(futureToObserve, "futureToObserve");
        s.j(continuation, "continuation");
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
            n<T> nVar = this.continuation;
            u.Companion companion = u.INSTANCE;
            nVar.resumeWith(u.b(a.n(this.futureToObserve)));
        } catch (ExecutionException e11) {
            n<T> nVar2 = this.continuation;
            Throwable thC = e.c(e11);
            u.Companion companion2 = u.INSTANCE;
            nVar2.resumeWith(u.b(v.a(thC)));
        }
    }
}
