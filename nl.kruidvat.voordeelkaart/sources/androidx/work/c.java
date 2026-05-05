package androidx.work;

import android.content.Context;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import ra.k;
import ra.u0;

/* JADX INFO: compiled from: ListenableWorker.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f8700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WorkerParameters f8701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f8702c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8703d;

    /* JADX INFO: compiled from: ListenableWorker.java */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class C0125a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f8704a;

            public C0125a() {
                this(androidx.work.b.f8697c);
            }

            public androidx.work.b e() {
                return this.f8704a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0125a.class != obj.getClass()) {
                    return false;
                }
                return this.f8704a.equals(((C0125a) obj).f8704a);
            }

            public int hashCode() {
                return (C0125a.class.getName().hashCode() * 31) + this.f8704a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f8704a + '}';
            }

            public C0125a(androidx.work.b bVar) {
                this.f8704a = bVar;
            }
        }

        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class C0126c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f8705a;

            public C0126c() {
                this(androidx.work.b.f8697c);
            }

            public androidx.work.b e() {
                return this.f8705a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0126c.class != obj.getClass()) {
                    return false;
                }
                return this.f8705a.equals(((C0126c) obj).f8705a);
            }

            public int hashCode() {
                return (C0126c.class.getName().hashCode() * 31) + this.f8705a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f8705a + '}';
            }

            public C0126c(androidx.work.b bVar) {
                this.f8705a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0125a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new C0126c();
        }

        public static a d(androidx.work.b bVar) {
            return new C0126c(bVar);
        }
    }

    public c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f8700a = context;
        this.f8701b = workerParameters;
    }

    public static /* synthetic */ Object a(c.a aVar) {
        aVar.f(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    public final Context b() {
        return this.f8700a;
    }

    public Executor c() {
        return this.f8701b.a();
    }

    public f<k> d() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: ra.v
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return androidx.work.c.a(aVar);
            }
        });
    }

    public final UUID e() {
        return this.f8701b.c();
    }

    public final b f() {
        return this.f8701b.d();
    }

    public final int g() {
        return this.f8702c.get();
    }

    public final Set<String> h() {
        return this.f8701b.f();
    }

    public u0 i() {
        return this.f8701b.i();
    }

    public final boolean j() {
        return this.f8702c.get() != -256;
    }

    public final boolean k() {
        return this.f8703d;
    }

    public final void m() {
        this.f8703d = true;
    }

    public abstract f<a> n();

    public final void o(int i11) {
        if (this.f8702c.compareAndSet(-256, i11)) {
            l();
        }
    }

    public void l() {
    }
}
