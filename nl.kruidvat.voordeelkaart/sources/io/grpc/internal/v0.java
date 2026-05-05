package io.grpc.internal;

import io.grpc.internal.t;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Ping.java */
/* JADX INFO: loaded from: classes5.dex */
public class v0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f39561g = Logger.getLogger(v0.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f39562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ct.s f39563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<t.a, Executor> f39564c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f39566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f39567f;

    /* JADX INFO: compiled from: Http2Ping.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t.a f39568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f39569b;

        a(t.a aVar, long j11) {
            this.f39568a = aVar;
            this.f39569b = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39568a.a(this.f39569b);
        }
    }

    /* JADX INFO: compiled from: Http2Ping.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t.a f39570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f39571b;

        b(t.a aVar, Throwable th2) {
            this.f39570a = aVar;
            this.f39571b = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39570a.b(this.f39571b);
        }
    }

    public v0(long j11, ct.s sVar) {
        this.f39562a = j11;
        this.f39563b = sVar;
    }

    private static Runnable b(t.a aVar, long j11) {
        return new a(aVar, j11);
    }

    private static Runnable c(t.a aVar, Throwable th2) {
        return new b(aVar, th2);
    }

    private static void e(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (Throwable th2) {
            f39561g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
        }
    }

    public static void g(t.a aVar, Executor executor, Throwable th2) {
        e(executor, c(aVar, th2));
    }

    public void a(t.a aVar, Executor executor) {
        synchronized (this) {
            try {
                if (!this.f39565d) {
                    this.f39564c.put(aVar, executor);
                } else {
                    Throwable th2 = this.f39566e;
                    e(executor, th2 != null ? c(aVar, th2) : b(aVar, this.f39567f));
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public boolean d() {
        synchronized (this) {
            try {
                if (this.f39565d) {
                    return false;
                }
                this.f39565d = true;
                long jD = this.f39563b.d(TimeUnit.NANOSECONDS);
                this.f39567f = jD;
                Map<t.a, Executor> map = this.f39564c;
                this.f39564c = null;
                for (Map.Entry<t.a, Executor> entry : map.entrySet()) {
                    e(entry.getValue(), b(entry.getKey(), jD));
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void f(Throwable th2) {
        synchronized (this) {
            try {
                if (this.f39565d) {
                    return;
                }
                this.f39565d = true;
                this.f39566e = th2;
                Map<t.a, Executor> map = this.f39564c;
                this.f39564c = null;
                for (Map.Entry<t.a, Executor> entry : map.entrySet()) {
                    g(entry.getKey(), entry.getValue(), th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public long h() {
        return this.f39562a;
    }
}
