package ih0;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
class m implements ti0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f38497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f38498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[][] f38499d;

    public m(int i11, g gVar, n nVar, byte[][] bArr) {
        this.f38496a = i11;
        this.f38497b = gVar;
        this.f38498c = nVar;
        this.f38499d = bArr;
    }

    public static m a(Object obj) throws Throwable {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i11 = dataInputStream.readInt();
            g gVarA = g.a(obj);
            n nVarE = n.e(dataInputStream.readInt());
            int iC = nVarE.c();
            byte[][] bArr = new byte[iC][];
            for (int i12 = 0; i12 < iC; i12++) {
                byte[] bArr2 = new byte[nVarE.d()];
                bArr[i12] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new m(i11, gVarA, nVarE, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(vi0.a.c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                m mVarA = a(dataInputStream3);
                dataInputStream3.close();
                return mVarA;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f38496a != mVar.f38496a) {
            return false;
        }
        g gVar = this.f38497b;
        if (gVar == null ? mVar.f38497b != null : !gVar.equals(mVar.f38497b)) {
            return false;
        }
        n nVar = this.f38498c;
        if (nVar == null ? mVar.f38498c == null : nVar.equals(mVar.f38498c)) {
            return Arrays.deepEquals(this.f38499d, mVar.f38499d);
        }
        return false;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        return a.f().i(this.f38496a).d(this.f38497b.getEncoded()).i(this.f38498c.f()).e(this.f38499d).b();
    }

    public int hashCode() {
        int i11 = this.f38496a * 31;
        g gVar = this.f38497b;
        int iHashCode = (i11 + (gVar != null ? gVar.hashCode() : 0)) * 31;
        n nVar = this.f38498c;
        return ((iHashCode + (nVar != null ? nVar.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.f38499d);
    }
}
