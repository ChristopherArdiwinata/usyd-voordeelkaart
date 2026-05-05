package y6;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.p;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewOscillator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends r6.e {

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class a extends c {
        a() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setAlpha(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class b extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f90045h = new float[1];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected androidx.constraintlayout.widget.a f90046i;

        b() {
        }

        @Override // r6.e
        protected void b(Object obj) {
            this.f90046i = (androidx.constraintlayout.widget.a) obj;
        }

        @Override // y6.c
        public void i(View view, float f11) {
            this.f90045h[0] = a(f11);
            y6.a.b(this.f90046i, view, this.f90045h);
        }
    }

    /* JADX INFO: renamed from: y6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewOscillator.java */
    static class C1317c extends c {
        C1317c() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setElevation(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class e extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f90047h = false;

        e() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            Method method;
            if (view instanceof p) {
                ((p) view).setProgress(a(f11));
                return;
            }
            if (this.f90047h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f90047h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f11)));
                } catch (IllegalAccessException e11) {
                    Log.e("ViewOscillator", "unable to setProgress", e11);
                } catch (InvocationTargetException e12) {
                    Log.e("ViewOscillator", "unable to setProgress", e12);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class f extends c {
        f() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setRotation(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class g extends c {
        g() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setRotationX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class h extends c {
        h() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setRotationY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class i extends c {
        i() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setScaleX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class j extends c {
        j() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setScaleY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class k extends c {
        k() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setTranslationX(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class l extends c {
        l() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setTranslationY(a(f11));
        }
    }

    /* JADX INFO: compiled from: ViewOscillator.java */
    static class m extends c {
        m() {
        }

        @Override // y6.c
        public void i(View view, float f11) {
            view.setTranslationZ(a(f11));
        }
    }

    public static c h(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
            case "elevation":
                return new C1317c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void i(View view, float f11);

    /* JADX INFO: compiled from: ViewOscillator.java */
    public static class d extends c {
        public void j(View view, float f11, double d11, double d12) {
            view.setRotation(a(f11) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
        }

        @Override // y6.c
        public void i(View view, float f11) {
        }
    }
}
