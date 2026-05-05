package xh0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class l implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, l> f87502c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87504b;

    static {
        HashMap map = new HashMap();
        map.put(b("SHA-256", 32, 16, 67), new l(16777217, "WOTSP_SHA2-256_W16"));
        map.put(b("SHA-512", 64, 16, 131), new l(33554434, "WOTSP_SHA2-512_W16"));
        map.put(b("SHAKE128", 32, 16, 67), new l(50331651, "WOTSP_SHAKE128_W16"));
        map.put(b("SHAKE256", 64, 16, 131), new l(67108868, "WOTSP_SHAKE256_W16"));
        f87502c = Collections.unmodifiableMap(map);
    }

    private l(int i11, String str) {
        this.f87503a = i11;
        this.f87504b = str;
    }

    private static String b(String str, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i11 + "-" + i12 + "-" + i13;
    }

    protected static l c(String str, int i11, int i12, int i13) {
        if (str != null) {
            return f87502c.get(b(str, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // xh0.w
    public int a() {
        return this.f87503a;
    }

    public String toString() {
        return this.f87504b;
    }
}
