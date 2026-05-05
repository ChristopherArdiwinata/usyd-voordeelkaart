package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import y6.f;

/* JADX INFO: compiled from: KeyTimeCycle.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f5388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5389h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5390i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f5391j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f5392k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f5393l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5394m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5395n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f5396o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f5397p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5398q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5399r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f5400s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5401t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5402u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f5403v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f5404w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f5405x = 0.0f;

    /* JADX INFO: compiled from: KeyTimeCycle.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f5406a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5406a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.j.f5953b6, 1);
            f5406a.append(androidx.constraintlayout.widget.j.f6053k6, 2);
            f5406a.append(androidx.constraintlayout.widget.j.f6009g6, 4);
            f5406a.append(androidx.constraintlayout.widget.j.f6020h6, 5);
            f5406a.append(androidx.constraintlayout.widget.j.f6031i6, 6);
            f5406a.append(androidx.constraintlayout.widget.j.f5987e6, 7);
            f5406a.append(androidx.constraintlayout.widget.j.f6119q6, 8);
            f5406a.append(androidx.constraintlayout.widget.j.f6108p6, 9);
            f5406a.append(androidx.constraintlayout.widget.j.f6097o6, 10);
            f5406a.append(androidx.constraintlayout.widget.j.f6075m6, 12);
            f5406a.append(androidx.constraintlayout.widget.j.f6064l6, 13);
            f5406a.append(androidx.constraintlayout.widget.j.f5998f6, 14);
            f5406a.append(androidx.constraintlayout.widget.j.f5965c6, 15);
            f5406a.append(androidx.constraintlayout.widget.j.f5976d6, 16);
            f5406a.append(androidx.constraintlayout.widget.j.f6042j6, 17);
            f5406a.append(androidx.constraintlayout.widget.j.f6086n6, 18);
            f5406a.append(androidx.constraintlayout.widget.j.f6141s6, 20);
            f5406a.append(androidx.constraintlayout.widget.j.f6130r6, 21);
            f5406a.append(androidx.constraintlayout.widget.j.f6152t6, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f5406a.get(index)) {
                    case 1:
                        jVar.f5390i = typedArray.getFloat(index, jVar.f5390i);
                        break;
                    case 2:
                        jVar.f5391j = typedArray.getDimension(index, jVar.f5391j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5406a.get(index));
                        break;
                    case 4:
                        jVar.f5392k = typedArray.getFloat(index, jVar.f5392k);
                        break;
                    case 5:
                        jVar.f5393l = typedArray.getFloat(index, jVar.f5393l);
                        break;
                    case 6:
                        jVar.f5394m = typedArray.getFloat(index, jVar.f5394m);
                        break;
                    case 7:
                        jVar.f5396o = typedArray.getFloat(index, jVar.f5396o);
                        break;
                    case 8:
                        jVar.f5395n = typedArray.getFloat(index, jVar.f5395n);
                        break;
                    case 9:
                        jVar.f5388g = typedArray.getString(index);
                        break;
                    case 10:
                        if (p.O2) {
                            int resourceId = typedArray.getResourceId(index, jVar.f5329b);
                            jVar.f5329b = resourceId;
                            if (resourceId == -1) {
                                jVar.f5330c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jVar.f5330c = typedArray.getString(index);
                        } else {
                            jVar.f5329b = typedArray.getResourceId(index, jVar.f5329b);
                        }
                        break;
                    case 12:
                        jVar.f5328a = typedArray.getInt(index, jVar.f5328a);
                        break;
                    case 13:
                        jVar.f5389h = typedArray.getInteger(index, jVar.f5389h);
                        break;
                    case 14:
                        jVar.f5397p = typedArray.getFloat(index, jVar.f5397p);
                        break;
                    case 15:
                        jVar.f5398q = typedArray.getDimension(index, jVar.f5398q);
                        break;
                    case 16:
                        jVar.f5399r = typedArray.getDimension(index, jVar.f5399r);
                        break;
                    case 17:
                        jVar.f5400s = typedArray.getDimension(index, jVar.f5400s);
                        break;
                    case 18:
                        jVar.f5401t = typedArray.getFloat(index, jVar.f5401t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            jVar.f5403v = typedArray.getString(index);
                            jVar.f5402u = 7;
                        } else {
                            jVar.f5402u = typedArray.getInt(index, jVar.f5402u);
                        }
                        break;
                    case 20:
                        jVar.f5404w = typedArray.getFloat(index, jVar.f5404w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            jVar.f5405x = typedArray.getDimension(index, jVar.f5405x);
                        } else {
                            jVar.f5405x = typedArray.getFloat(index, jVar.f5405x);
                        }
                        break;
                }
            }
        }
    }

    public j() {
        this.f5331d = 3;
        this.f5332e = new HashMap<>();
    }

    public void Q(HashMap<String, y6.f> map) {
        for (String str : map.keySet()) {
            y6.f fVar = map.get(str);
            if (fVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f5393l)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5393l, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f5394m)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5394m, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f5398q)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5398q, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f5399r)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5399r, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f5400s)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5400s, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f5401t)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5401t, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f5396o)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5396o, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f5397p)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5397p, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f5392k)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5392k, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f5391j)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5391j, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f5395n)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5395n, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f5390i)) {
                                break;
                            } else {
                                fVar.b(this.f5328a, this.f5390i, this.f5404w, this.f5402u, this.f5405x);
                                break;
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f5332e.get(str.substring(7));
                    if (aVar != null) {
                        ((f.b) fVar).j(this.f5328a, aVar, this.f5404w, this.f5402u, this.f5405x);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, y6.d> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new j().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        j jVar = (j) dVar;
        this.f5388g = jVar.f5388g;
        this.f5389h = jVar.f5389h;
        this.f5402u = jVar.f5402u;
        this.f5404w = jVar.f5404w;
        this.f5405x = jVar.f5405x;
        this.f5401t = jVar.f5401t;
        this.f5390i = jVar.f5390i;
        this.f5391j = jVar.f5391j;
        this.f5392k = jVar.f5392k;
        this.f5395n = jVar.f5395n;
        this.f5393l = jVar.f5393l;
        this.f5394m = jVar.f5394m;
        this.f5396o = jVar.f5396o;
        this.f5397p = jVar.f5397p;
        this.f5398q = jVar.f5398q;
        this.f5399r = jVar.f5399r;
        this.f5400s = jVar.f5400s;
        this.f5403v = jVar.f5403v;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f5390i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f5391j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f5392k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5393l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f5394m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f5398q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f5399r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f5400s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f5395n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5396o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f5397p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f5401t)) {
            hashSet.add("progress");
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.f5941a6));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f5389h == -1) {
            return;
        }
        if (!Float.isNaN(this.f5390i)) {
            map.put("alpha", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5391j)) {
            map.put("elevation", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5392k)) {
            map.put("rotation", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5393l)) {
            map.put("rotationX", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5394m)) {
            map.put("rotationY", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5398q)) {
            map.put("translationX", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5399r)) {
            map.put("translationY", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5400s)) {
            map.put("translationZ", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5395n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5396o)) {
            map.put("scaleX", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5396o)) {
            map.put("scaleY", Integer.valueOf(this.f5389h));
        }
        if (!Float.isNaN(this.f5401t)) {
            map.put("progress", Integer.valueOf(this.f5389h));
        }
        if (this.f5332e.size() > 0) {
            Iterator<String> it = this.f5332e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f5389h));
            }
        }
    }
}
