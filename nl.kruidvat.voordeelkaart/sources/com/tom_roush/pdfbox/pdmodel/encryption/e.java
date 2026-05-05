package com.tom_roush.pdfbox.pdmodel.encryption;

import android.util.Log;
import g20.i;
import g20.n;
import g20.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: SecurityHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f21769l = {115, 65, 108, 84};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f21771b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SecureRandom f21774e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21776g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f21779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f21780k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected short f21770a = 40;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f21772c = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<g20.b> f21775f = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n20.e f21777h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n20.a f21778i = null;

    private byte[] a(long j11, long j12) {
        byte[] bArr = this.f21771b;
        int length = bArr.length;
        int i11 = length + 5;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[length] = (byte) (j11 & 255);
        bArr2[length + 1] = (byte) ((j11 >> 8) & 255);
        bArr2[length + 2] = (byte) ((j11 >> 16) & 255);
        bArr2[length + 3] = (byte) (j12 & 255);
        bArr2[length + 4] = (byte) ((j12 >> 8) & 255);
        MessageDigest messageDigestA = a.a();
        messageDigestA.update(bArr2);
        if (this.f21776g) {
            messageDigestA.update(f21769l);
        }
        byte[] bArrDigest = messageDigestA.digest();
        int iMin = Math.min(i11, 16);
        byte[] bArr3 = new byte[iMin];
        System.arraycopy(bArrDigest, 0, bArr3, 0, iMin);
        return bArr3;
    }

    private Cipher b(byte[] bArr, byte[] bArr2, boolean z11) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(z11 ? 2 : 1, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
        return cipher;
    }

    private void d(g20.a aVar, long j11, long j12) throws IOException {
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            c(aVar.X0(i11), j11, j12);
        }
    }

    private void e(g20.d dVar, long j11, long j12) throws IOException {
        long j13;
        long j14;
        if (dVar.f2(i.O2) != null) {
            return;
        }
        g20.b bVarU1 = dVar.U1(i.Oa);
        boolean z11 = i.E9.equals(bVarU1) || i.f31082s4.equals(bVarU1) || ((dVar.U1(i.f31133x3) instanceof o) && (dVar.U1(i.f31154z2) instanceof g20.a));
        for (Map.Entry<i, g20.b> entry : dVar.D0()) {
            if (!z11 || !i.f31133x3.equals(entry.getKey())) {
                g20.b value = entry.getValue();
                if ((value instanceof o) || (value instanceof g20.a) || (value instanceof g20.d)) {
                    j13 = j11;
                    j14 = j12;
                    c(value, j13, j14);
                } else {
                    j13 = j11;
                    j14 = j12;
                }
                j11 = j13;
                j12 = j14;
            }
        }
    }

    private void g(o oVar, long j11, long j12) {
        if (i.f30887a6.equals(this.f21780k)) {
            return;
        }
        InputStream byteArrayInputStream = new ByteArrayInputStream(oVar.r0());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            h(j11, j12, byteArrayInputStream, byteArrayOutputStream, true);
            oVar.P0(byteArrayOutputStream.toByteArray());
        } catch (IOException e11) {
            Log.e("PdfBox-Android", "Failed to decrypt COSString of length " + oVar.r0().length + " in object " + j11 + ": " + e11.getMessage());
        }
    }

    private void h(long j11, long j12, InputStream inputStream, OutputStream outputStream, boolean z11) throws IOException {
        if (this.f21776g && this.f21771b.length == 32) {
            i(inputStream, outputStream, z11);
        } else {
            byte[] bArrA = a(j11, j12);
            if (this.f21776g) {
                j(bArrA, inputStream, outputStream, z11);
            } else {
                k(bArrA, inputStream, outputStream);
            }
        }
        outputStream.flush();
    }

    private void i(InputStream inputStream, OutputStream outputStream, boolean z11) throws IOException {
        byte[] bArr = new byte[16];
        if (r(z11, bArr, inputStream, outputStream)) {
            try {
                CipherInputStream cipherInputStream = new CipherInputStream(inputStream, b(this.f21771b, bArr, z11));
                try {
                    i20.a.c(cipherInputStream, outputStream);
                } catch (IOException e11) {
                    if (!(e11.getCause() instanceof GeneralSecurityException)) {
                        throw e11;
                    }
                    Log.d("PdfBox-Android", "A GeneralSecurityException occurred when decrypting some stream data", e11);
                } finally {
                    cipherInputStream.close();
                }
            } catch (GeneralSecurityException e12) {
                throw new IOException(e12);
            }
        }
    }

    private void j(byte[] bArr, InputStream inputStream, OutputStream outputStream, boolean z11) throws IOException {
        byte[] bArr2 = new byte[16];
        if (!r(z11, bArr2, inputStream, outputStream)) {
            return;
        }
        try {
            Cipher cipherB = b(bArr, bArr2, z11);
            byte[] bArr3 = new byte[256];
            while (true) {
                int i11 = inputStream.read(bArr3);
                if (i11 == -1) {
                    outputStream.write(cipherB.doFinal());
                    return;
                } else {
                    byte[] bArrUpdate = cipherB.update(bArr3, 0, i11);
                    if (bArrUpdate != null) {
                        outputStream.write(bArrUpdate);
                    }
                }
            }
        } catch (GeneralSecurityException e11) {
            throw new IOException(e11);
        }
    }

    private SecureRandom p() {
        SecureRandom secureRandom = this.f21774e;
        return secureRandom != null ? secureRandom : new SecureRandom();
    }

    private boolean r(boolean z11, byte[] bArr, InputStream inputStream, OutputStream outputStream) throws IOException {
        if (!z11) {
            p().nextBytes(bArr);
            outputStream.write(bArr);
            return true;
        }
        int iD = (int) i20.a.d(inputStream, bArr);
        if (iD == 0) {
            return false;
        }
        if (iD == bArr.length) {
            return true;
        }
        throw new IOException("AES initialization vector not fully read: only " + iD + " bytes read instead of " + bArr.length);
    }

    protected void A(i iVar) {
        this.f21780k = iVar;
    }

    public void c(g20.b bVar, long j11, long j12) throws IOException {
        if (bVar instanceof o) {
            if (this.f21775f.contains(bVar)) {
                return;
            }
            this.f21775f.add(bVar);
            g((o) bVar, j11, j12);
            return;
        }
        if (bVar instanceof n) {
            if (this.f21775f.contains(bVar)) {
                return;
            }
            this.f21775f.add(bVar);
            f((n) bVar, j11, j12);
            return;
        }
        if (bVar instanceof g20.d) {
            e((g20.d) bVar, j11, j12);
        } else if (bVar instanceof g20.a) {
            d((g20.a) bVar, j11, j12);
        }
    }

    public void f(n nVar, long j11, long j12) throws IOException {
        if (i.f30887a6.equals(this.f21779j)) {
            return;
        }
        i iVarD1 = nVar.d1(i.Oa);
        if ((this.f21773d || !i.f31030n7.equals(iVarD1)) && !i.f31153yb.equals(iVarD1)) {
            if (i.f31030n7.equals(iVarD1)) {
                InputStream inputStreamL2 = nVar.L2();
                byte[] bArr = new byte[10];
                i20.a.d(inputStreamL2, bArr);
                inputStreamL2.close();
                if (Arrays.equals(bArr, "<?xpacket ".getBytes(a30.a.f570d))) {
                    Log.w("PdfBox-Android", "Metadata is not encrypted, but was expected to be");
                    Log.w("PdfBox-Android", "Read PDF specification about EncryptMetadata (default value: true)");
                    return;
                }
            }
            e(nVar, j11, j12);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(i20.a.e(nVar.L2()));
            OutputStream outputStreamM2 = nVar.M2();
            try {
                try {
                    h(j11, j12, byteArrayInputStream, outputStreamM2, true);
                    outputStreamM2.close();
                } catch (IOException e11) {
                    Log.e("PdfBox-Android", e11.getClass().getSimpleName() + " thrown when decrypting object " + j11 + " " + j12 + " obj");
                    throw e11;
                }
            } catch (Throwable th2) {
                outputStreamM2.close();
                throw th2;
            }
        }
    }

    protected void k(byte[] bArr, InputStream inputStream, OutputStream outputStream) throws IOException {
        this.f21772c.b(bArr);
        this.f21772c.e(inputStream, outputStream);
    }

    protected void l(byte[] bArr, byte[] bArr2, OutputStream outputStream) throws IOException {
        this.f21772c.b(bArr);
        this.f21772c.g(bArr2, outputStream);
    }

    public n20.a m() {
        return this.f21778i;
    }

    public byte[] n() {
        return this.f21771b;
    }

    public int o() {
        return this.f21770a;
    }

    public boolean q() {
        return this.f21773d;
    }

    public abstract void s(n20.d dVar, g20.a aVar, n20.b bVar) throws IOException;

    public void t(boolean z11) {
        this.f21776g = z11;
    }

    public void u(n20.a aVar) {
        this.f21778i = aVar;
    }

    protected void v(boolean z11) {
        this.f21773d = z11;
    }

    public void w(byte[] bArr) {
        this.f21771b = bArr;
    }

    public void x(int i11) {
        this.f21770a = (short) i11;
    }

    protected void y(n20.e eVar) {
        this.f21777h = eVar;
    }

    protected void z(i iVar) {
        this.f21779j = iVar;
    }
}
