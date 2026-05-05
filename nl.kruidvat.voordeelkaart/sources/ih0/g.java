package ih0;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
class g implements ti0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f38470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f38472c;

    public g(e eVar, byte[] bArr, byte[] bArr2) {
        this.f38470a = eVar;
        this.f38471b = bArr;
        this.f38472c = bArr2;
    }

    public static g a(Object obj) throws Throwable {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            e eVarF = e.f(dataInputStream.readInt());
            byte[] bArr = new byte[eVarF.d()];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[eVarF.e() * eVarF.d()];
            dataInputStream.readFully(bArr2);
            return new g(eVarF, bArr, bArr2);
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
                g gVarA = a(dataInputStream3);
                dataInputStream3.close();
                return gVarA;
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
        g gVar = (g) obj;
        e eVar = this.f38470a;
        if (eVar == null ? gVar.f38470a != null : !eVar.equals(gVar.f38470a)) {
            return false;
        }
        if (Arrays.equals(this.f38471b, gVar.f38471b)) {
            return Arrays.equals(this.f38472c, gVar.f38472c);
        }
        return false;
    }

    @Override // ti0.c
    public byte[] getEncoded() throws IOException {
        return a.f().i(this.f38470a.g()).d(this.f38471b).d(this.f38472c).b();
    }

    public int hashCode() {
        e eVar = this.f38470a;
        return ((((eVar != null ? eVar.hashCode() : 0) * 31) + Arrays.hashCode(this.f38471b)) * 31) + Arrays.hashCode(this.f38472c);
    }
}
