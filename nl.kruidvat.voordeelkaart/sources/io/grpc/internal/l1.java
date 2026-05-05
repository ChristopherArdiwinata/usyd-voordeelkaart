package io.grpc.internal;

import c30.j;
import io.grpc.internal.q2;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.zip.DataFormatException;

/* JADX INFO: compiled from: MessageDeframer.java */
/* JADX INFO: loaded from: classes5.dex */
public class l1 implements Closeable, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f39271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2 f39273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u2 f39274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c30.r f39275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s0 f39276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f39277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39278h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private v f39282l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f39284n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f39287q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e f39279i = e.HEADER;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39280j = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private v f39283m = new v();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f39285o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f39286p = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f39288r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f39289x = false;

    /* JADX INFO: compiled from: MessageDeframer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39290a;

        static {
            int[] iArr = new int[e.values().length];
            f39290a = iArr;
            try {
                iArr[e.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39290a[e.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: MessageDeframer.java */
    public interface b {
        void a(q2.a aVar);

        void c(int i11);

        void d(Throwable th2);

        void e(boolean z11);
    }

    /* JADX INFO: compiled from: MessageDeframer.java */
    private static class c implements q2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InputStream f39291a;

        /* synthetic */ c(InputStream inputStream, a aVar) {
            this(inputStream);
        }

        @Override // io.grpc.internal.q2.a
        public InputStream next() {
            InputStream inputStream = this.f39291a;
            this.f39291a = null;
            return inputStream;
        }

        private c(InputStream inputStream) {
            this.f39291a = inputStream;
        }
    }

    /* JADX INFO: compiled from: MessageDeframer.java */
    private enum e {
        HEADER,
        BODY
    }

    public l1(b bVar, c30.r rVar, int i11, o2 o2Var, u2 u2Var) {
        this.f39271a = (b) ct.o.o(bVar, "sink");
        this.f39275e = (c30.r) ct.o.o(rVar, "decompressor");
        this.f39272b = i11;
        this.f39273c = (o2) ct.o.o(o2Var, "statsTraceCtx");
        this.f39274d = (u2) ct.o.o(u2Var, "transportTracer");
    }

    private InputStream A() {
        this.f39273c.f(this.f39282l.n());
        return z1.c(this.f39282l, true);
    }

    private boolean E() {
        return isClosed() || this.f39288r;
    }

    private boolean I() {
        s0 s0Var = this.f39276f;
        return s0Var != null ? s0Var.i0() : this.f39283m.n() == 0;
    }

    private void S() {
        this.f39273c.e(this.f39286p, this.f39287q, -1L);
        this.f39287q = 0;
        InputStream inputStreamZ = this.f39281k ? z() : A();
        this.f39282l.y0();
        this.f39282l = null;
        this.f39271a.a(new c(inputStreamZ, null));
        this.f39279i = e.HEADER;
        this.f39280j = 5;
    }

    private void a0() {
        int unsignedByte = this.f39282l.readUnsignedByte();
        if ((unsignedByte & 254) != 0) {
            throw io.grpc.x.f39810s.q("gRPC frame header malformed: reserved bits not zero").d();
        }
        this.f39281k = (unsignedByte & 1) != 0;
        int i11 = this.f39282l.readInt();
        this.f39280j = i11;
        if (i11 < 0 || i11 > this.f39272b) {
            throw io.grpc.x.f39805n.q(String.format(Locale.US, "gRPC message exceeds maximum size %d: %d", Integer.valueOf(this.f39272b), Integer.valueOf(this.f39280j))).d();
        }
        int i12 = this.f39286p + 1;
        this.f39286p = i12;
        this.f39273c.d(i12);
        this.f39274d.d();
        this.f39279i = e.BODY;
    }

    private boolean b0() throws Throwable {
        int iS;
        int i11 = 0;
        try {
            if (this.f39282l == null) {
                this.f39282l = new v();
            }
            int I = 0;
            iS = 0;
            while (true) {
                try {
                    int iN = this.f39280j - this.f39282l.n();
                    if (iN <= 0) {
                        if (I > 0) {
                            this.f39271a.c(I);
                            if (this.f39279i == e.BODY) {
                                if (this.f39276f != null) {
                                    this.f39273c.g(iS);
                                    this.f39287q += iS;
                                    return true;
                                }
                                this.f39273c.g(I);
                                this.f39287q += I;
                            }
                        }
                        return true;
                    }
                    if (this.f39276f != null) {
                        try {
                            byte[] bArr = this.f39277g;
                            if (bArr == null || this.f39278h == bArr.length) {
                                this.f39277g = new byte[Math.min(iN, 2097152)];
                                this.f39278h = 0;
                            }
                            int iD0 = this.f39276f.d0(this.f39277g, this.f39278h, Math.min(iN, this.f39277g.length - this.f39278h));
                            I += this.f39276f.I();
                            iS += this.f39276f.S();
                            if (iD0 == 0) {
                                if (I > 0) {
                                    this.f39271a.c(I);
                                    if (this.f39279i == e.BODY) {
                                        if (this.f39276f != null) {
                                            this.f39273c.g(iS);
                                            this.f39287q += iS;
                                            return false;
                                        }
                                        this.f39273c.g(I);
                                        this.f39287q += I;
                                    }
                                }
                                return false;
                            }
                            this.f39282l.f(z1.f(this.f39277g, this.f39278h, iD0));
                            this.f39278h += iD0;
                        } catch (IOException e11) {
                            throw new RuntimeException(e11);
                        } catch (DataFormatException e12) {
                            throw new RuntimeException(e12);
                        }
                    } else {
                        if (this.f39283m.n() == 0) {
                            if (I > 0) {
                                this.f39271a.c(I);
                                if (this.f39279i == e.BODY) {
                                    if (this.f39276f != null) {
                                        this.f39273c.g(iS);
                                        this.f39287q += iS;
                                        return false;
                                    }
                                    this.f39273c.g(I);
                                    this.f39287q += I;
                                }
                            }
                            return false;
                        }
                        int iMin = Math.min(iN, this.f39283m.n());
                        I += iMin;
                        this.f39282l.f(this.f39283m.N(iMin));
                    }
                } catch (Throwable th2) {
                    int i12 = I;
                    th = th2;
                    i11 = i12;
                    if (i11 > 0) {
                        this.f39271a.c(i11);
                        if (this.f39279i == e.BODY) {
                            if (this.f39276f != null) {
                                this.f39273c.g(iS);
                                this.f39287q += iS;
                            } else {
                                this.f39273c.g(i11);
                                this.f39287q += i11;
                            }
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            iS = 0;
        }
    }

    private void u() {
        if (this.f39285o) {
            return;
        }
        this.f39285o = true;
        while (!this.f39289x && this.f39284n > 0 && b0()) {
            try {
                int i11 = a.f39290a[this.f39279i.ordinal()];
                if (i11 == 1) {
                    a0();
                } else {
                    if (i11 != 2) {
                        throw new AssertionError("Invalid state: " + this.f39279i);
                    }
                    S();
                    this.f39284n--;
                }
            } catch (Throwable th2) {
                this.f39285o = false;
                throw th2;
            }
        }
        if (this.f39289x) {
            close();
            this.f39285o = false;
        } else {
            if (this.f39288r && I()) {
                close();
            }
            this.f39285o = false;
        }
    }

    private InputStream z() {
        c30.r rVar = this.f39275e;
        if (rVar == j.b.f12189a) {
            throw io.grpc.x.f39810s.q("Can't decode compressed gRPC message as compression not configured").d();
        }
        try {
            return new d(rVar.a(z1.c(this.f39282l, true)), this.f39272b, this.f39273c);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, io.grpc.internal.z
    public void close() {
        if (isClosed()) {
            return;
        }
        v vVar = this.f39282l;
        boolean z11 = vVar != null && vVar.n() > 0;
        try {
            s0 s0Var = this.f39276f;
            if (s0Var != null) {
                boolean z12 = z11 || s0Var.a0();
                this.f39276f.close();
                z11 = z12;
            }
            v vVar2 = this.f39283m;
            if (vVar2 != null) {
                vVar2.close();
            }
            v vVar3 = this.f39282l;
            if (vVar3 != null) {
                vVar3.close();
            }
            this.f39276f = null;
            this.f39283m = null;
            this.f39282l = null;
            this.f39271a.e(z11);
        } catch (Throwable th2) {
            this.f39276f = null;
            this.f39283m = null;
            this.f39282l = null;
            throw th2;
        }
    }

    public void d0(s0 s0Var) {
        ct.o.u(this.f39275e == j.b.f12189a, "per-message decompressor already set");
        ct.o.u(this.f39276f == null, "full stream decompressor already set");
        this.f39276f = (s0) ct.o.o(s0Var, "Can't pass a null full stream decompressor");
        this.f39283m = null;
    }

    @Override // io.grpc.internal.z
    public void e(int i11) {
        ct.o.e(i11 > 0, "numMessages must be > 0");
        if (isClosed()) {
            return;
        }
        this.f39284n += (long) i11;
        u();
    }

    @Override // io.grpc.internal.z
    public void f(int i11) {
        this.f39272b = i11;
    }

    @Override // io.grpc.internal.z
    public void g(y1 y1Var) throws Throwable {
        ct.o.o(y1Var, "data");
        boolean z11 = true;
        try {
            if (E()) {
                y1Var.close();
                return;
            }
            s0 s0Var = this.f39276f;
            if (s0Var != null) {
                s0Var.A(y1Var);
            } else {
                this.f39283m.f(y1Var);
            }
            try {
                u();
            } catch (Throwable th2) {
                th = th2;
                z11 = false;
                if (z11) {
                    y1Var.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    void h0(b bVar) {
        this.f39271a = bVar;
    }

    void i0() {
        this.f39289x = true;
    }

    public boolean isClosed() {
        return this.f39283m == null && this.f39276f == null;
    }

    @Override // io.grpc.internal.z
    public void k() {
        if (isClosed()) {
            return;
        }
        if (I()) {
            close();
        } else {
            this.f39288r = true;
        }
    }

    @Override // io.grpc.internal.z
    public void s(c30.r rVar) {
        ct.o.u(this.f39276f == null, "Already set full stream decompressor");
        this.f39275e = (c30.r) ct.o.o(rVar, "Can't pass an empty decompressor");
    }

    /* JADX INFO: compiled from: MessageDeframer.java */
    static final class d extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f39292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o2 f39293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f39294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f39295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f39296e;

        d(InputStream inputStream, int i11, o2 o2Var) {
            super(inputStream);
            this.f39296e = -1L;
            this.f39292a = i11;
            this.f39293b = o2Var;
        }

        private void e() {
            long j11 = this.f39295d;
            long j12 = this.f39294c;
            if (j11 > j12) {
                this.f39293b.f(j11 - j12);
                this.f39294c = this.f39295d;
            }
        }

        private void f() {
            if (this.f39295d <= this.f39292a) {
                return;
            }
            throw io.grpc.x.f39805n.q("Decompressed gRPC message exceeds maximum size " + this.f39292a).d();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i11) {
            ((FilterInputStream) this).in.mark(i11);
            this.f39296e = this.f39295d;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i11 = ((FilterInputStream) this).in.read();
            if (i11 != -1) {
                this.f39295d++;
            }
            f();
            e();
            return i11;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() throws IOException {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.f39296e == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.f39295d = this.f39296e;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j11) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(j11);
            this.f39295d += jSkip;
            f();
            e();
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = ((FilterInputStream) this).in.read(bArr, i11, i12);
            if (i13 != -1) {
                this.f39295d += (long) i13;
            }
            f();
            e();
            return i13;
        }
    }
}
