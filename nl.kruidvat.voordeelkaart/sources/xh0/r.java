package xh0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<Integer, r> f87523e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f87524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f87525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87527d;

    static {
        HashMap map = new HashMap();
        Integer numC = ti0.e.c(1);
        org.bouncycastle.asn1.t tVar = qf0.a.f63120c;
        map.put(numC, new r(20, 2, tVar));
        map.put(ti0.e.c(2), new r(20, 4, tVar));
        map.put(ti0.e.c(3), new r(40, 2, tVar));
        map.put(ti0.e.c(4), new r(40, 4, tVar));
        map.put(ti0.e.c(5), new r(40, 8, tVar));
        map.put(ti0.e.c(6), new r(60, 3, tVar));
        map.put(ti0.e.c(7), new r(60, 6, tVar));
        map.put(ti0.e.c(8), new r(60, 12, tVar));
        Integer numC2 = ti0.e.c(9);
        org.bouncycastle.asn1.t tVar2 = qf0.a.f63124e;
        map.put(numC2, new r(20, 2, tVar2));
        map.put(ti0.e.c(10), new r(20, 4, tVar2));
        map.put(ti0.e.c(11), new r(40, 2, tVar2));
        map.put(ti0.e.c(12), new r(40, 4, tVar2));
        map.put(ti0.e.c(13), new r(40, 8, tVar2));
        map.put(ti0.e.c(14), new r(60, 3, tVar2));
        map.put(ti0.e.c(15), new r(60, 6, tVar2));
        map.put(ti0.e.c(16), new r(60, 12, tVar2));
        Integer numC3 = ti0.e.c(17);
        org.bouncycastle.asn1.t tVar3 = qf0.a.f63140m;
        map.put(numC3, new r(20, 2, tVar3));
        map.put(ti0.e.c(18), new r(20, 4, tVar3));
        map.put(ti0.e.c(19), new r(40, 2, tVar3));
        map.put(ti0.e.c(20), new r(40, 4, tVar3));
        map.put(ti0.e.c(21), new r(40, 8, tVar3));
        map.put(ti0.e.c(22), new r(60, 3, tVar3));
        map.put(ti0.e.c(23), new r(60, 6, tVar3));
        map.put(ti0.e.c(24), new r(60, 12, tVar3));
        Integer numC4 = ti0.e.c(25);
        org.bouncycastle.asn1.t tVar4 = qf0.a.f63142n;
        map.put(numC4, new r(20, 2, tVar4));
        map.put(ti0.e.c(26), new r(20, 4, tVar4));
        map.put(ti0.e.c(27), new r(40, 2, tVar4));
        map.put(ti0.e.c(28), new r(40, 4, tVar4));
        map.put(ti0.e.c(29), new r(40, 8, tVar4));
        map.put(ti0.e.c(30), new r(60, 3, tVar4));
        map.put(ti0.e.c(31), new r(60, 6, tVar4));
        map.put(ti0.e.c(32), new r(60, 12, tVar4));
        f87523e = Collections.unmodifiableMap(map);
    }

    public r(int i11, int i12, cg0.j jVar) {
        this(i11, i12, f.c(jVar.c()));
    }

    public static r i(int i11) {
        return f87523e.get(ti0.e.c(i11));
    }

    private static int j(int i11, int i12) throws IllegalArgumentException {
        if (i11 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i11 % i12 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i13 = i11 / i12;
        if (i13 != 1) {
            return i13;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public int a() {
        return this.f87526c;
    }

    public int b() {
        return this.f87527d;
    }

    protected int c() {
        return this.f87525b.d();
    }

    protected w d() {
        return this.f87524a;
    }

    protected String e() {
        return this.f87525b.f();
    }

    public int f() {
        return this.f87525b.h();
    }

    int g() {
        return this.f87525b.j();
    }

    protected x h() {
        return this.f87525b;
    }

    public r(int i11, int i12, org.bouncycastle.asn1.t tVar) {
        this.f87526c = i11;
        this.f87527d = i12;
        this.f87525b = new x(j(i11, i12), tVar);
        this.f87524a = d.c(e(), f(), g(), c(), a(), i12);
    }
}
