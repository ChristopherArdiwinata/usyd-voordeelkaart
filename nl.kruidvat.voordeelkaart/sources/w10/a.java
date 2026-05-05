package w10;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: PfbParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f82197c = {1, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f82198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f82199b;

    public a(InputStream inputStream) throws IOException {
        c(d(inputStream));
    }

    private void c(byte[] bArr) throws IOException {
        if (bArr.length < 18) {
            throw new IOException("PFB header missing");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        this.f82198a = new byte[bArr.length - 18];
        this.f82199b = new int[f82197c.length];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = f82197c;
            if (i11 >= iArr.length) {
                return;
            }
            if (byteArrayInputStream.read() != 128) {
                throw new IOException("Start marker missing");
            }
            if (byteArrayInputStream.read() != iArr[i11]) {
                throw new IOException("Incorrect record type");
            }
            int i13 = byteArrayInputStream.read() + (byteArrayInputStream.read() << 8) + (byteArrayInputStream.read() << 16) + (byteArrayInputStream.read() << 24);
            if (i13 < 0) {
                throw new IOException("PFB record size is negative: " + i13);
            }
            this.f82199b[i11] = i13;
            byte[] bArr2 = this.f82198a;
            if (i12 >= bArr2.length) {
                throw new EOFException("attempted to read past EOF");
            }
            if (i13 > bArr2.length - i12) {
                throw new EOFException("attempted to read " + i13 + " bytes at position " + i12 + " into array of size " + this.f82198a.length + ", but only space for " + (this.f82198a.length - i12) + " bytes left");
            }
            int i14 = byteArrayInputStream.read(bArr2, i12, i13);
            if (i14 < 0) {
                throw new EOFException();
            }
            i12 += i14;
            i11++;
        }
    }

    private byte[] d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[65535];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    public byte[] a() {
        return Arrays.copyOfRange(this.f82198a, 0, this.f82199b[0]);
    }

    public byte[] b() {
        byte[] bArr = this.f82198a;
        int[] iArr = this.f82199b;
        int i11 = iArr[0];
        return Arrays.copyOfRange(bArr, i11, iArr[1] + i11);
    }

    public a(byte[] bArr) throws IOException {
        c(bArr);
    }
}
