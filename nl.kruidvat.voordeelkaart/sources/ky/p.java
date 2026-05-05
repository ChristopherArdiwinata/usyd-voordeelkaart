package ky;

import com.google.zxing.WriterException;
import java.util.Map;

/* JADX INFO: compiled from: UPCAWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.zxing.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f45660a = new j();

    private static String b(String str) {
        int length = str.length();
        if (length == 11) {
            int iCharAt = 0;
            for (int i11 = 0; i11 < 11; i11++) {
                iCharAt += (str.charAt(i11) - '0') * (i11 % 2 == 0 ? 3 : 1);
            }
            str = str + ((1000 - iCharAt) % 10);
        } else if (length != 12) {
            throw new IllegalArgumentException("Requested contents should be 11 or 12 digits long, but got " + str.length());
        }
        return com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + str;
    }

    @Override // com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.UPC_A) {
            return this.f45660a.a(b(str), com.google.zxing.a.EAN_13, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got " + aVar);
    }
}
