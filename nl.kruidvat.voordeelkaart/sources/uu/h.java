package uu;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: QueueFile.java */
/* JADX INFO: loaded from: classes4.dex */
class h implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f76515g = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f76516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f76517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f76519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f76520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f76521f = new byte[16];

    /* JADX INFO: compiled from: QueueFile.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f76522a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f76523b;

        a(StringBuilder sb2) {
            this.f76523b = sb2;
        }

        @Override // uu.h.d
        public void a(InputStream inputStream, int i11) throws IOException {
            if (this.f76522a) {
                this.f76522a = false;
            } else {
                this.f76523b.append(", ");
            }
            this.f76523b.append(i11);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f76525c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f76526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f76527b;

        b(int i11, int i12) {
            this.f76526a = i11;
            this.f76527b = i12;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f76526a + ", length = " + this.f76527b + "]";
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    private final class c extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f76528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f76529b;

        /* synthetic */ c(h hVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            h.a0(bArr, "buffer");
            if ((i11 | i12) < 0 || i12 > bArr.length - i11) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i13 = this.f76529b;
            if (i13 <= 0) {
                return -1;
            }
            if (i12 > i13) {
                i12 = i13;
            }
            h.this.p0(this.f76528a, bArr, i11, i12);
            this.f76528a = h.this.C0(this.f76528a + i12);
            this.f76529b -= i12;
            return i12;
        }

        private c(b bVar) {
            this.f76528a = h.this.C0(bVar.f76526a + 4);
            this.f76529b = bVar.f76527b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f76529b == 0) {
                return -1;
            }
            h.this.f76516a.seek(this.f76528a);
            int i11 = h.this.f76516a.read();
            this.f76528a = h.this.C0(this.f76528a + 1);
            this.f76529b--;
            return i11;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(InputStream inputStream, int i11) throws IOException;
    }

    public h(File file) throws IOException {
        if (!file.exists()) {
            I(file);
        }
        this.f76516a = b0(file);
        h0();
    }

    private void A(int i11) throws IOException {
        int i12 = i11 + 4;
        int iN0 = n0();
        if (iN0 >= i12) {
            return;
        }
        int i13 = this.f76517b;
        do {
            iN0 += i13;
            i13 <<= 1;
        } while (iN0 < i12);
        v0(i13);
        b bVar = this.f76520e;
        int iC0 = C0(bVar.f76526a + 4 + bVar.f76527b);
        if (iC0 < this.f76519d.f76526a) {
            FileChannel channel = this.f76516a.getChannel();
            channel.position(this.f76517b);
            long j11 = iC0 - 4;
            if (channel.transferTo(16L, j11, channel) != j11) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i14 = this.f76520e.f76526a;
        int i15 = this.f76519d.f76526a;
        if (i14 < i15) {
            int i16 = (this.f76517b + i14) - 16;
            D0(i13, this.f76518c, i15, i16);
            this.f76520e = new b(i16, this.f76520e.f76527b);
        } else {
            D0(i13, this.f76518c, i15, i14);
        }
        this.f76517b = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C0(int i11) {
        int i12 = this.f76517b;
        return i11 < i12 ? i11 : (i11 + 16) - i12;
    }

    private void D0(int i11, int i12, int i13, int i14) throws IOException {
        T0(this.f76521f, i11, i12, i13, i14);
        this.f76516a.seek(0L);
        this.f76516a.write(this.f76521f);
    }

    private static void I(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileB0 = b0(file2);
        try {
            randomAccessFileB0.setLength(ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF);
            randomAccessFileB0.seek(0L);
            byte[] bArr = new byte[16];
            T0(bArr, 4096, 0, 0, 0);
            randomAccessFileB0.write(bArr);
            randomAccessFileB0.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th2) {
            randomAccessFileB0.close();
            throw th2;
        }
    }

    private static void P0(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 >> 24);
        bArr[i11 + 1] = (byte) (i12 >> 16);
        bArr[i11 + 2] = (byte) (i12 >> 8);
        bArr[i11 + 3] = (byte) i12;
    }

    private static void T0(byte[] bArr, int... iArr) {
        int i11 = 0;
        for (int i12 : iArr) {
            P0(bArr, i11, i12);
            i11 += 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T a0(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile b0(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private b d0(int i11) throws IOException {
        if (i11 == 0) {
            return b.f76525c;
        }
        this.f76516a.seek(i11);
        return new b(i11, this.f76516a.readInt());
    }

    private void h0() throws IOException {
        this.f76516a.seek(0L);
        this.f76516a.readFully(this.f76521f);
        int iI0 = i0(this.f76521f, 0);
        this.f76517b = iI0;
        if (iI0 <= this.f76516a.length()) {
            this.f76518c = i0(this.f76521f, 4);
            int iI02 = i0(this.f76521f, 8);
            int iI03 = i0(this.f76521f, 12);
            this.f76519d = d0(iI02);
            this.f76520e = d0(iI03);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f76517b + ", Actual length: " + this.f76516a.length());
    }

    private static int i0(byte[] bArr, int i11) {
        return ((bArr[i11] & 255) << 24) + ((bArr[i11 + 1] & 255) << 16) + ((bArr[i11 + 2] & 255) << 8) + (bArr[i11 + 3] & 255);
    }

    private int n0() {
        return this.f76517b - A0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(int i11, byte[] bArr, int i12, int i13) throws IOException {
        int iC0 = C0(i11);
        int i14 = iC0 + i13;
        int i15 = this.f76517b;
        if (i14 <= i15) {
            this.f76516a.seek(iC0);
            this.f76516a.readFully(bArr, i12, i13);
            return;
        }
        int i16 = i15 - iC0;
        this.f76516a.seek(iC0);
        this.f76516a.readFully(bArr, i12, i16);
        this.f76516a.seek(16L);
        this.f76516a.readFully(bArr, i12 + i16, i13 - i16);
    }

    private void r0(int i11, byte[] bArr, int i12, int i13) throws IOException {
        int iC0 = C0(i11);
        int i14 = iC0 + i13;
        int i15 = this.f76517b;
        if (i14 <= i15) {
            this.f76516a.seek(iC0);
            this.f76516a.write(bArr, i12, i13);
            return;
        }
        int i16 = i15 - iC0;
        this.f76516a.seek(iC0);
        this.f76516a.write(bArr, i12, i16);
        this.f76516a.seek(16L);
        this.f76516a.write(bArr, i12 + i16, i13 - i16);
    }

    private void v0(int i11) throws IOException {
        this.f76516a.setLength(i11);
        this.f76516a.getChannel().force(true);
    }

    public int A0() {
        if (this.f76518c == 0) {
            return 16;
        }
        b bVar = this.f76520e;
        int i11 = bVar.f76526a;
        int i12 = this.f76519d.f76526a;
        return i11 >= i12 ? (i11 - i12) + 4 + bVar.f76527b + 16 : (((i11 + 4) + bVar.f76527b) + this.f76517b) - i12;
    }

    public synchronized void E(d dVar) throws IOException {
        int iC0 = this.f76519d.f76526a;
        for (int i11 = 0; i11 < this.f76518c; i11++) {
            b bVarD0 = d0(iC0);
            dVar.a(new c(this, bVarD0, null), bVarD0.f76527b);
            iC0 = C0(bVarD0.f76526a + 4 + bVarD0.f76527b);
        }
    }

    public synchronized boolean S() {
        return this.f76518c == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f76516a.close();
    }

    public synchronized void o0() throws IOException {
        try {
            if (S()) {
                throw new NoSuchElementException();
            }
            if (this.f76518c == 1) {
                z();
            } else {
                b bVar = this.f76519d;
                int iC0 = C0(bVar.f76526a + 4 + bVar.f76527b);
                p0(iC0, this.f76521f, 0, 4);
                int iI0 = i0(this.f76521f, 0);
                D0(this.f76517b, this.f76518c - 1, iC0, this.f76520e.f76526a);
                this.f76518c--;
                this.f76519d = new b(iC0, iI0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void s(byte[] bArr) throws IOException {
        u(bArr, 0, bArr.length);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append("fileLength=");
        sb2.append(this.f76517b);
        sb2.append(", size=");
        sb2.append(this.f76518c);
        sb2.append(", first=");
        sb2.append(this.f76519d);
        sb2.append(", last=");
        sb2.append(this.f76520e);
        sb2.append(", element lengths=[");
        try {
            E(new a(sb2));
        } catch (IOException e11) {
            f76515g.log(Level.WARNING, "read error", (Throwable) e11);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    public synchronized void u(byte[] bArr, int i11, int i12) throws IOException {
        int iC0;
        try {
            a0(bArr, "buffer");
            if ((i11 | i12) < 0 || i12 > bArr.length - i11) {
                throw new IndexOutOfBoundsException();
            }
            A(i12);
            boolean zS = S();
            if (zS) {
                iC0 = 16;
            } else {
                b bVar = this.f76520e;
                iC0 = C0(bVar.f76526a + 4 + bVar.f76527b);
            }
            b bVar2 = new b(iC0, i12);
            P0(this.f76521f, 0, i12);
            r0(bVar2.f76526a, this.f76521f, 0, 4);
            r0(bVar2.f76526a + 4, bArr, i11, i12);
            D0(this.f76517b, this.f76518c + 1, zS ? bVar2.f76526a : this.f76519d.f76526a, bVar2.f76526a);
            this.f76520e = bVar2;
            this.f76518c++;
            if (zS) {
                this.f76519d = bVar2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void z() throws IOException {
        try {
            D0(4096, 0, 0, 0);
            this.f76518c = 0;
            b bVar = b.f76525c;
            this.f76519d = bVar;
            this.f76520e = bVar;
            if (this.f76517b > 4096) {
                v0(4096);
            }
            this.f76517b = 4096;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
