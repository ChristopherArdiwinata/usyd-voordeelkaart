package com.bumptech.glide.load.engine;

import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.engine.i;
import go.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: compiled from: DecodeJob.java */
/* JADX INFO: loaded from: classes3.dex */
class h<R> implements f.a, Runnable, Comparable<h<?>>, a.f {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final jn.f<Supplier<Integer>> f14143d1 = jn.f.e("glide_thread_priority_override");
    private boolean A;
    private Object B;
    private com.bumptech.glide.e C;
    private Supplier<Integer> D;
    private Thread E;
    private jn.e F;
    private jn.e H;
    private Object L;
    private jn.a M;
    private com.bumptech.glide.load.data.d<?> N;
    private volatile com.bumptech.glide.load.engine.f Q;
    private volatile boolean X;
    private volatile boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f14147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n7.d<h<?>> f14148e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.bumptech.glide.d f14151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private jn.e f14152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.g f14153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private m f14154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f14156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ln.a f14157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private jn.g f14158o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b<R> f14159p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private EnumC0232h f14161r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g f14162x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f14163y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.g<R> f14144a = new com.bumptech.glide.load.engine.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f14145b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final go.c f14146c = go.c.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d<?> f14149f = new d<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f14150g = new f();

    /* JADX INFO: compiled from: DecodeJob.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f14166c;

        static {
            int[] iArr = new int[jn.c.values().length];
            f14166c = iArr;
            try {
                iArr[jn.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14166c[jn.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0232h.values().length];
            f14165b = iArr2;
            try {
                iArr2[EnumC0232h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14165b[EnumC0232h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14165b[EnumC0232h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14165b[EnumC0232h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14165b[EnumC0232h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f14164a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14164a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14164a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface b<R> {
        void a(h<?> hVar);

        void d(ln.c<R> cVar, jn.a aVar, boolean z11);

        void e(GlideException glideException);
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private final class c<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jn.a f14167a;

        c(jn.a aVar) {
            this.f14167a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.i.a
        @NonNull
        public ln.c<Z> a(@NonNull ln.c<Z> cVar) {
            return h.this.y(this.f14167a, cVar);
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private jn.e f14169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private jn.j<Z> f14170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r<Z> f14171c;

        d() {
        }

        void a() {
            this.f14169a = null;
            this.f14170b = null;
            this.f14171c = null;
        }

        void b(e eVar, jn.g gVar) {
            go.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f14169a, new com.bumptech.glide.load.engine.e(this.f14170b, this.f14171c, gVar));
            } finally {
                this.f14171c.h();
                go.b.e();
            }
        }

        boolean c() {
            return this.f14171c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(jn.e eVar, jn.j<X> jVar, r<X> rVar) {
            this.f14169a = eVar;
            this.f14170b = jVar;
            this.f14171c = rVar;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    interface e {
        nn.a a();
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14174c;

        f() {
        }

        private boolean a(boolean z11) {
            return (this.f14174c || z11 || this.f14173b) && this.f14172a;
        }

        synchronized boolean b() {
            this.f14173b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f14174c = true;
            return a(false);
        }

        synchronized boolean d(boolean z11) {
            this.f14172a = true;
            return a(z11);
        }

        synchronized void e() {
            this.f14173b = false;
            this.f14172a = false;
            this.f14174c = false;
        }
    }

    /* JADX INFO: compiled from: DecodeJob.java */
    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DecodeJob.java */
    private enum EnumC0232h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, n7.d<h<?>> dVar) {
        this.f14147d = eVar;
        this.f14148e = dVar;
    }

    private void B() {
        this.f14150g.e();
        this.f14149f.a();
        this.f14144a.a();
        this.X = false;
        this.f14151h = null;
        this.f14152i = null;
        this.f14158o = null;
        this.f14153j = null;
        this.f14154k = null;
        this.f14159p = null;
        this.f14161r = null;
        this.Q = null;
        this.E = null;
        this.F = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.f14163y = 0L;
        this.Y = false;
        this.B = null;
        this.f14145b.clear();
        this.f14148e.a(this);
    }

    private void C(g gVar) {
        this.f14162x = gVar;
        this.f14159p.a(this);
    }

    private void D() {
        if (!this.C.a(c.d.class)) {
            throw new IllegalStateException("OverrideGlideThreadPriority experiment is not enabled.");
        }
        Supplier<Integer> supplier = this.D;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException e11) {
            this.D = null;
            if (Log.isLoggable("DecodeJob", 2)) {
                Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e11);
            }
        }
    }

    private void E() {
        this.E = Thread.currentThread();
        this.f14163y = fo.g.b();
        boolean zB = false;
        while (!this.Y && this.Q != null && !(zB = this.Q.b())) {
            this.f14161r = n(this.f14161r);
            this.Q = m();
            if (this.f14161r == EnumC0232h.SOURCE) {
                C(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f14161r == EnumC0232h.FINISHED || this.Y) && !zB) {
            v();
        }
    }

    private <Data, ResourceType> ln.c<R> F(Data data, jn.a aVar, q<Data, ResourceType, R> qVar) throws GlideException {
        jn.g gVarO = o(aVar);
        com.bumptech.glide.load.data.e<Data> eVarL = this.f14151h.i().l(data);
        try {
            return qVar.a(eVarL, gVarO, this.f14155l, this.f14156m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void G() {
        int i11 = a.f14164a[this.f14162x.ordinal()];
        if (i11 == 1) {
            this.f14161r = n(EnumC0232h.INITIALIZE);
            this.Q = m();
            E();
        } else if (i11 == 2) {
            E();
        } else {
            if (i11 == 3) {
                l();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f14162x);
        }
    }

    private void H() {
        Throwable th2;
        this.f14146c.c();
        if (!this.X) {
            this.X = true;
            return;
        }
        if (this.f14145b.isEmpty()) {
            th2 = null;
        } else {
            List<Throwable> list = this.f14145b;
            th2 = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    private <Data> ln.c<R> j(com.bumptech.glide.load.data.d<?> dVar, Data data, jn.a aVar) throws GlideException {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = fo.g.b();
            ln.c<R> cVarK = k(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + cVarK, jB);
            }
            return cVarK;
        } finally {
            dVar.b();
        }
    }

    private <Data> ln.c<R> k(Data data, jn.a aVar) throws GlideException {
        return F(data, aVar, this.f14144a.h(data.getClass()));
    }

    private void l() {
        Supplier<Integer> supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            s("Retrieved data", this.f14163y, "data: " + this.L + ", cache key: " + this.F + ", fetcher: " + this.N);
        }
        ln.c<R> cVarJ = null;
        if (this.C.a(c.d.class) && (supplier = this.D) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), this.D.get().intValue());
            } catch (IllegalArgumentException | SecurityException e11) {
                this.D = null;
                if (Log.isLoggable("DecodeJob", 2)) {
                    Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e11);
                }
            }
        }
        try {
            cVarJ = j(this.N, this.L, this.M);
        } catch (GlideException e12) {
            e12.i(this.H, this.M);
            this.f14145b.add(e12);
        }
        if (cVarJ != null) {
            u(cVarJ, this.M, this.Z);
        } else {
            E();
        }
    }

    private com.bumptech.glide.load.engine.f m() {
        int i11 = a.f14165b[this.f14161r.ordinal()];
        if (i11 == 1) {
            return new s(this.f14144a, this);
        }
        if (i11 == 2) {
            return new com.bumptech.glide.load.engine.c(this.f14144a, this);
        }
        if (i11 == 3) {
            return new v(this.f14144a, this);
        }
        if (i11 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f14161r);
    }

    private EnumC0232h n(EnumC0232h enumC0232h) {
        int i11 = a.f14165b[enumC0232h.ordinal()];
        if (i11 == 1) {
            return this.f14157n.a() ? EnumC0232h.DATA_CACHE : n(EnumC0232h.DATA_CACHE);
        }
        if (i11 == 2) {
            return this.A ? EnumC0232h.FINISHED : EnumC0232h.SOURCE;
        }
        if (i11 == 3 || i11 == 4) {
            return EnumC0232h.FINISHED;
        }
        if (i11 == 5) {
            return this.f14157n.b() ? EnumC0232h.RESOURCE_CACHE : n(EnumC0232h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0232h);
    }

    @NonNull
    private jn.g o(jn.a aVar) {
        jn.g gVar = this.f14158o;
        if (Build.VERSION.SDK_INT < 26) {
            return gVar;
        }
        boolean z11 = aVar == jn.a.RESOURCE_DISK_CACHE || this.f14144a.x();
        jn.f<Boolean> fVar = com.bumptech.glide.load.resource.bitmap.p.f14358j;
        Boolean bool = (Boolean) gVar.c(fVar);
        if (bool != null && (!bool.booleanValue() || z11)) {
            return gVar;
        }
        jn.g gVar2 = new jn.g();
        gVar2.d(this.f14158o);
        gVar2.e(fVar, Boolean.valueOf(z11));
        return gVar2;
    }

    private int p() {
        return this.f14153j.ordinal();
    }

    private void r(String str, long j11) {
        s(str, j11, null);
    }

    private void s(String str, long j11, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(fo.g.a(j11));
        sb2.append(", load key: ");
        sb2.append(this.f14154k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void t(ln.c<R> cVar, jn.a aVar, boolean z11) {
        if (this.C.a(c.d.class)) {
            D();
        }
        H();
        this.f14159p.d(cVar, aVar, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(ln.c<R> cVar, jn.a aVar, boolean z11) {
        r rVar;
        go.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (cVar instanceof ln.b) {
                ((ln.b) cVar).c();
            }
            if (this.f14149f.c()) {
                cVar = r.f(cVar);
                rVar = cVar;
            } else {
                rVar = 0;
            }
            t(cVar, aVar, z11);
            this.f14161r = EnumC0232h.ENCODE;
            try {
                if (this.f14149f.c()) {
                    this.f14149f.b(this.f14147d, this.f14158o);
                }
                w();
                go.b.e();
            } finally {
                if (rVar != 0) {
                    rVar.h();
                }
            }
        } catch (Throwable th2) {
            go.b.e();
            throw th2;
        }
    }

    private void v() {
        if (this.C.a(c.d.class)) {
            D();
        }
        H();
        this.f14159p.e(new GlideException("Failed to load resource", new ArrayList(this.f14145b)));
        x();
    }

    private void w() {
        if (this.f14150g.b()) {
            B();
        }
    }

    private void x() {
        if (this.f14150g.c()) {
            B();
        }
    }

    boolean J() {
        EnumC0232h enumC0232hN = n(EnumC0232h.INITIALIZE);
        return enumC0232hN == EnumC0232h.RESOURCE_CACHE || enumC0232hN == EnumC0232h.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(jn.e eVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, jn.a aVar, jn.e eVar2) {
        this.F = eVar;
        this.L = obj;
        this.N = dVar;
        this.M = aVar;
        this.H = eVar2;
        this.Z = eVar != this.f14144a.c().get(0);
        if (Thread.currentThread() != this.E) {
            C(g.DECODE_DATA);
            return;
        }
        go.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            l();
        } finally {
            go.b.e();
        }
    }

    public void b() {
        this.Y = true;
        com.bumptech.glide.load.engine.f fVar = this.Q;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // go.a.f
    @NonNull
    public go.c c() {
        return this.f14146c;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d(jn.e eVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, jn.a aVar) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.j(eVar, aVar, dVar.a());
        this.f14145b.add(glideException);
        if (Thread.currentThread() != this.E) {
            C(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            E();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void h() {
        C(g.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull h<?> hVar) {
        int iP = p() - hVar.p();
        return iP == 0 ? this.f14160q - hVar.f14160q : iP;
    }

    h<R> q(com.bumptech.glide.d dVar, Object obj, m mVar, jn.e eVar, int i11, int i12, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, ln.a aVar, Map<Class<?>, jn.k<?>> map, boolean z11, boolean z12, boolean z13, jn.g gVar2, b<R> bVar, int i13) {
        this.f14144a.v(dVar, obj, eVar, i11, i12, aVar, cls, cls2, gVar, gVar2, map, z11, z12, this.f14147d);
        this.f14151h = dVar;
        this.f14152i = eVar;
        this.f14153j = gVar;
        this.f14154k = mVar;
        this.f14155l = i11;
        this.f14156m = i12;
        this.f14157n = aVar;
        this.A = z13;
        this.f14158o = gVar2;
        this.f14159p = bVar;
        this.f14160q = i13;
        this.f14162x = g.INITIALIZE;
        this.B = obj;
        this.C = dVar.g();
        this.D = (Supplier) gVar2.c(f14143d1);
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        go.b.c("DecodeJob#run(reason=%s, model=%s)", this.f14162x, this.B);
        com.bumptech.glide.load.data.d<?> dVar = this.N;
        try {
            try {
                if (this.Y) {
                    v();
                    if (dVar != null) {
                        dVar.b();
                    }
                    go.b.e();
                    return;
                }
                G();
                if (dVar != null) {
                    dVar.b();
                }
                go.b.e();
            } catch (Throwable th2) {
                if (dVar != null) {
                    dVar.b();
                }
                go.b.e();
                throw th2;
            }
        } catch (com.bumptech.glide.load.engine.b e11) {
            throw e11;
        } catch (Throwable th3) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.Y + ", stage: " + this.f14161r, th3);
            }
            if (this.f14161r != EnumC0232h.ENCODE) {
                this.f14145b.add(th3);
                v();
            }
            if (!this.Y) {
                throw th3;
            }
            throw th3;
        }
    }

    @NonNull
    <Z> ln.c<Z> y(jn.a aVar, @NonNull ln.c<Z> cVar) {
        ln.c<Z> cVarA;
        jn.k<Z> kVar;
        jn.c cVarB;
        jn.e dVar;
        Class<?> cls = cVar.get().getClass();
        jn.j<Z> jVarN = null;
        if (aVar != jn.a.RESOURCE_DISK_CACHE) {
            jn.k<Z> kVarS = this.f14144a.s(cls);
            kVar = kVarS;
            cVarA = kVarS.a(this.f14151h, cVar, this.f14155l, this.f14156m);
        } else {
            cVarA = cVar;
            kVar = null;
        }
        if (!cVar.equals(cVarA)) {
            cVar.b();
        }
        if (this.f14144a.w(cVarA)) {
            jVarN = this.f14144a.n(cVarA);
            cVarB = jVarN.b(this.f14158o);
        } else {
            cVarB = jn.c.NONE;
        }
        jn.j jVar = jVarN;
        if (!this.f14157n.d(!this.f14144a.y(this.F), aVar, cVarB)) {
            return cVarA;
        }
        if (jVar == null) {
            throw new Registry.NoResultEncoderAvailableException(cVarA.get().getClass());
        }
        int i11 = a.f14166c[cVarB.ordinal()];
        if (i11 == 1) {
            dVar = new com.bumptech.glide.load.engine.d(this.F, this.f14152i);
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarB);
            }
            dVar = new t(this.f14144a.b(), this.F, this.f14152i, this.f14155l, this.f14156m, kVar, cls, this.f14158o);
        }
        r rVarF = r.f(cVarA);
        this.f14149f.d(dVar, jVar, rVarF);
        return rVarF;
    }

    void z(boolean z11) {
        if (this.f14150g.d(z11)) {
            B();
        }
    }
}
