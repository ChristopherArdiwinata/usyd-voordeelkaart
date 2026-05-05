package e30;

import e30.b;
import io.grpc.internal.j2;
import java.io.IOException;
import java.net.Socket;
import jf0.m0;
import jf0.o0;

/* JADX INFO: compiled from: AsyncSink.java */
/* JADX INFO: loaded from: classes5.dex */
final class a implements m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j2 f24714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.a f24715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24716e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m0 f24720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Socket f24721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f24723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24724m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24712a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jf0.e f24713b = new jf0.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24717f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24718g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24719h = false;

    /* JADX INFO: renamed from: e30.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncSink.java */
    class C0353a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k30.b f24725b;

        C0353a() {
            super(a.this, null);
            this.f24725b = k30.c.f();
        }

        @Override // e30.a.e
        public void a() throws IOException {
            int i11;
            jf0.e eVar = new jf0.e();
            k30.e eVarH = k30.c.h("WriteRunnable.runWrite");
            try {
                k30.c.e(this.f24725b);
                synchronized (a.this.f24712a) {
                    eVar.c0(a.this.f24713b, a.this.f24713b.s());
                    a.this.f24717f = false;
                    i11 = a.this.f24724m;
                }
                a.this.f24720i.c0(eVar, eVar.getSize());
                synchronized (a.this.f24712a) {
                    a.s(a.this, i11);
                }
                if (eVarH != null) {
                    eVarH.close();
                }
            } catch (Throwable th2) {
                if (eVarH != null) {
                    try {
                        eVarH.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: AsyncSink.java */
    class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k30.b f24727b;

        b() {
            super(a.this, null);
            this.f24727b = k30.c.f();
        }

        @Override // e30.a.e
        public void a() throws IOException {
            jf0.e eVar = new jf0.e();
            k30.e eVarH = k30.c.h("WriteRunnable.runFlush");
            try {
                k30.c.e(this.f24727b);
                synchronized (a.this.f24712a) {
                    eVar.c0(a.this.f24713b, a.this.f24713b.getSize());
                    a.this.f24718g = false;
                }
                a.this.f24720i.c0(eVar, eVar.getSize());
                a.this.f24720i.flush();
                if (eVarH != null) {
                    eVarH.close();
                }
            } catch (Throwable th2) {
                if (eVarH != null) {
                    try {
                        eVarH.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: AsyncSink.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.f24720i != null && a.this.f24713b.getSize() > 0) {
                    a.this.f24720i.c0(a.this.f24713b, a.this.f24713b.getSize());
                }
            } catch (IOException e11) {
                a.this.f24715d.h(e11);
            }
            a.this.f24713b.close();
            try {
                if (a.this.f24720i != null) {
                    a.this.f24720i.close();
                }
            } catch (IOException e12) {
                a.this.f24715d.h(e12);
            }
            try {
                if (a.this.f24721j != null) {
                    a.this.f24721j.close();
                }
            } catch (IOException e13) {
                a.this.f24715d.h(e13);
            }
        }
    }

    /* JADX INFO: compiled from: AsyncSink.java */
    private class d extends e30.c {
        public d(f30.c cVar) {
            super(cVar);
        }

        @Override // e30.c, f30.c
        public void g1(f30.i iVar) throws IOException {
            a.I(a.this);
            super.g1(iVar);
        }

        @Override // e30.c, f30.c
        public void m(boolean z11, int i11, int i12) throws IOException {
            if (z11) {
                a.I(a.this);
            }
            super.m(z11, i11, i12);
        }

        @Override // e30.c, f30.c
        public void r(int i11, f30.a aVar) throws IOException {
            a.I(a.this);
            super.r(i11, aVar);
        }
    }

    /* JADX INFO: compiled from: AsyncSink.java */
    private abstract class e implements Runnable {
        private e() {
        }

        public abstract void a() throws IOException;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (a.this.f24720i == null) {
                    throw new IOException("Unable to perform write due to unavailable sink.");
                }
                a();
            } catch (Exception e11) {
                a.this.f24715d.h(e11);
            }
        }

        /* synthetic */ e(a aVar, C0353a c0353a) {
            this();
        }
    }

    private a(j2 j2Var, b.a aVar, int i11) {
        this.f24714c = (j2) ct.o.o(j2Var, "executor");
        this.f24715d = (b.a) ct.o.o(aVar, "exceptionHandler");
        this.f24716e = i11;
    }

    static /* synthetic */ int I(a aVar) {
        int i11 = aVar.f24723l;
        aVar.f24723l = i11 + 1;
        return i11;
    }

    static a b0(j2 j2Var, b.a aVar, int i11) {
        return new a(j2Var, aVar, i11);
    }

    static /* synthetic */ int s(a aVar, int i11) {
        int i12 = aVar.f24724m - i11;
        aVar.f24724m = i12;
        return i12;
    }

    void S(m0 m0Var, Socket socket) {
        ct.o.u(this.f24720i == null, "AsyncSink's becomeConnected should only be called once.");
        this.f24720i = (m0) ct.o.o(m0Var, "sink");
        this.f24721j = (Socket) ct.o.o(socket, "socket");
    }

    f30.c a0(f30.c cVar) {
        return new d(cVar);
    }

    @Override // jf0.m0
    public void c0(jf0.e eVar, long j11) throws IOException {
        ct.o.o(eVar, "source");
        if (this.f24719h) {
            throw new IOException("closed");
        }
        k30.e eVarH = k30.c.h("AsyncSink.write");
        try {
            synchronized (this.f24712a) {
                try {
                    this.f24713b.c0(eVar, j11);
                    int i11 = this.f24724m + this.f24723l;
                    this.f24724m = i11;
                    boolean z11 = false;
                    this.f24723l = 0;
                    if (this.f24722k || i11 <= this.f24716e) {
                        if (!this.f24717f && !this.f24718g && this.f24713b.s() > 0) {
                            this.f24717f = true;
                        }
                        if (eVarH != null) {
                            eVarH.close();
                            return;
                        }
                        return;
                    }
                    this.f24722k = true;
                    z11 = true;
                    if (!z11) {
                        this.f24714c.execute(new C0353a());
                        if (eVarH != null) {
                            eVarH.close();
                            return;
                        }
                        return;
                    }
                    try {
                        this.f24721j.close();
                    } catch (IOException e11) {
                        this.f24715d.h(e11);
                    }
                    if (eVarH != null) {
                        eVarH.close();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f24719h) {
            return;
        }
        this.f24719h = true;
        this.f24714c.execute(new c());
    }

    @Override // jf0.m0, java.io.Flushable
    public void flush() throws IOException {
        if (this.f24719h) {
            throw new IOException("closed");
        }
        k30.e eVarH = k30.c.h("AsyncSink.flush");
        try {
            synchronized (this.f24712a) {
                if (this.f24718g) {
                    if (eVarH != null) {
                        eVarH.close();
                    }
                } else {
                    this.f24718g = true;
                    this.f24714c.execute(new b());
                    if (eVarH != null) {
                        eVarH.close();
                    }
                }
            }
        } catch (Throwable th2) {
            if (eVarH != null) {
                try {
                    eVarH.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // jf0.m0
    /* JADX INFO: renamed from: o */
    public o0 getTimeout() {
        return o0.f42079e;
    }
}
