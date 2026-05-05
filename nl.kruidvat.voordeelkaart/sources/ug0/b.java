package ug0;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class b implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f76158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f76159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f76160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Map f76161e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f76162a;

    static {
        b bVar = new b("ML-KEM-512");
        f76158b = bVar;
        b bVar2 = new b("ML-KEM-768");
        f76159c = bVar2;
        b bVar3 = new b("ML-KEM-1024");
        f76160d = bVar3;
        HashMap map = new HashMap();
        f76161e = map;
        map.put("ml-kem-512", bVar);
        f76161e.put("ml-kem-768", bVar2);
        f76161e.put("ml-kem-1024", bVar3);
        f76161e.put("kyber512", bVar);
        f76161e.put("kyber768", bVar2);
        f76161e.put("kyber1024", bVar3);
    }

    private b(String str) {
        this.f76162a = str;
    }

    public static b a(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        b bVar = (b) f76161e.get(j.f(str));
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException("unknown parameter name: " + str);
    }

    public String b() {
        return this.f76162a;
    }
}
