package gk0;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Objects;
import jf0.n0;
import ve0.e;
import ve0.e0;

/* JADX INFO: compiled from: OkHttpCall.java */
/* JADX INFO: loaded from: classes6.dex */
final class r<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f32603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f32604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f32605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e.a f32606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h<e0, T> f32607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f32608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ve0.e f32609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Throwable f32610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32611i;

    /* JADX INFO: compiled from: OkHttpCall.java */
    class a implements ve0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f32612a;

        a(f fVar) {
            this.f32612a = fVar;
        }

        private void a(Throwable th2) {
            try {
                this.f32612a.a(r.this, th2);
            } catch (Throwable th3) {
                d0.t(th3);
                th3.printStackTrace();
            }
        }

        @Override // ve0.f
        public void c(ve0.e eVar, IOException iOException) {
            a(iOException);
        }

        @Override // ve0.f
        public void d(ve0.e eVar, ve0.d0 d0Var) {
            try {
                try {
                    this.f32612a.b(r.this, r.this.d(d0Var));
                } catch (Throwable th2) {
                    d0.t(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                d0.t(th3);
                a(th3);
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class b extends e0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f32614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final jf0.g f32615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        IOException f32616e;

        /* JADX INFO: compiled from: OkHttpCall.java */
        class a extends jf0.n {
            a(n0 n0Var) {
                super(n0Var);
            }

            @Override // jf0.n, jf0.n0
            public long H1(jf0.e eVar, long j11) throws IOException {
                try {
                    return super.H1(eVar, j11);
                } catch (IOException e11) {
                    b.this.f32616e = e11;
                    throw e11;
                }
            }
        }

        b(e0 e0Var) {
            this.f32614c = e0Var;
            this.f32615d = jf0.z.c(new a(e0Var.getSource()));
        }

        void E() throws IOException {
            IOException iOException = this.f32616e;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // ve0.e0
        /* JADX INFO: renamed from: G1 */
        public jf0.g getSource() {
            return this.f32615d;
        }

        @Override // ve0.e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f32614c.close();
        }

        @Override // ve0.e0
        /* JADX INFO: renamed from: s */
        public long getContentLength() {
            return this.f32614c.getContentLength();
        }

        @Override // ve0.e0
        /* JADX INFO: renamed from: u */
        public ve0.x getF80721c() {
            return this.f32614c.getF80721c();
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class c extends e0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ve0.x f32618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f32619d;

        c(ve0.x xVar, long j11) {
            this.f32618c = xVar;
            this.f32619d = j11;
        }

        @Override // ve0.e0
        /* JADX INFO: renamed from: G1 */
        public jf0.g getSource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        @Override // ve0.e0
        /* JADX INFO: renamed from: s */
        public long getContentLength() {
            return this.f32619d;
        }

        @Override // ve0.e0
        /* JADX INFO: renamed from: u */
        public ve0.x getF80721c() {
            return this.f32618c;
        }
    }

    r(x xVar, Object obj, Object[] objArr, e.a aVar, h<e0, T> hVar) {
        this.f32603a = xVar;
        this.f32604b = obj;
        this.f32605c = objArr;
        this.f32606d = aVar;
        this.f32607e = hVar;
    }

    private ve0.e b() throws IOException {
        ve0.e eVarA = this.f32606d.a(this.f32603a.a(this.f32604b, this.f32605c));
        if (eVarA != null) {
            return eVarA;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    private ve0.e c() throws IOException {
        ve0.e eVar = this.f32609g;
        if (eVar != null) {
            return eVar;
        }
        Throwable th2 = this.f32610h;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            ve0.e eVarB = b();
            this.f32609g = eVarB;
            return eVarB;
        } catch (IOException | Error | RuntimeException e11) {
            d0.t(e11);
            this.f32610h = e11;
            throw e11;
        }
    }

    @Override // gk0.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public r<T> m71clone() {
        return new r<>(this.f32603a, this.f32604b, this.f32605c, this.f32606d, this.f32607e);
    }

    @Override // gk0.d
    public void cancel() {
        ve0.e eVar;
        this.f32608f = true;
        synchronized (this) {
            eVar = this.f32609g;
        }
        if (eVar != null) {
            eVar.cancel();
        }
    }

    y<T> d(ve0.d0 d0Var) throws IOException {
        e0 e0VarE = d0Var.getBody();
        ve0.d0 d0VarC = d0Var.b0().b(new c(e0VarE.getF80721c(), e0VarE.getContentLength())).c();
        int iS = d0VarC.getCode();
        if (iS < 200 || iS >= 300) {
            try {
                return y.d(d0.a(e0VarE), d0VarC);
            } finally {
                e0VarE.close();
            }
        }
        if (iS == 204 || iS == 205) {
            e0VarE.close();
            return y.l(null, d0VarC);
        }
        b bVar = new b(e0VarE);
        try {
            return y.l(this.f32607e.convert(bVar), d0VarC);
        } catch (RuntimeException e11) {
            bVar.E();
            throw e11;
        }
    }

    @Override // gk0.d
    public synchronized ve0.b0 f() {
        try {
        } catch (IOException e11) {
            throw new RuntimeException("Unable to create request.", e11);
        }
        return c().getOriginalRequest();
    }

    @Override // gk0.d
    public boolean g() {
        boolean z11 = true;
        if (this.f32608f) {
            return true;
        }
        synchronized (this) {
            try {
                ve0.e eVar = this.f32609g;
                if (eVar == null || !eVar.getCanceled()) {
                    z11 = false;
                }
            } finally {
            }
        }
        return z11;
    }

    @Override // gk0.d
    public y<T> h() throws IOException {
        ve0.e eVarC;
        synchronized (this) {
            if (this.f32611i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f32611i = true;
            eVarC = c();
        }
        if (this.f32608f) {
            eVarC.cancel();
        }
        return d(FirebasePerfOkHttpClient.execute(eVarC));
    }

    @Override // gk0.d
    public void r0(f<T> fVar) {
        ve0.e eVar;
        Throwable th2;
        Objects.requireNonNull(fVar, "callback == null");
        synchronized (this) {
            try {
                if (this.f32611i) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f32611i = true;
                eVar = this.f32609g;
                th2 = this.f32610h;
                if (eVar == null && th2 == null) {
                    try {
                        ve0.e eVarB = b();
                        this.f32609g = eVarB;
                        eVar = eVarB;
                    } catch (Throwable th3) {
                        th2 = th3;
                        d0.t(th2);
                        this.f32610h = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            fVar.a(this, th2);
            return;
        }
        if (this.f32608f) {
            eVar.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(eVar, new a(fVar));
    }
}
