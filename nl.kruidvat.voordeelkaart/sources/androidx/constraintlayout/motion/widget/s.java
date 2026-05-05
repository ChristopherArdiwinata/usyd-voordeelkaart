package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.p;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: TouchResponse.java */
/* JADX INFO: loaded from: classes.dex */
class s {
    private static final float[][] G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5656r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f5657s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p f5658t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5639a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5640b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5641c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5642d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5643e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5644f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f5645g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5646h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f5647i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f5648j = 0.5f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5649k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f5650l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5651m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5652n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5653o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f5654p = new float[2];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f5655q = new int[2];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5659u = 4.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5660v = 1.2f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5661w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f5662x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f5663y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f5664z = 10.0f;
    private float A = 10.0f;
    private float B = 1.0f;
    private float C = Float.NaN;
    private float D = Float.NaN;
    private int E = 0;
    private int F = 0;

    /* JADX INFO: compiled from: TouchResponse.java */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    s(Context context, p pVar, XmlPullParser xmlPullParser) {
        this.f5658t = pVar;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArray.getIndex(i11);
            if (index == androidx.constraintlayout.widget.j.R8) {
                this.f5642d = typedArray.getResourceId(index, this.f5642d);
            } else if (index == androidx.constraintlayout.widget.j.S8) {
                int i12 = typedArray.getInt(index, this.f5639a);
                this.f5639a = i12;
                float[] fArr = G[i12];
                this.f5646h = fArr[0];
                this.f5645g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.j.C8) {
                int i13 = typedArray.getInt(index, this.f5640b);
                this.f5640b = i13;
                float[][] fArr2 = H;
                if (i13 < fArr2.length) {
                    float[] fArr3 = fArr2[i13];
                    this.f5651m = fArr3[0];
                    this.f5652n = fArr3[1];
                } else {
                    this.f5652n = Float.NaN;
                    this.f5651m = Float.NaN;
                    this.f5650l = true;
                }
            } else if (index == androidx.constraintlayout.widget.j.H8) {
                this.f5659u = typedArray.getFloat(index, this.f5659u);
            } else if (index == androidx.constraintlayout.widget.j.G8) {
                this.f5660v = typedArray.getFloat(index, this.f5660v);
            } else if (index == androidx.constraintlayout.widget.j.I8) {
                this.f5661w = typedArray.getBoolean(index, this.f5661w);
            } else if (index == androidx.constraintlayout.widget.j.D8) {
                this.f5662x = typedArray.getFloat(index, this.f5662x);
            } else if (index == androidx.constraintlayout.widget.j.E8) {
                this.f5664z = typedArray.getFloat(index, this.f5664z);
            } else if (index == androidx.constraintlayout.widget.j.T8) {
                this.f5643e = typedArray.getResourceId(index, this.f5643e);
            } else if (index == androidx.constraintlayout.widget.j.K8) {
                this.f5641c = typedArray.getInt(index, this.f5641c);
            } else if (index == androidx.constraintlayout.widget.j.J8) {
                this.f5663y = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.j.F8) {
                this.f5644f = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.j.L8) {
                this.f5649k = typedArray.getResourceId(index, this.f5649k);
            } else if (index == androidx.constraintlayout.widget.j.N8) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.j.O8) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.j.P8) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == androidx.constraintlayout.widget.j.Q8) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == androidx.constraintlayout.widget.j.M8) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == androidx.constraintlayout.widget.j.B8) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.A8);
        b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    float a(float f11, float f12) {
        return (f11 * this.f5651m) + (f12 * this.f5652n);
    }

    public int d() {
        return this.F;
    }

    public int e() {
        return this.f5663y;
    }

    RectF f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i11 = this.f5644f;
        if (i11 == -1 || (viewFindViewById = viewGroup.findViewById(i11)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    float g() {
        return this.f5660v;
    }

    public float h() {
        return this.f5659u;
    }

    boolean i() {
        return this.f5661w;
    }

    float j(float f11, float f12) {
        this.f5658t.T(this.f5642d, this.f5658t.getProgress(), this.f5646h, this.f5645g, this.f5654p);
        float f13 = this.f5651m;
        if (f13 != 0.0f) {
            float[] fArr = this.f5654p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f11 * f13) / fArr[0];
        }
        float[] fArr2 = this.f5654p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f12 * this.f5652n) / fArr2[1];
    }

    public int k() {
        return this.E;
    }

    public float l() {
        return this.A;
    }

    public float m() {
        return this.B;
    }

    public float n() {
        return this.C;
    }

    public float o() {
        return this.D;
    }

    RectF p(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i11 = this.f5643e;
        if (i11 == -1 || (viewFindViewById = viewGroup.findViewById(i11)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int q() {
        return this.f5643e;
    }

    boolean r() {
        return this.f5653o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void s(MotionEvent motionEvent, p.g gVar, int i11, r rVar) {
        char c11;
        int i12;
        char c12;
        float f11;
        char c13;
        if (this.f5650l) {
            t(motionEvent, gVar, i11, rVar);
            return;
        }
        gVar.c(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f5656r = motionEvent.getRawX();
            this.f5657s = motionEvent.getRawY();
            this.f5653o = false;
            return;
        }
        if (action == 1) {
            this.f5653o = false;
            gVar.f(1000);
            float fE = gVar.e();
            float fD = gVar.d();
            float progress = this.f5658t.getProgress();
            int i13 = this.f5642d;
            if (i13 != -1) {
                this.f5658t.T(i13, progress, this.f5646h, this.f5645g, this.f5654p);
                c11 = 0;
            } else {
                float fMin = Math.min(this.f5658t.getWidth(), this.f5658t.getHeight());
                float[] fArr = this.f5654p;
                fArr[1] = this.f5652n * fMin;
                c11 = 0;
                fArr[0] = fMin * this.f5651m;
            }
            float f12 = this.f5651m;
            float[] fArr2 = this.f5654p;
            float fAbs = f12 != 0.0f ? fE / fArr2[c11] : fD / fArr2[1];
            float f13 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f13 == 0.0f || f13 == 1.0f || (i12 = this.f5641c) == 3) {
                if (0.0f >= f13 || 1.0f <= f13) {
                    this.f5658t.setState(p.k.FINISHED);
                    return;
                }
                return;
            }
            float f14 = ((double) f13) < 0.5d ? 0.0f : 1.0f;
            if (i12 == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f14 = 1.0f;
            }
            if (this.f5641c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f14 = 0.0f;
            }
            this.f5658t.g0(this.f5641c, f14, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f5658t.setState(p.k.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f5657s;
        float rawX = motionEvent.getRawX() - this.f5656r;
        if (Math.abs((this.f5651m * rawX) + (this.f5652n * rawY)) > this.f5664z || this.f5653o) {
            float progress2 = this.f5658t.getProgress();
            if (!this.f5653o) {
                this.f5653o = true;
                this.f5658t.setProgress(progress2);
            }
            int i14 = this.f5642d;
            if (i14 != -1) {
                c12 = 1;
                c13 = 0;
                f11 = progress2;
                this.f5658t.T(i14, f11, this.f5646h, this.f5645g, this.f5654p);
            } else {
                c12 = 1;
                f11 = progress2;
                c13 = 0;
                float fMin2 = Math.min(this.f5658t.getWidth(), this.f5658t.getHeight());
                float[] fArr3 = this.f5654p;
                fArr3[1] = this.f5652n * fMin2;
                fArr3[0] = fMin2 * this.f5651m;
            }
            float f15 = this.f5651m;
            float[] fArr4 = this.f5654p;
            if (Math.abs(((f15 * fArr4[c13]) + (this.f5652n * fArr4[c12])) * this.f5662x) < 0.01d) {
                float[] fArr5 = this.f5654p;
                fArr5[c13] = 0.01f;
                fArr5[c12] = 0.01f;
            }
            float fMax = Math.max(Math.min(f11 + (this.f5651m != 0.0f ? rawX / this.f5654p[c13] : rawY / this.f5654p[c12]), 1.0f), 0.0f);
            if (this.f5641c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f5641c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f5658t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f5658t.M(progress3 == 0.0f ? c12 : c13);
                }
                this.f5658t.setProgress(fMax);
                gVar.f(1000);
                this.f5658t.f5485d = this.f5651m != 0.0f ? gVar.e() / this.f5654p[c13] : gVar.d() / this.f5654p[c12];
            } else {
                this.f5658t.f5485d = 0.0f;
            }
            this.f5656r = motionEvent.getRawX();
            this.f5657s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void t(android.view.MotionEvent r24, androidx.constraintlayout.motion.widget.p.g r25, int r26, androidx.constraintlayout.motion.widget.r r27) {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.t(android.view.MotionEvent, androidx.constraintlayout.motion.widget.p$g, int, androidx.constraintlayout.motion.widget.r):void");
    }

    public String toString() {
        if (Float.isNaN(this.f5651m)) {
            return "rotation";
        }
        return this.f5651m + " , " + this.f5652n;
    }

    void u(float f11, float f12) {
        float progress = this.f5658t.getProgress();
        if (!this.f5653o) {
            this.f5653o = true;
            this.f5658t.setProgress(progress);
        }
        this.f5658t.T(this.f5642d, progress, this.f5646h, this.f5645g, this.f5654p);
        float f13 = this.f5651m;
        float[] fArr = this.f5654p;
        if (Math.abs((f13 * fArr[0]) + (this.f5652n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f5654p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f14 = this.f5651m;
        float fMax = Math.max(Math.min(progress + (f14 != 0.0f ? (f11 * f14) / this.f5654p[0] : (f12 * this.f5652n) / this.f5654p[1]), 1.0f), 0.0f);
        if (fMax != this.f5658t.getProgress()) {
            this.f5658t.setProgress(fMax);
        }
    }

    void v(float f11, float f12) {
        int i11;
        this.f5653o = false;
        float progress = this.f5658t.getProgress();
        this.f5658t.T(this.f5642d, progress, this.f5646h, this.f5645g, this.f5654p);
        float f13 = this.f5651m;
        float[] fArr = this.f5654p;
        float f14 = f13 != 0.0f ? (f11 * f13) / fArr[0] : (f12 * this.f5652n) / fArr[1];
        if (!Float.isNaN(f14)) {
            progress += f14 / 3.0f;
        }
        if (progress == 0.0f || progress == 1.0f || (i11 = this.f5641c) == 3) {
            return;
        }
        this.f5658t.g0(i11, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f14);
    }

    void w(float f11, float f12) {
        this.f5656r = f11;
        this.f5657s = f12;
    }

    public void x(boolean z11) {
        if (z11) {
            float[][] fArr = H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = G[this.f5639a];
        this.f5646h = fArr5[0];
        this.f5645g = fArr5[1];
        int i11 = this.f5640b;
        float[][] fArr6 = H;
        if (i11 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i11];
        this.f5651m = fArr7[0];
        this.f5652n = fArr7[1];
    }

    void y(float f11, float f12) {
        this.f5656r = f11;
        this.f5657s = f12;
        this.f5653o = false;
    }

    void z() {
        View viewFindViewById;
        int i11 = this.f5642d;
        if (i11 != -1) {
            viewFindViewById = this.f5658t.findViewById(i11);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + androidx.constraintlayout.motion.widget.a.c(this.f5658t.getContext(), this.f5642d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }

    /* JADX INFO: compiled from: TouchResponse.java */
    class b implements NestedScrollView.e {
        b() {
        }

        @Override // androidx.core.widget.NestedScrollView.e
        public void a(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        }
    }
}
