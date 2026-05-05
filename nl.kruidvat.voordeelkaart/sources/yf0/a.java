package yf0;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Primitive;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set f90768a = Collections.unmodifiableSet(new HashSet());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f90769b = Collections.unmodifiableList(new ArrayList());

    static ASN1Primitive a(byte[] bArr) throws IOException {
        ASN1Primitive aSN1PrimitiveP = ASN1Primitive.p(bArr);
        if (aSN1PrimitiveP != null) {
            return aSN1PrimitiveP;
        }
        throw new IOException("no content found");
    }
}
