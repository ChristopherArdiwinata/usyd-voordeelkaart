package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.view.m;
import b1.y0;
import b1.z1;

/* JADX INFO: compiled from: PreviewTransformation.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final m.e f4203i = m.e.FILL_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Size f4204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f4205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f4207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m.e f4211h = f4203i;

    /* JADX INFO: compiled from: PreviewTransformation.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4212a;

        static {
            int[] iArr = new int[m.e.values().length];
            f4212a = iArr;
            try {
                iArr[m.e.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4212a[m.e.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4212a[m.e.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4212a[m.e.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4212a[m.e.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4212a[m.e.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    f() {
    }

    private static RectF b(RectF rectF, float f11) {
        float f12 = f11 + f11;
        return new RectF(f12 - rectF.right, rectF.top, f12 - rectF.left, rectF.bottom);
    }

    private int e() {
        return !this.f4210g ? this.f4206c : -j1.c.b(this.f4208e);
    }

    private Size f() {
        return j1.w.i(this.f4206c) ? new Size(this.f4205b.height(), this.f4205b.width()) : new Size(this.f4205b.width(), this.f4205b.height());
    }

    private RectF l(Size size, int i11) {
        n7.g.i(m());
        Matrix matrixJ = j(size, i11);
        RectF rectF = new RectF(0.0f, 0.0f, this.f4204a.getWidth(), this.f4204a.getHeight());
        matrixJ.mapRect(rectF);
        return rectF;
    }

    private boolean m() {
        return (this.f4205b == null || this.f4204a == null || !(!this.f4210g || this.f4208e != -1)) ? false : true;
    }

    private static void p(Matrix matrix, RectF rectF, RectF rectF2, m.e eVar) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f4212a[eVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                y0.c("PreviewTransform", "Unexpected crop rect: " + eVar);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (eVar == m.e.FIT_CENTER || eVar == m.e.FIT_START || eVar == m.e.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    Bitmap a(Bitmap bitmap, Size size, int i11) {
        if (!m()) {
            return bitmap;
        }
        Matrix matrixK = k();
        RectF rectFL = l(size, i11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixK);
        matrix.postScale(rectFL.width() / this.f4204a.getWidth(), rectFL.height() / this.f4204a.getHeight());
        matrix.postTranslate(rectFL.left, rectFL.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    Matrix c(Size size, int i11, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i11).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    RectF d(Size size, int i11) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeF = f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.f4211h);
        matrix.mapRect(rectF2);
        return i11 == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    m.e g() {
        return this.f4211h;
    }

    Matrix h(Size size, int i11) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f4207d);
        matrix.postConcat(j(size, i11));
        return matrix;
    }

    Rect i() {
        return this.f4205b;
    }

    Matrix j(Size size, int i11) {
        n7.g.i(m());
        Matrix matrixD = j1.w.d(new RectF(this.f4205b), n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : d(size, i11), this.f4206c);
        if (this.f4209f && this.f4210g) {
            if (j1.w.i(this.f4206c)) {
                matrixD.preScale(1.0f, -1.0f, this.f4205b.centerX(), this.f4205b.centerY());
                return matrixD;
            }
            matrixD.preScale(-1.0f, 1.0f, this.f4205b.centerX(), this.f4205b.centerY());
        }
        return matrixD;
    }

    Matrix k() {
        n7.g.i(m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f4204a.getWidth(), this.f4204a.getHeight());
        return j1.w.d(rectF, rectF, e());
    }

    boolean n(Size size) {
        return j1.w.k(size, true, f(), false);
    }

    void o(int i11, int i12) {
        if (this.f4210g) {
            this.f4206c = i11;
            this.f4208e = i12;
        }
    }

    void q(m.e eVar) {
        this.f4211h = eVar;
    }

    void r(z1.h hVar, Size size, boolean z11) {
        y0.a("PreviewTransform", "Transformation info set: " + hVar + " " + size + " " + z11);
        this.f4205b = hVar.a();
        this.f4206c = hVar.b();
        this.f4208e = hVar.d();
        this.f4204a = size;
        this.f4209f = z11;
        this.f4210g = hVar.e();
        this.f4207d = hVar.c();
    }

    void s(Size size, int i11, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            y0.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z11 = false;
                boolean z12 = (!this.f4210g || display == null || display.getRotation() == this.f4208e) ? false : true;
                if (!this.f4210g && e() != 0) {
                    z11 = true;
                }
                if (z12 || z11) {
                    y0.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFL = l(size, i11);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFL.width() / this.f4204a.getWidth());
            view.setScaleY(rectFL.height() / this.f4204a.getHeight());
            view.setTranslationX(rectFL.left - view.getLeft());
            view.setTranslationY(rectFL.top - view.getTop());
        }
    }
}
