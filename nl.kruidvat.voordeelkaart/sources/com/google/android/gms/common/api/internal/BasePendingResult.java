package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import iq.c;
import iq.d;
import iq.f;
import iq.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepName
public abstract class BasePendingResult<R extends f> extends iq.c<R> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final ThreadLocal f15083n = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f15089f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f f15091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Status f15092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f15093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f15094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15095l;

    @KeepName
    private c resultGuardian;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15084a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CountDownLatch f15087d = new CountDownLatch(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f15088e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f15090g = new AtomicReference();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15096m = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    protected final a f15085b = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    protected final WeakReference f15086c = new WeakReference(null);

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a<R extends f> extends vq.f {
        public a(@NonNull Looper looper) {
            super(looper);
        }

        public final void a(@NonNull g gVar, @NonNull f fVar) {
            ThreadLocal threadLocal = BasePendingResult.f15083n;
            sendMessage(obtainMessage(1, new Pair((g) q.l(gVar), fVar)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    ((BasePendingResult) message.obj).b(Status.f15053i);
                    return;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 34);
                sb2.append("Don't know how to handle message: ");
                sb2.append(i11);
                Log.wtf("BasePendingResult", sb2.toString(), new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            g gVar = (g) pair.first;
            f fVar = (f) pair.second;
            try {
                gVar.a(fVar);
            } catch (RuntimeException e11) {
                BasePendingResult.g(fVar);
                throw e11;
            }
        }
    }

    @Deprecated
    BasePendingResult() {
    }

    private final f e() {
        f fVar;
        synchronized (this.f15084a) {
            q.q(!this.f15093j, "Result has already been consumed.");
            q.q(c(), "Result is not ready.");
            fVar = this.f15091h;
            this.f15091h = null;
            this.f15089f = null;
            this.f15093j = true;
        }
        if (((com.google.android.gms.common.api.internal.a) this.f15090g.getAndSet(null)) == null) {
            return (f) q.l(fVar);
        }
        throw null;
    }

    private final void f(f fVar) {
        this.f15091h = fVar;
        this.f15092i = fVar.a();
        this.f15087d.countDown();
        if (this.f15094k) {
            this.f15089f = null;
        } else {
            g gVar = this.f15089f;
            if (gVar != null) {
                a aVar = this.f15085b;
                aVar.removeMessages(2);
                aVar.a(gVar, e());
            } else if (this.f15091h instanceof d) {
                this.resultGuardian = new c(this, null);
            }
        }
        ArrayList arrayList = this.f15088e;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((c.a) arrayList.get(i11)).a(this.f15092i);
        }
        arrayList.clear();
    }

    public static void g(f fVar) {
        if (fVar instanceof d) {
            try {
                ((d) fVar).a();
            } catch (RuntimeException e11) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(fVar)), e11);
            }
        }
    }

    @NonNull
    protected abstract R a(@NonNull Status status);

    @Deprecated
    public final void b(@NonNull Status status) {
        synchronized (this.f15084a) {
            try {
                if (!c()) {
                    d(a(status));
                    this.f15095l = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean c() {
        return this.f15087d.getCount() == 0;
    }

    public final void d(@NonNull R r11) {
        synchronized (this.f15084a) {
            try {
                if (this.f15095l || this.f15094k) {
                    g(r11);
                    return;
                }
                c();
                q.q(!c(), "Results have already been set");
                q.q(!this.f15093j, "Result has already been consumed");
                f(r11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ f h() {
        return this.f15091h;
    }
}
