package com.google.firebase.firestore.local;

import android.util.SparseArray;
import com.google.firebase.firestore.local.g0;
import java.util.Comparator;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import vv.e;

/* JADX INFO: compiled from: LruGarbageCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public class g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f19148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f19149d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f19150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f19151b;

    /* JADX INFO: compiled from: LruGarbageCollector.java */
    public class a implements s3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final vv.e f19152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f19153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19154c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e.b f19155d;

        public a(vv.e eVar, a0 a0Var) {
            this.f19152a = eVar;
            this.f19153b = a0Var;
        }

        public static /* synthetic */ void a(a aVar) {
            aVar.f19153b.n(g0.this);
            aVar.f19154c = true;
            aVar.b();
        }

        private void b() {
            this.f19155d = this.f19152a.h(e.d.GARBAGE_COLLECTION, this.f19154c ? g0.f19149d : g0.f19148c, new Runnable() { // from class: com.google.firebase.firestore.local.f0
                @Override // java.lang.Runnable
                public final void run() {
                    g0.a.a(this.f19143a);
                }
            });
        }

        @Override // com.google.firebase.firestore.local.s3
        public void start() {
            if (g0.this.f19151b.f19157a != -1) {
                b();
            }
        }
    }

    /* JADX INFO: compiled from: LruGarbageCollector.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f19157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f19158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f19159c;

        b(long j11, int i11, int i12) {
            this.f19157a = j11;
            this.f19158b = i11;
            this.f19159c = i12;
        }

        public static b a(long j11) {
            return new b(j11, 10, 1000);
        }
    }

    /* JADX INFO: compiled from: LruGarbageCollector.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f19160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f19163d;

        c(boolean z11, int i11, int i12, int i13) {
            this.f19160a = z11;
            this.f19161b = i11;
            this.f19162c = i12;
            this.f19163d = i13;
        }

        static c a() {
            return new c(false, 0, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LruGarbageCollector.java */
    static class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<Long> f19164c = new Comparator() { // from class: com.google.firebase.firestore.local.h0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Long) obj2).compareTo((Long) obj);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PriorityQueue<Long> f19165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19166b;

        d(int i11) {
            this.f19166b = i11;
            this.f19165a = new PriorityQueue<>(i11, f19164c);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b(Long l11) {
            if (this.f19165a.size() < this.f19166b) {
                this.f19165a.add(l11);
                return;
            }
            if (l11.longValue() < this.f19165a.peek().longValue()) {
                this.f19165a.poll();
                this.f19165a.add(l11);
            }
        }

        long c() {
            return this.f19165a.peek().longValue();
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f19148c = timeUnit.toMillis(1L);
        f19149d = timeUnit.toMillis(5L);
    }

    g0(c0 c0Var, b bVar) {
        this.f19150a = c0Var;
        this.f19151b = bVar;
    }

    private c l(SparseArray<?> sparseArray) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = e(this.f19151b.f19158b);
        if (iE > this.f19151b.f19159c) {
            vv.r.a("LruGarbageCollector", "Capping sequence numbers to collect down to the maximum of " + this.f19151b.f19159c + " from " + iE, new Object[0]);
            iE = this.f19151b.f19159c;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long jH = h(iE);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        int iK = k(jH, sparseArray);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        int iJ = j(jH);
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        if (vv.r.c()) {
            String str = "LRU Garbage Collection:\n\tCounted targets in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms\n";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            Locale locale = Locale.ROOT;
            sb2.append(String.format(locale, "\tDetermined least recently used %d sequence numbers in %dms\n", Integer.valueOf(iE), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2)));
            vv.r.a("LruGarbageCollector", ((sb2.toString() + String.format(locale, "\tRemoved %d targets in %dms\n", Integer.valueOf(iK), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3))) + String.format(locale, "\tRemoved %d documents in %dms\n", Integer.valueOf(iJ), Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis4))) + String.format(locale, "Total Duration: %dms", Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis)), new Object[0]);
        }
        return new c(true, iE, iK, iJ);
    }

    int e(int i11) {
        return (int) ((i11 / 100.0f) * this.f19150a.o());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c f(SparseArray<?> sparseArray) {
        if (this.f19151b.f19157a == -1) {
            vv.r.a("LruGarbageCollector", "Garbage collection skipped; disabled", new Object[0]);
            return c.a();
        }
        long jG = g();
        if (jG >= this.f19151b.f19157a) {
            return l(sparseArray);
        }
        vv.r.a("LruGarbageCollector", "Garbage collection skipped; Cache size " + jG + " is lower than threshold " + this.f19151b.f19157a, new Object[0]);
        return c.a();
    }

    long g() {
        return this.f19150a.a();
    }

    long h(int i11) {
        if (i11 == 0) {
            return -1L;
        }
        final d dVar = new d(i11);
        this.f19150a.m(new vv.k() { // from class: com.google.firebase.firestore.local.d0
            @Override // vv.k
            public final void accept(Object obj) {
                dVar.b(Long.valueOf(((u3) obj).e()));
            }
        });
        this.f19150a.f(new vv.k() { // from class: com.google.firebase.firestore.local.e0
            @Override // vv.k
            public final void accept(Object obj) {
                dVar.b((Long) obj);
            }
        });
        return dVar.c();
    }

    public a i(vv.e eVar, a0 a0Var) {
        return new a(eVar, a0Var);
    }

    int j(long j11) {
        return this.f19150a.g(j11);
    }

    int k(long j11, SparseArray<?> sparseArray) {
        return this.f19150a.j(j11, sparseArray);
    }
}
