package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;

/* JADX INFO: compiled from: KeyPosition.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f5374h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f5375i = d.f5327f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f5376j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f5377k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f5378l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f5379m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f5380n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f5381o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f5382p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f5383q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5384r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f5385s = Float.NaN;

    /* JADX INFO: compiled from: KeyPosition.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static SparseIntArray f5386a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5386a = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.j.S5, 1);
            f5386a.append(androidx.constraintlayout.widget.j.Q5, 2);
            f5386a.append(androidx.constraintlayout.widget.j.Z5, 3);
            f5386a.append(androidx.constraintlayout.widget.j.O5, 4);
            f5386a.append(androidx.constraintlayout.widget.j.P5, 5);
            f5386a.append(androidx.constraintlayout.widget.j.W5, 6);
            f5386a.append(androidx.constraintlayout.widget.j.X5, 7);
            f5386a.append(androidx.constraintlayout.widget.j.R5, 9);
            f5386a.append(androidx.constraintlayout.widget.j.Y5, 8);
            f5386a.append(androidx.constraintlayout.widget.j.V5, 11);
            f5386a.append(androidx.constraintlayout.widget.j.U5, 12);
            f5386a.append(androidx.constraintlayout.widget.j.T5, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f5386a.get(index)) {
                    case 1:
                        if (p.O2) {
                            int resourceId = typedArray.getResourceId(index, hVar.f5329b);
                            hVar.f5329b = resourceId;
                            if (resourceId == -1) {
                                hVar.f5330c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            hVar.f5330c = typedArray.getString(index);
                        } else {
                            hVar.f5329b = typedArray.getResourceId(index, hVar.f5329b);
                        }
                        break;
                    case 2:
                        hVar.f5328a = typedArray.getInt(index, hVar.f5328a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            hVar.f5374h = typedArray.getString(index);
                        } else {
                            hVar.f5374h = r6.c.f64612c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        hVar.f5387g = typedArray.getInteger(index, hVar.f5387g);
                        break;
                    case 5:
                        hVar.f5376j = typedArray.getInt(index, hVar.f5376j);
                        break;
                    case 6:
                        hVar.f5379m = typedArray.getFloat(index, hVar.f5379m);
                        break;
                    case 7:
                        hVar.f5380n = typedArray.getFloat(index, hVar.f5380n);
                        break;
                    case 8:
                        float f11 = typedArray.getFloat(index, hVar.f5378l);
                        hVar.f5377k = f11;
                        hVar.f5378l = f11;
                        break;
                    case 9:
                        hVar.f5383q = typedArray.getInt(index, hVar.f5383q);
                        break;
                    case 10:
                        hVar.f5375i = typedArray.getInt(index, hVar.f5375i);
                        break;
                    case 11:
                        hVar.f5377k = typedArray.getFloat(index, hVar.f5377k);
                        break;
                    case 12:
                        hVar.f5378l = typedArray.getFloat(index, hVar.f5378l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5386a.get(index));
                        break;
                }
            }
            if (hVar.f5328a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public h() {
        this.f5331d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    /* JADX INFO: renamed from: b */
    public d clone() {
        return new h().c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public d c(d dVar) {
        super.c(dVar);
        h hVar = (h) dVar;
        this.f5374h = hVar.f5374h;
        this.f5375i = hVar.f5375i;
        this.f5376j = hVar.f5376j;
        this.f5377k = hVar.f5377k;
        this.f5378l = Float.NaN;
        this.f5379m = hVar.f5379m;
        this.f5380n = hVar.f5380n;
        this.f5381o = hVar.f5381o;
        this.f5382p = hVar.f5382p;
        this.f5384r = hVar.f5384r;
        this.f5385s = hVar.f5385s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.N5));
    }

    @Override // androidx.constraintlayout.motion.widget.d
    public void a(HashMap<String, y6.d> map) {
    }
}
