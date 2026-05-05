package g20;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: COSString.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f31180d = Boolean.getBoolean("com.tom_roush.pdfbox.forceParsing");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f31181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31182c;

    public o(byte[] bArr) {
        P0(bArr);
    }

    public static o D0(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        StringBuilder sb2 = new StringBuilder(str.trim());
        if (sb2.length() % 2 != 0) {
            sb2.append('0');
        }
        int length = sb2.length();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 2;
            try {
                byteArrayOutputStream.write(Integer.parseInt(sb2.substring(i11, i12), 16));
            } catch (NumberFormatException e11) {
                if (!f31180d) {
                    throw new IOException("Invalid hex string: " + str, e11);
                }
                Log.w("PdfBox-Android", "Encountered a malformed hex string");
                byteArrayOutputStream.write(63);
            }
            i11 = i12;
        }
        return new o(byteArrayOutputStream.toByteArray());
    }

    public String A0() {
        byte[] bArr = this.f31181b;
        if (bArr.length >= 2) {
            byte b11 = bArr[0];
            if ((b11 & 255) == 254 && (bArr[1] & 255) == 255) {
                return new String(bArr, 2, bArr.length - 2, a30.a.f568b);
            }
            if ((b11 & 255) == 255 && (bArr[1] & 255) == 254) {
                return new String(bArr, 2, bArr.length - 2, a30.a.f569c);
            }
        }
        return p.d(bArr);
    }

    public void P0(byte[] bArr) {
        this.f31181b = (byte[]) bArr.clone();
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (A0().equals(oVar.A0()) && this.f31182c == oVar.f31182c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f31181b) + (this.f31182c ? 17 : 0);
    }

    public byte[] r0() {
        return this.f31181b;
    }

    public String toString() {
        return "COSString{" + A0() + "}";
    }

    public o(String str) {
        for (char c11 : str.toCharArray()) {
            if (!p.a(c11)) {
                byte[] bytes = str.getBytes(a30.a.f568b);
                byte[] bArr = new byte[bytes.length + 2];
                this.f31181b = bArr;
                bArr[0] = -2;
                bArr[1] = -1;
                System.arraycopy(bytes, 0, bArr, 2, bytes.length);
                return;
            }
        }
        this.f31181b = p.b(str);
    }
}
