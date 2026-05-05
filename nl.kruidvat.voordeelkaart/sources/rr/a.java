package rr;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.h;
import com.google.android.gms.common.util.n;
import com.google.android.gms.common.util.p;
import com.google.android.gms.internal.stats.zzi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f66212r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f66213s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f66214t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f66215u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f66216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f66217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f66218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future<?> f66219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f66220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<f> f66221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f66222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f66223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    er.b f66224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.gms.common.util.e f66225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkSource f66226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f66227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f66228m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f66229n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, d> f66230o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicInteger f66231p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f66232q;

    public a(@NonNull Context context, int i11, @NonNull String str) {
        String packageName = context.getPackageName();
        this.f66216a = new Object();
        this.f66218c = 0;
        this.f66221f = new HashSet();
        this.f66222g = true;
        this.f66225j = h.d();
        this.f66230o = new HashMap();
        this.f66231p = new AtomicInteger(0);
        q.m(context, "WakeLock: context must not be null");
        q.g(str, "WakeLock: wakeLockName must not be empty");
        this.f66229n = context.getApplicationContext();
        this.f66228m = str;
        this.f66224i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f66227l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f66227l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i11, str);
        this.f66217b = wakeLockNewWakeLock;
        if (p.c(context)) {
            WorkSource workSourceB = p.b(context, n.b(packageName) ? context.getPackageName() : packageName);
            this.f66226k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f66213s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f66214t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f66213s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        er.h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f66213s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f66232q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(@NonNull a aVar) {
        synchronized (aVar.f66216a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f66227l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f66218c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final String f(String str) {
        if (this.f66222g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f66221f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f66221f);
        this.f66221f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    private final void h(int i11) {
        synchronized (this.f66216a) {
            try {
                if (b()) {
                    if (this.f66222g) {
                        int i12 = this.f66218c - 1;
                        this.f66218c = i12;
                        if (i12 > 0) {
                            return;
                        }
                    } else {
                        this.f66218c = 0;
                    }
                    g();
                    Iterator<d> it = this.f66230o.values().iterator();
                    while (it.hasNext()) {
                        it.next().f66234a = 0;
                    }
                    this.f66230o.clear();
                    Future<?> future = this.f66219d;
                    if (future != null) {
                        future.cancel(false);
                        this.f66219d = null;
                        this.f66220e = 0L;
                    }
                    this.f66223h = 0;
                    if (this.f66217b.isHeld()) {
                        try {
                            try {
                                this.f66217b.release();
                                if (this.f66224i != null) {
                                    this.f66224i = null;
                                }
                            } catch (RuntimeException e11) {
                                if (!e11.getClass().equals(RuntimeException.class)) {
                                    throw e11;
                                }
                                Log.e("WakeLock", String.valueOf(this.f66227l).concat(" failed to release!"), e11);
                                if (this.f66224i != null) {
                                    this.f66224i = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f66224i != null) {
                                this.f66224i = null;
                            }
                            throw th2;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f66227l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e11) {
            Log.wtf("WakeLock", e11.toString());
        }
    }

    public void a(long j11) {
        this.f66231p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f66212r), 1L);
        if (j11 > 0) {
            jMax = Math.min(j11, jMax);
        }
        synchronized (this.f66216a) {
            try {
                if (!b()) {
                    this.f66224i = er.b.e(false, null);
                    this.f66217b.acquire();
                    this.f66225j.c();
                }
                this.f66218c++;
                this.f66223h++;
                f(null);
                d dVar = this.f66230o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f66230o.put(null, dVar);
                }
                dVar.f66234a++;
                long jC = this.f66225j.c();
                long j12 = Long.MAX_VALUE - jC > jMax ? jC + jMax : Long.MAX_VALUE;
                if (j12 > this.f66220e) {
                    this.f66220e = j12;
                    Future<?> future = this.f66219d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f66219d = this.f66232q.schedule(new Runnable() { // from class: rr.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f66233a);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean b() {
        boolean z11;
        synchronized (this.f66216a) {
            z11 = this.f66218c > 0;
        }
        return z11;
    }

    public void c() {
        if (this.f66231p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f66227l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f66216a) {
            try {
                f(null);
                if (this.f66230o.containsKey(null)) {
                    d dVar = this.f66230o.get(null);
                    if (dVar != null) {
                        int i11 = dVar.f66234a - 1;
                        dVar.f66234a = i11;
                        if (i11 == 0) {
                            this.f66230o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f66227l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void d(boolean z11) {
        synchronized (this.f66216a) {
            this.f66222g = z11;
        }
    }
}
