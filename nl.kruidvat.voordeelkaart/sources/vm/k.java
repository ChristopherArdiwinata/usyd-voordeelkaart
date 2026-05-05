package vm;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import n2.m3;

/* JADX INFO: compiled from: OffscreenLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {
    private static final Matrix B = new Matrix();
    private vm.b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f81302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f81303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f81304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f81305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f81306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f81307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f81308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RectF f81309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f81310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RectF f81311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f81312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Bitmap f81313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Canvas f81314m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Rect f81315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private im.a f81316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Matrix f81317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float[] f81318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Bitmap f81319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f81320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Canvas f81321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Canvas f81322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private im.a f81323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private BlurMaskFilter f81324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f81325x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RenderNode f81326y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RenderNode f81327z;

    /* JADX INFO: compiled from: OffscreenLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81328a;

        static {
            int[] iArr = new int[c.values().length];
            f81328a = iArr;
            try {
                iArr[c.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81328a[c.SAVE_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f81328a[c.BITMAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f81328a[c.RENDER_NODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: OffscreenLayer.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f81329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e7.a f81330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f81331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public vm.b f81332d;

        public b() {
            f();
        }

        public boolean a() {
            e7.a aVar = this.f81330b;
            return (aVar == null || aVar == e7.a.SRC_OVER) ? false : true;
        }

        public boolean b() {
            return this.f81331c != null;
        }

        public boolean c() {
            return this.f81332d != null;
        }

        public boolean d() {
            return (e() || a() || c() || b()) ? false : true;
        }

        public boolean e() {
            return this.f81329a < 255;
        }

        public void f() {
            this.f81329a = 255;
            this.f81330b = null;
            this.f81331c = null;
            this.f81332d = null;
        }
    }

    /* JADX INFO: compiled from: OffscreenLayer.java */
    protected enum c {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    private Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    private RectF b(RectF rectF, vm.b bVar) {
        if (this.f81306e == null) {
            this.f81306e = new RectF();
        }
        if (this.f81308g == null) {
            this.f81308g = new RectF();
        }
        this.f81306e.set(rectF);
        this.f81306e.offsetTo(rectF.left + bVar.f(), rectF.top + bVar.g());
        this.f81306e.inset(-bVar.h(), -bVar.h());
        this.f81308g.set(rectF);
        this.f81306e.union(this.f81308g);
        return this.f81306e;
    }

    private c c(Canvas canvas, b bVar) {
        if (bVar.d()) {
            return c.DIRECT;
        }
        if (!bVar.c()) {
            return c.SAVE_LAYER;
        }
        int i11 = Build.VERSION.SDK_INT;
        return (i11 < 29 || !canvas.isHardwareAccelerated()) ? c.BITMAP : i11 <= 31 ? c.BITMAP : c.RENDER_NODE;
    }

    private void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    private boolean g(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    private void h(Canvas canvas, vm.b bVar) {
        im.a aVar;
        RectF rectF = this.f81305d;
        if (rectF == null || this.f81313l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFB = b(rectF, bVar);
        if (this.f81307f == null) {
            this.f81307f = new Rect();
        }
        this.f81307f.set((int) Math.floor(rectFB.left), (int) Math.floor(rectFB.top), (int) Math.ceil(rectFB.right), (int) Math.ceil(rectFB.bottom));
        float[] fArr = this.f81318q;
        float f11 = fArr != null ? fArr[0] : 1.0f;
        float f12 = fArr != null ? fArr[4] : 1.0f;
        if (this.f81309h == null) {
            this.f81309h = new RectF();
        }
        this.f81309h.set(rectFB.left * f11, rectFB.top * f12, rectFB.right * f11, rectFB.bottom * f12);
        if (this.f81310i == null) {
            this.f81310i = new Rect();
        }
        this.f81310i.set(0, 0, Math.round(this.f81309h.width()), Math.round(this.f81309h.height()));
        if (g(this.f81319r, this.f81309h)) {
            Bitmap bitmap = this.f81319r;
            if (bitmap != null) {
                d(bitmap);
            }
            Bitmap bitmap2 = this.f81320s;
            if (bitmap2 != null) {
                d(bitmap2);
            }
            this.f81319r = a(this.f81309h, Bitmap.Config.ARGB_8888);
            this.f81320s = a(this.f81309h, Bitmap.Config.ALPHA_8);
            this.f81321t = new Canvas(this.f81319r);
            this.f81322u = new Canvas(this.f81320s);
        } else {
            Canvas canvas2 = this.f81321t;
            if (canvas2 == null || this.f81322u == null || (aVar = this.f81316o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f81310i, aVar);
            this.f81322u.drawRect(this.f81310i, this.f81316o);
        }
        if (this.f81320s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f81323v == null) {
            this.f81323v = new im.a(1);
        }
        RectF rectF2 = this.f81305d;
        this.f81322u.drawBitmap(this.f81313l, Math.round((rectF2.left - rectFB.left) * f11), Math.round((rectF2.top - rectFB.top) * f12), (Paint) null);
        if (this.f81324w == null || this.f81325x != bVar.h()) {
            float fH = (bVar.h() * (f11 + f12)) / 2.0f;
            if (fH > 0.0f) {
                this.f81324w = new BlurMaskFilter(fH, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f81324w = null;
            }
            this.f81325x = bVar.h();
        }
        this.f81323v.setColor(bVar.e());
        if (bVar.h() > 0.0f) {
            this.f81323v.setMaskFilter(this.f81324w);
        } else {
            this.f81323v.setMaskFilter(null);
        }
        this.f81323v.setFilterBitmap(true);
        this.f81321t.drawBitmap(this.f81320s, Math.round(bVar.f() * f11), Math.round(bVar.g() * f12), this.f81323v);
        canvas.drawBitmap(this.f81319r, this.f81310i, this.f81307f, this.f81312k);
    }

    private void i(Canvas canvas, vm.b bVar) {
        if (this.f81326y == null || this.f81327z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f81318q;
        float f11 = fArr != null ? fArr[0] : 1.0f;
        float f12 = fArr != null ? fArr[4] : 1.0f;
        vm.b bVar2 = this.A;
        if (bVar2 == null || !bVar.j(bVar2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(bVar.e(), PorterDuff.Mode.SRC_IN));
            if (bVar.h() > 0.0f) {
                float fH = (bVar.h() * (f11 + f12)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fH, fH, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f81327z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.A = bVar;
        }
        RectF rectFB = b(this.f81305d, bVar);
        RectF rectF = new RectF(rectFB.left * f11, rectFB.top * f12, rectFB.right * f11, rectFB.bottom * f12);
        this.f81327z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f81327z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (bVar.f() * f11), (-rectF.top) + (bVar.g() * f12));
        recordingCanvasBeginRecording.drawRenderNode(this.f81326y);
        this.f81327z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f81327z);
        canvas.restore();
    }

    public void e() {
        if (this.f81302a == null || this.f81303b == null || this.f81318q == null || this.f81305d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int i11 = a.f81328a[this.f81304c.ordinal()];
        if (i11 == 1 || i11 == 2) {
            this.f81302a.restore();
        } else if (i11 != 3) {
            if (i11 == 4) {
                if (this.f81326y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f81302a.save();
                Canvas canvas = this.f81302a;
                float[] fArr = this.f81318q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f81326y.endRecording();
                if (this.f81303b.c()) {
                    i(this.f81302a, this.f81303b.f81332d);
                }
                this.f81302a.drawRenderNode(this.f81326y);
                this.f81302a.restore();
            }
        } else {
            if (this.f81313l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f81303b.c()) {
                h(this.f81302a, this.f81303b.f81332d);
            }
            if (this.f81315n == null) {
                this.f81315n = new Rect();
            }
            this.f81315n.set(0, 0, (int) (this.f81305d.width() * this.f81318q[0]), (int) (this.f81305d.height() * this.f81318q[4]));
            this.f81302a.drawBitmap(this.f81313l, this.f81315n, this.f81305d, this.f81312k);
        }
        this.f81302a = null;
    }

    public boolean f() {
        return this.f81304c == c.RENDER_NODE;
    }

    public Canvas j(Canvas canvas, RectF rectF, b bVar) {
        if (this.f81302a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f81318q == null) {
            this.f81318q = new float[9];
        }
        if (this.f81317p == null) {
            this.f81317p = new Matrix();
        }
        canvas.getMatrix(this.f81317p);
        this.f81317p.getValues(this.f81318q);
        float[] fArr = this.f81318q;
        float f11 = fArr[0];
        float f12 = fArr[4];
        if (this.f81311j == null) {
            this.f81311j = new RectF();
        }
        this.f81311j.set(rectF.left * f11, rectF.top * f12, rectF.right * f11, rectF.bottom * f12);
        this.f81302a = canvas;
        this.f81303b = bVar;
        this.f81304c = c(canvas, bVar);
        if (this.f81305d == null) {
            this.f81305d = new RectF();
        }
        this.f81305d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f81312k == null) {
            this.f81312k = new im.a();
        }
        this.f81312k.reset();
        int i11 = a.f81328a[this.f81304c.ordinal()];
        if (i11 == 1) {
            canvas.save();
            return canvas;
        }
        if (i11 == 2) {
            this.f81312k.setAlpha(bVar.f81329a);
            this.f81312k.setColorFilter(bVar.f81331c);
            if (bVar.a()) {
                e7.e.b(this.f81312k, bVar.f81330b);
            }
            m.m(canvas, rectF, this.f81312k);
            return canvas;
        }
        if (i11 == 3) {
            if (this.f81316o == null) {
                im.a aVar = new im.a();
                this.f81316o = aVar;
                aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (g(this.f81313l, this.f81311j)) {
                Bitmap bitmap = this.f81313l;
                if (bitmap != null) {
                    d(bitmap);
                }
                this.f81313l = a(this.f81311j, Bitmap.Config.ARGB_8888);
                this.f81314m = new Canvas(this.f81313l);
            } else {
                Canvas canvas2 = this.f81314m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(B);
                this.f81314m.drawRect(-1.0f, -1.0f, this.f81311j.width() + 1.0f, this.f81311j.height() + 1.0f, this.f81316o);
            }
            e7.e.b(this.f81312k, bVar.f81330b);
            this.f81312k.setColorFilter(bVar.f81331c);
            this.f81312k.setAlpha(bVar.f81329a);
            Canvas canvas3 = this.f81314m;
            canvas3.scale(f11, f12);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (i11 != 4) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f81326y == null) {
            this.f81326y = m3.a("OffscreenLayer.main");
        }
        if (bVar.c() && this.f81327z == null) {
            this.f81327z = m3.a("OffscreenLayer.shadow");
            this.A = null;
        }
        if (bVar.a() || bVar.b()) {
            if (this.f81312k == null) {
                this.f81312k = new im.a();
            }
            this.f81312k.reset();
            e7.e.b(this.f81312k, bVar.f81330b);
            this.f81312k.setColorFilter(bVar.f81331c);
            this.f81326y.setUseCompositingLayer(true, this.f81312k);
            if (bVar.c()) {
                RenderNode renderNode = this.f81327z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f81312k);
            }
        }
        this.f81326y.setAlpha(bVar.f81329a / 255.0f);
        if (bVar.c()) {
            RenderNode renderNode2 = this.f81327z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(bVar.f81329a / 255.0f);
        }
        this.f81326y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f81326y;
        RectF rectF2 = this.f81311j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f81326y.beginRecording((int) this.f81311j.width(), (int) this.f81311j.height());
        recordingCanvasBeginRecording.setMatrix(B);
        recordingCanvasBeginRecording.scale(f11, f12);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
