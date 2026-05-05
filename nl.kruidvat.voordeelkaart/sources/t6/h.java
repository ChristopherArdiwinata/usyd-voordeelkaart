package t6;

import java.util.HashMap;
import r6.p;
import w6.d;

/* JADX INFO: compiled from: WidgetFrame.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static float f71267v = Float.NaN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w6.e f71268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f71269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f71273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f71274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f71275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f71276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f71277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f71278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f71279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f71280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f71281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f71282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f71283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f71284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f71285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final HashMap<String, q6.a> f71286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f71287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    p f71288u;

    public h() {
        this.f71268a = null;
        this.f71269b = 0;
        this.f71270c = 0;
        this.f71271d = 0;
        this.f71272e = 0;
        this.f71273f = Float.NaN;
        this.f71274g = Float.NaN;
        this.f71275h = Float.NaN;
        this.f71276i = Float.NaN;
        this.f71277j = Float.NaN;
        this.f71278k = Float.NaN;
        this.f71279l = Float.NaN;
        this.f71280m = Float.NaN;
        this.f71281n = Float.NaN;
        this.f71282o = Float.NaN;
        this.f71283p = Float.NaN;
        this.f71284q = Float.NaN;
        this.f71285r = 0;
        this.f71286s = new HashMap<>();
        this.f71287t = null;
    }

    private static void a(StringBuilder sb2, String str, float f11) {
        if (Float.isNaN(f11)) {
            return;
        }
        sb2.append(str);
        sb2.append(": ");
        sb2.append(f11);
        sb2.append(",\n");
    }

    private static void b(StringBuilder sb2, String str, int i11) {
        sb2.append(str);
        sb2.append(": ");
        sb2.append(i11);
        sb2.append(",\n");
    }

    private void e(StringBuilder sb2, d.a aVar) {
        w6.d dVarQ = this.f71268a.q(aVar);
        if (dVarQ == null || dVarQ.f83071f == null) {
            return;
        }
        sb2.append("Anchor");
        sb2.append(aVar.name());
        sb2.append(": ['");
        String str = dVarQ.f83071f.h().f83103o;
        if (str == null) {
            str = "#PARENT";
        }
        sb2.append(str);
        sb2.append("', '");
        sb2.append(dVarQ.f83071f.k().name());
        sb2.append("', '");
        sb2.append(dVarQ.f83072g);
        sb2.append("'],\n");
    }

    public boolean c() {
        return Float.isNaN(this.f71275h) && Float.isNaN(this.f71276i) && Float.isNaN(this.f71277j) && Float.isNaN(this.f71278k) && Float.isNaN(this.f71279l) && Float.isNaN(this.f71280m) && Float.isNaN(this.f71281n) && Float.isNaN(this.f71282o) && Float.isNaN(this.f71283p);
    }

    public StringBuilder d(StringBuilder sb2, boolean z11) {
        sb2.append("{\n");
        b(sb2, "left", this.f71269b);
        b(sb2, "top", this.f71270c);
        b(sb2, "right", this.f71271d);
        b(sb2, "bottom", this.f71272e);
        a(sb2, "pivotX", this.f71273f);
        a(sb2, "pivotY", this.f71274g);
        a(sb2, "rotationX", this.f71275h);
        a(sb2, "rotationY", this.f71276i);
        a(sb2, "rotationZ", this.f71277j);
        a(sb2, "translationX", this.f71278k);
        a(sb2, "translationY", this.f71279l);
        a(sb2, "translationZ", this.f71280m);
        a(sb2, "scaleX", this.f71281n);
        a(sb2, "scaleY", this.f71282o);
        a(sb2, "alpha", this.f71283p);
        b(sb2, "visibility", this.f71285r);
        a(sb2, "interpolatedPos", this.f71284q);
        if (this.f71268a != null) {
            for (d.a aVar : d.a.values()) {
                e(sb2, aVar);
            }
        }
        if (z11) {
            a(sb2, "phone_orientation", f71267v);
        }
        if (z11) {
            a(sb2, "phone_orientation", f71267v);
        }
        if (this.f71286s.size() != 0) {
            sb2.append("custom : {\n");
            for (String str : this.f71286s.keySet()) {
                q6.a aVar2 = this.f71286s.get(str);
                sb2.append(str);
                sb2.append(": ");
                switch (aVar2.h()) {
                    case EDITION_LEGACY_VALUE:
                        sb2.append(aVar2.e());
                        sb2.append(",\n");
                        break;
                    case 901:
                    case 905:
                        sb2.append(aVar2.d());
                        sb2.append(",\n");
                        break;
                    case 902:
                        sb2.append("'");
                        sb2.append(q6.a.a(aVar2.e()));
                        sb2.append("',\n");
                        break;
                    case 903:
                        sb2.append("'");
                        sb2.append(aVar2.g());
                        sb2.append("',\n");
                        break;
                    case 904:
                        sb2.append("'");
                        sb2.append(aVar2.c());
                        sb2.append("',\n");
                        break;
                }
            }
            sb2.append("}\n");
        }
        sb2.append("}\n");
        return sb2;
    }

    public void f(String str, int i11, float f11) {
        if (this.f71286s.containsKey(str)) {
            this.f71286s.get(str).i(f11);
        } else {
            this.f71286s.put(str, new q6.a(str, i11, f11));
        }
    }

    public void g(String str, int i11, int i12) {
        if (this.f71286s.containsKey(str)) {
            this.f71286s.get(str).j(i12);
        } else {
            this.f71286s.put(str, new q6.a(str, i11, i12));
        }
    }

    void h(p pVar) {
        this.f71288u = pVar;
    }

    public h i() {
        w6.e eVar = this.f71268a;
        if (eVar != null) {
            this.f71269b = eVar.G();
            this.f71270c = this.f71268a.U();
            this.f71271d = this.f71268a.P();
            this.f71272e = this.f71268a.t();
            j(this.f71268a.f83101n);
        }
        return this;
    }

    public void j(h hVar) {
        if (hVar == null) {
            return;
        }
        this.f71273f = hVar.f71273f;
        this.f71274g = hVar.f71274g;
        this.f71275h = hVar.f71275h;
        this.f71276i = hVar.f71276i;
        this.f71277j = hVar.f71277j;
        this.f71278k = hVar.f71278k;
        this.f71279l = hVar.f71279l;
        this.f71280m = hVar.f71280m;
        this.f71281n = hVar.f71281n;
        this.f71282o = hVar.f71282o;
        this.f71283p = hVar.f71283p;
        this.f71285r = hVar.f71285r;
        h(hVar.f71288u);
        this.f71286s.clear();
        for (q6.a aVar : hVar.f71286s.values()) {
            this.f71286s.put(aVar.f(), aVar.b());
        }
    }

    public h(w6.e eVar) {
        this.f71268a = null;
        this.f71269b = 0;
        this.f71270c = 0;
        this.f71271d = 0;
        this.f71272e = 0;
        this.f71273f = Float.NaN;
        this.f71274g = Float.NaN;
        this.f71275h = Float.NaN;
        this.f71276i = Float.NaN;
        this.f71277j = Float.NaN;
        this.f71278k = Float.NaN;
        this.f71279l = Float.NaN;
        this.f71280m = Float.NaN;
        this.f71281n = Float.NaN;
        this.f71282o = Float.NaN;
        this.f71283p = Float.NaN;
        this.f71284q = Float.NaN;
        this.f71285r = 0;
        this.f71286s = new HashMap<>();
        this.f71287t = null;
        this.f71268a = eVar;
    }

    public h(h hVar) {
        this.f71268a = null;
        this.f71269b = 0;
        this.f71270c = 0;
        this.f71271d = 0;
        this.f71272e = 0;
        this.f71273f = Float.NaN;
        this.f71274g = Float.NaN;
        this.f71275h = Float.NaN;
        this.f71276i = Float.NaN;
        this.f71277j = Float.NaN;
        this.f71278k = Float.NaN;
        this.f71279l = Float.NaN;
        this.f71280m = Float.NaN;
        this.f71281n = Float.NaN;
        this.f71282o = Float.NaN;
        this.f71283p = Float.NaN;
        this.f71284q = Float.NaN;
        this.f71285r = 0;
        this.f71286s = new HashMap<>();
        this.f71287t = null;
        this.f71268a = hVar.f71268a;
        this.f71269b = hVar.f71269b;
        this.f71270c = hVar.f71270c;
        this.f71271d = hVar.f71271d;
        this.f71272e = hVar.f71272e;
        j(hVar);
    }
}
