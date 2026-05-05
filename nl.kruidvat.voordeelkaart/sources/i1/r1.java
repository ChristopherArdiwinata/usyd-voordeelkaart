package i1;

import android.os.SystemClock;
import androidx.concurrent.futures.c;
import i1.r1;
import i1.v1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: classes.dex */
public final class r1<T> implements v1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.view.k0<a<T>> f35972a = new androidx.view.k0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<v1.a<? super T>, Executor> f35973b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.view.l0<a<T>> f35974c;

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f35975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f35976b;

        private a(T t11, Throwable th2) {
            this.f35975a = t11;
            this.f35976b = th2;
        }

        static <T> a<T> b(T t11) {
            return new a<>(t11, null);
        }

        public boolean a() {
            return this.f35976b == null;
        }

        public Throwable c() {
            return this.f35976b;
        }

        public T d() {
            if (a()) {
                return this.f35975a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f35975a;
            } else {
                str = "Error: " + this.f35976b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    public static /* synthetic */ void d(r1 r1Var, final a aVar) {
        HashMap map;
        synchronized (r1Var.f35973b) {
            map = new HashMap(r1Var.f35973b);
        }
        for (final Map.Entry entry : map.entrySet()) {
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: i1.q1
                @Override // java.lang.Runnable
                public final void run() {
                    r1.e(entry, aVar);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(Map.Entry entry, a aVar) {
        v1.a aVar2 = (v1.a) entry.getKey();
        if (aVar.a()) {
            aVar2.a(aVar.d());
        } else {
            n7.g.g(aVar.c());
            aVar2.onError(aVar.c());
        }
    }

    public static /* synthetic */ Object f(final r1 r1Var, final c.a aVar) {
        r1Var.getClass();
        k1.a.d().execute(new Runnable() { // from class: i1.o1
            @Override // java.lang.Runnable
            public final void run() {
                r1.j(this.f35951a, aVar);
            }
        });
        return r1Var + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    public static /* synthetic */ void g(final r1 r1Var) {
        if (r1Var.f35974c == null) {
            r1Var.f35974c = new androidx.view.l0() { // from class: i1.p1
                @Override // androidx.view.l0
                public final void a(Object obj) {
                    r1.d(this.f35958a, (r1.a) obj);
                }
            };
        }
        r1Var.f35972a.i(r1Var.f35974c);
    }

    public static /* synthetic */ void h(r1 r1Var) {
        androidx.view.l0<a<T>> l0Var = r1Var.f35974c;
        if (l0Var != null) {
            r1Var.f35972a.m(l0Var);
        }
    }

    public static /* synthetic */ void i(r1 r1Var, v1.a aVar) {
        a<T> aVarE = r1Var.f35972a.e();
        if (aVarE == null) {
            return;
        }
        if (aVarE.a()) {
            aVar.a(aVarE.d());
        } else {
            n7.g.g(aVarE.c());
            aVar.onError(aVarE.c());
        }
    }

    public static /* synthetic */ void j(r1 r1Var, c.a aVar) {
        a<T> aVarE = r1Var.f35972a.e();
        if (aVarE == null) {
            aVar.f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (aVarE.a()) {
            aVar.c(aVarE.d());
        } else {
            n7.g.g(aVarE.c());
            aVar.f(aVarE.c());
        }
    }

    private void k() {
        k1.a.d().execute(new Runnable() { // from class: i1.m1
            @Override // java.lang.Runnable
            public final void run() {
                r1.h(this.f35922a);
            }
        });
    }

    private void l() {
        k1.a.d().execute(new Runnable() { // from class: i1.n1
            @Override // java.lang.Runnable
            public final void run() {
                r1.g(this.f35949a);
            }
        });
    }

    @Override // i1.v1
    public void a(Executor executor, final v1.a<? super T> aVar) {
        synchronized (this.f35973b) {
            try {
                boolean zIsEmpty = this.f35973b.isEmpty();
                this.f35973b.put(aVar, executor);
                if (zIsEmpty) {
                    l();
                } else {
                    executor.execute(new Runnable() { // from class: i1.k1
                        @Override // java.lang.Runnable
                        public final void run() {
                            r1.i(this.f35912a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.v1
    public com.google.common.util.concurrent.f<T> b() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: i1.l1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return r1.f(this.f35916a, aVar);
            }
        });
    }

    @Override // i1.v1
    public void c(v1.a<? super T> aVar) {
        synchronized (this.f35973b) {
            try {
                this.f35973b.remove(aVar);
                if (this.f35973b.isEmpty()) {
                    k();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void m(T t11) {
        this.f35972a.l(a.b(t11));
    }
}
