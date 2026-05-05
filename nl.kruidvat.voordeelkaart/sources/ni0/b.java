package ni0;

import org.bouncycastle.asn1.a0;
import wf0.f;
import wh0.d;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static byte[] a(hg0.a aVar, a0 a0Var) {
        if (!aVar.a()) {
            throw new IllegalArgumentException("public key found");
        }
        try {
            return b(wh0.b.a(aVar, a0Var));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(rf0.b bVar) {
        try {
            return bVar.g("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] c(hg0.a aVar) {
        if (aVar.a()) {
            throw new IllegalArgumentException("private key found");
        }
        try {
            return d(d.a(aVar));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] d(f fVar) {
        try {
            return fVar.g("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
