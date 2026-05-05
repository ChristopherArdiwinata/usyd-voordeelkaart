package com.tom_roush.pdfbox.pdmodel.encryption;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: RC4Cipher.java */
/* JADX INFO: loaded from: classes5.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f21766a = new int[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21768c;

    c() {
    }

    private static int a(byte b11) {
        return b11 < 0 ? b11 + 256 : b11;
    }

    private static void c(int[] iArr, int i11, int i12) {
        int i13 = iArr[i11];
        iArr[i11] = iArr[i12];
        iArr[i12] = i13;
    }

    public void b(byte[] bArr) {
        this.f21767b = 0;
        this.f21768c = 0;
        if (bArr.length < 1 || bArr.length > 32) {
            throw new IllegalArgumentException("number of bytes must be between 1 and 32");
        }
        int i11 = 0;
        while (true) {
            int[] iArr = this.f21766a;
            if (i11 >= iArr.length) {
                break;
            }
            iArr[i11] = i11;
            i11++;
        }
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f21766a.length; i13++) {
            int iA = a(bArr[length]);
            int[] iArr2 = this.f21766a;
            i12 = ((iA + iArr2[i13]) + i12) % 256;
            c(iArr2, i13, i12);
            length = (length + 1) % bArr.length;
        }
    }

    public void d(byte b11, OutputStream outputStream) throws IOException {
        int i11 = (this.f21767b + 1) % 256;
        this.f21767b = i11;
        int[] iArr = this.f21766a;
        int i12 = (iArr[i11] + this.f21768c) % 256;
        this.f21768c = i12;
        c(iArr, i11, i12);
        int[] iArr2 = this.f21766a;
        outputStream.write(b11 ^ ((byte) iArr2[(iArr2[this.f21767b] + iArr2[this.f21768c]) % 256]));
    }

    public void e(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return;
            } else {
                f(bArr, 0, i11, outputStream);
            }
        }
    }

    public void f(byte[] bArr, int i11, int i12, OutputStream outputStream) throws IOException {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            d(bArr[i13], outputStream);
        }
    }

    public void g(byte[] bArr, OutputStream outputStream) throws IOException {
        for (byte b11 : bArr) {
            d(b11, outputStream);
        }
    }
}
