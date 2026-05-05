package sr;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public static <TResult> TResult a(@NonNull j<TResult> jVar) throws ExecutionException, InterruptedException {
        kq.q.j();
        kq.q.h();
        kq.q.m(jVar, "Task must not be null");
        if (jVar.o()) {
            return (TResult) l(jVar);
        }
        o oVar = new o(null);
        m(jVar, oVar);
        oVar.c();
        return (TResult) l(jVar);
    }

    public static <TResult> TResult b(@NonNull j<TResult> jVar, long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        kq.q.j();
        kq.q.h();
        kq.q.m(jVar, "Task must not be null");
        kq.q.m(timeUnit, "TimeUnit must not be null");
        if (jVar.o()) {
            return (TResult) l(jVar);
        }
        o oVar = new o(null);
        m(jVar, oVar);
        if (oVar.e(j11, timeUnit)) {
            return (TResult) l(jVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @NonNull
    @Deprecated
    public static <TResult> j<TResult> c(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        kq.q.m(executor, "Executor must not be null");
        kq.q.m(callable, "Callback must not be null");
        l0 l0Var = new l0();
        executor.execute(new m0(l0Var, callable));
        return l0Var;
    }

    @NonNull
    public static <TResult> j<TResult> d() {
        l0 l0Var = new l0();
        l0Var.w();
        return l0Var;
    }

    @NonNull
    public static <TResult> j<TResult> e(@NonNull Exception exc) {
        l0 l0Var = new l0();
        l0Var.u(exc);
        return l0Var;
    }

    @NonNull
    public static <TResult> j<TResult> f(TResult tresult) {
        l0 l0Var = new l0();
        l0Var.s(tresult);
        return l0Var;
    }

    @NonNull
    public static j<Void> g(Collection<? extends j<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return f(null);
        }
        Iterator<? extends j<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        l0 l0Var = new l0();
        q qVar = new q(collection.size(), l0Var);
        Iterator<? extends j<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            m(it2.next(), qVar);
        }
        return l0Var;
    }

    @NonNull
    public static j<Void> h(j<?>... jVarArr) {
        return (jVarArr == null || jVarArr.length == 0) ? f(null) : g(Arrays.asList(jVarArr));
    }

    @NonNull
    public static j<List<j<?>>> i(Collection<? extends j<?>> collection) {
        return j(l.f69334a, collection);
    }

    @NonNull
    public static j<List<j<?>>> j(@NonNull Executor executor, Collection<? extends j<?>> collection) {
        return (collection == null || collection.isEmpty()) ? f(Collections.EMPTY_LIST) : g(collection).j(executor, new n0(collection));
    }

    @NonNull
    public static j<List<j<?>>> k(j<?>... jVarArr) {
        return (jVarArr == null || jVarArr.length == 0) ? f(Collections.EMPTY_LIST) : i(Arrays.asList(jVarArr));
    }

    private static Object l(@NonNull j jVar) throws ExecutionException {
        if (jVar.p()) {
            return jVar.l();
        }
        if (jVar.n()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(jVar.k());
    }

    private static void m(j jVar, p pVar) {
        Executor executor = l.f69335b;
        jVar.g(executor, pVar);
        jVar.e(executor, pVar);
        jVar.a(executor, pVar);
    }
}
