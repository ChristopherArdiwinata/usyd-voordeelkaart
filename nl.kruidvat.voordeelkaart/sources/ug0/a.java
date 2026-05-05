package ug0;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class a implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f76155c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f76156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f76157b;

    static {
        HashMap map = new HashMap();
        f76155c = map;
        map.put(of0.a.f58012h, "E-A");
        f76155c.put(of0.a.f58013i, "E-B");
        f76155c.put(of0.a.f58014j, "E-C");
        f76155c.put(of0.a.f58015k, "E-D");
        f76155c.put(ng0.a.f52724w, "Param-Z");
    }

    public a(String str) {
        this.f76156a = null;
        this.f76157b = null;
        this.f76157b = fg0.b.c(str);
    }

    private static String a(t tVar) {
        String str = (String) f76155c.get(tVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unknown OID: " + tVar);
    }

    public a(t tVar, byte[] bArr) {
        this(a(tVar));
        this.f76156a = ti0.a.f(bArr);
    }
}
