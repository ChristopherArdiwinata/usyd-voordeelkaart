package sr;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l0<TResult> extends j<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69336a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f69337b = new h0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f69339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f69340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f69341f;

    l0() {
    }

    private final void A() {
        synchronized (this.f69336a) {
            try {
                if (this.f69338c) {
                    this.f69337b.b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void x() {
        kq.q.q(this.f69338c, "Task is not yet complete");
    }

    private final void y() {
        if (this.f69338c) {
            throw DuplicateTaskCompletionException.a(this);
        }
    }

    private final void z() {
        if (this.f69339d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> a(@NonNull Executor executor, @NonNull d dVar) {
        this.f69337b.a(new x(executor, dVar));
        A();
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> b(@NonNull d dVar) {
        a(l.f69334a, dVar);
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> c(@NonNull Executor executor, @NonNull e<TResult> eVar) {
        this.f69337b.a(new z(executor, eVar));
        A();
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> d(@NonNull e<TResult> eVar) {
        this.f69337b.a(new z(l.f69334a, eVar));
        A();
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> e(@NonNull Executor executor, @NonNull f fVar) {
        this.f69337b.a(new b0(executor, fVar));
        A();
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> f(@NonNull f fVar) {
        e(l.f69334a, fVar);
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> g(@NonNull Executor executor, @NonNull g<? super TResult> gVar) {
        this.f69337b.a(new d0(executor, gVar));
        A();
        return this;
    }

    @Override // sr.j
    @NonNull
    public final j<TResult> h(@NonNull g<? super TResult> gVar) {
        g(l.f69334a, gVar);
        return this;
    }

    @Override // sr.j
    @NonNull
    public final <TContinuationResult> j<TContinuationResult> i(@NonNull Executor executor, @NonNull c<TResult, TContinuationResult> cVar) {
        l0 l0Var = new l0();
        this.f69337b.a(new t(executor, cVar, l0Var));
        A();
        return l0Var;
    }

    @Override // sr.j
    @NonNull
    public final <TContinuationResult> j<TContinuationResult> j(@NonNull Executor executor, @NonNull c<TResult, j<TContinuationResult>> cVar) {
        l0 l0Var = new l0();
        this.f69337b.a(new v(executor, cVar, l0Var));
        A();
        return l0Var;
    }

    @Override // sr.j
    public final Exception k() {
        Exception exc;
        synchronized (this.f69336a) {
            exc = this.f69341f;
        }
        return exc;
    }

    @Override // sr.j
    public final TResult l() {
        TResult tresult;
        synchronized (this.f69336a) {
            try {
                x();
                z();
                Exception exc = this.f69341f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.f69340e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // sr.j
    public final <X extends Throwable> TResult m(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f69336a) {
            try {
                x();
                z();
                if (cls.isInstance(this.f69341f)) {
                    throw cls.cast(this.f69341f);
                }
                Exception exc = this.f69341f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.f69340e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // sr.j
    public final boolean n() {
        return this.f69339d;
    }

    @Override // sr.j
    public final boolean o() {
        boolean z11;
        synchronized (this.f69336a) {
            z11 = this.f69338c;
        }
        return z11;
    }

    @Override // sr.j
    public final boolean p() {
        boolean z11;
        synchronized (this.f69336a) {
            try {
                z11 = false;
                if (this.f69338c && !this.f69339d && this.f69341f == null) {
                    z11 = true;
                }
            } finally {
            }
        }
        return z11;
    }

    @Override // sr.j
    @NonNull
    public final <TContinuationResult> j<TContinuationResult> q(Executor executor, i<TResult, TContinuationResult> iVar) {
        l0 l0Var = new l0();
        this.f69337b.a(new f0(executor, iVar, l0Var));
        A();
        return l0Var;
    }

    @Override // sr.j
    @NonNull
    public final <TContinuationResult> j<TContinuationResult> r(@NonNull i<TResult, TContinuationResult> iVar) {
        Executor executor = l.f69334a;
        l0 l0Var = new l0();
        this.f69337b.a(new f0(executor, iVar, l0Var));
        A();
        return l0Var;
    }

    public final void s(Object obj) {
        synchronized (this.f69336a) {
            y();
            this.f69338c = true;
            this.f69340e = obj;
        }
        this.f69337b.b(this);
    }

    public final boolean t(Object obj) {
        synchronized (this.f69336a) {
            try {
                if (this.f69338c) {
                    return false;
                }
                this.f69338c = true;
                this.f69340e = obj;
                this.f69337b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void u(@NonNull Exception exc) {
        kq.q.m(exc, "Exception must not be null");
        synchronized (this.f69336a) {
            y();
            this.f69338c = true;
            this.f69341f = exc;
        }
        this.f69337b.b(this);
    }

    public final boolean v(@NonNull Exception exc) {
        kq.q.m(exc, "Exception must not be null");
        synchronized (this.f69336a) {
            try {
                if (this.f69338c) {
                    return false;
                }
                this.f69338c = true;
                this.f69341f = exc;
                this.f69337b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean w() {
        synchronized (this.f69336a) {
            try {
                if (this.f69338c) {
                    return false;
                }
                this.f69338c = true;
                this.f69339d = true;
                this.f69337b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
