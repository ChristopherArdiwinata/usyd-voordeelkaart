package hm;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import f2.m1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<rm.e>> f35419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, d0> f35420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f35421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, om.c> f35422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<om.h> f35423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m1<om.d> f35424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f2.a0<rm.e> f35425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<rm.e> f35426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f35427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f35428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f35429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f35430n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35431o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35433q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f35434r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f35417a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f35418b = new HashSet<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f35432p = 0;

    public void a(String str) {
        vm.e.c(str);
        this.f35418b.add(str);
    }

    public Rect b() {
        return this.f35427k;
    }

    public m1<om.d> c() {
        return this.f35424h;
    }

    public float d() {
        return (long) ((e() / this.f35430n) * 1000.0f);
    }

    public float e() {
        return this.f35429m - this.f35428l;
    }

    public float f() {
        return this.f35429m;
    }

    public Map<String, om.c> g() {
        return this.f35422f;
    }

    public float h(float f11) {
        return vm.j.i(this.f35428l, this.f35429m, f11);
    }

    public float i() {
        return this.f35430n;
    }

    public Map<String, d0> j() {
        float fE = vm.m.e();
        if (fE != this.f35421e) {
            for (Map.Entry<String, d0> entry : this.f35420d.entrySet()) {
                this.f35420d.put(entry.getKey(), entry.getValue().a(this.f35421e / fE));
            }
        }
        this.f35421e = fE;
        return this.f35420d;
    }

    public List<rm.e> k() {
        return this.f35426j;
    }

    public om.h l(String str) {
        int size = this.f35423g.size();
        for (int i11 = 0; i11 < size; i11++) {
            om.h hVar = this.f35423g.get(i11);
            if (hVar.a(str)) {
                return hVar;
            }
        }
        return null;
    }

    public int m() {
        return this.f35432p;
    }

    public l0 n() {
        return this.f35417a;
    }

    public List<rm.e> o(String str) {
        return this.f35419c.get(str);
    }

    public float p() {
        return this.f35428l;
    }

    public boolean q() {
        return this.f35431o;
    }

    public boolean r() {
        return !this.f35420d.isEmpty();
    }

    public void s(int i11) {
        this.f35432p += i11;
    }

    public void t(Rect rect, float f11, float f12, float f13, List<rm.e> list, f2.a0<rm.e> a0Var, Map<String, List<rm.e>> map, Map<String, d0> map2, float f14, m1<om.d> m1Var, Map<String, om.c> map3, List<om.h> list2, int i11, int i12) {
        this.f35427k = rect;
        this.f35428l = f11;
        this.f35429m = f12;
        this.f35430n = f13;
        this.f35426j = list;
        this.f35425i = a0Var;
        this.f35419c = map;
        this.f35420d = map2;
        this.f35421e = f14;
        this.f35424h = m1Var;
        this.f35422f = map3;
        this.f35423g = list2;
        this.f35433q = i11;
        this.f35434r = i12;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<rm.e> it = this.f35426j.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().z("\t"));
        }
        return sb2.toString();
    }

    public rm.e u(long j11) {
        return this.f35425i.d(j11);
    }

    public void v(boolean z11) {
        this.f35431o = z11;
    }

    public void w(boolean z11) {
        this.f35417a.b(z11);
    }
}
