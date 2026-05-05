package la;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d0 f47069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f47070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property<View, Rect> f47071c;

    /* JADX INFO: compiled from: ViewUtils.java */
    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(c0.b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f11) {
            c0.e(view, f11.floatValue());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f47069a = new h0();
        } else {
            f47069a = new g0();
        }
        f47070b = new a(Float.class, "translationAlpha");
        f47071c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f47069a.a(view);
    }

    static float b(View view) {
        return f47069a.b(view);
    }

    static void c(View view) {
        f47069a.c(view);
    }

    static void d(View view, int i11, int i12, int i13, int i14) {
        f47069a.d(view, i11, i12, i13, i14);
    }

    static void e(View view, float f11) {
        f47069a.e(view, f11);
    }

    static void f(View view, int i11) {
        f47069a.f(view, i11);
    }

    static void g(View view, Matrix matrix) {
        f47069a.g(view, matrix);
    }

    static void h(View view, Matrix matrix) {
        f47069a.h(view, matrix);
    }
}
