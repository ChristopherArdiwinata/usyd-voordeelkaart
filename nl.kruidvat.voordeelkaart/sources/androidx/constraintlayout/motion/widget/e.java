package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import y6.d;

/* JADX INFO: compiled from: KeyAttributes.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f5333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5334h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5335i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f5336j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f5337k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f5338l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5339m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5340n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f5341o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f5342p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5343q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5344r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f5345s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5346t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5347u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5348v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f5349w = Float.NaN;

    /* JADX INFO: compiled from: KeyAttributes.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f5350a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5350a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.j.W4, 1);
            f5350a.append(androidx.constraintlayout.widget.j.f6019h5, 2);
            f5350a.append(androidx.constraintlayout.widget.j.f5975d5, 4);
            f5350a.append(androidx.constraintlayout.widget.j.f5986e5, 5);
            f5350a.append(androidx.constraintlayout.widget.j.f5997f5, 6);
            f5350a.append(androidx.constraintlayout.widget.j.X4, 19);
            f5350a.append(androidx.constraintlayout.widget.j.Y4, 20);
            f5350a.append(androidx.constraintlayout.widget.j.f5952b5, 7);
            f5350a.append(androidx.constraintlayout.widget.j.f6085n5, 8);
            f5350a.append(androidx.constraintlayout.widget.j.f6074m5, 9);
            f5350a.append(androidx.constraintlayout.widget.j.f6063l5, 10);
            f5350a.append(androidx.constraintlayout.widget.j.f6041j5, 12);
            f5350a.append(androidx.constraintlayout.widget.j.f6030i5, 13);
            f5350a.append(androidx.constraintlayout.widget.j.f5964c5, 14);
            f5350a.append(androidx.constraintlayout.widget.j.Z4, 15);
            f5350a.append(androidx.constraintlayout.widget.j.f5940a5, 16);
            f5350a.append(androidx.constraintlayout.widget.j.f6008g5, 17);
            f5350a.append(androidx.constraintlayout.widget.j.f6052k5, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f5350a.get(index)) {
                    case 1:
                        eVar.f5336j = typedArray.getFloat(index, eVar.f5336j);
                        break;
                    case 2:
                        eVar.f5337k = typedArray.getDimension(index, eVar.f5337k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5350a.get(index));
                        break;
                    case 4:
                        eVar.f5338l = typedArray.getFloat(index, eVar.f5338l);
                        break;
                    case 5:
                        eVar.f5339m = typedArray.getFloat(index, eVar.f5339m);
                        break;
                    case 6:
                        eVar.f5340n = typedArray.getFloat(index, eVar.f5340n);
                        break;
                    case 7:
                        eVar.f5344r = typedArray.getFloat(index, eVar.f5344r);
                        break;
                    case 8:
                        eVar.f5343q = typedArray.getFloat(index, eVar.f5343q);
                        break;
                    case 9:
                        eVar.f5333g = typedArray.getString(index);
                        break;
                    case 10:
                        if (p.O2) {
                            int resourceId = typedArray.getResourceId(index, eVar.f5329b);
                            eVar.f5329b = resourceId;
                            if (resourceId == -1) {
                                eVar.f5330c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            eVar.f5330c = typedArray.getString(index);
                        } else {
                            eVar.f5329b = typedArray.getResourceId(index, eVar.f5329b);
                        }
                        break;
                    case 12:
                        eVar.f5328a = typedArray.getInt(index, eVar.f5328a);
                        break;
                    case 13:
                        eVar.f5334h = typedArray.getInteger(index, eVar.f5334h);
                        break;
                    case 14:
                        eVar.f5345s = typedArray.getFloat(index, eVar.f5345s);
                        break;
                    case 15:
                        eVar.f5346t = typedArray.getDimension(index, eVar.f5346t);
                        break;
                    case 16:
                        eVar.f5347u = typedArray.getDimension(index, eVar.f5347u);
                        break;
                    case 17:
                        eVar.f5348v = typedArray.getDimension(index, eVar.f5348v);
                        break;
                    case 18:
                        eVar.f5349w = typedArray.getFloat(index, eVar.f5349w);
                        break;
                    case 19:
                        eVar.f5341o = typedArray.getDimension(index, eVar.f5341o);
                        break;
                    case 20:
                        eVar.f5342p = typedArray.getDimension(index, eVar.f5342p);
                        break;
                }
            }
        }
    }

    public e() {
        this.f5331d = 1;
        this.f5332e = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, y6.d> map) {
        for (String str : map.keySet()) {
            y6.d dVar = map.get(str);
            if (dVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f5339m)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5339m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f5340n)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5340n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f5346t)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5346t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f5347u)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5347u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f5348v)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5348v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f5349w)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5349w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f5344r)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5344r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f5345s)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5345s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f5339m)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5341o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f5340n)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5342p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f5338l)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5338l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f5337k)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5337k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f5343q)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5343q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f5336j)) {
                                break;
                            } else {
                                dVar.b(this.f5328a, this.f5336j);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = this.f5332e.get(str.substring(7));
                    if (aVar != null) {
                        ((d.b) dVar).h(this.f5328a, aVar);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new e().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        e eVar = (e) dVar;
        this.f5334h = eVar.f5334h;
        this.f5335i = eVar.f5335i;
        this.f5336j = eVar.f5336j;
        this.f5337k = eVar.f5337k;
        this.f5338l = eVar.f5338l;
        this.f5339m = eVar.f5339m;
        this.f5340n = eVar.f5340n;
        this.f5341o = eVar.f5341o;
        this.f5342p = eVar.f5342p;
        this.f5343q = eVar.f5343q;
        this.f5344r = eVar.f5344r;
        this.f5345s = eVar.f5345s;
        this.f5346t = eVar.f5346t;
        this.f5347u = eVar.f5347u;
        this.f5348v = eVar.f5348v;
        this.f5349w = eVar.f5349w;
        this.f5333g = eVar.f5333g;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f5336j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f5337k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f5338l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5339m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f5340n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f5341o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f5342p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f5346t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f5347u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f5348v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f5343q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5344r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f5345s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f5349w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.V4));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void g(HashMap<String, Integer> map) {
        if (this.f5334h == -1) {
            return;
        }
        if (!Float.isNaN(this.f5336j)) {
            map.put("alpha", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5337k)) {
            map.put("elevation", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5338l)) {
            map.put("rotation", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5339m)) {
            map.put("rotationX", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5340n)) {
            map.put("rotationY", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5341o)) {
            map.put("transformPivotX", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5342p)) {
            map.put("transformPivotY", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5346t)) {
            map.put("translationX", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5347u)) {
            map.put("translationY", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5348v)) {
            map.put("translationZ", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5343q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5344r)) {
            map.put("scaleX", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5345s)) {
            map.put("scaleY", Integer.valueOf(this.f5334h));
        }
        if (!Float.isNaN(this.f5349w)) {
            map.put("progress", Integer.valueOf(this.f5334h));
        }
        if (this.f5332e.size() > 0) {
            Iterator<String> it = this.f5332e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f5334h));
            }
        }
    }
}
