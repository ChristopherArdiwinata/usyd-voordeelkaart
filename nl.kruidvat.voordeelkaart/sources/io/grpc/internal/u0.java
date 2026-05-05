package io.grpc.internal;

import io.grpc.internal.a;
import io.grpc.k;
import io.grpc.r;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Http2ClientStreamTransportState.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u0 extends a.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final k.a<Integer> f39519w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final r.g<Integer> f39520x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.grpc.x f39521s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private io.grpc.r f39522t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Charset f39523u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f39524v;

    /* JADX INFO: compiled from: Http2ClientStreamTransportState.java */
    class a implements k.a<Integer> {
        a() {
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer b(byte[] bArr) {
            if (bArr.length >= 3) {
                return Integer.valueOf(((bArr[0] - 48) * 100) + ((bArr[1] - 48) * 10) + (bArr[2] - 48));
            }
            throw new NumberFormatException("Malformed status code " + new String(bArr, io.grpc.k.f39657a));
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public byte[] a(Integer num) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        a aVar = new a();
        f39519w = aVar;
        f39520x = io.grpc.k.b(":status", aVar);
    }

    protected u0(int i11, o2 o2Var, u2 u2Var) {
        super(i11, o2Var, u2Var);
        this.f39523u = ct.d.f22721c;
    }

    private static Charset O(io.grpc.r rVar) {
        String str = (String) rVar.g(r0.f39445j);
        if (str != null) {
            try {
                return Charset.forName(str.split("charset=", 2)[r2.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return ct.d.f22721c;
    }

    private io.grpc.x Q(io.grpc.r rVar) {
        io.grpc.x xVar = (io.grpc.x) rVar.g(io.grpc.m.f39660b);
        if (xVar != null) {
            return xVar.q((String) rVar.g(io.grpc.m.f39659a));
        }
        if (this.f39524v) {
            return io.grpc.x.f39798g.q("missing GRPC status in response");
        }
        Integer num = (Integer) rVar.g(f39520x);
        return (num != null ? r0.m(num.intValue()) : io.grpc.x.f39810s.q("missing HTTP status code")).e("missing GRPC status, inferred error from HTTP status code");
    }

    private static void R(io.grpc.r rVar) {
        rVar.e(f39520x);
        rVar.e(io.grpc.m.f39660b);
        rVar.e(io.grpc.m.f39659a);
    }

    private io.grpc.x V(io.grpc.r rVar) {
        Integer num = (Integer) rVar.g(f39520x);
        if (num == null) {
            return io.grpc.x.f39810s.q("Missing HTTP status code");
        }
        String str = (String) rVar.g(r0.f39445j);
        if (r0.n(str)) {
            return null;
        }
        return r0.m(num.intValue()).e("invalid content-type: " + str);
    }

    protected abstract void P(io.grpc.x xVar, boolean z11, io.grpc.r rVar);

    protected void S(y1 y1Var, boolean z11) throws Throwable {
        io.grpc.x xVar = this.f39521s;
        if (xVar != null) {
            this.f39521s = xVar.e("DATA-----------------------------\n" + z1.e(y1Var, this.f39523u));
            y1Var.close();
            if (this.f39521s.n().length() > 1000 || z11) {
                P(this.f39521s, false, this.f39522t);
                return;
            }
            return;
        }
        if (!this.f39524v) {
            P(io.grpc.x.f39810s.q("headers not received before payload"), false, new io.grpc.r());
            return;
        }
        int iN = y1Var.n();
        D(y1Var);
        if (z11) {
            if (iN > 0) {
                this.f39521s = io.grpc.x.f39810s.q("Received unexpected EOS on non-empty DATA frame from server");
            } else {
                this.f39521s = io.grpc.x.f39810s.q("Received unexpected EOS on empty DATA frame from server");
            }
            io.grpc.r rVar = new io.grpc.r();
            this.f39522t = rVar;
            N(this.f39521s, false, rVar);
        }
    }

    /* JADX WARN: Finally extract failed */
    protected void T(io.grpc.r rVar) {
        ct.o.o(rVar, "headers");
        io.grpc.x xVar = this.f39521s;
        if (xVar != null) {
            this.f39521s = xVar.e("headers: " + rVar);
            return;
        }
        try {
            if (this.f39524v) {
                io.grpc.x xVarQ = io.grpc.x.f39810s.q("Received headers twice");
                this.f39521s = xVarQ;
                if (xVarQ != null) {
                    this.f39521s = xVarQ.e("headers: " + rVar);
                    this.f39522t = rVar;
                    this.f39523u = O(rVar);
                    return;
                }
                return;
            }
            Integer num = (Integer) rVar.g(f39520x);
            if (num != null && num.intValue() >= 100 && num.intValue() < 200) {
                io.grpc.x xVar2 = this.f39521s;
                if (xVar2 != null) {
                    this.f39521s = xVar2.e("headers: " + rVar);
                    this.f39522t = rVar;
                    this.f39523u = O(rVar);
                    return;
                }
                return;
            }
            this.f39524v = true;
            io.grpc.x xVarV = V(rVar);
            this.f39521s = xVarV;
            if (xVarV != null) {
                if (xVarV != null) {
                    this.f39521s = xVarV.e("headers: " + rVar);
                    this.f39522t = rVar;
                    this.f39523u = O(rVar);
                    return;
                }
                return;
            }
            R(rVar);
            E(rVar);
            io.grpc.x xVar3 = this.f39521s;
            if (xVar3 != null) {
                this.f39521s = xVar3.e("headers: " + rVar);
                this.f39522t = rVar;
                this.f39523u = O(rVar);
            }
        } catch (Throwable th2) {
            io.grpc.x xVar4 = this.f39521s;
            if (xVar4 != null) {
                this.f39521s = xVar4.e("headers: " + rVar);
                this.f39522t = rVar;
                this.f39523u = O(rVar);
            }
            throw th2;
        }
    }

    protected void U(io.grpc.r rVar) {
        ct.o.o(rVar, "trailers");
        if (this.f39521s == null && !this.f39524v) {
            io.grpc.x xVarV = V(rVar);
            this.f39521s = xVarV;
            if (xVarV != null) {
                this.f39522t = rVar;
            }
        }
        io.grpc.x xVar = this.f39521s;
        if (xVar == null) {
            io.grpc.x xVarQ = Q(rVar);
            R(rVar);
            F(rVar, xVarQ);
        } else {
            io.grpc.x xVarE = xVar.e("trailers: " + rVar);
            this.f39521s = xVarE;
            P(xVarE, false, this.f39522t);
        }
    }

    @Override // io.grpc.internal.a.c, io.grpc.internal.l1.b
    public /* bridge */ /* synthetic */ void e(boolean z11) {
        super.e(z11);
    }
}
