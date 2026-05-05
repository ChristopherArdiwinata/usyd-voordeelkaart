package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.b;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: DrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<S extends com.google.android.material.progressindicator.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    S f18061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Path f18062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Path f18063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final PathMeasure f18064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Matrix f18065e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: DrawingDelegate.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f18066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f18067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f18069d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f18070e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f18071f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f18072g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f18073h;

        protected a() {
        }
    }

    public j(S s11) {
        Path path = new Path();
        this.f18062b = path;
        this.f18063c = new Path();
        this.f18064d = new PathMeasure(path, false);
        this.f18061a = s11;
        this.f18065e = new Matrix();
    }

    abstract void a(@NonNull Canvas canvas, @NonNull Rect rect, float f11, boolean z11, boolean z12);

    abstract void b(@NonNull Canvas canvas, @NonNull Paint paint, int i11, int i12);

    abstract void c(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull a aVar, int i11);

    abstract void d(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, int i11, int i12, int i13);

    abstract int e();

    abstract int f();

    abstract void g();

    void h(@NonNull Canvas canvas, @NonNull Rect rect, float f11, boolean z11, boolean z12) {
        this.f18061a.h();
        a(canvas, rect, f11, z11, z12);
    }

    float i(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    /* JADX INFO: compiled from: DrawingDelegate.java */
    protected class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f18074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[] f18075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Matrix f18076c;

        public b() {
            this.f18074a = new float[2];
            this.f18075b = new float[]{1.0f, 0.0f};
            this.f18076c = new Matrix();
        }

        void a(float f11) {
            float[] fArr = this.f18075b;
            float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
            float[] fArr2 = this.f18074a;
            double d11 = f11;
            double d12 = fAtan2;
            fArr2[0] = (float) (((double) fArr2[0]) + (Math.cos(d12) * d11));
            float[] fArr3 = this.f18074a;
            fArr3[1] = (float) (((double) fArr3[1]) + (d11 * Math.sin(d12)));
        }

        void b(float f11) {
            float[] fArr = this.f18075b;
            float fAtan2 = (float) Math.atan2(fArr[1], fArr[0]);
            float[] fArr2 = this.f18074a;
            double d11 = f11;
            double d12 = fAtan2;
            fArr2[0] = (float) (((double) fArr2[0]) + (Math.cos(d12) * d11));
            float[] fArr3 = this.f18074a;
            fArr3[1] = (float) (((double) fArr3[1]) + (d11 * Math.sin(d12)));
        }

        public void c() {
            Arrays.fill(this.f18074a, 0.0f);
            Arrays.fill(this.f18075b, 0.0f);
            this.f18075b[0] = 1.0f;
            this.f18076c.reset();
        }

        public void d(float f11) {
            this.f18076c.reset();
            this.f18076c.setRotate(f11);
            this.f18076c.mapPoints(this.f18074a);
            this.f18076c.mapPoints(this.f18075b);
        }

        void e(float f11, float f12) {
            float[] fArr = this.f18074a;
            fArr[0] = fArr[0] * f11;
            fArr[1] = fArr[1] * f12;
            float[] fArr2 = this.f18075b;
            fArr2[0] = fArr2[0] * f11;
            fArr2[1] = fArr2[1] * f12;
        }

        void f(float f11, float f12) {
            float[] fArr = this.f18074a;
            fArr[0] = fArr[0] + f11;
            fArr[1] = fArr[1] + f12;
        }

        public b(j jVar, j<S>.b bVar) {
            this(bVar.f18074a, bVar.f18075b);
        }

        public b(float[] fArr, float[] fArr2) {
            float[] fArr3 = new float[2];
            this.f18074a = fArr3;
            this.f18075b = new float[2];
            System.arraycopy(fArr, 0, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, this.f18075b, 0, 2);
            this.f18076c = new Matrix();
        }
    }
}
