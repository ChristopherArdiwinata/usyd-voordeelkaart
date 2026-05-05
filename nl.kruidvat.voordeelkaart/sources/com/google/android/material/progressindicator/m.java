package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;

/* JADX INFO: compiled from: LinearDrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class m extends j<p> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f18083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f18084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f18085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f18086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f18087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f18088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18090m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f18091n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Pair<j<p>.b, j<p>.b> f18092o;

    m(@NonNull p pVar) {
        super(pVar);
        this.f18083f = 300.0f;
        this.f18092o = new Pair<>(new j.b(), new j.b());
    }

    private void j(@NonNull PathMeasure pathMeasure, @NonNull Path path, @NonNull Pair<j<p>.b, j<p>.b> pair, float f11, float f12, float f13, float f14) {
        int i11 = this.f18090m ? ((p) this.f18061a).f17986j : ((p) this.f18061a).f17987k;
        if (pathMeasure == this.f18064d && i11 != this.f18089l) {
            this.f18089l = i11;
            g();
        }
        path.rewind();
        float f15 = (-this.f18083f) / 2.0f;
        boolean zB = ((p) this.f18061a).b(this.f18090m);
        if (zB) {
            float f16 = this.f18083f;
            float f17 = this.f18088k;
            float f18 = f16 / f17;
            float f19 = f14 / f18;
            float f21 = f18 / (f18 + 1.0f);
            f11 = (f11 + f19) * f21;
            f12 = (f12 + f19) * f21;
            f15 -= f14 * f17;
        }
        float length = f11 * pathMeasure.getLength();
        float length2 = f12 * pathMeasure.getLength();
        pathMeasure.getSegment(length, length2, path, true);
        j.b bVar = (j.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.f18074a, bVar.f18075b);
        j.b bVar2 = (j.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.f18074a, bVar2.f18075b);
        this.f18065e.reset();
        this.f18065e.setTranslate(f15, 0.0f);
        bVar.f(f15, 0.0f);
        bVar2.f(f15, 0.0f);
        if (zB) {
            float f22 = this.f18087j * f13;
            this.f18065e.postScale(1.0f, f22);
            bVar.e(1.0f, f22);
            bVar2.e(1.0f, f22);
        }
        path.transform(this.f18065e);
    }

    private void k(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, int i11, int i12, int i13, float f13, float f14, boolean z11) {
        float f15;
        float fE;
        Paint paint2;
        Canvas canvas2;
        float fA = h7.a.a(f11, 0.0f, 1.0f);
        float fA2 = h7.a.a(f12, 0.0f, 1.0f);
        float fE2 = ks.a.e(1.0f - this.f18091n, 1.0f, fA);
        float fE3 = ks.a.e(1.0f - this.f18091n, 1.0f, fA2);
        int iA = (int) ((i12 * h7.a.a(fE2, 0.0f, 0.01f)) / 0.01f);
        int iA2 = (int) ((i13 * (1.0f - h7.a.a(fE3, 0.99f, 1.0f))) / 0.01f);
        float f16 = this.f18083f;
        int i14 = (int) ((fE2 * f16) + iA);
        int i15 = (int) ((fE3 * f16) - iA2);
        float f17 = this.f18085h;
        float f18 = this.f18086i;
        if (f17 != f18) {
            float fMax = Math.max(f17, f18);
            float f19 = this.f18083f;
            float f21 = fMax / f19;
            float fE4 = ks.a.e(this.f18085h, this.f18086i, h7.a.a(i14 / f19, 0.0f, f21) / f21);
            float f22 = this.f18085h;
            float f23 = this.f18086i;
            float f24 = this.f18083f;
            fE = ks.a.e(f22, f23, h7.a.a((f24 - i15) / f24, 0.0f, f21) / f21);
            f15 = fE4;
        } else {
            f15 = f17;
            fE = f15;
        }
        float f25 = (-this.f18083f) / 2.0f;
        boolean z12 = ((p) this.f18061a).b(this.f18090m) && z11 && f13 > 0.0f;
        if (i14 <= i15) {
            float f26 = i14 + f15;
            float f27 = i15 - fE;
            float f28 = f15 * 2.0f;
            float f29 = 2.0f * fE;
            paint.setColor(i11);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f18084g);
            ((j.b) this.f18092o.first).c();
            ((j.b) this.f18092o.second).c();
            ((j.b) this.f18092o.first).f(f26 + f25, 0.0f);
            ((j.b) this.f18092o.second).f(f25 + f27, 0.0f);
            if (i14 == 0 && f27 + fE < f26 + f15) {
                Pair<j<p>.b, j<p>.b> pair = this.f18092o;
                j<p>.b bVar = (j.b) pair.first;
                float f31 = this.f18084g;
                m(canvas, paint, bVar, f28, f31, f15, (j.b) pair.second, f29, f31, fE, true);
                return;
            }
            if (f26 - f15 > f27 - fE) {
                Pair<j<p>.b, j<p>.b> pair2 = this.f18092o;
                j<p>.b bVar2 = (j.b) pair2.second;
                float f32 = this.f18084g;
                m(canvas, paint, bVar2, f29, f32, fE, (j.b) pair2.first, f28, f32, f15, false);
                return;
            }
            float f33 = fE;
            float f34 = f15;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(((p) this.f18061a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z12) {
                paint2 = paint;
                PathMeasure pathMeasure = this.f18064d;
                Path path = this.f18063c;
                Pair<j<p>.b, j<p>.b> pair3 = this.f18092o;
                float f35 = this.f18083f;
                j(pathMeasure, path, pair3, f26 / f35, f27 / f35, f13, f14);
                canvas2 = canvas;
                canvas2.drawPath(this.f18063c, paint2);
            } else {
                Pair<j<p>.b, j<p>.b> pair4 = this.f18092o;
                Object obj = pair4.first;
                float f36 = ((j.b) obj).f18074a[0];
                float f37 = ((j.b) obj).f18074a[1];
                Object obj2 = pair4.second;
                canvas.drawLine(f36, f37, ((j.b) obj2).f18074a[0], ((j.b) obj2).f18074a[1], paint);
                paint2 = paint;
                canvas2 = canvas;
            }
            if (((p) this.f18061a).g()) {
                return;
            }
            if (f26 > 0.0f && f34 > 0.0f) {
                l(canvas2, paint2, (j.b) this.f18092o.first, f28, this.f18084g, f34);
            }
            if (f27 >= this.f18083f || f33 <= 0.0f) {
                return;
            }
            l(canvas, paint, (j.b) this.f18092o.second, f29, this.f18084g, f33);
        }
    }

    private void l(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull j<p>.b bVar, float f11, float f12, float f13) {
        m(canvas, paint, bVar, f11, f12, f13, null, 0.0f, 0.0f, 0.0f, false);
    }

    private void m(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull j<p>.b bVar, float f11, float f12, float f13, j<p>.b bVar2, float f14, float f15, float f16, boolean z11) {
        char c11;
        float f17;
        float f18;
        float fMin = Math.min(f12, this.f18084g);
        float f19 = (-f11) / 2.0f;
        float f21 = (-fMin) / 2.0f;
        float f22 = f11 / 2.0f;
        float f23 = fMin / 2.0f;
        RectF rectF = new RectF(f19, f21, f22, f23);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (bVar2 != null) {
            float fMin2 = Math.min(f15, this.f18084g);
            float fMin3 = Math.min(f14 / 2.0f, (f16 * fMin2) / this.f18084g);
            RectF rectF2 = new RectF();
            if (z11) {
                c11 = 0;
                float f24 = (bVar2.f18074a[0] - fMin3) - (bVar.f18074a[0] - f13);
                if (f24 > 0.0f) {
                    bVar2.f((-f24) / 2.0f, 0.0f);
                    f18 = f14 + f24;
                } else {
                    f18 = f14;
                }
                rectF2.set(0.0f, f21, f22, f23);
            } else {
                c11 = 0;
                float f25 = (bVar2.f18074a[0] + fMin3) - (bVar.f18074a[0] + f13);
                if (f25 < 0.0f) {
                    bVar2.f((-f25) / 2.0f, 0.0f);
                    f17 = f14 - f25;
                } else {
                    f17 = f14;
                }
                rectF2.set(f19, f21, 0.0f, f23);
                f18 = f17;
            }
            RectF rectF3 = new RectF((-f18) / 2.0f, (-fMin2) / 2.0f, f18 / 2.0f, fMin2 / 2.0f);
            float[] fArr = bVar2.f18074a;
            canvas.translate(fArr[c11], fArr[1]);
            canvas.rotate(i(bVar2.f18075b));
            Path path = new Path();
            path.addRoundRect(rectF3, fMin3, fMin3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-i(bVar2.f18075b));
            float[] fArr2 = bVar2.f18074a;
            canvas.translate(-fArr2[c11], -fArr2[1]);
            float[] fArr3 = bVar.f18074a;
            canvas.translate(fArr3[c11], fArr3[1]);
            canvas.rotate(i(bVar.f18075b));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f13, f13, paint);
        } else {
            float[] fArr4 = bVar.f18074a;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(i(bVar.f18075b));
            canvas.drawRoundRect(rectF, f13, f13, paint);
        }
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.j
    void a(@NonNull Canvas canvas, @NonNull Rect rect, float f11, boolean z11, boolean z12) {
        if (this.f18083f != rect.width()) {
            this.f18083f = rect.width();
            g();
        }
        float fE = e();
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - fE) / 2.0f));
        if (((p) this.f18061a).f18116q) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f12 = this.f18083f / 2.0f;
        float f13 = fE / 2.0f;
        canvas.clipRect(-f12, -f13, f12, f13);
        S s11 = this.f18061a;
        this.f18084g = ((p) s11).f17977a * f11;
        this.f18085h = Math.min(((p) s11).f17977a / 2, ((p) s11).a()) * f11;
        S s12 = this.f18061a;
        this.f18087j = ((p) s12).f17988l * f11;
        this.f18086i = Math.min(((p) s12).f17977a / 2.0f, ((p) s12).i()) * f11;
        if (z11 || z12) {
            if ((z11 && ((p) this.f18061a).f17983g == 2) || (z12 && ((p) this.f18061a).f17984h == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z11 || (z12 && ((p) this.f18061a).f17984h != 3)) {
                canvas.translate(0.0f, (((p) this.f18061a).f17977a * (1.0f - f11)) / 2.0f);
            }
        }
        if (z12 && ((p) this.f18061a).f17984h == 3) {
            this.f18091n = f11;
        } else {
            this.f18091n = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.j
    void b(@NonNull Canvas canvas, @NonNull Paint paint, int i11, int i12) {
        int iA = gs.a.a(i11, i12);
        this.f18090m = false;
        if (((p) this.f18061a).f18117r <= 0 || iA == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iA);
        S s11 = this.f18061a;
        j<p>.b bVar = new j.b(new float[]{(this.f18083f / 2.0f) - (((p) s11).f18118s != null ? ((p) s11).f18118s.floatValue() + (((p) this.f18061a).f18117r / 2.0f) : this.f18084g / 2.0f), 0.0f}, new float[]{1.0f, 0.0f});
        S s12 = this.f18061a;
        l(canvas, paint, bVar, ((p) s12).f18117r, ((p) s12).f18117r, (this.f18085h * ((p) s12).f18117r) / this.f18084g);
    }

    @Override // com.google.android.material.progressindicator.j
    void c(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull j.a aVar, int i11) {
        int iA = gs.a.a(aVar.f18068c, i11);
        this.f18090m = aVar.f18073h;
        float f11 = aVar.f18066a;
        float f12 = aVar.f18067b;
        int i12 = aVar.f18069d;
        k(canvas, paint, f11, f12, iA, i12, i12, aVar.f18070e, aVar.f18071f, true);
    }

    @Override // com.google.android.material.progressindicator.j
    void d(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, int i11, int i12, int i13) {
        int iA = gs.a.a(i11, i12);
        this.f18090m = false;
        k(canvas, paint, f11, f12, iA, i13, i13, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.j
    int e() {
        S s11 = this.f18061a;
        return ((p) s11).f17977a + (((p) s11).f17988l * 2);
    }

    @Override // com.google.android.material.progressindicator.j
    int f() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.j
    void g() {
        this.f18062b.rewind();
        if (((p) this.f18061a).b(this.f18090m)) {
            int i11 = this.f18090m ? ((p) this.f18061a).f17986j : ((p) this.f18061a).f17987k;
            float f11 = this.f18083f;
            int i12 = (int) (f11 / i11);
            this.f18088k = f11 / i12;
            for (int i13 = 0; i13 <= i12; i13++) {
                int i14 = i13 * 2;
                float f12 = i14 + 1;
                this.f18062b.cubicTo(i14 + 0.48f, 0.0f, f12 - 0.48f, 1.0f, f12, 1.0f);
                float f13 = i14 + 2;
                this.f18062b.cubicTo(f12 + 0.48f, 1.0f, f13 - 0.48f, 0.0f, f13, 0.0f);
            }
            this.f18065e.reset();
            this.f18065e.setScale(this.f18088k / 2.0f, -2.0f);
            this.f18065e.postTranslate(0.0f, 1.0f);
            this.f18062b.transform(this.f18065e);
        } else {
            this.f18062b.lineTo(this.f18083f, 0.0f);
        }
        this.f18064d.setPath(this.f18062b, false);
    }
}
