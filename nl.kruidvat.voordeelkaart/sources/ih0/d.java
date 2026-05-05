package ih0;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class d extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f38441c;

    public d(int i11, l lVar) {
        super(false);
        if (lVar == null) {
            throw new NullPointerException("lmsPublicKey");
        }
        this.f38440b = i11;
        this.f38441c = lVar;
    }

    public static d b(Object obj) throws Throwable {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj instanceof DataInputStream) {
            return new d(((DataInputStream) obj).readInt(), l.b(obj));
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return b(vi0.a.c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                d dVarB = b(dataInputStream2);
                dataInputStream2.close();
                return dVarB;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public int c() {
        return this.f38440b;
    }

    public l d() {
        return this.f38441c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f38440b != dVar.f38440b) {
            return false;
        }
        return this.f38441c.equals(dVar.f38441c);
    }

    @Override // ih0.j, ti0.c
    public byte[] getEncoded() throws IOException {
        return a.f().i(this.f38440b).d(this.f38441c.getEncoded()).b();
    }

    public int hashCode() {
        return (this.f38440b * 31) + this.f38441c.hashCode();
    }
}
