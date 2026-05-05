package qs;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n[] f63683a = new n[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f63684b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f63685c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f63686d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f63687e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f63688f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n f63689g = new n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f63690h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f63691i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f63692j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f63693k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f63694l = true;

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f63695a = new m();
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface b {
        void a(n nVar, Matrix matrix, int i11);

        void b(n nVar, Matrix matrix, int i11);
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final l f63696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final Path f63697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final RectF f63698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f63699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f63700e;

        c(@NonNull l lVar, float f11, RectF rectF, b bVar, Path path) {
            this.f63699d = bVar;
            this.f63696a = lVar;
            this.f63700e = f11;
            this.f63698c = rectF;
            this.f63697b = path;
        }
    }

    public m() {
        for (int i11 = 0; i11 < 4; i11++) {
            this.f63683a[i11] = new n();
            this.f63684b[i11] = new Matrix();
            this.f63685c[i11] = new Matrix();
        }
    }

    private float a(int i11) {
        return ((i11 + 1) % 4) * 90;
    }

    private void b(@NonNull c cVar, int i11) {
        this.f63690h[0] = this.f63683a[i11].k();
        this.f63690h[1] = this.f63683a[i11].l();
        this.f63684b[i11].mapPoints(this.f63690h);
        if (i11 == 0) {
            Path path = cVar.f63697b;
            float[] fArr = this.f63690h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f63697b;
            float[] fArr2 = this.f63690h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f63683a[i11].d(this.f63684b[i11], cVar.f63697b);
        b bVar = cVar.f63699d;
        if (bVar != null) {
            bVar.a(this.f63683a[i11], this.f63684b[i11], i11);
        }
    }

    private void c(@NonNull c cVar, int i11) {
        int i12 = (i11 + 1) % 4;
        this.f63690h[0] = this.f63683a[i11].i();
        this.f63690h[1] = this.f63683a[i11].j();
        this.f63684b[i11].mapPoints(this.f63690h);
        this.f63691i[0] = this.f63683a[i12].k();
        this.f63691i[1] = this.f63683a[i12].l();
        this.f63684b[i12].mapPoints(this.f63691i);
        float f11 = this.f63690h[0];
        float[] fArr = this.f63691i;
        float fMax = Math.max(((float) Math.hypot(f11 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fJ = j(cVar.f63698c, i11);
        this.f63689g.n(0.0f, 0.0f);
        g gVarK = k(i11, cVar.f63696a);
        gVarK.b(fMax, fJ, cVar.f63700e, this.f63689g);
        this.f63692j.reset();
        this.f63689g.d(this.f63685c[i11], this.f63692j);
        if (this.f63694l && (gVarK.a() || m(this.f63692j, i11) || m(this.f63692j, i12))) {
            Path path = this.f63692j;
            path.op(path, this.f63688f, Path.Op.DIFFERENCE);
            this.f63690h[0] = this.f63689g.k();
            this.f63690h[1] = this.f63689g.l();
            this.f63685c[i11].mapPoints(this.f63690h);
            Path path2 = this.f63687e;
            float[] fArr2 = this.f63690h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f63689g.d(this.f63685c[i11], this.f63687e);
        } else {
            this.f63689g.d(this.f63685c[i11], cVar.f63697b);
        }
        b bVar = cVar.f63699d;
        if (bVar != null) {
            bVar.b(this.f63689g, this.f63685c[i11], i11);
        }
    }

    private void g(int i11, @NonNull RectF rectF, @NonNull PointF pointF) {
        if (i11 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i11 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i11 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private e i(int i11, @NonNull l lVar) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? lVar.s() : lVar.q() : lVar.i() : lVar.k();
    }

    private float j(@NonNull RectF rectF, int i11) {
        float[] fArr = this.f63690h;
        n nVar = this.f63683a[i11];
        fArr[0] = nVar.f63703c;
        fArr[1] = nVar.f63704d;
        this.f63684b[i11].mapPoints(fArr);
        return (i11 == 1 || i11 == 3) ? Math.abs(rectF.centerX() - this.f63690h[0]) : Math.abs(rectF.centerY() - this.f63690h[1]);
    }

    private g k(int i11, @NonNull l lVar) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? lVar.o() : lVar.p() : lVar.n() : lVar.h();
    }

    @NonNull
    public static m l() {
        return a.f63695a;
    }

    private boolean m(Path path, int i11) {
        this.f63693k.reset();
        this.f63683a[i11].d(this.f63684b[i11], this.f63693k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f63693k.computeBounds(rectF, true);
        path.op(this.f63693k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void n(@NonNull c cVar, int i11, float[] fArr) {
        i(i11, cVar.f63696a).b(this.f63683a[i11], 90.0f, cVar.f63700e, cVar.f63698c, fArr == null ? h(i11, cVar.f63696a) : new qs.c(fArr[i11]));
        float fA = a(i11);
        this.f63684b[i11].reset();
        g(i11, cVar.f63698c, this.f63686d);
        Matrix matrix = this.f63684b[i11];
        PointF pointF = this.f63686d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f63684b[i11].preRotate(fA);
    }

    private void o(int i11) {
        this.f63690h[0] = this.f63683a[i11].i();
        this.f63690h[1] = this.f63683a[i11].j();
        this.f63684b[i11].mapPoints(this.f63690h);
        float fA = a(i11);
        this.f63685c[i11].reset();
        Matrix matrix = this.f63685c[i11];
        float[] fArr = this.f63690h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f63685c[i11].preRotate(fA);
    }

    public void d(l lVar, float f11, RectF rectF, @NonNull Path path) {
        e(lVar, f11, rectF, null, path);
    }

    public void e(l lVar, float f11, RectF rectF, b bVar, @NonNull Path path) {
        f(lVar, null, f11, rectF, bVar, path);
    }

    public void f(@NonNull l lVar, float[] fArr, float f11, RectF rectF, b bVar, @NonNull Path path) {
        path.rewind();
        this.f63687e.rewind();
        this.f63688f.rewind();
        this.f63688f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(lVar, f11, rectF, bVar, path);
        for (int i11 = 0; i11 < 4; i11++) {
            n(cVar, i11, fArr);
            o(i11);
        }
        for (int i12 = 0; i12 < 4; i12++) {
            b(cVar, i12);
            c(cVar, i12);
        }
        path.close();
        this.f63687e.close();
        if (this.f63687e.isEmpty()) {
            return;
        }
        path.op(this.f63687e, Path.Op.UNION);
    }

    @NonNull
    d h(int i11, @NonNull l lVar) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? lVar.t() : lVar.r() : lVar.j() : lVar.l();
    }
}
