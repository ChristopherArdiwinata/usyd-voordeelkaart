package e30;

import c30.h0;
import com.google.common.io.BaseEncoding;
import e30.r;
import io.grpc.internal.a;
import io.grpc.internal.o2;
import io.grpc.internal.s;
import io.grpc.internal.u0;
import io.grpc.internal.v2;
import io.grpc.x;
import java.io.EOFException;
import java.util.List;

/* JADX INFO: compiled from: OkHttpClientStream.java */
/* JADX INFO: loaded from: classes5.dex */
class h extends io.grpc.internal.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final jf0.e f24791p = new jf0.e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h0<?, ?> f24792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f24793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o2 f24794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f24795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f24796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a f24797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final io.grpc.a f24798n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24799o;

    /* JADX INFO: compiled from: OkHttpClientStream.java */
    class a implements a.b {
        a() {
        }

        @Override // io.grpc.internal.a.b
        public void c(x xVar) {
            k30.e eVarH = k30.c.h("OkHttpClientStream$Sink.cancel");
            try {
                synchronized (h.this.f24796l.f24802z) {
                    h.this.f24796l.a0(xVar, true, null);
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

        @Override // io.grpc.internal.a.b
        public void d(v2 v2Var, boolean z11, boolean z12, int i11) {
            jf0.e eVarD;
            k30.e eVarH = k30.c.h("OkHttpClientStream$Sink.writeFrame");
            try {
                if (v2Var == null) {
                    eVarD = h.f24791p;
                } else {
                    eVarD = ((p) v2Var).d();
                    int size = (int) eVarD.getSize();
                    if (size > 0) {
                        h.this.s(size);
                    }
                }
                synchronized (h.this.f24796l.f24802z) {
                    h.this.f24796l.e0(eVarD, z11, z12);
                    h.this.w().e(i11);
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

        @Override // io.grpc.internal.a.b
        public void e(io.grpc.r rVar, byte[] bArr) {
            k30.e eVarH = k30.c.h("OkHttpClientStream$Sink.writeHeaders");
            try {
                String str = "/" + h.this.f24792h.c();
                if (bArr != null) {
                    h.this.f24799o = true;
                    str = str + "?" + BaseEncoding.a().e(bArr);
                }
                synchronized (h.this.f24796l.f24802z) {
                    h.this.f24796l.g0(rVar, str);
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

    /* JADX INFO: compiled from: OkHttpClientStream.java */
    class b extends u0 implements r.b {
        private List<f30.d> A;
        private jf0.e B;
        private boolean C;
        private boolean D;
        private boolean E;
        private int F;
        private int G;
        private final e30.b H;
        private final r I;
        private final i J;
        private boolean K;
        private final k30.d L;
        private r.c M;
        private int N;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final int f24801y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final Object f24802z;

        public b(int i11, o2 o2Var, Object obj, e30.b bVar, r rVar, i iVar, int i12, String str) {
            super(i11, o2Var, h.this.w());
            this.B = new jf0.e();
            this.C = false;
            this.D = false;
            this.E = false;
            this.K = true;
            this.N = -1;
            this.f24802z = ct.o.o(obj, "lock");
            this.H = bVar;
            this.I = rVar;
            this.J = iVar;
            this.F = i12;
            this.G = i12;
            this.f24801y = i12;
            this.L = k30.c.b(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0(x xVar, boolean z11, io.grpc.r rVar) throws EOFException {
            if (this.E) {
                return;
            }
            this.E = true;
            if (!this.K) {
                this.J.U(c0(), xVar, s.a.PROCESSED, z11, f30.a.CANCEL, rVar);
                return;
            }
            this.J.g0(h.this);
            this.A = null;
            this.B.e();
            this.K = false;
            if (rVar == null) {
                rVar = new io.grpc.r();
            }
            N(xVar, true, rVar);
        }

        private void d0() {
            if (G()) {
                this.J.U(c0(), null, s.a.PROCESSED, false, null, null);
            } else {
                this.J.U(c0(), null, s.a.PROCESSED, false, f30.a.CANCEL, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e0(jf0.e eVar, boolean z11, boolean z12) {
            if (this.E) {
                return;
            }
            if (!this.K) {
                ct.o.u(c0() != -1, "streamId should be set");
                this.I.d(z11, this.M, eVar, z12);
            } else {
                this.B.c0(eVar, (int) eVar.getSize());
                this.C |= z11;
                this.D |= z12;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(io.grpc.r rVar, String str) {
            this.A = d.b(rVar, str, h.this.f24795k, h.this.f24793i, h.this.f24799o, this.J.a0());
            this.J.n0(h.this);
        }

        @Override // io.grpc.internal.u0
        protected void P(x xVar, boolean z11, io.grpc.r rVar) throws EOFException {
            a0(xVar, z11, rVar);
        }

        r.c b0() {
            r.c cVar;
            synchronized (this.f24802z) {
                cVar = this.M;
            }
            return cVar;
        }

        @Override // io.grpc.internal.l1.b
        public void c(int i11) {
            int i12 = this.G - i11;
            this.G = i12;
            float f11 = i12;
            int i13 = this.f24801y;
            if (f11 <= i13 * 0.5f) {
                int i14 = i13 - i12;
                this.F += i14;
                this.G = i12 + i14;
                this.H.l(c0(), i14);
            }
        }

        int c0() {
            return this.N;
        }

        @Override // io.grpc.internal.l1.b
        public void d(Throwable th2) throws EOFException {
            P(x.k(th2), true, new io.grpc.r());
        }

        @Override // io.grpc.internal.u0, io.grpc.internal.a.c, io.grpc.internal.l1.b
        public void e(boolean z11) {
            d0();
            super.e(z11);
        }

        @Override // io.grpc.internal.f.d
        public void f(Runnable runnable) {
            synchronized (this.f24802z) {
                runnable.run();
            }
        }

        public void f0(int i11) {
            ct.o.v(this.N == -1, "the stream has been started with id %s", i11);
            this.N = i11;
            this.M = this.I.c(this, i11);
            h.this.f24796l.r();
            if (this.K) {
                this.H.I1(h.this.f24799o, false, this.N, 0, this.A);
                h.this.f24794j.c();
                this.A = null;
                if (this.B.getSize() > 0) {
                    this.I.d(this.C, this.M, this.B, this.D);
                }
                this.K = false;
            }
        }

        k30.d h0() {
            return this.L;
        }

        public void i0(jf0.e eVar, boolean z11, int i11) throws Throwable {
            int size = this.F - (((int) eVar.getSize()) + i11);
            this.F = size;
            this.G -= i11;
            if (size >= 0) {
                super.S(new l(eVar), z11);
            } else {
                this.H.r(c0(), f30.a.FLOW_CONTROL_ERROR);
                this.J.U(c0(), x.f39810s.q("Received data size exceeded our receiving window size"), s.a.PROCESSED, false, null, null);
            }
        }

        public void j0(List<f30.d> list, boolean z11) {
            if (z11) {
                U(s.c(list));
            } else {
                T(s.a(list));
            }
        }

        @Override // io.grpc.internal.c.a
        protected void r() {
            super.r();
            m().c();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    h(c30.h0<?, ?> r11, io.grpc.r r12, e30.b r13, e30.i r14, e30.r r15, java.lang.Object r16, int r17, int r18, java.lang.String r19, java.lang.String r20, io.grpc.internal.o2 r21, io.grpc.internal.u2 r22, io.grpc.b r23, boolean r24) {
        /*
            r10 = this;
            e30.q r1 = new e30.q
            r1.<init>()
            r7 = 0
            if (r24 == 0) goto L19
            boolean r0 = r11.f()
            if (r0 == 0) goto L19
            r0 = 1
            r6 = r0
            r4 = r12
            r2 = r21
            r3 = r22
            r5 = r23
            r0 = r10
            goto L22
        L19:
            r6 = r7
            r0 = r10
            r4 = r12
            r2 = r21
            r3 = r22
            r5 = r23
        L22:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            e30.h$a r0 = new e30.h$a
            r0.<init>()
            r10.f24797m = r0
            r10.f24799o = r7
            java.lang.String r0 = "statsTraceCtx"
            r2 = r21
            java.lang.Object r0 = ct.o.o(r2, r0)
            io.grpc.internal.o2 r0 = (io.grpc.internal.o2) r0
            r10.f24794j = r0
            r10.f24792h = r11
            r3 = r19
            r10.f24795k = r3
            r3 = r20
            r10.f24793i = r3
            io.grpc.a r3 = r14.getAttributes()
            r10.f24798n = r3
            e30.h$b r0 = new e30.h$b
            java.lang.String r9 = r11.c()
            r1 = r10
            r5 = r13
            r7 = r14
            r6 = r15
            r4 = r16
            r8 = r18
            r3 = r2
            r2 = r17
            r0.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f24796l = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e30.h.<init>(c30.h0, io.grpc.r, e30.b, e30.i, e30.r, java.lang.Object, int, int, java.lang.String, java.lang.String, io.grpc.internal.o2, io.grpc.internal.u2, io.grpc.b, boolean):void");
    }

    public h0.d L() {
        return this.f24792h.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.internal.a
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b t() {
        return this.f24796l;
    }

    boolean N() {
        return this.f24799o;
    }

    @Override // io.grpc.internal.r
    public io.grpc.a getAttributes() {
        return this.f24798n;
    }

    @Override // io.grpc.internal.r
    public void l(String str) {
        this.f24795k = (String) ct.o.o(str, "authority");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.internal.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public a u() {
        return this.f24797m;
    }
}
