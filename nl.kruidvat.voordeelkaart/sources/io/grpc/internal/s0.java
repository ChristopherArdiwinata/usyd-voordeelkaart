package io.grpc.internal;

import java.io.Closeable;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: GzipInflatingBuffer.java */
/* JADX INFO: loaded from: classes5.dex */
class s0 implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f39469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Inflater f39470g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f39475l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f39464a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CRC32 f39465b = new CRC32();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f39466c = new b(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f39467d = new byte[512];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f39471h = c.HEADER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39472i = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f39476m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39477n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f39478o = true;

    /* JADX INFO: compiled from: GzipInflatingBuffer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39479a;

        static {
            int[] iArr = new int[c.values().length];
            f39479a = iArr;
            try {
                iArr[c.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39479a[c.HEADER_EXTRA_LEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39479a[c.HEADER_EXTRA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39479a[c.HEADER_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39479a[c.HEADER_COMMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39479a[c.HEADER_CRC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f39479a[c.INITIALIZE_INFLATER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f39479a[c.INFLATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f39479a[c.INFLATER_NEEDS_INPUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f39479a[c.TRAILER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: GzipInflatingBuffer.java */
    private class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            while (k() > 0) {
                if (h() == 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h() {
            int unsignedByte;
            if (s0.this.f39469f - s0.this.f39468e > 0) {
                unsignedByte = s0.this.f39467d[s0.this.f39468e] & 255;
                s0.g(s0.this, 1);
            } else {
                unsignedByte = s0.this.f39464a.readUnsignedByte();
            }
            s0.this.f39465b.update(unsignedByte);
            s0.z(s0.this, 1);
            return unsignedByte;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return ((long) j()) | (((long) j()) << 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int j() {
            return h() | (h() << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int k() {
            return (s0.this.f39469f - s0.this.f39468e) + s0.this.f39464a.n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(int i11) {
            int i12;
            int i13 = s0.this.f39469f - s0.this.f39468e;
            if (i13 > 0) {
                int iMin = Math.min(i13, i11);
                s0.this.f39465b.update(s0.this.f39467d, s0.this.f39468e, iMin);
                s0.g(s0.this, iMin);
                i12 = i11 - iMin;
            } else {
                i12 = i11;
            }
            if (i12 > 0) {
                byte[] bArr = new byte[512];
                int i14 = 0;
                while (i14 < i12) {
                    int iMin2 = Math.min(i12 - i14, 512);
                    s0.this.f39464a.p1(bArr, 0, iMin2);
                    s0.this.f39465b.update(bArr, 0, iMin2);
                    i14 += iMin2;
                }
            }
            s0.z(s0.this, i11);
        }

        /* synthetic */ b(s0 s0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: GzipInflatingBuffer.java */
    private enum c {
        HEADER,
        HEADER_EXTRA_LEN,
        HEADER_EXTRA,
        HEADER_NAME,
        HEADER_COMMENT,
        HEADER_CRC,
        INITIALIZE_INFLATER,
        INFLATING,
        INFLATER_NEEDS_INPUT,
        TRAILER
    }

    s0() {
    }

    private boolean A0() {
        if ((this.f39473j & 8) != 8) {
            this.f39471h = c.HEADER_COMMENT;
            return true;
        }
        if (!this.f39466c.g()) {
            return false;
        }
        this.f39471h = c.HEADER_COMMENT;
        return true;
    }

    private boolean C0() throws ZipException {
        if (this.f39470g != null && this.f39466c.k() <= 18) {
            this.f39470g.end();
            this.f39470g = null;
        }
        if (this.f39466c.k() < 8) {
            return false;
        }
        if (this.f39465b.getValue() != this.f39466c.i() || this.f39475l != this.f39466c.i()) {
            throw new ZipException("Corrupt GZIP trailer");
        }
        this.f39465b.reset();
        this.f39471h = c.HEADER;
        return true;
    }

    private boolean E() {
        ct.o.u(this.f39470g != null, "inflater is null");
        ct.o.u(this.f39468e == this.f39469f, "inflaterInput has unconsumed bytes");
        int iMin = Math.min(this.f39464a.n(), 512);
        if (iMin == 0) {
            return false;
        }
        this.f39468e = 0;
        this.f39469f = iMin;
        this.f39464a.p1(this.f39467d, 0, iMin);
        this.f39470g.setInput(this.f39467d, this.f39468e, iMin);
        this.f39471h = c.INFLATING;
        return true;
    }

    private int b0(byte[] bArr, int i11, int i12) throws ZipException, DataFormatException {
        ct.o.u(this.f39470g != null, "inflater is null");
        try {
            int totalIn = this.f39470g.getTotalIn();
            int iInflate = this.f39470g.inflate(bArr, i11, i12);
            int totalIn2 = this.f39470g.getTotalIn() - totalIn;
            this.f39476m += totalIn2;
            this.f39477n += totalIn2;
            this.f39468e += totalIn2;
            this.f39465b.update(bArr, i11, iInflate);
            if (this.f39470g.finished()) {
                this.f39475l = this.f39470g.getBytesWritten() & 4294967295L;
                this.f39471h = c.TRAILER;
                return iInflate;
            }
            if (this.f39470g.needsInput()) {
                this.f39471h = c.INFLATER_NEEDS_INPUT;
            }
            return iInflate;
        } catch (DataFormatException e11) {
            throw new DataFormatException("Inflater data format exception: " + e11.getMessage());
        }
    }

    static /* synthetic */ int g(s0 s0Var, int i11) {
        int i12 = s0Var.f39468e + i11;
        s0Var.f39468e = i12;
        return i12;
    }

    private boolean h0() {
        Inflater inflater = this.f39470g;
        if (inflater == null) {
            this.f39470g = new Inflater(true);
        } else {
            inflater.reset();
        }
        this.f39465b.reset();
        int i11 = this.f39469f;
        int i12 = this.f39468e;
        int i13 = i11 - i12;
        if (i13 > 0) {
            this.f39470g.setInput(this.f39467d, i12, i13);
            this.f39471h = c.INFLATING;
        } else {
            this.f39471h = c.INFLATER_NEEDS_INPUT;
        }
        return true;
    }

    private boolean n0() throws ZipException {
        if (this.f39466c.k() < 10) {
            return false;
        }
        if (this.f39466c.j() != 35615) {
            throw new ZipException("Not in GZIP format");
        }
        if (this.f39466c.h() != 8) {
            throw new ZipException("Unsupported compression method");
        }
        this.f39473j = this.f39466c.h();
        this.f39466c.l(6);
        this.f39471h = c.HEADER_EXTRA_LEN;
        return true;
    }

    private boolean o0() {
        if ((this.f39473j & 16) != 16) {
            this.f39471h = c.HEADER_CRC;
            return true;
        }
        if (!this.f39466c.g()) {
            return false;
        }
        this.f39471h = c.HEADER_CRC;
        return true;
    }

    private boolean p0() throws ZipException {
        if ((this.f39473j & 2) != 2) {
            this.f39471h = c.INITIALIZE_INFLATER;
            return true;
        }
        if (this.f39466c.k() < 2) {
            return false;
        }
        if ((((int) this.f39465b.getValue()) & 65535) != this.f39466c.j()) {
            throw new ZipException("Corrupt GZIP header");
        }
        this.f39471h = c.INITIALIZE_INFLATER;
        return true;
    }

    private boolean r0() {
        int iK = this.f39466c.k();
        int i11 = this.f39474k;
        if (iK < i11) {
            return false;
        }
        this.f39466c.l(i11);
        this.f39471h = c.HEADER_NAME;
        return true;
    }

    private boolean v0() {
        if ((this.f39473j & 4) != 4) {
            this.f39471h = c.HEADER_NAME;
            return true;
        }
        if (this.f39466c.k() < 2) {
            return false;
        }
        this.f39474k = this.f39466c.j();
        this.f39471h = c.HEADER_EXTRA;
        return true;
    }

    static /* synthetic */ int z(s0 s0Var, int i11) {
        int i12 = s0Var.f39476m + i11;
        s0Var.f39476m = i12;
        return i12;
    }

    void A(y1 y1Var) {
        ct.o.u(!this.f39472i, "GzipInflatingBuffer is closed");
        this.f39464a.f(y1Var);
        this.f39478o = false;
    }

    int I() {
        int i11 = this.f39476m;
        this.f39476m = 0;
        return i11;
    }

    int S() {
        int i11 = this.f39477n;
        this.f39477n = 0;
        return i11;
    }

    boolean a0() {
        ct.o.u(!this.f39472i, "GzipInflatingBuffer is closed");
        return (this.f39466c.k() == 0 && this.f39471h == c.HEADER) ? false : true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f39472i) {
            return;
        }
        this.f39472i = true;
        this.f39464a.close();
        Inflater inflater = this.f39470g;
        if (inflater != null) {
            inflater.end();
            this.f39470g = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r2 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.f39471h != io.grpc.internal.s0.c.HEADER) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r6.f39466c.k() >= 10) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        r6.f39478o = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int d0(byte[] r7, int r8, int r9) throws java.util.zip.ZipException, java.util.zip.DataFormatException {
        /*
            r6 = this;
            boolean r0 = r6.f39472i
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "GzipInflatingBuffer is closed"
            ct.o.u(r0, r2)
            r0 = 0
            r3 = r0
        Lb:
            r2 = r1
        Lc:
            if (r2 == 0) goto L77
            int r4 = r9 - r3
            if (r4 <= 0) goto L77
            int[] r2 = io.grpc.internal.s0.a.f39479a
            io.grpc.internal.s0$c r5 = r6.f39471h
            int r5 = r5.ordinal()
            r2 = r2[r5]
            switch(r2) {
                case 1: goto L72;
                case 2: goto L6d;
                case 3: goto L68;
                case 4: goto L63;
                case 5: goto L5e;
                case 6: goto L59;
                case 7: goto L54;
                case 8: goto L42;
                case 9: goto L3d;
                case 10: goto L38;
                default: goto L1f;
            }
        L1f:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Invalid state: "
            r8.append(r9)
            io.grpc.internal.s0$c r9 = r6.f39471h
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L38:
            boolean r2 = r6.C0()
            goto Lc
        L3d:
            boolean r2 = r6.E()
            goto Lc
        L42:
            int r2 = r8 + r3
            int r2 = r6.b0(r7, r2, r4)
            int r3 = r3 + r2
            io.grpc.internal.s0$c r2 = r6.f39471h
            io.grpc.internal.s0$c r4 = io.grpc.internal.s0.c.TRAILER
            if (r2 != r4) goto Lb
            boolean r2 = r6.C0()
            goto Lc
        L54:
            boolean r2 = r6.h0()
            goto Lc
        L59:
            boolean r2 = r6.p0()
            goto Lc
        L5e:
            boolean r2 = r6.o0()
            goto Lc
        L63:
            boolean r2 = r6.A0()
            goto Lc
        L68:
            boolean r2 = r6.r0()
            goto Lc
        L6d:
            boolean r2 = r6.v0()
            goto Lc
        L72:
            boolean r2 = r6.n0()
            goto Lc
        L77:
            if (r2 == 0) goto L8b
            io.grpc.internal.s0$c r7 = r6.f39471h
            io.grpc.internal.s0$c r8 = io.grpc.internal.s0.c.HEADER
            if (r7 != r8) goto L8a
            io.grpc.internal.s0$b r7 = r6.f39466c
            int r7 = io.grpc.internal.s0.b.d(r7)
            r8 = 10
            if (r7 >= r8) goto L8a
            goto L8b
        L8a:
            r1 = r0
        L8b:
            r6.f39478o = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.s0.d0(byte[], int, int):int");
    }

    boolean i0() {
        ct.o.u(!this.f39472i, "GzipInflatingBuffer is closed");
        return this.f39478o;
    }
}
