package com.tom_roush.pdfbox.pdmodel.encryption;

import android.util.Log;
import g20.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import n20.j;

/* JADX INFO: compiled from: StandardSecurityHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Class<?> f21781m = j.class;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f21782n = {40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 78, 86, -1, -6, 1, 8, 46, 46, 0, -74, -48, 104, 62, -128, 47, 12, -87, -2, 100, 83, 105, 122};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f21783o = {"SHA-256", "SHA-384", "SHA-512"};

    public f() {
    }

    private byte[] C(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, boolean z11, int i12, int i13) {
        byte[] bArrS = S(bArr);
        MessageDigest messageDigestA = a.a();
        messageDigestA.update(bArrS);
        messageDigestA.update(bArr2);
        messageDigestA.update((byte) i11);
        messageDigestA.update((byte) (i11 >>> 8));
        messageDigestA.update((byte) (i11 >>> 16));
        messageDigestA.update((byte) (i11 >>> 24));
        messageDigestA.update(bArr3);
        if (i13 == 4 && !z11) {
            messageDigestA.update(new byte[]{-1, -1, -1, -1});
        }
        byte[] bArrDigest = messageDigestA.digest();
        if (i13 == 3 || i13 == 4) {
            for (int i14 = 0; i14 < 50; i14++) {
                messageDigestA.update(bArrDigest, 0, i12);
                bArrDigest = messageDigestA.digest();
            }
        }
        byte[] bArr4 = new byte[i12];
        System.arraycopy(bArrDigest, 0, bArr4, 0, i12);
        return bArr4;
    }

    private byte[] D(byte[] bArr, boolean z11, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11) throws IOException {
        byte[] bArrH;
        if (z11) {
            if (bArr4 == null) {
                throw new IOException("/Encrypt/OE entry is missing");
            }
            byte[] bArr6 = new byte[8];
            System.arraycopy(bArr2, 40, bArr6, 0, 8);
            bArrH = i11 == 5 ? H(bArr, bArr6, bArr3) : E(bArr, bArr6, bArr3);
        } else {
            if (bArr5 == null) {
                throw new IOException("/Encrypt/UE entry is missing");
            }
            byte[] bArr7 = new byte[8];
            System.arraycopy(bArr3, 40, bArr7, 0, 8);
            bArrH = i11 == 5 ? H(bArr, bArr7, null) : E(bArr, bArr7, null);
            bArr4 = bArr5;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(2, new SecretKeySpec(bArrH, "AES"), new IvParameterSpec(new byte[16]));
            return cipher.doFinal(bArr4);
        } catch (GeneralSecurityException e11) {
            Q();
            throw new IOException(e11);
        }
    }

    private byte[] E(byte[] bArr, byte[] bArr2, byte[] bArr3) throws IOException {
        if (bArr3 == null) {
            bArr3 = new byte[0];
        } else {
            if (bArr3.length < 48) {
                throw new IOException("Bad U length");
            }
            if (bArr3.length > 48) {
                byte[] bArr4 = new byte[48];
                System.arraycopy(bArr3, 0, bArr4, 0, 48);
                bArr3 = bArr4;
            }
        }
        byte[] bArrR = R(bArr);
        return F(J(bArrR, bArr2, bArr3), bArrR, bArr3);
    }

    private static byte[] F(byte[] bArr, byte[] bArr2, byte[] bArr3) throws IOException {
        try {
            byte[] bArrDigest = a.c().digest(bArr);
            byte[] bArr4 = null;
            int i11 = 0;
            while (true) {
                if (i11 >= 64 && (bArr4[bArr4.length - 1] & 255) <= i11 - 32) {
                    break;
                }
                byte[] bArr5 = (bArr3 == null || bArr3.length < 48) ? new byte[(bArr2.length + bArrDigest.length) * 64] : new byte[(bArr2.length + bArrDigest.length + 48) * 64];
                int length = 0;
                for (int i12 = 0; i12 < 64; i12++) {
                    System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
                    int length2 = length + bArr2.length;
                    System.arraycopy(bArrDigest, 0, bArr5, length2, bArrDigest.length);
                    length = length2 + bArrDigest.length;
                    if (bArr3 != null && bArr3.length >= 48) {
                        System.arraycopy(bArr3, 0, bArr5, length, 48);
                        length += 48;
                    }
                }
                byte[] bArr6 = new byte[16];
                byte[] bArr7 = new byte[16];
                System.arraycopy(bArrDigest, 0, bArr6, 0, 16);
                System.arraycopy(bArrDigest, 16, bArr7, 0, 16);
                Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                cipher.init(1, new SecretKeySpec(bArr6, "AES"), new IvParameterSpec(bArr7));
                byte[] bArrDoFinal = cipher.doFinal(bArr5);
                byte[] bArr8 = new byte[16];
                System.arraycopy(bArrDoFinal, 0, bArr8, 0, 16);
                i11++;
                bArr4 = bArrDoFinal;
                bArrDigest = MessageDigest.getInstance(f21783o[new BigInteger(1, bArr8).mod(new BigInteger("3")).intValue()]).digest(bArrDoFinal);
            }
            if (bArrDigest.length <= 32) {
                return bArrDigest;
            }
            byte[] bArr9 = new byte[32];
            System.arraycopy(bArrDigest, 0, bArr9, 0, 32);
            return bArr9;
        } catch (GeneralSecurityException e11) {
            Q();
            throw new IOException(e11);
        }
    }

    private byte[] G(byte[] bArr, int i11, int i12) {
        MessageDigest messageDigestA = a.a();
        byte[] bArrDigest = messageDigestA.digest(S(bArr));
        if (i11 == 3 || i11 == 4) {
            for (int i13 = 0; i13 < 50; i13++) {
                messageDigestA.update(bArrDigest, 0, i12);
                bArrDigest = messageDigestA.digest();
            }
        }
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArrDigest, 0, bArr2, 0, i12);
        return bArr2;
    }

    private static byte[] H(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        MessageDigest messageDigestC = a.c();
        messageDigestC.update(bArr);
        messageDigestC.update(bArr2);
        return bArr3 == null ? messageDigestC.digest() : messageDigestC.digest(bArr3);
    }

    private static byte[] J(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr4, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, bArr.length + bArr2.length, bArr3.length);
        return bArr4;
    }

    private byte[] K(g20.a aVar) {
        return (aVar == null || aVar.size() < 1) ? new byte[0] : ((o) aVar.R1(0)).r0();
    }

    private boolean O(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12, int i13, boolean z11) throws IOException {
        byte[] bArrI = I(bArr, bArr3, i11, bArr4, i12, i13, z11);
        return i12 == 2 ? Arrays.equals(bArr2, bArrI) : Arrays.equals(Arrays.copyOf(bArr2, 16), Arrays.copyOf(bArrI, 16));
    }

    private boolean P(byte[] bArr, byte[] bArr2, int i11) throws IOException {
        byte[] bArrR = R(bArr);
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[8];
        System.arraycopy(bArr2, 0, bArr3, 0, 32);
        System.arraycopy(bArr2, 32, bArr4, 0, 8);
        return Arrays.equals(i11 == 5 ? H(bArrR, bArr4, null) : E(bArrR, bArr4, null), bArr3);
    }

    private static void Q() {
        try {
            if (Cipher.getMaxAllowedKeyLength("AES") != Integer.MAX_VALUE) {
                Log.w("PdfBox-Android", "JCE unlimited strength jurisdiction policy files are not installed");
            }
        } catch (NoSuchAlgorithmException unused) {
        }
    }

    private static byte[] R(byte[] bArr) {
        if (bArr.length <= 127) {
            return bArr;
        }
        byte[] bArr2 = new byte[127];
        System.arraycopy(bArr, 0, bArr2, 0, 127);
        return bArr2;
    }

    private byte[] S(byte[] bArr) {
        byte[] bArr2 = f21782n;
        int length = bArr2.length;
        byte[] bArr3 = new byte[length];
        int iMin = Math.min(bArr.length, length);
        System.arraycopy(bArr, 0, bArr3, 0, iMin);
        System.arraycopy(bArr2, 0, bArr3, iMin, bArr2.length - iMin);
        return bArr3;
    }

    private void T(n20.d dVar, int i11, boolean z11) throws IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, new SecretKeySpec(n(), "AES"));
            byte[] bArrDoFinal = cipher.doFinal(dVar.i());
            if (bArrDoFinal[9] != 97 || bArrDoFinal[10] != 100 || bArrDoFinal[11] != 98) {
                Log.w("PdfBox-Android", "Verification of permissions failed (constant)");
            }
            int i12 = (bArrDoFinal[0] & 255) | ((bArrDoFinal[1] & 255) << 8) | ((bArrDoFinal[2] & 255) << 16) | ((bArrDoFinal[3] & 255) << 24);
            if (i12 != i11) {
                Log.w("PdfBox-Android", "Verification of permissions failed (" + String.format("%08X", Integer.valueOf(i12)) + " != " + String.format("%08X", Integer.valueOf(i11)) + ")");
            }
            if ((!z11 || bArrDoFinal[8] == 84) && (z11 || bArrDoFinal[8] == 70)) {
                return;
            }
            Log.w("PdfBox-Android", "Verification of permissions failed (EncryptMetadata)");
        } catch (GeneralSecurityException e11) {
            Q();
            throw new IOException(e11);
        }
    }

    public byte[] B(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11, byte[] bArr6, int i12, int i13, boolean z11, boolean z12) throws IOException {
        int i14 = i12;
        if (i14 == 6) {
            i14 = i12;
        } else if (i14 != 5) {
            return C(bArr, bArr2, i11, bArr6, z11, i13, i14);
        }
        return D(bArr, z12, bArr2, bArr3, bArr4, bArr5, i14);
    }

    public byte[] I(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13, boolean z11) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArrB = B(bArr, bArr2, null, null, null, i11, bArr3, i12, i13, z11, true);
        if (i12 == 2) {
            l(bArrB, f21782n, byteArrayOutputStream);
        } else if (i12 == 3 || i12 == 4) {
            MessageDigest messageDigestA = a.a();
            messageDigestA.update(f21782n);
            messageDigestA.update(bArr3);
            byteArrayOutputStream.write(messageDigestA.digest());
            int length = bArrB.length;
            byte[] bArr4 = new byte[length];
            for (int i14 = 0; i14 < 20; i14++) {
                System.arraycopy(bArrB, 0, bArr4, 0, length);
                for (int i15 = 0; i15 < length; i15++) {
                    bArr4[i15] = (byte) (bArr4[i15] ^ i14);
                }
                InputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.reset();
                k(bArr4, byteArrayInputStream, byteArrayOutputStream);
            }
            byte[] bArr5 = new byte[32];
            System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr5, 0, 16);
            System.arraycopy(f21782n, 0, bArr5, 16, 16);
            byteArrayOutputStream.reset();
            byteArrayOutputStream.write(bArr5);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] L(byte[] bArr, byte[] bArr2, int i11, int i12) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArrG = G(bArr, i11, i12);
        if (i11 == 2) {
            l(bArrG, bArr2, byteArrayOutputStream);
        } else if (i11 == 3 || i11 == 4) {
            int length = bArrG.length;
            byte[] bArr3 = new byte[length];
            byte[] byteArray = new byte[bArr2.length];
            System.arraycopy(bArr2, 0, byteArray, 0, bArr2.length);
            for (int i13 = 19; i13 >= 0; i13--) {
                System.arraycopy(bArrG, 0, bArr3, 0, bArrG.length);
                for (int i14 = 0; i14 < length; i14++) {
                    bArr3[i14] = (byte) (bArr3[i14] ^ ((byte) i13));
                }
                byteArrayOutputStream.reset();
                l(bArr3, byteArray, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public boolean M(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12, int i13, boolean z11) throws IOException {
        if (i12 != 6 && i12 != 5) {
            return N(L(bArr, bArr3, i12, i13), bArr2, bArr3, i11, bArr4, i12, i13, z11);
        }
        byte[] bArrR = R(bArr);
        byte[] bArr5 = new byte[32];
        byte[] bArr6 = new byte[8];
        if (bArr3.length < 40) {
            throw new IOException("Owner password is too short");
        }
        System.arraycopy(bArr3, 0, bArr5, 0, 32);
        System.arraycopy(bArr3, 32, bArr6, 0, 8);
        return Arrays.equals(i12 == 5 ? H(bArrR, bArr6, bArr2) : E(bArrR, bArr6, bArr2), bArr5);
    }

    public boolean N(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12, int i13, boolean z11) throws IOException {
        if (i12 == 2 || i12 == 3 || i12 == 4) {
            return O(bArr, bArr2, bArr3, i11, bArr4, i12, i13, z11);
        }
        if (i12 == 5 || i12 == 6) {
            return P(bArr, bArr2, i12);
        }
        throw new IOException("Unknown Encryption Revision " + i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0 A[PHI: r2
      0x00e0: PHI (r2v24 int) = (r2v7 int), (r2v8 int), (r2v13 int), (r2v7 int) binds: [B:19:0x0056, B:29:0x00a8, B:34:0x00c3, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tom_roush.pdfbox.pdmodel.encryption.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s(n20.d r17, g20.a r18, n20.b r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tom_roush.pdfbox.pdmodel.encryption.f.s(n20.d, g20.a, n20.b):void");
    }

    public f(j jVar) {
        y(jVar);
        x(jVar.a());
    }
}
