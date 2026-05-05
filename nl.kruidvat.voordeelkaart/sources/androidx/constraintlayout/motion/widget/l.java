package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.d;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import y6.d;

/* JADX INFO: compiled from: MotionConstrainedPoint.java */
/* JADX INFO: loaded from: classes.dex */
class l implements Comparable<l> {
    static String[] N = {"position", "x", "y", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "pathRotate"};
    private float B;
    private float C;
    private float D;
    private float E;
    private float F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5430c;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r6.c f5447y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5428a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5429b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    LinkedHashMap<String, androidx.constraintlayout.widget.a> f5431d = new LinkedHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f5432e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double[] f5433f = new double[18];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double[] f5434g = new double[18];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5435h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5436i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f5437j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f5438k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f5439l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5440m = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5441n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f5442o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f5443p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5444q = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5445r = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f5446x = 0.0f;
    private int A = 0;
    private float H = Float.NaN;
    private float L = Float.NaN;
    private int M = -1;

    l() {
    }

    private boolean h(float f11, float f12) {
        return (Float.isNaN(f11) || Float.isNaN(f12)) ? Float.isNaN(f11) != Float.isNaN(f12) : Math.abs(f11 - f12) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(HashMap<String, y6.d> map, int i11) {
        for (String str : map.keySet()) {
            y6.d dVar = map.get(str);
            if (dVar != null) {
                str.getClass();
                byte b11 = -1;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            b11 = 0;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            b11 = 1;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b11 = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b11 = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b11 = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b11 = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b11 = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b11 = 7;
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            b11 = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            b11 = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            b11 = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b11 = 11;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b11 = 12;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b11 = 13;
                        }
                        break;
                }
                switch (b11) {
                    case 0:
                        dVar.b(i11, Float.isNaN(this.f5439l) ? 0.0f : this.f5439l);
                        break;
                    case 1:
                        dVar.b(i11, Float.isNaN(this.f5428a) ? 0.0f : this.f5428a);
                        break;
                    case 2:
                        dVar.b(i11, Float.isNaN(this.f5444q) ? 0.0f : this.f5444q);
                        break;
                    case 3:
                        dVar.b(i11, Float.isNaN(this.f5445r) ? 0.0f : this.f5445r);
                        break;
                    case 4:
                        dVar.b(i11, Float.isNaN(this.f5446x) ? 0.0f : this.f5446x);
                        break;
                    case 5:
                        dVar.b(i11, Float.isNaN(this.L) ? 0.0f : this.L);
                        break;
                    case 6:
                        dVar.b(i11, Float.isNaN(this.f5440m) ? 1.0f : this.f5440m);
                        break;
                    case 7:
                        dVar.b(i11, Float.isNaN(this.f5441n) ? 1.0f : this.f5441n);
                        break;
                    case 8:
                        dVar.b(i11, Float.isNaN(this.f5442o) ? 0.0f : this.f5442o);
                        break;
                    case 9:
                        dVar.b(i11, Float.isNaN(this.f5443p) ? 0.0f : this.f5443p);
                        break;
                    case 10:
                        dVar.b(i11, Float.isNaN(this.f5438k) ? 0.0f : this.f5438k);
                        break;
                    case 11:
                        dVar.b(i11, Float.isNaN(this.f5437j) ? 0.0f : this.f5437j);
                        break;
                    case 12:
                        dVar.b(i11, Float.isNaN(this.H) ? 0.0f : this.H);
                        break;
                    case 13:
                        dVar.b(i11, Float.isNaN(this.f5435h) ? 1.0f : this.f5435h);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            if (this.f5431d.containsKey(str2)) {
                                androidx.constraintlayout.widget.a aVar = this.f5431d.get(str2);
                                if (dVar instanceof d.b) {
                                    ((d.b) dVar).h(i11, aVar);
                                } else {
                                    Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i11 + ", value" + aVar.e() + dVar);
                                }
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN spline " + str);
                        }
                        break;
                }
            }
        }
    }

    public void b(View view) {
        this.f5430c = view.getVisibility();
        this.f5435h = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f5436i = false;
        this.f5437j = view.getElevation();
        this.f5438k = view.getRotation();
        this.f5439l = view.getRotationX();
        this.f5428a = view.getRotationY();
        this.f5440m = view.getScaleX();
        this.f5441n = view.getScaleY();
        this.f5442o = view.getPivotX();
        this.f5443p = view.getPivotY();
        this.f5444q = view.getTranslationX();
        this.f5445r = view.getTranslationY();
        this.f5446x = view.getTranslationZ();
    }

    public void c(d.a aVar) {
        d.C0065d c0065d = aVar.f5827c;
        int i11 = c0065d.f5906c;
        this.f5429b = i11;
        int i12 = c0065d.f5905b;
        this.f5430c = i12;
        this.f5435h = (i12 == 0 || i11 != 0) ? c0065d.f5907d : 0.0f;
        d.e eVar = aVar.f5830f;
        this.f5436i = eVar.f5922m;
        this.f5437j = eVar.f5923n;
        this.f5438k = eVar.f5911b;
        this.f5439l = eVar.f5912c;
        this.f5428a = eVar.f5913d;
        this.f5440m = eVar.f5914e;
        this.f5441n = eVar.f5915f;
        this.f5442o = eVar.f5916g;
        this.f5443p = eVar.f5917h;
        this.f5444q = eVar.f5919j;
        this.f5445r = eVar.f5920k;
        this.f5446x = eVar.f5921l;
        this.f5447y = r6.c.c(aVar.f5828d.f5893d);
        d.c cVar = aVar.f5828d;
        this.H = cVar.f5898i;
        this.A = cVar.f5895f;
        this.M = cVar.f5891b;
        this.L = aVar.f5827c.f5908e;
        for (String str : aVar.f5831g.keySet()) {
            androidx.constraintlayout.widget.a aVar2 = aVar.f5831g.get(str);
            if (aVar2.g()) {
                this.f5431d.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        return Float.compare(this.B, lVar.B);
    }

    void i(l lVar, HashSet<String> hashSet) {
        if (h(this.f5435h, lVar.f5435h)) {
            hashSet.add("alpha");
        }
        if (h(this.f5437j, lVar.f5437j)) {
            hashSet.add("elevation");
        }
        int i11 = this.f5430c;
        int i12 = lVar.f5430c;
        if (i11 != i12 && this.f5429b == 0 && (i11 == 0 || i12 == 0)) {
            hashSet.add("alpha");
        }
        if (h(this.f5438k, lVar.f5438k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.H) || !Float.isNaN(lVar.H)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.L) || !Float.isNaN(lVar.L)) {
            hashSet.add("progress");
        }
        if (h(this.f5439l, lVar.f5439l)) {
            hashSet.add("rotationX");
        }
        if (h(this.f5428a, lVar.f5428a)) {
            hashSet.add("rotationY");
        }
        if (h(this.f5442o, lVar.f5442o)) {
            hashSet.add("transformPivotX");
        }
        if (h(this.f5443p, lVar.f5443p)) {
            hashSet.add("transformPivotY");
        }
        if (h(this.f5440m, lVar.f5440m)) {
            hashSet.add("scaleX");
        }
        if (h(this.f5441n, lVar.f5441n)) {
            hashSet.add("scaleY");
        }
        if (h(this.f5444q, lVar.f5444q)) {
            hashSet.add("translationX");
        }
        if (h(this.f5445r, lVar.f5445r)) {
            hashSet.add("translationY");
        }
        if (h(this.f5446x, lVar.f5446x)) {
            hashSet.add("translationZ");
        }
    }

    void j(float f11, float f12, float f13, float f14) {
        this.C = f11;
        this.D = f12;
        this.E = f13;
        this.F = f14;
    }

    public void k(Rect rect, View view, int i11, float f11) {
        j(rect.left, rect.top, rect.width(), rect.height());
        b(view);
        this.f5442o = Float.NaN;
        this.f5443p = Float.NaN;
        if (i11 == 1) {
            this.f5438k = f11 - 90.0f;
        } else {
            if (i11 != 2) {
                return;
            }
            this.f5438k = f11 + 90.0f;
        }
    }

    public void l(Rect rect, androidx.constraintlayout.widget.d dVar, int i11, int i12) {
        j(rect.left, rect.top, rect.width(), rect.height());
        c(dVar.y(i12));
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        return;
                    }
                }
            }
            float f11 = this.f5438k + 90.0f;
            this.f5438k = f11;
            if (f11 > 180.0f) {
                this.f5438k = f11 - 360.0f;
                return;
            }
            return;
        }
        this.f5438k -= 90.0f;
    }

    public void m(View view) {
        j(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
