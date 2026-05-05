package i20;

import android.util.Log;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.BitSet;

/* JADX INFO: compiled from: ScratchFile.java */
/* JADX INFO: loaded from: classes5.dex */
public class h implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f36488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f36489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RandomAccessFile f36490d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BitSet f36492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[][] f36493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f36495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f36496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f36497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile boolean f36498l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f36487a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile int f36491e = 0;

    public h(b bVar) throws IOException {
        BitSet bitSet = new BitSet();
        this.f36492f = bitSet;
        this.f36498l = false;
        boolean z11 = !bVar.h() || bVar.d();
        this.f36497k = z11;
        boolean z12 = z11 && bVar.i();
        this.f36496j = z12;
        File fileC = z12 ? bVar.c() : null;
        this.f36488b = fileC;
        if (fileC != null && !fileC.isDirectory()) {
            throw new IOException("Scratch file directory does not exist: " + fileC);
        }
        int iMin = Integer.MAX_VALUE;
        this.f36495i = bVar.e() ? (int) Math.min(2147483647L, bVar.b() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF) : Integer.MAX_VALUE;
        if (!bVar.h()) {
            iMin = 0;
        } else if (bVar.d()) {
            iMin = (int) Math.min(2147483647L, bVar.a() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF);
        }
        this.f36494h = iMin;
        this.f36493g = new byte[z11 ? iMin : 100000][];
        bitSet.set(0, this.f36493g.length);
    }

    private void k() throws IOException {
        synchronized (this.f36487a) {
            try {
                e();
                if (this.f36491e >= this.f36495i) {
                    return;
                }
                if (this.f36496j) {
                    if (this.f36490d == null) {
                        this.f36489c = File.createTempFile("PDFBox", ".tmp", this.f36488b);
                        try {
                            this.f36490d = new RandomAccessFile(this.f36489c, "rw");
                        } catch (IOException e11) {
                            if (!this.f36489c.delete()) {
                                Log.w("PdfBox-Android", "Error deleting scratch file: " + this.f36489c.getAbsolutePath());
                            }
                            throw e11;
                        }
                    }
                    long length = this.f36490d.length();
                    long j11 = (((long) this.f36491e) - ((long) this.f36494h)) * ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF;
                    if (j11 != length) {
                        throw new IOException("Expected scratch file size of " + j11 + " but found " + length + " in file " + this.f36489c);
                    }
                    if (this.f36491e + 16 > this.f36491e) {
                        if (c20.a.b()) {
                            Log.d("PdfBox-Android", "file: " + this.f36489c);
                            Log.d("PdfBox-Android", "fileLen before: " + length + ", raf length: " + this.f36490d.length() + ", file length: " + this.f36489c.length());
                        }
                        long j12 = 65536 + length;
                        this.f36490d.setLength(j12);
                        if (c20.a.b()) {
                            Log.d("PdfBox-Android", "fileLen after1: " + j12 + ", raf length: " + this.f36490d.length() + ", file length: " + this.f36489c.length());
                        }
                        if (j12 != this.f36490d.length()) {
                            long filePointer = this.f36490d.getFilePointer();
                            this.f36490d.seek(length + 65535);
                            this.f36490d.write(0);
                            this.f36490d.seek(filePointer);
                            Log.d("PdfBox-Android", "fileLen after2:  " + j12 + ", raf length: " + this.f36490d.length() + ", file length: " + this.f36489c.length());
                        }
                        this.f36492f.set(this.f36491e, this.f36491e + 16);
                    }
                } else if (!this.f36497k) {
                    int length2 = this.f36493g.length;
                    int iMin = (int) Math.min(((long) length2) * 2, 2147483647L);
                    if (iMin > length2) {
                        byte[][] bArr = new byte[iMin][];
                        System.arraycopy(this.f36493g, 0, bArr, 0, length2);
                        this.f36493g = bArr;
                        this.f36492f.set(length2, iMin);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static h s() {
        try {
            return new h(b.f());
        } catch (IOException e11) {
            Log.e("PdfBox-Android", "Unexpected exception occurred creating main memory scratch file instance: " + e11.getMessage());
            return null;
        }
    }

    void A(int[] iArr, int i11, int i12) {
        synchronized (this.f36492f) {
            while (i11 < i12) {
                try {
                    int i13 = iArr[i11];
                    if (i13 >= 0 && i13 < this.f36491e && !this.f36492f.get(i13)) {
                        this.f36492f.set(i13);
                        if (i13 < this.f36494h) {
                            this.f36493g[i13] = null;
                        }
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    byte[] E(int i11) throws IOException {
        byte[] bArr;
        if (i11 < 0 || i11 >= this.f36491e) {
            e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Page index out of range: ");
            sb2.append(i11);
            sb2.append(". Max value: ");
            sb2.append(this.f36491e - 1);
            throw new IOException(sb2.toString());
        }
        if (i11 < this.f36494h) {
            byte[] bArr2 = this.f36493g[i11];
            if (bArr2 != null) {
                return bArr2;
            }
            e();
            throw new IOException("Requested page with index " + i11 + " was not written before.");
        }
        synchronized (this.f36487a) {
            try {
                RandomAccessFile randomAccessFile = this.f36490d;
                if (randomAccessFile == null) {
                    e();
                    throw new IOException("Missing scratch file to read page with index " + i11 + " from.");
                }
                bArr = new byte[4096];
                randomAccessFile.seek((((long) i11) - ((long) this.f36494h)) * ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF);
                this.f36490d.readFully(bArr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArr;
    }

    void I(int i11, byte[] bArr) throws IOException {
        if (i11 < 0 || i11 >= this.f36491e) {
            e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Page index out of range: ");
            sb2.append(i11);
            sb2.append(". Max value: ");
            sb2.append(this.f36491e - 1);
            throw new IOException(sb2.toString());
        }
        if (bArr.length != 4096) {
            throw new IOException("Wrong page size to write: " + bArr.length + ". Expected: 4096");
        }
        if (i11 >= this.f36494h) {
            synchronized (this.f36487a) {
                e();
                this.f36490d.seek((((long) i11) - ((long) this.f36494h)) * ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF);
                this.f36490d.write(bArr);
            }
            return;
        }
        if (this.f36497k) {
            this.f36493g[i11] = bArr;
        } else {
            synchronized (this.f36487a) {
                this.f36493g[i11] = bArr;
            }
        }
        e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f36487a) {
            try {
                if (this.f36498l) {
                    return;
                }
                this.f36498l = true;
                RandomAccessFile randomAccessFile = this.f36490d;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                        e = null;
                    } catch (IOException e11) {
                        e = e11;
                    }
                } else {
                    e = null;
                }
                File file = this.f36489c;
                if (file != null && !file.delete() && this.f36489c.exists() && e == null) {
                    e = new IOException("Error deleting scratch file: " + this.f36489c.getAbsolutePath());
                }
                synchronized (this.f36492f) {
                    this.f36492f.clear();
                    this.f36491e = 0;
                }
                if (e != null) {
                    throw e;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void e() throws IOException {
        if (this.f36498l) {
            throw new IOException("Scratch file already closed");
        }
    }

    public c f() throws IOException {
        return new i(this);
    }

    public c g(InputStream inputStream) throws IOException {
        i iVar = new i(this);
        byte[] bArr = new byte[8192];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 <= -1) {
                iVar.seek(0L);
                return iVar;
            }
            iVar.write(bArr, 0, i11);
        }
    }

    int u() throws IOException {
        int iNextSetBit;
        synchronized (this.f36492f) {
            try {
                iNextSetBit = this.f36492f.nextSetBit(0);
                if (iNextSetBit < 0) {
                    k();
                    iNextSetBit = this.f36492f.nextSetBit(0);
                    if (iNextSetBit < 0) {
                        throw new IOException("Maximum allowed scratch file memory exceeded.");
                    }
                }
                this.f36492f.clear(iNextSetBit);
                if (iNextSetBit >= this.f36491e) {
                    this.f36491e = iNextSetBit + 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iNextSetBit;
    }

    int z() {
        return 4096;
    }
}
