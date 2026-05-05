package xt;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import ot.b;

/* JADX INFO: compiled from: AesEaxJce.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements jt.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b.EnumC0911b f88322e = b.EnumC0911b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f88323f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f88324g = new C1302b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f88325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f88326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretKeySpec f88327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88328d;

    /* JADX INFO: compiled from: AesEaxJce.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return i.f88358b.a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    /* JADX INFO: renamed from: xt.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesEaxJce.java */
    class C1302b extends ThreadLocal<Cipher> {
        C1302b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return i.f88358b.a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e11) {
                throw new IllegalStateException(e11);
            }
        }
    }

    public b(byte[] bArr, int i11) throws GeneralSecurityException {
        if (!f88322e.a()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i11 != 12 && i11 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f88328d = i11;
        r.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f88327c = secretKeySpec;
        Cipher cipher = f88323f.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrC = c(cipher.doFinal(new byte[16]));
        this.f88325a = bArrC;
        this.f88326b = c(bArrC);
    }

    private static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i11 = 0;
        while (i11 < 15) {
            int i12 = i11 + 1;
            bArr2[i11] = (byte) (((bArr[i11] << 1) ^ ((bArr[i12] & 255) >>> 7)) & 255);
            i11 = i12;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    private byte[] d(Cipher cipher, int i11, byte[] bArr, int i12, int i13) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i11;
        if (i13 == 0) {
            return cipher.doFinal(f(bArr2, this.f88325a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i14 = 0;
        while (i13 - i14 > 16) {
            for (int i15 = 0; i15 < 16; i15++) {
                bArrDoFinal[i15] = (byte) (bArrDoFinal[i15] ^ bArr[(i12 + i14) + i15]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i14 += 16;
        }
        return cipher.doFinal(f(bArrDoFinal, e(Arrays.copyOfRange(bArr, i14 + i12, i12 + i13))));
    }

    private byte[] e(byte[] bArr) {
        if (bArr.length == 16) {
            return f(bArr, this.f88325a);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f88326b, 16);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArrCopyOf[i11] = (byte) (bArrCopyOf[i11] ^ bArr[i11]);
        }
        bArrCopyOf[bArr.length] = (byte) (bArrCopyOf[bArr.length] ^ 128);
        return bArrCopyOf;
    }

    private static byte[] f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
        }
        return bArr3;
    }

    @Override // jt.a
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f88328d;
        if (length > 2147483631 - i11) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i11 + 16];
        byte[] bArrC = p.c(i11);
        System.arraycopy(bArrC, 0, bArr3, 0, this.f88328d);
        Cipher cipher = f88323f.get();
        cipher.init(1, this.f88327c);
        byte[] bArrD = d(cipher, 0, bArrC, 0, bArrC.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrD2 = d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = f88324g.get();
        cipher2.init(1, this.f88327c, new IvParameterSpec(bArrD));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f88328d);
        byte[] bArrD3 = d(cipher, 2, bArr3, this.f88328d, bArr.length);
        int length2 = bArr.length + this.f88328d;
        for (int i12 = 0; i12 < 16; i12++) {
            bArr3[length2 + i12] = (byte) ((bArrD2[i12] ^ bArrD[i12]) ^ bArrD3[i12]);
        }
        return bArr3;
    }

    @Override // jt.a
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = (bArr.length - this.f88328d) - 16;
        if (length < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = f88323f.get();
        cipher.init(1, this.f88327c);
        byte[] bArrD = d(cipher, 0, bArr, 0, this.f88328d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrD2 = d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrD3 = d(cipher, 2, bArr, this.f88328d, length);
        int length2 = bArr.length - 16;
        byte b11 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            b11 = (byte) (b11 | (((bArr[length2 + i11] ^ bArrD2[i11]) ^ bArrD[i11]) ^ bArrD3[i11]));
        }
        if (b11 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f88324g.get();
        cipher2.init(1, this.f88327c, new IvParameterSpec(bArrD));
        return cipher2.doFinal(bArr, this.f88328d, length);
    }
}
