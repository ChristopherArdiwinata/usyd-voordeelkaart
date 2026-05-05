package xh0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<Integer, x> f87555i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f87556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final org.bouncycastle.asn1.t f87559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f87561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f87562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final m f87563h;

    static {
        HashMap map = new HashMap();
        Integer numC = ti0.e.c(1);
        org.bouncycastle.asn1.t tVar = qf0.a.f63120c;
        map.put(numC, new x(10, tVar));
        map.put(ti0.e.c(2), new x(16, tVar));
        map.put(ti0.e.c(3), new x(20, tVar));
        Integer numC2 = ti0.e.c(4);
        org.bouncycastle.asn1.t tVar2 = qf0.a.f63124e;
        map.put(numC2, new x(10, tVar2));
        map.put(ti0.e.c(5), new x(16, tVar2));
        map.put(ti0.e.c(6), new x(20, tVar2));
        Integer numC3 = ti0.e.c(7);
        org.bouncycastle.asn1.t tVar3 = qf0.a.f63140m;
        map.put(numC3, new x(10, tVar3));
        map.put(ti0.e.c(8), new x(16, tVar3));
        map.put(ti0.e.c(9), new x(20, tVar3));
        Integer numC4 = ti0.e.c(10);
        org.bouncycastle.asn1.t tVar4 = qf0.a.f63142n;
        map.put(numC4, new x(10, tVar4));
        map.put(ti0.e.c(11), new x(16, tVar4));
        map.put(ti0.e.c(12), new x(20, tVar4));
        f87555i = Collections.unmodifiableMap(map);
    }

    public x(int i11, cg0.j jVar) {
        this(i11, f.c(jVar.c()));
    }

    private int a() {
        int i11 = 2;
        while (true) {
            int i12 = this.f87557b;
            if (i11 > i12) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i12 - i11) % 2 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public static x k(int i11) {
        return f87555i.get(ti0.e.c(i11));
    }

    public int b() {
        return this.f87557b;
    }

    int c() {
        return this.f87558c;
    }

    int d() {
        return this.f87563h.a();
    }

    w e() {
        return this.f87556a;
    }

    String f() {
        return this.f87561f;
    }

    public org.bouncycastle.asn1.t g() {
        return this.f87559d;
    }

    public int h() {
        return this.f87562g;
    }

    k i() {
        return new k(this.f87563h);
    }

    int j() {
        return this.f87560e;
    }

    public x(int i11, org.bouncycastle.asn1.t tVar) {
        if (i11 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (tVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f87557b = i11;
        this.f87558c = a();
        String strB = f.b(tVar);
        this.f87561f = strB;
        this.f87559d = tVar;
        m mVar = new m(tVar);
        this.f87563h = mVar;
        int iC = mVar.c();
        this.f87562g = iC;
        int iD = mVar.d();
        this.f87560e = iD;
        this.f87556a = e.c(strB, iC, iD, mVar.a(), i11);
    }
}
