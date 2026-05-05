package f30;

import f30.b;
import f30.f;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import jf0.n0;
import jf0.o0;

/* JADX INFO: compiled from: Http2.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f27158a = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jf0.h f27159b = jf0.h.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: compiled from: Http2.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f27166a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f27167b = new String[64];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f27168c = new String[256];

        static {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                String[] strArr = f27168c;
                if (i12 >= strArr.length) {
                    break;
                }
                strArr[i12] = String.format("%8s", Integer.toBinaryString(i12)).replace(' ', '0');
                i12++;
            }
            String[] strArr2 = f27167b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            int i13 = iArr[0];
            strArr2[i13 | 8] = strArr2[i13] + "|PADDED";
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i14 = 0; i14 < 3; i14++) {
                int i15 = iArr2[i14];
                int i16 = iArr[0];
                String[] strArr3 = f27167b;
                int i17 = i16 | i15;
                strArr3[i17] = strArr3[i16] + '|' + strArr3[i15];
                strArr3[i17 | 8] = strArr3[i16] + '|' + strArr3[i15] + "|PADDED";
            }
            while (true) {
                String[] strArr4 = f27167b;
                if (i11 >= strArr4.length) {
                    return;
                }
                if (strArr4[i11] == null) {
                    strArr4[i11] = f27168c[i11];
                }
                i11++;
            }
        }

        b() {
        }

        static String a(byte b11, byte b12) {
            if (b12 == 0) {
                return "";
            }
            if (b11 != 2 && b11 != 3) {
                if (b11 == 4 || b11 == 6) {
                    return b12 == 1 ? "ACK" : f27168c[b12];
                }
                if (b11 != 7 && b11 != 8) {
                    String[] strArr = f27167b;
                    String str = b12 < strArr.length ? strArr[b12] : f27168c[b12];
                    return (b11 != 5 || (b12 & 4) == 0) ? (b11 != 0 || (b12 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED") : str.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            return f27168c[b12];
        }

        static String b(boolean z11, int i11, int i12, byte b11, byte b12) {
            String[] strArr = f27166a;
            return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", z11 ? "<<" : ">>", Integer.valueOf(i11), Integer.valueOf(i12), b11 < strArr.length ? strArr[b11] : String.format("0x%02x", Byte.valueOf(b11)), a(b11, b12));
        }
    }

    /* JADX INFO: compiled from: Http2.java */
    static final class c implements f30.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jf0.g f27169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f27170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f27171c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final f.a f27172d;

        c(jf0.g gVar, int i11, boolean z11) {
            this.f27169a = gVar;
            this.f27171c = z11;
            a aVar = new a(gVar);
            this.f27170b = aVar;
            this.f27172d = new f.a(i11, aVar);
        }

        private void A(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i12 == 0) {
                throw g.k("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            }
            short s11 = (b11 & 8) != 0 ? (short) (this.f27169a.readByte() & 255) : (short) 0;
            aVar.n(i12, this.f27169a.readInt() & Integer.MAX_VALUE, g(g.l(i11 - 4, b11, s11), s11, b11, i12));
        }

        private void E(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i11 != 4) {
                throw g.k("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i11));
            }
            if (i12 == 0) {
                throw g.k("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
            int i13 = this.f27169a.readInt();
            f30.a aVarA = f30.a.a(i13);
            if (aVarA == null) {
                throw g.k("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i13));
            }
            aVar.r(i12, aVarA);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private void I(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i12 != 0) {
                throw g.k("TYPE_SETTINGS streamId != 0", new Object[0]);
            }
            if ((b11 & 1) != 0) {
                if (i11 != 0) {
                    throw g.k("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                }
                aVar.o();
                return;
            }
            if (i11 % 6 != 0) {
                throw g.k("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i11));
            }
            i iVar = new i();
            for (int i13 = 0; i13 < i11; i13 += 6) {
                short s11 = this.f27169a.readShort();
                int i14 = this.f27169a.readInt();
                switch (s11) {
                    case 1:
                    case 6:
                        iVar.e(s11, 0, i14);
                        break;
                    case 2:
                        if (i14 != 0 && i14 != 1) {
                            throw g.k("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        iVar.e(s11, 0, i14);
                        break;
                    case 3:
                        s11 = 4;
                        iVar.e(s11, 0, i14);
                        break;
                    case 4:
                        if (i14 < 0) {
                            throw g.k("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                        s11 = 7;
                        iVar.e(s11, 0, i14);
                        break;
                        break;
                    case 5:
                        if (i14 < 16384 || i14 > 16777215) {
                            throw g.k("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i14));
                        }
                        iVar.e(s11, 0, i14);
                        break;
                    default:
                        break;
                }
            }
            aVar.v(false, iVar);
            if (iVar.b() >= 0) {
                this.f27172d.g(iVar.b());
            }
        }

        private void S(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i11 != 4) {
                throw g.k("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i11));
            }
            long j11 = ((long) this.f27169a.readInt()) & 2147483647L;
            if (j11 == 0) {
                throw g.k("windowSizeIncrement was 0", new Object[0]);
            }
            aVar.l(i12, j11);
        }

        private void e(b.a aVar, int i11, byte b11, int i12) throws IOException {
            boolean z11 = (b11 & 1) != 0;
            if ((b11 & 32) != 0) {
                throw g.k("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            }
            short s11 = (b11 & 8) != 0 ? (short) (this.f27169a.readByte() & 255) : (short) 0;
            aVar.t(z11, i12, this.f27169a, g.l(i11, b11, s11), i11);
            this.f27169a.skip(s11);
        }

        private void f(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i11 < 8) {
                throw g.k("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i11));
            }
            if (i12 != 0) {
                throw g.k("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
            int i13 = this.f27169a.readInt();
            int i14 = this.f27169a.readInt();
            int i15 = i11 - 8;
            f30.a aVarA = f30.a.a(i14);
            if (aVarA == null) {
                throw g.k("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i14));
            }
            jf0.h hVarQ0 = jf0.h.f42025e;
            if (i15 > 0) {
                hVarQ0 = this.f27169a.Q0(i15);
            }
            aVar.s(i13, aVarA, hVarQ0);
        }

        private List<f30.d> g(int i11, short s11, byte b11, int i12) throws IOException {
            a aVar = this.f27170b;
            aVar.f27164e = i11;
            aVar.f27161b = i11;
            aVar.f27165f = s11;
            aVar.f27162c = b11;
            aVar.f27163d = i12;
            this.f27172d.l();
            return this.f27172d.e();
        }

        private void k(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i12 == 0) {
                throw g.k("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            }
            boolean z11 = (b11 & 1) != 0;
            short s11 = (b11 & 8) != 0 ? (short) (this.f27169a.readByte() & 255) : (short) 0;
            if ((b11 & 32) != 0) {
                u(aVar, i12);
                i11 -= 5;
            }
            aVar.u(false, z11, i12, -1, g(g.l(i11, b11, s11), s11, b11, i12), e.HTTP_20_HEADERS);
        }

        private void s(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i11 != 8) {
                throw g.k("TYPE_PING length != 8: %s", Integer.valueOf(i11));
            }
            if (i12 != 0) {
                throw g.k("TYPE_PING streamId != 0", new Object[0]);
            }
            aVar.m((b11 & 1) != 0, this.f27169a.readInt(), this.f27169a.readInt());
        }

        private void u(b.a aVar, int i11) throws IOException {
            int i12 = this.f27169a.readInt();
            aVar.p(i11, i12 & Integer.MAX_VALUE, (this.f27169a.readByte() & 255) + 1, (Integer.MIN_VALUE & i12) != 0);
        }

        private void z(b.a aVar, int i11, byte b11, int i12) throws IOException {
            if (i11 != 5) {
                throw g.k("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i11));
            }
            if (i12 == 0) {
                throw g.k("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
            u(aVar, i12);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f27169a.close();
        }

        @Override // f30.b
        public boolean z0(b.a aVar) throws IOException {
            try {
                this.f27169a.K0(9L);
                int iM = g.m(this.f27169a);
                if (iM < 0 || iM > 16384) {
                    throw g.k("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM));
                }
                byte b11 = (byte) (this.f27169a.readByte() & 255);
                byte b12 = (byte) (this.f27169a.readByte() & 255);
                int i11 = this.f27169a.readInt() & Integer.MAX_VALUE;
                if (g.f27158a.isLoggable(Level.FINE)) {
                    g.f27158a.fine(b.b(true, i11, iM, b11, b12));
                }
                switch (b11) {
                    case 0:
                        e(aVar, iM, b12, i11);
                        return true;
                    case 1:
                        k(aVar, iM, b12, i11);
                        return true;
                    case 2:
                        z(aVar, iM, b12, i11);
                        return true;
                    case 3:
                        E(aVar, iM, b12, i11);
                        return true;
                    case 4:
                        I(aVar, iM, b12, i11);
                        return true;
                    case 5:
                        A(aVar, iM, b12, i11);
                        return true;
                    case 6:
                        s(aVar, iM, b12, i11);
                        return true;
                    case 7:
                        f(aVar, iM, b12, i11);
                        return true;
                    case 8:
                        S(aVar, iM, b12, i11);
                        return true;
                    default:
                        this.f27169a.skip(iM);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: Http2.java */
    static final class d implements f30.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jf0.f f27173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final jf0.e f27175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f.b f27176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f27178f;

        d(jf0.f fVar, boolean z11) {
            this.f27173a = fVar;
            this.f27174b = z11;
            jf0.e eVar = new jf0.e();
            this.f27175c = eVar;
            this.f27176d = new f.b(eVar);
            this.f27177e = 16384;
        }

        private void k(int i11, long j11) throws IOException {
            while (j11 > 0) {
                int iMin = (int) Math.min(this.f27177e, j11);
                long j12 = iMin;
                j11 -= j12;
                f(i11, iMin, (byte) 9, j11 == 0 ? (byte) 4 : (byte) 0);
                this.f27173a.c0(this.f27175c, j12);
            }
        }

        @Override // f30.c
        public synchronized void F0(i iVar) throws IOException {
            try {
                if (this.f27178f) {
                    throw new IOException("closed");
                }
                int i11 = 0;
                f(0, iVar.f() * 6, (byte) 4, (byte) 0);
                while (i11 < 10) {
                    if (iVar.d(i11)) {
                        this.f27173a.writeShort(i11 == 4 ? 3 : i11 == 7 ? 4 : i11);
                        this.f27173a.writeInt(iVar.a(i11));
                    }
                    i11++;
                }
                this.f27173a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // f30.c
        public synchronized void I1(boolean z11, boolean z12, int i11, int i12, List<f30.d> list) throws IOException {
            if (z12) {
                throw new UnsupportedOperationException();
            }
            if (this.f27178f) {
                throw new IOException("closed");
            }
            g(z11, i11, list);
        }

        @Override // f30.c
        public int J0() {
            return this.f27177e;
        }

        @Override // f30.c
        public synchronized void P() throws IOException {
            try {
                if (this.f27178f) {
                    throw new IOException("closed");
                }
                if (this.f27174b) {
                    if (g.f27158a.isLoggable(Level.FINE)) {
                        g.f27158a.fine(String.format(">> CONNECTION %s", g.f27159b.n()));
                    }
                    this.f27173a.write(g.f27159b.L());
                    this.f27173a.flush();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // f30.c
        public synchronized void Z(boolean z11, int i11, jf0.e eVar, int i12) throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            e(i11, z11 ? (byte) 1 : (byte) 0, eVar, i12);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f27178f = true;
            this.f27173a.close();
        }

        void e(int i11, byte b11, jf0.e eVar, int i12) throws IOException {
            f(i11, i12, (byte) 0, b11);
            if (i12 > 0) {
                this.f27173a.c0(eVar, i12);
            }
        }

        @Override // f30.c
        public synchronized void e1(int i11, f30.a aVar, byte[] bArr) throws IOException {
            try {
                if (this.f27178f) {
                    throw new IOException("closed");
                }
                if (aVar.httpCode == -1) {
                    throw g.j("errorCode.httpCode == -1", new Object[0]);
                }
                f(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.f27173a.writeInt(i11);
                this.f27173a.writeInt(aVar.httpCode);
                if (bArr.length > 0) {
                    this.f27173a.write(bArr);
                }
                this.f27173a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        void f(int i11, int i12, byte b11, byte b12) throws IOException {
            if (g.f27158a.isLoggable(Level.FINE)) {
                g.f27158a.fine(b.b(false, i11, i12, b11, b12));
            }
            int i13 = this.f27177e;
            if (i12 > i13) {
                throw g.j("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i13), Integer.valueOf(i12));
            }
            if ((Integer.MIN_VALUE & i11) != 0) {
                throw g.j("reserved bit set: %s", Integer.valueOf(i11));
            }
            g.n(this.f27173a, i12);
            this.f27173a.writeByte(b11 & 255);
            this.f27173a.writeByte(b12 & 255);
            this.f27173a.writeInt(i11 & Integer.MAX_VALUE);
        }

        @Override // f30.c
        public synchronized void flush() throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            this.f27173a.flush();
        }

        void g(boolean z11, int i11, List<f30.d> list) throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            this.f27176d.e(list);
            long size = this.f27175c.getSize();
            int iMin = (int) Math.min(this.f27177e, size);
            long j11 = iMin;
            byte b11 = size == j11 ? (byte) 4 : (byte) 0;
            if (z11) {
                b11 = (byte) (b11 | 1);
            }
            f(i11, iMin, (byte) 1, b11);
            this.f27173a.c0(this.f27175c, j11);
            if (size > j11) {
                k(i11, size - j11);
            }
        }

        @Override // f30.c
        public synchronized void g1(i iVar) throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            this.f27177e = iVar.c(this.f27177e);
            f(0, 0, (byte) 4, (byte) 1);
            this.f27173a.flush();
        }

        @Override // f30.c
        public synchronized void l(int i11, long j11) throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            if (j11 == 0 || j11 > 2147483647L) {
                throw g.j("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j11));
            }
            f(i11, 4, (byte) 8, (byte) 0);
            this.f27173a.writeInt((int) j11);
            this.f27173a.flush();
        }

        @Override // f30.c
        public synchronized void m(boolean z11, int i11, int i12) throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            f(0, 8, (byte) 6, z11 ? (byte) 1 : (byte) 0);
            this.f27173a.writeInt(i11);
            this.f27173a.writeInt(i12);
            this.f27173a.flush();
        }

        @Override // f30.c
        public synchronized void r(int i11, f30.a aVar) throws IOException {
            if (this.f27178f) {
                throw new IOException("closed");
            }
            if (aVar.httpCode == -1) {
                throw new IllegalArgumentException();
            }
            f(i11, 4, (byte) 3, (byte) 0);
            this.f27173a.writeInt(aVar.httpCode);
            this.f27173a.flush();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IllegalArgumentException j(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException k(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(int i11, byte b11, short s11) throws IOException {
        if ((b11 & 8) != 0) {
            i11--;
        }
        if (s11 <= i11) {
            return (short) (i11 - s11);
        }
        throw k("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s11), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(jf0.g gVar) throws IOException {
        return (gVar.readByte() & 255) | ((gVar.readByte() & 255) << 16) | ((gVar.readByte() & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(jf0.f fVar, int i11) throws IOException {
        fVar.writeByte((i11 >>> 16) & 255);
        fVar.writeByte((i11 >>> 8) & 255);
        fVar.writeByte(i11 & 255);
    }

    @Override // f30.j
    public f30.b a(jf0.g gVar, boolean z11) {
        return new c(gVar, 4096, z11);
    }

    @Override // f30.j
    public f30.c b(jf0.f fVar, boolean z11) {
        return new d(fVar, z11);
    }

    /* JADX INFO: compiled from: Http2.java */
    static final class a implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jf0.g f27160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte f27162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f27164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        short f27165f;

        public a(jf0.g gVar) {
            this.f27160a = gVar;
        }

        private void e() throws IOException {
            int i11 = this.f27163d;
            int iM = g.m(this.f27160a);
            this.f27164e = iM;
            this.f27161b = iM;
            byte b11 = (byte) (this.f27160a.readByte() & 255);
            this.f27162c = (byte) (this.f27160a.readByte() & 255);
            if (g.f27158a.isLoggable(Level.FINE)) {
                g.f27158a.fine(b.b(true, this.f27163d, this.f27161b, b11, this.f27162c));
            }
            int i12 = this.f27160a.readInt() & Integer.MAX_VALUE;
            this.f27163d = i12;
            if (b11 != 9) {
                throw g.k("%s != TYPE_CONTINUATION", Byte.valueOf(b11));
            }
            if (i12 != i11) {
                throw g.k("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // jf0.n0
        public long H1(jf0.e eVar, long j11) throws IOException {
            while (true) {
                int i11 = this.f27164e;
                if (i11 != 0) {
                    long jH1 = this.f27160a.H1(eVar, Math.min(j11, i11));
                    if (jH1 == -1) {
                        return -1L;
                    }
                    this.f27164e -= (int) jH1;
                    return jH1;
                }
                this.f27160a.skip(this.f27165f);
                this.f27165f = (short) 0;
                if ((this.f27162c & 4) != 0) {
                    return -1L;
                }
                e();
            }
        }

        @Override // jf0.n0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return this.f27160a.getTimeout();
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
