package rm;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import hm.a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import km.a;
import km.s;
import qm.i;
import qm.o;
import rm.e;
import tm.j;
import vm.m;

/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements jm.e, a.b, om.f {
    private Paint A;
    float B;
    BlurMaskFilter C;
    im.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f66011a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f66012b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f66013c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f66014d = new im.a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f66015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f66016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f66017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f66018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f66019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f66020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f66021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RectF f66022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final RectF f66023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f66024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final Matrix f66025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final a0 f66026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final e f66027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private km.h f66028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private km.d f66029s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f66030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f66031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<b> f66032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List<km.a<?, ?>> f66033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final s f66034x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f66035y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f66036z;

    /* JADX INFO: compiled from: BaseLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f66037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f66038b;

        static {
            int[] iArr = new int[i.a.values().length];
            f66038b = iArr;
            try {
                iArr[i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66038b[i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66038b[i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66038b[i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            f66037a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f66037a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f66037a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f66037a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f66037a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f66037a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f66037a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    b(a0 a0Var, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f66015e = new im.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f66016f = new im.a(1, mode2);
        im.a aVar = new im.a(1);
        this.f66017g = aVar;
        this.f66018h = new im.a(PorterDuff.Mode.CLEAR);
        this.f66019i = new RectF();
        this.f66020j = new RectF();
        this.f66021k = new RectF();
        this.f66022l = new RectF();
        this.f66023m = new RectF();
        this.f66025o = new Matrix();
        this.f66033w = new ArrayList();
        this.f66035y = true;
        this.B = 0.0f;
        this.f66026p = a0Var;
        this.f66027q = eVar;
        this.f66024n = eVar.j() + "#draw";
        if (eVar.i() == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        s sVarB = eVar.x().b();
        this.f66034x = sVarB;
        sVarB.e(this);
        if (eVar.h() != null && !eVar.h().isEmpty()) {
            km.h hVar = new km.h(eVar.h());
            this.f66028r = hVar;
            Iterator<km.a<o, Path>> it = hVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (km.a<Integer, Integer> aVar2 : this.f66028r.c()) {
                j(aVar2);
                aVar2.a(this);
            }
        }
        O();
    }

    private void D(RectF rectF, Matrix matrix) {
        this.f66021k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (B()) {
            int size = this.f66028r.b().size();
            for (int i11 = 0; i11 < size; i11++) {
                qm.i iVar = this.f66028r.b().get(i11);
                Path pathH = this.f66028r.a().get(i11).h();
                if (pathH != null) {
                    this.f66011a.set(pathH);
                    this.f66011a.transform(matrix);
                    int i12 = a.f66038b[iVar.a().ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        return;
                    }
                    if ((i12 == 3 || i12 == 4) && iVar.d()) {
                        return;
                    }
                    this.f66011a.computeBounds(this.f66023m, false);
                    if (i11 == 0) {
                        this.f66021k.set(this.f66023m);
                    } else {
                        RectF rectF2 = this.f66021k;
                        rectF2.set(Math.min(rectF2.left, this.f66023m.left), Math.min(this.f66021k.top, this.f66023m.top), Math.max(this.f66021k.right, this.f66023m.right), Math.max(this.f66021k.bottom, this.f66023m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f66021k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void E(RectF rectF, Matrix matrix) {
        if (C() && this.f66027q.i() != e.b.INVERT) {
            this.f66022l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f66030t.g(this.f66022l, matrix, true);
            if (rectF.intersect(this.f66022l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void F() {
        this.f66026p.invalidateSelf();
    }

    private void G(float f11) {
        this.f66026p.A().n().a(this.f66027q.j(), f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(boolean z11) {
        if (z11 != this.f66035y) {
            this.f66035y = z11;
            F();
        }
    }

    private void O() {
        if (this.f66027q.f().isEmpty()) {
            N(true);
            return;
        }
        km.d dVar = new km.d(this.f66027q.f());
        this.f66029s = dVar;
        dVar.m();
        this.f66029s.a(new a.b() { // from class: rm.a
            @Override // km.a.b
            public final void a() {
                b bVar = this.f66010a;
                bVar.N(bVar.f66029s.r() == 1.0f);
            }
        });
        N(this.f66029s.h().floatValue() == 1.0f);
        j(this.f66029s);
    }

    private void k(Canvas canvas, Matrix matrix, km.a<o, Path> aVar, km.a<Integer, Integer> aVar2) {
        this.f66011a.set(aVar.h());
        this.f66011a.transform(matrix);
        this.f66014d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f66011a, this.f66014d);
    }

    private void l(Canvas canvas, Matrix matrix, km.a<o, Path> aVar, km.a<Integer, Integer> aVar2) {
        m.m(canvas, this.f66019i, this.f66015e);
        this.f66011a.set(aVar.h());
        this.f66011a.transform(matrix);
        this.f66014d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f66011a, this.f66014d);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, km.a<o, Path> aVar, km.a<Integer, Integer> aVar2) {
        m.m(canvas, this.f66019i, this.f66014d);
        canvas.drawRect(this.f66019i, this.f66014d);
        this.f66011a.set(aVar.h());
        this.f66011a.transform(matrix);
        this.f66014d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f66011a, this.f66016f);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, km.a<o, Path> aVar, km.a<Integer, Integer> aVar2) {
        m.m(canvas, this.f66019i, this.f66015e);
        canvas.drawRect(this.f66019i, this.f66014d);
        this.f66016f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f66011a.set(aVar.h());
        this.f66011a.transform(matrix);
        canvas.drawPath(this.f66011a, this.f66016f);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix, km.a<o, Path> aVar, km.a<Integer, Integer> aVar2) {
        m.m(canvas, this.f66019i, this.f66016f);
        canvas.drawRect(this.f66019i, this.f66014d);
        this.f66016f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f66011a.set(aVar.h());
        this.f66011a.transform(matrix);
        canvas.drawPath(this.f66011a, this.f66016f);
        canvas.restore();
    }

    private void p(Canvas canvas, Matrix matrix) {
        if (hm.e.h()) {
            hm.e.b("Layer#saveLayer");
        }
        m.n(canvas, this.f66019i, this.f66015e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            t(canvas);
        }
        if (hm.e.h()) {
            hm.e.c("Layer#saveLayer");
        }
        for (int i11 = 0; i11 < this.f66028r.b().size(); i11++) {
            qm.i iVar = this.f66028r.b().get(i11);
            km.a<o, Path> aVar = this.f66028r.a().get(i11);
            km.a<Integer, Integer> aVar2 = this.f66028r.c().get(i11);
            int i12 = a.f66038b[iVar.a().ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    if (i11 == 0) {
                        this.f66014d.setColor(-16777216);
                        this.f66014d.setAlpha(255);
                        canvas.drawRect(this.f66019i, this.f66014d);
                    }
                    if (iVar.d()) {
                        o(canvas, matrix, aVar, aVar2);
                    } else {
                        q(canvas, matrix, aVar);
                    }
                } else if (i12 != 3) {
                    if (i12 == 4) {
                        if (iVar.d()) {
                            m(canvas, matrix, aVar, aVar2);
                        } else {
                            k(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (iVar.d()) {
                    n(canvas, matrix, aVar, aVar2);
                } else {
                    l(canvas, matrix, aVar, aVar2);
                }
            } else if (r()) {
                this.f66014d.setAlpha(255);
                canvas.drawRect(this.f66019i, this.f66014d);
            }
        }
        if (hm.e.h()) {
            hm.e.b("Layer#restoreLayer");
        }
        canvas.restore();
        if (hm.e.h()) {
            hm.e.c("Layer#restoreLayer");
        }
    }

    private void q(Canvas canvas, Matrix matrix, km.a<o, Path> aVar) {
        this.f66011a.set(aVar.h());
        this.f66011a.transform(matrix);
        canvas.drawPath(this.f66011a, this.f66016f);
    }

    private boolean r() {
        if (this.f66028r.a().isEmpty()) {
            return false;
        }
        for (int i11 = 0; i11 < this.f66028r.b().size(); i11++) {
            if (this.f66028r.b().get(i11).a() != i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void s() {
        if (this.f66032v != null) {
            return;
        }
        if (this.f66031u == null) {
            this.f66032v = Collections.EMPTY_LIST;
            return;
        }
        this.f66032v = new ArrayList();
        for (b bVar = this.f66031u; bVar != null; bVar = bVar.f66031u) {
            this.f66032v.add(bVar);
        }
    }

    private void t(Canvas canvas) {
        if (hm.e.h()) {
            hm.e.b("Layer#clearLayer");
        }
        RectF rectF = this.f66019i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f66018h);
        if (hm.e.h()) {
            hm.e.c("Layer#clearLayer");
        }
    }

    static b v(c cVar, e eVar, a0 a0Var, hm.f fVar) {
        switch (a.f66037a[eVar.g().ordinal()]) {
            case 1:
                return new g(a0Var, eVar, cVar, fVar);
            case 2:
                return new c(a0Var, eVar, fVar.o(eVar.n()), fVar);
            case 3:
                return new h(a0Var, eVar);
            case 4:
                return new d(a0Var, eVar);
            case 5:
                return new f(a0Var, eVar);
            case 6:
                return new i(a0Var, eVar);
            default:
                vm.e.c("Unknown layer type " + eVar.g());
                return null;
        }
    }

    e A() {
        return this.f66027q;
    }

    boolean B() {
        km.h hVar = this.f66028r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }

    boolean C() {
        return this.f66030t != null;
    }

    public void H(km.a<?, ?> aVar) {
        this.f66033w.remove(aVar);
    }

    void J(b bVar) {
        this.f66030t = bVar;
    }

    void K(boolean z11) {
        if (z11 && this.A == null) {
            this.A = new im.a();
        }
        this.f66036z = z11;
    }

    void L(b bVar) {
        this.f66031u = bVar;
    }

    void M(float f11) {
        if (hm.e.h()) {
            hm.e.b("BaseLayer#setProgress");
            hm.e.b("BaseLayer#setProgress.transform");
        }
        this.f66034x.m(f11);
        if (hm.e.h()) {
            hm.e.c("BaseLayer#setProgress.transform");
        }
        if (this.f66028r != null) {
            if (hm.e.h()) {
                hm.e.b("BaseLayer#setProgress.mask");
            }
            for (int i11 = 0; i11 < this.f66028r.a().size(); i11++) {
                this.f66028r.a().get(i11).n(f11);
            }
            if (hm.e.h()) {
                hm.e.c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f66029s != null) {
            if (hm.e.h()) {
                hm.e.b("BaseLayer#setProgress.inout");
            }
            this.f66029s.n(f11);
            if (hm.e.h()) {
                hm.e.c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f66030t != null) {
            if (hm.e.h()) {
                hm.e.b("BaseLayer#setProgress.matte");
            }
            this.f66030t.M(f11);
            if (hm.e.h()) {
                hm.e.c("BaseLayer#setProgress.matte");
            }
        }
        if (hm.e.h()) {
            hm.e.b("BaseLayer#setProgress.animations." + this.f66033w.size());
        }
        for (int i12 = 0; i12 < this.f66033w.size(); i12++) {
            this.f66033w.get(i12).n(f11);
        }
        if (hm.e.h()) {
            hm.e.c("BaseLayer#setProgress.animations." + this.f66033w.size());
            hm.e.c("BaseLayer#setProgress");
        }
    }

    @Override // km.a.b
    public void a() {
        F();
    }

    @Override // jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        Paint paint;
        Integer numH;
        hm.e.b(this.f66024n);
        if (!this.f66035y || this.f66027q.y()) {
            hm.e.c(this.f66024n);
            return;
        }
        s();
        if (hm.e.h()) {
            hm.e.b("Layer#parentMatrix");
        }
        this.f66012b.reset();
        this.f66012b.set(matrix);
        for (int size = this.f66032v.size() - 1; size >= 0; size--) {
            this.f66012b.preConcat(this.f66032v.get(size).f66034x.i());
        }
        if (hm.e.h()) {
            hm.e.c("Layer#parentMatrix");
        }
        km.a<?, Integer> aVarK = this.f66034x.k();
        int iIntValue = (int) ((((i11 / 255.0f) * ((aVarK == null || (numH = aVarK.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!C() && !B() && w() == qm.h.NORMAL) {
            this.f66012b.preConcat(this.f66034x.i());
            if (hm.e.h()) {
                hm.e.b("Layer#drawLayer");
            }
            u(canvas, this.f66012b, iIntValue, bVar);
            if (hm.e.h()) {
                hm.e.c("Layer#drawLayer");
            }
            G(hm.e.c(this.f66024n));
            return;
        }
        if (hm.e.h()) {
            hm.e.b("Layer#computeBounds");
        }
        g(this.f66019i, this.f66012b, false);
        E(this.f66019i, matrix);
        this.f66012b.preConcat(this.f66034x.i());
        D(this.f66019i, this.f66012b);
        this.f66020j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f66013c);
        if (!this.f66013c.isIdentity()) {
            Matrix matrix2 = this.f66013c;
            matrix2.invert(matrix2);
            this.f66013c.mapRect(this.f66020j);
        }
        if (!this.f66019i.intersect(this.f66020j)) {
            this.f66019i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (hm.e.h()) {
            hm.e.c("Layer#computeBounds");
        }
        if (this.f66019i.width() >= 1.0f && this.f66019i.height() >= 1.0f) {
            if (hm.e.h()) {
                hm.e.b("Layer#saveLayer");
            }
            this.f66014d.setAlpha(255);
            e7.e.b(this.f66014d, w().b());
            m.m(canvas, this.f66019i, this.f66014d);
            if (hm.e.h()) {
                hm.e.c("Layer#saveLayer");
            }
            if (w() != qm.h.MULTIPLY) {
                t(canvas);
            } else if (Build.VERSION.SDK_INT < 29) {
                if (this.D == null) {
                    im.a aVar = new im.a();
                    this.D = aVar;
                    aVar.setColor(-1);
                }
                RectF rectF = this.f66019i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.D);
            }
            if (hm.e.h()) {
                hm.e.b("Layer#drawLayer");
            }
            u(canvas, this.f66012b, iIntValue, bVar);
            if (hm.e.h()) {
                hm.e.c("Layer#drawLayer");
            }
            if (B()) {
                p(canvas, this.f66012b);
            }
            if (C()) {
                if (hm.e.h()) {
                    hm.e.b("Layer#drawMatte");
                    hm.e.b("Layer#saveLayer");
                }
                m.n(canvas, this.f66019i, this.f66017g, 19);
                if (hm.e.h()) {
                    hm.e.c("Layer#saveLayer");
                }
                t(canvas);
                this.f66030t.c(canvas, matrix, i11, null);
                if (hm.e.h()) {
                    hm.e.b("Layer#restoreLayer");
                }
                canvas.restore();
                if (hm.e.h()) {
                    hm.e.c("Layer#restoreLayer");
                    hm.e.c("Layer#drawMatte");
                }
            }
            if (hm.e.h()) {
                hm.e.b("Layer#restoreLayer");
            }
            canvas.restore();
            if (hm.e.h()) {
                hm.e.c("Layer#restoreLayer");
            }
        }
        if (this.f66036z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f66019i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.f66019i, this.A);
        }
        G(hm.e.c(this.f66024n));
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        b bVar = this.f66030t;
        if (bVar != null) {
            om.e eVarA = eVar2.a(bVar.getName());
            if (eVar.c(this.f66030t.getName(), i11)) {
                list.add(eVarA.i(this.f66030t));
            }
            if (eVar.g(this.f66030t.getName(), i11) && eVar.h(getName(), i11)) {
                this.f66030t.I(eVar, eVar.e(this.f66030t.getName(), i11) + i11, list, eVarA);
            }
        }
        if (eVar.g(getName(), i11)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i11)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i11)) {
                I(eVar, i11 + eVar.e(getName(), i11), list, eVar2);
            }
        }
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        this.f66034x.f(t11, cVar);
    }

    @Override // jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        this.f66019i.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        this.f66025o.set(matrix);
        if (z11) {
            List<b> list = this.f66032v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f66025o.preConcat(this.f66032v.get(size).f66034x.i());
                }
            } else {
                b bVar = this.f66031u;
                if (bVar != null) {
                    this.f66025o.preConcat(bVar.f66034x.i());
                }
            }
        }
        this.f66025o.preConcat(this.f66034x.i());
    }

    @Override // jm.c
    public String getName() {
        return this.f66027q.j();
    }

    public void j(km.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f66033w.add(aVar);
    }

    abstract void u(Canvas canvas, Matrix matrix, int i11, vm.b bVar);

    public qm.h w() {
        return this.f66027q.a();
    }

    public qm.a x() {
        return this.f66027q.b();
    }

    public BlurMaskFilter y(float f11) {
        if (this.B == f11) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f11 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f11;
        return blurMaskFilter;
    }

    public j z() {
        return this.f66027q.d();
    }

    @Override // jm.c
    public void b(List<jm.c> list, List<jm.c> list2) {
    }

    void I(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
    }
}
