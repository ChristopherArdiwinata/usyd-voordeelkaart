package s10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FontMetrics.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {
    private boolean A;
    private float B;
    private float C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f66978a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f66980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f66981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f66982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f66983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z10.a f66984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f66985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f66986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f66987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f66988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f66989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f66990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f66991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f66992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f66993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f66994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f66995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f66996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f66997t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f66998u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f67000w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f67001x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f67002y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f67003z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f66979b = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List<String> f66999v = new ArrayList();
    private List<b> D = new ArrayList();
    private Map<String, b> E = new HashMap();
    private List<h> F = new ArrayList();
    private List<c> G = new ArrayList();
    private List<f> H = new ArrayList();
    private List<f> I = new ArrayList();
    private List<f> J = new ArrayList();

    public void A(float f11) {
        this.f66998u = f11;
    }

    public void B(String str) {
        this.f66987j = str;
    }

    public void C(int i11) {
        this.f66989l = i11;
    }

    public void D(String str) {
        this.f66982e = str;
    }

    public void E(boolean z11) {
        this.A = z11;
    }

    public void F(z10.a aVar) {
        this.f66984g = aVar;
    }

    public void G(String str) {
        this.f66980c = str;
    }

    public void H(String str) {
        this.f66985h = str;
    }

    public void I(String str) {
        this.f66981d = str;
    }

    public void J(boolean z11) {
        this.f66992o = z11;
    }

    public void K(boolean z11) {
        this.f66994q = z11;
    }

    public void L(float f11) {
        this.f67002y = f11;
    }

    public void M(int i11) {
        this.f66988k = i11;
    }

    public void N(String str) {
        this.f66986i = str;
    }

    public void O(float f11) {
        this.B = f11;
    }

    public void P(float f11) {
        this.C = f11;
    }

    public void Q(float f11) {
        this.f67000w = f11;
    }

    public void R(float f11) {
        this.f67001x = f11;
    }

    public void S(float[] fArr) {
        this.f66993p = fArr;
    }

    public void T(String str) {
        this.f66983f = str;
    }

    public void U(float f11) {
        this.f66996s = f11;
    }

    public void a(String str) {
        this.f66999v.add(str);
    }

    public void b(c cVar) {
        this.G.add(cVar);
    }

    public void c(f fVar) {
        this.H.add(fVar);
    }

    public void d(f fVar) {
        this.I.add(fVar);
    }

    public void e(f fVar) {
        this.J.add(fVar);
    }

    public void f(h hVar) {
        this.F.add(hVar);
    }

    public float g() {
        return this.f66997t;
    }

    public float h() {
        float fD = 0.0f;
        float f11 = 0.0f;
        for (b bVar : this.D) {
            if (bVar.d() > 0.0f) {
                fD += bVar.d();
                f11 += 1.0f;
            }
        }
        if (fD > 0.0f) {
            return fD / f11;
        }
        return 0.0f;
    }

    public float i() {
        return this.f66995r;
    }

    public List<b> j() {
        return Collections.unmodifiableList(this.D);
    }

    public String k() {
        return this.f66990m;
    }

    public float l(String str) {
        b bVar = this.E.get(str);
        if (bVar != null) {
            return bVar.d();
        }
        return 0.0f;
    }

    public float m() {
        return this.f66998u;
    }

    public String n() {
        return this.f66987j;
    }

    public String o() {
        return this.f66982e;
    }

    public z10.a p() {
        return this.f66984g;
    }

    public String q() {
        return this.f66980c;
    }

    public float r() {
        return this.f67002y;
    }

    public float s() {
        return this.f66996s;
    }

    public void t(float f11) {
        this.f66978a = f11;
    }

    public void u(float f11) {
        this.f66997t = f11;
    }

    public void v(float f11) {
        this.f66995r = f11;
    }

    public void w(List<b> list) {
        this.D = list;
        this.E = new HashMap(this.D.size());
        for (b bVar : list) {
            this.E.put(bVar.c(), bVar);
        }
    }

    public void x(float[] fArr) {
        this.f67003z = fArr;
    }

    public void y(String str) {
        this.f66990m = str;
    }

    public void z(int i11) {
        this.f66991n = i11;
    }
}
