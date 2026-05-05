package y6;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.p;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewSpline.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends r6.j {

    /* JADX INFO: compiled from: ViewSpline.java */
    static class a extends d {
        a() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setAlpha(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    public static class b extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f90048f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f90049g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f90050h;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f90048f = str.split(",")[1];
            this.f90049g = sparseArray;
        }

        @Override // r6.j
        public void b(int i11, float f11) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // r6.j
        public void d(int i11) {
            int size = this.f90049g.size();
            int iH = this.f90049g.valueAt(0).h();
            double[] dArr = new double[size];
            this.f90050h = new float[iH];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iH);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f90049g.keyAt(i12);
                androidx.constraintlayout.widget.a aVarValueAt = this.f90049g.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.f(this.f90050h);
                int i13 = 0;
                while (true) {
                    if (i13 < this.f90050h.length) {
                        dArr2[i12][i13] = r6[i13];
                        i13++;
                    }
                }
            }
            this.f64670a = r6.b.a(i11, dArr, dArr2);
        }

        @Override // y6.d
        public void g(View view, float f11) {
            this.f64670a.e(f11, this.f90050h);
            y6.a.b(this.f90049g.valueAt(0), view, this.f90050h);
        }

        public void h(int i11, androidx.constraintlayout.widget.a aVar) {
            this.f90049g.append(i11, aVar);
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class c extends d {
        c() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setElevation(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class e extends d {
        e() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setPivotX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class f extends d {
        f() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setPivotY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class g extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f90051f = false;

        g() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            Method method;
            if (view instanceof p) {
                ((p) view).setProgress(a(f11));
                return;
            }
            if (this.f90051f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f90051f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f11)));
                } catch (IllegalAccessException e11) {
                    Log.e("ViewSpline", "unable to setProgress", e11);
                } catch (InvocationTargetException e12) {
                    Log.e("ViewSpline", "unable to setProgress", e12);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class h extends d {
        h() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setRotation(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class i extends d {
        i() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setRotationX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class j extends d {
        j() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setRotationY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class k extends d {
        k() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setScaleX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class l extends d {
        l() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setScaleY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class m extends d {
        m() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setTranslationX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class n extends d {
        n() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setTranslationY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class o extends d {
        o() {
        }

        @Override // y6.d
        public void g(View view, float f11) {
            view.setTranslationZ(a(f11));
        }
    }

    public static d e(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    public static d f(String str) {
        str.getClass();
        switch (str) {
        }
        return new a();
    }

    public abstract void g(View view, float f11);

    /* JADX INFO: renamed from: y6.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewSpline.java */
    public static class C1318d extends d {
        public void h(View view, float f11, double d11, double d12) {
            view.setRotation(a(f11) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
        }

        @Override // y6.d
        public void g(View view, float f11) {
        }
    }
}
