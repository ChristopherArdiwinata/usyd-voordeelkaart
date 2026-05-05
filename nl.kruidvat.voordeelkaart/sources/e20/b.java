package e20;

import g20.d;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Operator.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<String, b> f24705d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f24707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f24708c;

    private b(String str) {
        this.f24706a = str;
        if (str.startsWith("/")) {
            throw new IllegalArgumentException("Operators are not allowed to start with / '" + str + "'");
        }
    }

    public static b c(String str) {
        if (str.equals("ID") || "BI".equals(str)) {
            return new b(str);
        }
        ConcurrentMap<String, b> concurrentMap = f24705d;
        b bVarPutIfAbsent = concurrentMap.get(str);
        return (bVarPutIfAbsent == null && (bVarPutIfAbsent = concurrentMap.putIfAbsent(str, new b(str))) == null) ? concurrentMap.get(str) : bVarPutIfAbsent;
    }

    public byte[] a() {
        return this.f24707b;
    }

    public String b() {
        return this.f24706a;
    }

    public void d(byte[] bArr) {
        this.f24707b = bArr;
    }

    public void e(d dVar) {
        this.f24708c = dVar;
    }

    public String toString() {
        return "PDFOperator{" + this.f24706a + "}";
    }
}
