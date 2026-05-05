package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f5296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f5297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f<Void> f5298c = f.w();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5299d;

        a() {
        }

        private void e() {
            this.f5296a = null;
            this.f5297b = null;
            this.f5298c = null;
        }

        public void a(@NonNull Runnable runnable, @NonNull Executor executor) {
            f<Void> fVar = this.f5298c;
            if (fVar != null) {
                fVar.h(runnable, executor);
            }
        }

        void b() {
            this.f5296a = null;
            this.f5297b = null;
            this.f5298c.s(null);
        }

        public boolean c(T t11) {
            this.f5299d = true;
            d<T> dVar = this.f5297b;
            boolean z11 = dVar != null && dVar.b(t11);
            if (z11) {
                e();
            }
            return z11;
        }

        public boolean d() {
            this.f5299d = true;
            d<T> dVar = this.f5297b;
            boolean z11 = dVar != null && dVar.a(true);
            if (z11) {
                e();
            }
            return z11;
        }

        public boolean f(@NonNull Throwable th2) {
            this.f5299d = true;
            d<T> dVar = this.f5297b;
            boolean z11 = dVar != null && dVar.c(th2);
            if (z11) {
                e();
            }
            return z11;
        }

        protected void finalize() {
            f<Void> fVar;
            d<T> dVar = this.f5297b;
            if (dVar != null && !dVar.isDone()) {
                dVar.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f5296a));
            }
            if (this.f5299d || (fVar = this.f5298c) == null) {
                return;
            }
            fVar.s(null);
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface InterfaceC0062c<T> {
        Object a(@NonNull a<T> aVar) throws Exception;
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    private static final class d<T> implements com.google.common.util.concurrent.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f5300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f5301b = new a();

        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String p() {
                a<T> aVar = d.this.f5300a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f5296a + "]";
            }
        }

        d(a<T> aVar) {
            this.f5300a = new WeakReference<>(aVar);
        }

        boolean a(boolean z11) {
            return this.f5301b.cancel(z11);
        }

        boolean b(T t11) {
            return this.f5301b.s(t11);
        }

        boolean c(Throwable th2) {
            return this.f5301b.t(th2);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z11) {
            a<T> aVar = this.f5300a.get();
            boolean zCancel = this.f5301b.cancel(z11);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f5301b.get();
        }

        @Override // com.google.common.util.concurrent.f
        public void h(@NonNull Runnable runnable, @NonNull Executor executor) {
            this.f5301b.h(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f5301b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f5301b.isDone();
        }

        public String toString() {
            return this.f5301b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f5301b.get(j11, timeUnit);
        }
    }

    @NonNull
    public static <T> com.google.common.util.concurrent.f<T> a(@NonNull InterfaceC0062c<T> interfaceC0062c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f5297b = dVar;
        aVar.f5296a = interfaceC0062c.getClass();
        try {
            Object objA = interfaceC0062c.a(aVar);
            if (objA == null) {
                return dVar;
            }
            aVar.f5296a = objA;
            return dVar;
        } catch (Exception e11) {
            dVar.c(e11);
            return dVar;
        }
    }
}
