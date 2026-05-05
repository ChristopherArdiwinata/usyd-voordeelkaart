package qs;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f63701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f63702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f63703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f63704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f63705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f63706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<f> f63707g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f63708h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63709i;

    /* JADX INFO: compiled from: ShapePath.java */
    class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f63710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f63711d;

        a(List list, Matrix matrix) {
            this.f63710c = list;
            this.f63711d = matrix;
        }

        @Override // qs.n.g
        public void a(Matrix matrix, ps.a aVar, int i11, Canvas canvas) {
            Iterator it = this.f63710c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f63711d, aVar, i11, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f63713c;

        public b(d dVar) {
            this.f63713c = dVar;
        }

        @Override // qs.n.g
        public void a(Matrix matrix, @NonNull ps.a aVar, int i11, @NonNull Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f63713c.k(), this.f63713c.o(), this.f63713c.l(), this.f63713c.j()), i11, this.f63713c.m(), this.f63713c.n());
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f63714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f63715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f63716e;

        public c(e eVar, float f11, float f12) {
            this.f63714c = eVar;
            this.f63715d = f11;
            this.f63716e = f12;
        }

        @Override // qs.n.g
        public void a(Matrix matrix, @NonNull ps.a aVar, int i11, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f63714c.f63725c - this.f63716e, this.f63714c.f63724b - this.f63715d), 0.0f);
            this.f63728a.set(matrix);
            this.f63728a.preTranslate(this.f63715d, this.f63716e);
            this.f63728a.preRotate(c());
            aVar.b(canvas, this.f63728a, rectF, i11);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f63714c.f63725c - this.f63716e) / (this.f63714c.f63724b - this.f63715d)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f63717h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f63718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f63719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f63720d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f63721e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f63722f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f63723g;

        public d(float f11, float f12, float f13, float f14) {
            q(f11);
            u(f12);
            r(f13);
            p(f14);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f63721e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f63718b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f63720d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f63722f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f63723g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f63719c;
        }

        private void p(float f11) {
            this.f63721e = f11;
        }

        private void q(float f11) {
            this.f63718b = f11;
        }

        private void r(float f11) {
            this.f63720d = f11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f11) {
            this.f63722f = f11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f11) {
            this.f63723g = f11;
        }

        private void u(float f11) {
            this.f63719c = f11;
        }

        @Override // qs.n.f
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f63726a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f63717h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f63724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f63725c;

        @Override // qs.n.f
        public void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f63726a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f63724b, this.f63725c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f63726a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f63727b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f63728a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, ps.a aVar, int i11, Canvas canvas);

        public final void b(ps.a aVar, int i11, Canvas canvas) {
            a(f63727b, aVar, i11, canvas);
        }
    }

    public n() {
        n(0.0f, 0.0f);
    }

    private void b(float f11) {
        if (g() == f11) {
            return;
        }
        float fG = ((f11 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f63708h.add(new b(dVar));
        p(f11);
    }

    private void c(g gVar, float f11, float f12) {
        b(f11);
        this.f63708h.add(gVar);
        p(f12);
    }

    private float g() {
        return this.f63705e;
    }

    private float h() {
        return this.f63706f;
    }

    private void p(float f11) {
        this.f63705e = f11;
    }

    private void q(float f11) {
        this.f63706f = f11;
    }

    private void r(float f11) {
        this.f63703c = f11;
    }

    private void s(float f11) {
        this.f63704d = f11;
    }

    private void t(float f11) {
        this.f63701a = f11;
    }

    private void u(float f11) {
        this.f63702b = f11;
    }

    public void a(float f11, float f12, float f13, float f14, float f15, float f16) {
        d dVar = new d(f11, f12, f13, f14);
        dVar.s(f15);
        dVar.t(f16);
        this.f63707g.add(dVar);
        b bVar = new b(dVar);
        float f17 = f15 + f16;
        boolean z11 = f16 < 0.0f;
        if (z11) {
            f15 = (f15 + 180.0f) % 360.0f;
        }
        c(bVar, f15, z11 ? (180.0f + f17) % 360.0f : f17);
        double d11 = f17;
        r(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.cos(Math.toRadians(d11)))));
        s(((f12 + f14) * 0.5f) + (((f14 - f12) / 2.0f) * ((float) Math.sin(Math.toRadians(d11)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f63707g.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f63707g.get(i11).a(matrix, path);
        }
    }

    boolean e() {
        return this.f63709i;
    }

    @NonNull
    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f63708h), new Matrix(matrix));
    }

    float i() {
        return this.f63703c;
    }

    float j() {
        return this.f63704d;
    }

    float k() {
        return this.f63701a;
    }

    float l() {
        return this.f63702b;
    }

    public void m(float f11, float f12) {
        e eVar = new e();
        eVar.f63724b = f11;
        eVar.f63725c = f12;
        this.f63707g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f11);
        s(f12);
    }

    public void n(float f11, float f12) {
        o(f11, f12, 270.0f, 0.0f);
    }

    public void o(float f11, float f12, float f13, float f14) {
        t(f11);
        u(f12);
        r(f11);
        s(f12);
        p(f13);
        q((f13 + f14) % 360.0f);
        this.f63707g.clear();
        this.f63708h.clear();
        this.f63709i = false;
    }
}
