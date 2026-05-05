package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: KeyCycle.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f5351g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5352h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5353i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f5354j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f5355k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f5356l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5357m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5358n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5359o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f5360p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5361q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5362r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f5363s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5364t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5365u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5366v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f5367w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f5368x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f5369y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f5370z = Float.NaN;

    /* JADX INFO: compiled from: KeyCycle.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f5371a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5371a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.j.C5, 1);
            f5371a.append(androidx.constraintlayout.widget.j.A5, 2);
            f5371a.append(androidx.constraintlayout.widget.j.D5, 3);
            f5371a.append(androidx.constraintlayout.widget.j.f6217z5, 4);
            f5371a.append(androidx.constraintlayout.widget.j.I5, 5);
            f5371a.append(androidx.constraintlayout.widget.j.G5, 6);
            f5371a.append(androidx.constraintlayout.widget.j.F5, 7);
            f5371a.append(androidx.constraintlayout.widget.j.J5, 8);
            f5371a.append(androidx.constraintlayout.widget.j.f6107p5, 9);
            f5371a.append(androidx.constraintlayout.widget.j.f6206y5, 10);
            f5371a.append(androidx.constraintlayout.widget.j.f6162u5, 11);
            f5371a.append(androidx.constraintlayout.widget.j.f6173v5, 12);
            f5371a.append(androidx.constraintlayout.widget.j.f6184w5, 13);
            f5371a.append(androidx.constraintlayout.widget.j.E5, 14);
            f5371a.append(androidx.constraintlayout.widget.j.f6140s5, 15);
            f5371a.append(androidx.constraintlayout.widget.j.f6151t5, 16);
            f5371a.append(androidx.constraintlayout.widget.j.f6118q5, 17);
            f5371a.append(androidx.constraintlayout.widget.j.f6129r5, 18);
            f5371a.append(androidx.constraintlayout.widget.j.f6195x5, 19);
            f5371a.append(androidx.constraintlayout.widget.j.B5, 20);
            f5371a.append(androidx.constraintlayout.widget.j.H5, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f5371a.get(index)) {
                    case 1:
                        if (p.O2) {
                            int resourceId = typedArray.getResourceId(index, fVar.f5329b);
                            fVar.f5329b = resourceId;
                            if (resourceId == -1) {
                                fVar.f5330c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            fVar.f5330c = typedArray.getString(index);
                        } else {
                            fVar.f5329b = typedArray.getResourceId(index, fVar.f5329b);
                        }
                        break;
                    case 2:
                        fVar.f5328a = typedArray.getInt(index, fVar.f5328a);
                        break;
                    case 3:
                        fVar.f5351g = typedArray.getString(index);
                        break;
                    case 4:
                        fVar.f5352h = typedArray.getInteger(index, fVar.f5352h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            fVar.f5354j = typedArray.getString(index);
                            fVar.f5353i = 7;
                        } else {
                            fVar.f5353i = typedArray.getInt(index, fVar.f5353i);
                        }
                        break;
                    case 6:
                        fVar.f5355k = typedArray.getFloat(index, fVar.f5355k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            fVar.f5356l = typedArray.getDimension(index, fVar.f5356l);
                        } else {
                            fVar.f5356l = typedArray.getFloat(index, fVar.f5356l);
                        }
                        break;
                    case 8:
                        fVar.f5359o = typedArray.getInt(index, fVar.f5359o);
                        break;
                    case 9:
                        fVar.f5360p = typedArray.getFloat(index, fVar.f5360p);
                        break;
                    case 10:
                        fVar.f5361q = typedArray.getDimension(index, fVar.f5361q);
                        break;
                    case 11:
                        fVar.f5362r = typedArray.getFloat(index, fVar.f5362r);
                        break;
                    case 12:
                        fVar.f5364t = typedArray.getFloat(index, fVar.f5364t);
                        break;
                    case 13:
                        fVar.f5365u = typedArray.getFloat(index, fVar.f5365u);
                        break;
                    case 14:
                        fVar.f5363s = typedArray.getFloat(index, fVar.f5363s);
                        break;
                    case 15:
                        fVar.f5366v = typedArray.getFloat(index, fVar.f5366v);
                        break;
                    case 16:
                        fVar.f5367w = typedArray.getFloat(index, fVar.f5367w);
                        break;
                    case 17:
                        fVar.f5368x = typedArray.getDimension(index, fVar.f5368x);
                        break;
                    case 18:
                        fVar.f5369y = typedArray.getDimension(index, fVar.f5369y);
                        break;
                    case 19:
                        fVar.f5370z = typedArray.getDimension(index, fVar.f5370z);
                        break;
                    case 20:
                        fVar.f5358n = typedArray.getFloat(index, fVar.f5358n);
                        break;
                    case 21:
                        fVar.f5357m = typedArray.getFloat(index, fVar.f5357m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5371a.get(index));
                        break;
                }
            }
        }
    }

    public f() {
        this.f5331d = 4;
        this.f5332e = new HashMap<>();
    }

    public void U(HashMap<String, y6.c> map) {
        y6.c cVar;
        y6.c cVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.f5332e.get(str.substring(7));
                if (aVar != null && aVar.d() == a.EnumC0063a.FLOAT_TYPE && (cVar = map.get(str)) != null) {
                    cVar.d(this.f5328a, this.f5353i, this.f5354j, this.f5359o, this.f5355k, this.f5356l, this.f5357m, aVar.e(), aVar);
                }
            } else {
                float fV = V(str);
                if (!Float.isNaN(fV) && (cVar2 = map.get(str)) != null) {
                    cVar2.c(this.f5328a, this.f5353i, this.f5354j, this.f5359o, this.f5355k, this.f5356l, this.f5357m, fV);
                }
            }
        }
    }

    public float V(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f5364t;
            case "rotationY":
                return this.f5365u;
            case "translationX":
                return this.f5368x;
            case "translationY":
                return this.f5369y;
            case "translationZ":
                return this.f5370z;
            case "progress":
                return this.f5358n;
            case "scaleX":
                return this.f5366v;
            case "scaleY":
                return this.f5367w;
            case "rotation":
                return this.f5362r;
            case "elevation":
                return this.f5361q;
            case "transitionPathRotate":
                return this.f5363s;
            case "alpha":
                return this.f5360p;
            case "waveOffset":
                return this.f5356l;
            case "wavePhase":
                return this.f5357m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, y6.d> map) {
        androidx.constraintlayout.motion.widget.a.g("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            y6.d dVar = map.get(str);
            if (dVar != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        dVar.b(this.f5328a, this.f5364t);
                        break;
                    case "rotationY":
                        dVar.b(this.f5328a, this.f5365u);
                        break;
                    case "translationX":
                        dVar.b(this.f5328a, this.f5368x);
                        break;
                    case "translationY":
                        dVar.b(this.f5328a, this.f5369y);
                        break;
                    case "translationZ":
                        dVar.b(this.f5328a, this.f5370z);
                        break;
                    case "progress":
                        dVar.b(this.f5328a, this.f5358n);
                        break;
                    case "scaleX":
                        dVar.b(this.f5328a, this.f5366v);
                        break;
                    case "scaleY":
                        dVar.b(this.f5328a, this.f5367w);
                        break;
                    case "rotation":
                        dVar.b(this.f5328a, this.f5362r);
                        break;
                    case "elevation":
                        dVar.b(this.f5328a, this.f5361q);
                        break;
                    case "transitionPathRotate":
                        dVar.b(this.f5328a, this.f5363s);
                        break;
                    case "alpha":
                        dVar.b(this.f5328a, this.f5360p);
                        break;
                    case "waveOffset":
                        dVar.b(this.f5328a, this.f5356l);
                        break;
                    case "wavePhase":
                        dVar.b(this.f5328a, this.f5357m);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        }
                        break;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new f().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        f fVar = (f) dVar;
        this.f5351g = fVar.f5351g;
        this.f5352h = fVar.f5352h;
        this.f5353i = fVar.f5353i;
        this.f5354j = fVar.f5354j;
        this.f5355k = fVar.f5355k;
        this.f5356l = fVar.f5356l;
        this.f5357m = fVar.f5357m;
        this.f5358n = fVar.f5358n;
        this.f5359o = fVar.f5359o;
        this.f5360p = fVar.f5360p;
        this.f5361q = fVar.f5361q;
        this.f5362r = fVar.f5362r;
        this.f5363s = fVar.f5363s;
        this.f5364t = fVar.f5364t;
        this.f5365u = fVar.f5365u;
        this.f5366v = fVar.f5366v;
        this.f5367w = fVar.f5367w;
        this.f5368x = fVar.f5368x;
        this.f5369y = fVar.f5369y;
        this.f5370z = fVar.f5370z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f5360p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f5361q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f5362r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5364t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f5365u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f5366v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f5367w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f5363s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5368x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f5369y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f5370z)) {
            hashSet.add("translationZ");
        }
        if (this.f5332e.size() > 0) {
            Iterator<String> it = this.f5332e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.f6096o5));
    }
}
