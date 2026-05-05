package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import b1.b1;

/* JADX INFO: compiled from: PreviewViewMeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
class o extends b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final PointF f4246e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f4247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f4248c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f4249d;

    o(f fVar) {
        this.f4247b = fVar;
    }

    void b(Size size, int i11) {
        Rect rect;
        j1.v.b();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f4248c) != null) {
                    this.f4249d = this.f4247b.c(size, i11, rect);
                    return;
                }
                this.f4249d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void c(Rect rect) {
        a(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f4248c = rect;
        }
    }
}
