package ao;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public class g<R> implements d<R>, h<R> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f8805k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f8809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private R f8810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f8811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GlideException f8815j;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j11) throws InterruptedException {
            obj.wait(j11);
        }
    }

    public g(int i11, int i12) {
        this(i11, i12, true, f8805k);
    }

    private synchronized R n(Long l11) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f8808c && !isDone()) {
                fo.l.a();
            }
            if (this.f8812g) {
                throw new CancellationException();
            }
            if (this.f8814i) {
                throw new ExecutionException(this.f8815j);
            }
            if (this.f8813h) {
                return this.f8810e;
            }
            if (l11 == null) {
                this.f8809d.b(this, 0L);
            } else if (l11.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l11.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f8809d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f8814i) {
                throw new ExecutionException(this.f8815j);
            }
            if (this.f8812g) {
                throw new CancellationException();
            }
            if (!this.f8813h) {
                throw new TimeoutException();
            }
            return this.f8810e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // ao.h
    public synchronized boolean a(GlideException glideException, Object obj, bo.h<R> hVar, boolean z11) {
        this.f8814i = true;
        this.f8815j = glideException;
        this.f8809d.a(this);
        return false;
    }

    @Override // bo.h
    public synchronized e b() {
        return this.f8811f;
    }

    @Override // bo.h
    public void c(@NonNull bo.g gVar) {
        gVar.f(this.f8806a, this.f8807b);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f8812g = true;
                this.f8809d.a(this);
                e eVar = null;
                if (z11) {
                    e eVar2 = this.f8811f;
                    this.f8811f = null;
                    eVar = eVar2;
                }
                if (eVar != null) {
                    eVar.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // bo.h
    public synchronized void d(@NonNull R r11, co.b<? super R> bVar) {
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return n(null);
        } catch (TimeoutException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // bo.h
    public synchronized void i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f8812g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f8812g     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f8813h     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f8814i     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ao.g.isDone():boolean");
    }

    @Override // ao.h
    public synchronized boolean j(R r11, Object obj, bo.h<R> hVar, jn.a aVar, boolean z11) {
        this.f8813h = true;
        this.f8810e = r11;
        this.f8809d.a(this);
        return false;
    }

    @Override // bo.h
    public synchronized void m(e eVar) {
        this.f8811f = eVar;
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                eVar = null;
                if (this.f8812g) {
                    str = "CANCELLED";
                } else if (this.f8814i) {
                    str = "FAILURE";
                } else if (this.f8813h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    eVar = this.f8811f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (eVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + eVar + "]]";
    }

    g(int i11, int i12, boolean z11, a aVar) {
        this.f8806a = i11;
        this.f8807b = i12;
        this.f8808c = z11;
        this.f8809d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return n(Long.valueOf(timeUnit.toMillis(j11)));
    }

    @Override // xn.l
    public void k() {
    }

    @Override // xn.l
    public void l() {
    }

    @Override // xn.l
    public void onDestroy() {
    }

    @Override // bo.h
    public void e(Drawable drawable) {
    }

    @Override // bo.h
    public void f(Drawable drawable) {
    }

    @Override // bo.h
    public void g(@NonNull bo.g gVar) {
    }
}
