package y6;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.p;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import r6.o;

/* JADX INFO: compiled from: ViewTimeCycle.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends o {

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class a extends f {
        a() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setAlpha(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    public static class b extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f90057l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f90058m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        SparseArray<float[]> f90059n = new SparseArray<>();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float[] f90060o;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f90057l = str.split(",")[1];
            this.f90058m = sparseArray;
        }

        @Override // r6.o
        public void b(int i11, float f11, float f12, int i12, float f13) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        @Override // r6.o
        public void e(int i11) {
            int size = this.f90058m.size();
            int iH = this.f90058m.valueAt(0).h();
            double[] dArr = new double[size];
            int i12 = iH + 2;
            this.f90060o = new float[i12];
            this.f64710g = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i12);
            for (int i13 = 0; i13 < size; i13++) {
                int iKeyAt = this.f90058m.keyAt(i13);
                androidx.constraintlayout.widget.a aVarValueAt = this.f90058m.valueAt(i13);
                float[] fArrValueAt = this.f90059n.valueAt(i13);
                dArr[i13] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.f(this.f90060o);
                int i14 = 0;
                while (true) {
                    if (i14 < this.f90060o.length) {
                        dArr2[i13][i14] = r8[i14];
                        i14++;
                    }
                }
                double[] dArr3 = dArr2[i13];
                dArr3[iH] = fArrValueAt[0];
                dArr3[iH + 1] = fArrValueAt[1];
            }
            this.f64704a = r6.b.a(i11, dArr, dArr2);
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            this.f64704a.e(f11, this.f90060o);
            float[] fArr = this.f90060o;
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            long j12 = j11 - this.f64712i;
            if (Float.isNaN(this.f64713j)) {
                float fA = dVar.a(view, this.f90057l, 0);
                this.f64713j = fA;
                if (Float.isNaN(fA)) {
                    this.f64713j = 0.0f;
                }
            }
            float f14 = (float) ((((double) this.f64713j) + ((j12 * 1.0E-9d) * ((double) f12))) % 1.0d);
            this.f64713j = f14;
            this.f64712i = j11;
            float fA2 = a(f14);
            this.f64711h = false;
            int i11 = 0;
            while (true) {
                float[] fArr2 = this.f64710g;
                if (i11 >= fArr2.length) {
                    break;
                }
                boolean z11 = this.f64711h;
                float f15 = this.f90060o[i11];
                this.f64711h = z11 | (((double) f15) != 0.0d);
                fArr2[i11] = (f15 * fA2) + f13;
                i11++;
            }
            y6.a.b(this.f90058m.valueAt(0), view, this.f64710g);
            if (f12 != 0.0f) {
                this.f64711h = true;
            }
            return this.f64711h;
        }

        public void j(int i11, androidx.constraintlayout.widget.a aVar, float f11, int i12, float f12) {
            this.f90058m.append(i11, aVar);
            this.f90059n.append(i11, new float[]{f11, f12});
            this.f64705b = Math.max(this.f64705b, i12);
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class c extends f {
        c() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setElevation(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    public static class d extends f {
        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            return this.f64711h;
        }

        public boolean j(View view, r6.d dVar, float f11, long j11, double d11, double d12) {
            view.setRotation(f(f11, j11, view, dVar) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class e extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f90061l = false;

        e() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            e eVar;
            Method method;
            if (view instanceof p) {
                eVar = this;
                ((p) view).setProgress(f(f11, j11, view, dVar));
            } else {
                eVar = this;
                if (eVar.f90061l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.f90061l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.f(f11, j11, view, dVar)));
                    } catch (IllegalAccessException e11) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e11);
                    } catch (InvocationTargetException e12) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e12);
                    }
                }
            }
            return eVar.f64711h;
        }
    }

    /* JADX INFO: renamed from: y6.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class C1319f extends f {
        C1319f() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setRotation(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class g extends f {
        g() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setRotationX(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class h extends f {
        h() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setRotationY(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class i extends f {
        i() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setScaleX(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class j extends f {
        j() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setScaleY(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class k extends f {
        k() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setTranslationX(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class l extends f {
        l() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setTranslationY(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class m extends f {
        m() {
        }

        @Override // y6.f
        public boolean i(View view, float f11, long j11, r6.d dVar) {
            view.setTranslationZ(f(f11, j11, view, dVar));
            return this.f64711h;
        }
    }

    public static f g(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    public static f h(String str, long j11) {
        f gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new C1319f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.c(j11);
        return gVar;
    }

    public float f(float f11, long j11, View view, r6.d dVar) {
        this.f64704a.e(f11, this.f64710g);
        float[] fArr = this.f64710g;
        float f12 = fArr[1];
        if (f12 == 0.0f) {
            this.f64711h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f64713j)) {
            float fA = dVar.a(view, this.f64709f, 0);
            this.f64713j = fA;
            if (Float.isNaN(fA)) {
                this.f64713j = 0.0f;
            }
        }
        float f13 = (float) ((((double) this.f64713j) + (((j11 - this.f64712i) * 1.0E-9d) * ((double) f12))) % 1.0d);
        this.f64713j = f13;
        dVar.b(view, this.f64709f, 0, f13);
        this.f64712i = j11;
        float f14 = this.f64710g[0];
        float fA2 = (a(this.f64713j) * f14) + this.f64710g[2];
        this.f64711h = (f14 == 0.0f && f12 == 0.0f) ? false : true;
        return fA2;
    }

    public abstract boolean i(View view, float f11, long j11, r6.d dVar);
}
