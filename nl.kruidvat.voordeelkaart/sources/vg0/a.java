package vg0;

import java.io.IOException;
import java.security.AlgorithmParameters;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(AlgorithmParameters algorithmParameters, org.bouncycastle.asn1.f fVar) throws IOException {
        try {
            algorithmParameters.init(fVar.d().getEncoded(), "ASN.1");
        } catch (Exception unused) {
            algorithmParameters.init(fVar.d().getEncoded());
        }
    }
}
