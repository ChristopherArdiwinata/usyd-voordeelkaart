package ih0;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class l extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f38492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f38493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f38494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f38495e;

    public l(n nVar, e eVar, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f38492b = nVar;
        this.f38493c = eVar;
        this.f38494d = ti0.a.f(bArr2);
        this.f38495e = ti0.a.f(bArr);
    }

    public static l b(Object obj) throws Throwable {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            n nVarE = n.e(dataInputStream.readInt());
            e eVarF = e.f(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[nVarE.d()];
            dataInputStream.readFully(bArr2);
            return new l(nVarE, eVarF, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return b(vi0.a.c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                l lVarB = b(dataInputStream3);
                dataInputStream3.close();
                return lVarB;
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

    byte[] c() {
        return a.f().i(this.f38492b.f()).i(this.f38493c.g()).d(this.f38494d).d(this.f38495e).b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f38492b.equals(lVar.f38492b) && this.f38493c.equals(lVar.f38493c) && ti0.a.c(this.f38494d, lVar.f38494d)) {
            return ti0.a.c(this.f38495e, lVar.f38495e);
        }
        return false;
    }

    @Override // ih0.j, ti0.c
    public byte[] getEncoded() throws IOException {
        return c();
    }

    public int hashCode() {
        return (((((this.f38492b.hashCode() * 31) + this.f38493c.hashCode()) * 31) + ti0.a.r(this.f38494d)) * 31) + ti0.a.r(this.f38495e);
    }
}
