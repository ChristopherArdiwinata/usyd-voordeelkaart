package o20;

import android.graphics.PointF;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import t10.k;

/* JADX INFO: compiled from: PDCIDFontType0.java */
/* JADX INFO: loaded from: classes5.dex */
public class n extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t10.a f55604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final r10.b f55605k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<Integer, Float> f55606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f55607m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f55608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Float f55609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a30.c f55610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AffineTransform f55611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private z10.a f55612r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f55613x;

    /* JADX INFO: compiled from: PDCIDFontType0.java */
    private class b implements k.b {
        private b() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n(g20.d r7, o20.z r8) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o20.n.<init>(g20.d, o20.z):void");
    }

    private z10.a u() {
        if (m() != null) {
            l20.g gVarF = m().f();
            if (gVarF.d() != 0.0f || gVarF.e() != 0.0f || gVarF.f() != 0.0f || gVarF.g() != 0.0f) {
                return new z10.a(gVarF.d(), gVarF.e(), gVarF.f(), gVarF.g());
            }
        }
        t10.a aVar = this.f55604j;
        if (aVar != null) {
            return aVar.f();
        }
        try {
            return this.f55605k.f();
        } catch (IOException unused) {
            return new z10.a();
        }
    }

    private float v() {
        return 500.0f;
    }

    private String w(int i11) throws IOException {
        String strU = this.f55595a.u(i11);
        return strU == null ? ".notdef" : g0.a(strU.codePointAt(0));
    }

    @Override // o20.m
    public int a(int i11) {
        return this.f55595a.z().u(i11);
    }

    @Override // o20.m
    public int b(int i11) {
        int iA = a(i11);
        t10.a aVar = this.f55604j;
        return aVar != null ? aVar.c().c(iA) : iA;
    }

    @Override // o20.m
    public float c() {
        if (this.f55609o == null) {
            this.f55609o = Float.valueOf(v());
        }
        return this.f55609o.floatValue();
    }

    @Override // o20.t
    public final a30.c e() {
        List<Number> listE;
        if (this.f55610p == null) {
            t10.a aVar = this.f55604j;
            if (aVar != null) {
                listE = aVar.e();
            } else {
                try {
                    listE = this.f55605k.e();
                } catch (IOException unused) {
                    return new a30.c(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
                }
            }
            if (listE == null || listE.size() != 6) {
                this.f55610p = new a30.c(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
            } else {
                this.f55610p = new a30.c(listE.get(0).floatValue(), listE.get(1).floatValue(), listE.get(2).floatValue(), listE.get(3).floatValue(), listE.get(4).floatValue(), listE.get(5).floatValue());
            }
        }
        return this.f55610p;
    }

    @Override // o20.t
    public z10.a f() {
        if (this.f55612r == null) {
            this.f55612r = u();
        }
        return this.f55612r;
    }

    @Override // o20.t
    public float g(int i11) throws IOException {
        float fK;
        int iE;
        int iA = a(i11);
        if (this.f55604j == null) {
            if (this.f55607m) {
                r10.b bVar = this.f55605k;
                if (bVar instanceof t10.n) {
                    iE = ((t10.n) bVar).s(iA).e();
                }
            }
            fK = this.f55605k.k(w(i11));
            PointF pointF = new PointF(fK, 0.0f);
            this.f55611q.m(pointF, pointF);
            return pointF.x;
        }
        iE = x(iA).e();
        fK = iE;
        PointF pointF2 = new PointF(fK, 0.0f);
        this.f55611q.m(pointF2, pointF2);
        return pointF2.x;
    }

    @Override // o20.t
    public boolean h() {
        return this.f55607m;
    }

    public t10.v x(int i11) throws IOException {
        t10.a aVar = this.f55604j;
        if (aVar != null) {
            return aVar.s(i11);
        }
        r10.b bVar = this.f55605k;
        if (bVar instanceof t10.n) {
            return ((t10.n) bVar).s(i11);
        }
        return null;
    }
}
