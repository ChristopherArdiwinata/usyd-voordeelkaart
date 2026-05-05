package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;
import java.util.ArrayList;

/* JADX INFO: compiled from: CircularDrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends j<g> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f17991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f17995j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f17996k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f17998m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17999n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f18000o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f18001p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Pair<j<g>.b, j<g>.b> f18002q;

    c(@NonNull g gVar) {
        super(gVar);
        this.f18001p = new RectF();
        this.f18002q = new Pair<>(new j.b(), new j.b());
    }

    private void j(@NonNull Path path, @NonNull j<g>.b bVar, @NonNull j<g>.b bVar2) {
        float f11 = (this.f17995j / 2.0f) * 0.48f;
        j.b bVar3 = new j.b(this, bVar);
        j.b bVar4 = new j.b(this, bVar2);
        bVar3.b(f11);
        bVar4.b(-f11);
        float[] fArr = bVar3.f18074a;
        float f12 = fArr[0];
        float f13 = fArr[1];
        float[] fArr2 = bVar4.f18074a;
        float f14 = fArr2[0];
        float f15 = fArr2[1];
        float[] fArr3 = bVar2.f18074a;
        path.cubicTo(f12, f13, f14, f15, fArr3[0], fArr3[1]);
    }

    private void k(@NonNull PathMeasure pathMeasure, @NonNull Path path, @NonNull Pair<j<g>.b, j<g>.b> pair, float f11, float f12, float f13, float f14) {
        float f15 = this.f17993h * f13;
        int i11 = this.f17999n ? ((g) this.f18061a).f17986j : ((g) this.f18061a).f17987k;
        float f16 = this.f17994i;
        if (f16 != this.f17998m || (pathMeasure == this.f18064d && (f15 != this.f17996k || i11 != this.f17997l))) {
            this.f17996k = f15;
            this.f17997l = i11;
            this.f17998m = f16;
            g();
        }
        path.rewind();
        float f17 = 0.0f;
        float fA = h7.a.a(f12, 0.0f, 1.0f);
        if (((g) this.f18061a).b(this.f17999n)) {
            float f18 = f14 / ((float) ((((double) this.f17994i) * 6.283185307179586d) / ((double) this.f17995j)));
            f11 += f18;
            f17 = 0.0f - (f18 * 360.0f);
        }
        float f19 = f11 % 1.0f;
        float length = (pathMeasure.getLength() * f19) / 2.0f;
        float length2 = ((f19 + fA) * pathMeasure.getLength()) / 2.0f;
        pathMeasure.getSegment(length, length2, path, true);
        j.b bVar = (j.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.f18074a, bVar.f18075b);
        j.b bVar2 = (j.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.f18074a, bVar2.f18075b);
        this.f18065e.reset();
        this.f18065e.setRotate(f17);
        bVar.d(f17);
        bVar2.d(f17);
        path.transform(this.f18065e);
    }

    private void l(@NonNull PathMeasure pathMeasure, @NonNull Path path, float f11) {
        path.rewind();
        float length = pathMeasure.getLength();
        int iMax = Math.max(3, (int) ((length / (this.f17999n ? ((g) this.f18061a).f17986j : ((g) this.f18061a).f17987k)) / 2.0f)) * 2;
        this.f17995j = length / iMax;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < iMax; i11++) {
            j.b bVar = new j.b();
            float f12 = i11;
            pathMeasure.getPosTan(this.f17995j * f12, bVar.f18074a, bVar.f18075b);
            j.b bVar2 = new j.b();
            float f13 = this.f17995j;
            pathMeasure.getPosTan((f12 * f13) + (f13 / 2.0f), bVar2.f18074a, bVar2.f18075b);
            arrayList.add(bVar);
            bVar2.a(f11 * 2.0f);
            arrayList.add(bVar2);
        }
        arrayList.add((j.b) arrayList.get(0));
        j<g>.b bVar3 = (j.b) arrayList.get(0);
        float[] fArr = bVar3.f18074a;
        int i12 = 1;
        path.moveTo(fArr[0], fArr[1]);
        while (i12 < arrayList.size()) {
            j<g>.b bVar4 = (j.b) arrayList.get(i12);
            j(path, bVar3, bVar4);
            i12++;
            bVar3 = bVar4;
        }
    }

    private void m(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, int i11, int i12, int i13, float f13, float f14, boolean z11) {
        float f15 = f12 >= f11 ? f12 - f11 : (f12 + 1.0f) - f11;
        float f16 = f11 % 1.0f;
        if (f16 < 0.0f) {
            f16 += 1.0f;
        }
        if (this.f18000o < 1.0f) {
            float f17 = f16 + f15;
            if (f17 > 1.0f) {
                m(canvas, paint, f16, 1.0f, i11, i12, 0, f13, f14, z11);
                m(canvas, paint, 1.0f, f17, i11, 0, i13, f13, f14, z11);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f17992g / this.f17994i);
        float f18 = f15 - 0.99f;
        if (f18 >= 0.0f) {
            float f19 = ((f18 * degrees) / 180.0f) / 0.01f;
            f15 += f19;
            if (!z11) {
                f16 -= f19 / 2.0f;
            }
        }
        float fE = ks.a.e(1.0f - this.f18000o, 1.0f, f16);
        float fE2 = ks.a.e(0.0f, this.f18000o, f15);
        float degrees2 = (float) Math.toDegrees(i12 / this.f17994i);
        float degrees3 = ((fE2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i13 / this.f17994i));
        float f21 = (fE * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        boolean z12 = ((g) this.f18061a).b(this.f17999n) && z11 && f13 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i11);
        paint.setStrokeWidth(this.f17991f);
        float f22 = this.f17992g * 2.0f;
        float f23 = degrees * 2.0f;
        if (degrees3 < f23) {
            float f24 = degrees3 / f23;
            float f25 = f21 + (degrees * f24);
            j<g>.b bVar = new j.b();
            if (z12) {
                float length = ((f25 / 360.0f) * this.f18064d.getLength()) / 2.0f;
                float f26 = this.f17993h * f13;
                float f27 = this.f17994i;
                if (f27 != this.f17998m || f26 != this.f17996k) {
                    this.f17996k = f26;
                    this.f17998m = f27;
                    g();
                }
                this.f18064d.getPosTan(length, bVar.f18074a, bVar.f18075b);
            } else {
                bVar.d(f25 + 90.0f);
                bVar.a(-this.f17994i);
            }
            paint.setStyle(Paint.Style.FILL);
            o(canvas, paint, bVar, f22, this.f17991f, f24);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(((g) this.f18061a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f28 = f21 + degrees;
        float f29 = degrees3 - f23;
        ((j.b) this.f18002q.first).c();
        ((j.b) this.f18002q.second).c();
        if (z12) {
            k(this.f18064d, this.f18063c, this.f18002q, f28 / 360.0f, f29 / 360.0f, f13, f14);
            canvas.drawPath(this.f18063c, paint);
        } else {
            ((j.b) this.f18002q.first).d(f28 + 90.0f);
            ((j.b) this.f18002q.first).a(-this.f17994i);
            ((j.b) this.f18002q.second).d(f28 + f29 + 90.0f);
            ((j.b) this.f18002q.second).a(-this.f17994i);
            RectF rectF = this.f18001p;
            float f31 = this.f17994i;
            rectF.set(-f31, -f31, f31, f31);
            canvas.drawArc(this.f18001p, f28, f29, false, paint);
        }
        if (((g) this.f18061a).g() || this.f17992g <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        n(canvas, paint, (j.b) this.f18002q.first, f22, this.f17991f);
        n(canvas, paint, (j.b) this.f18002q.second, f22, this.f17991f);
    }

    private void n(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull j<g>.b bVar, float f11, float f12) {
        o(canvas, paint, bVar, f11, f12, 1.0f);
    }

    private void o(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull j<g>.b bVar, float f11, float f12, float f13) {
        float fMin = Math.min(f12, this.f17991f);
        float f14 = f11 / 2.0f;
        float fMin2 = Math.min(f14, (this.f17992g * fMin) / this.f17991f);
        RectF rectF = new RectF((-f11) / 2.0f, (-fMin) / 2.0f, f14, fMin / 2.0f);
        canvas.save();
        float[] fArr = bVar.f18074a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(i(bVar.f18075b));
        canvas.scale(f13, f13);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    private int p() {
        S s11 = this.f18061a;
        return ((g) s11).f18035p + (((g) s11).f18036q * 2);
    }

    @Override // com.google.android.material.progressindicator.j
    void a(@NonNull Canvas canvas, @NonNull Rect rect, float f11, boolean z11, boolean z12) {
        float fWidth = rect.width() / f();
        float fHeight = rect.height() / e();
        S s11 = this.f18061a;
        float f12 = (((g) s11).f18035p / 2.0f) + ((g) s11).f18036q;
        canvas.translate((f12 * fWidth) + rect.left, (f12 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((g) this.f18061a).f18037r != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f13 = -f12;
        canvas.clipRect(f13, f13, f12, f12);
        S s12 = this.f18061a;
        this.f17991f = ((g) s12).f17977a * f11;
        this.f17992g = Math.min(((g) s12).f17977a / 2, ((g) s12).a()) * f11;
        S s13 = this.f18061a;
        this.f17993h = ((g) s13).f17988l * f11;
        float f14 = (((g) s13).f18035p - ((g) s13).f17977a) / 2.0f;
        this.f17994i = f14;
        if (z11 || z12) {
            float f15 = ((1.0f - f11) * ((g) s13).f17977a) / 2.0f;
            if ((z11 && ((g) s13).f17983g == 2) || (z12 && ((g) s13).f17984h == 1)) {
                this.f17994i = f14 + f15;
            } else if ((z11 && ((g) s13).f17983g == 1) || (z12 && ((g) s13).f17984h == 2)) {
                this.f17994i = f14 - f15;
            }
        }
        if (z12 && ((g) s13).f17984h == 3) {
            this.f18000o = f11;
        } else {
            this.f18000o = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.j
    void c(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull j.a aVar, int i11) {
        int iA = gs.a.a(aVar.f18068c, i11);
        canvas.save();
        canvas.rotate(aVar.f18072g);
        this.f17999n = aVar.f18073h;
        float f11 = aVar.f18066a;
        float f12 = aVar.f18067b;
        int i12 = aVar.f18069d;
        m(canvas, paint, f11, f12, iA, i12, i12, aVar.f18070e, aVar.f18071f, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.j
    void d(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, int i11, int i12, int i13) {
        int iA = gs.a.a(i11, i12);
        this.f17999n = false;
        m(canvas, paint, f11, f12, iA, i13, i13, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.j
    int e() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.j
    int f() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.j
    void g() {
        this.f18062b.rewind();
        this.f18062b.moveTo(1.0f, 0.0f);
        for (int i11 = 0; i11 < 2; i11++) {
            this.f18062b.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            this.f18062b.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            this.f18062b.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.f18062b.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.f18065e.reset();
        Matrix matrix = this.f18065e;
        float f11 = this.f17994i;
        matrix.setScale(f11, f11);
        this.f18062b.transform(this.f18065e);
        if (((g) this.f18061a).b(this.f17999n)) {
            this.f18064d.setPath(this.f18062b, false);
            l(this.f18064d, this.f18062b, this.f17996k);
        }
        this.f18064d.setPath(this.f18062b, false);
    }

    @Override // com.google.android.material.progressindicator.j
    void b(@NonNull Canvas canvas, @NonNull Paint paint, int i11, int i12) {
    }
}
