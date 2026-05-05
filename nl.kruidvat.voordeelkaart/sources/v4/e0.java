package v4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidCanvas.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\"\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u00020(*\u00020 ¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J7\u00100\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u00101JG\u00104\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u00105J'\u00108\u001a\u00020\u00042\u0006\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u00109JO\u0010>\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010AJ'\u0010E\u001a\u00020\u00042\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020+2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010FJ?\u0010M\u001a\u00020\u00042\u0006\u0010C\u001a\u00020B2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020G2\u0006\u0010L\u001a\u00020I2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010\u0003J\u000f\u0010P\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010\u0003R,\u0010Y\u001a\u00060Qj\u0002`R8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bX\u0010\u0003\u001a\u0004\bS\u0010U\"\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010[¨\u0006^"}, d2 = {"Lv4/e0;", "Lv4/l1;", "<init>", "()V", "Ll30/j0;", "q", "n", "Lu4/g;", "bounds", "Lv4/o3;", "paint", "h", "(Lu4/g;Lv4/o3;)V", "", "dx", "dy", "d", "(FF)V", "sx", "sy", "f", "degrees", "p", "(F)V", "Lv4/k3;", "matrix", "t", "([F)V", "left", "top", "right", "bottom", "Lv4/q1;", "clipOp", "c", "(FFFFI)V", "Lv4/q3;", "path", "e", "(Lv4/q3;I)V", "Landroid/graphics/Region$Op;", "z", "(I)Landroid/graphics/Region$Op;", "Lu4/e;", "p1", "p2", "u", "(JJLv4/o3;)V", "y", "(FFFFLv4/o3;)V", "radiusX", "radiusY", "v", "(FFFFFFLv4/o3;)V", "center", "radius", "w", "(JFLv4/o3;)V", "startAngle", "sweepAngle", "", "useCenter", "m", "(FFFFFFZLv4/o3;)V", "i", "(Lv4/q3;Lv4/o3;)V", "Lv4/f3;", "image", "topLeftOffset", "r", "(Lv4/f3;JLv4/o3;)V", "Ll6/o;", "srcOffset", "Ll6/s;", "srcSize", "dstOffset", "dstSize", "g", "(Lv4/f3;JJJJLv4/o3;)V", "o", "s", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "a", "Landroid/graphics/Canvas;", "()Landroid/graphics/Canvas;", "b", "(Landroid/graphics/Canvas;)V", "getInternalCanvas$annotations", "internalCanvas", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "srcRect", "dstRect", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Canvas internalCanvas = f0.f79880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Rect srcRect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Rect dstRect;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Canvas getInternalCanvas() {
        return this.internalCanvas;
    }

    public final void b(Canvas canvas) {
        this.internalCanvas = canvas;
    }

    @Override // v4.l1
    public void c(float left, float top, float right, float bottom, int clipOp) {
        this.internalCanvas.clipRect(left, top, right, bottom, z(clipOp));
    }

    @Override // v4.l1
    public void d(float dx2, float dy2) {
        this.internalCanvas.translate(dx2, dy2);
    }

    @Override // v4.l1
    public void e(q3 path, int clipOp) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof s0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((s0) path).getInternalPath(), z(clipOp));
    }

    @Override // v4.l1
    public void f(float sx2, float sy2) {
        this.internalCanvas.scale(sx2, sy2);
    }

    @Override // v4.l1
    public void g(f3 image, long srcOffset, long srcSize, long dstOffset, long dstSize, o3 paint) {
        if (this.srcRect == null) {
            this.srcRect = new Rect();
            this.dstRect = new Rect();
        }
        Canvas canvas = this.internalCanvas;
        Bitmap bitmapB = o0.b(image);
        Rect rect = this.srcRect;
        kotlin.jvm.internal.s.f(rect);
        rect.left = l6.o.i(srcOffset);
        rect.top = l6.o.j(srcOffset);
        rect.right = l6.o.i(srcOffset) + ((int) (srcSize >> 32));
        rect.bottom = l6.o.j(srcOffset) + ((int) (srcSize & 4294967295L));
        l30.j0 j0Var = l30.j0.f45804a;
        Rect rect2 = this.dstRect;
        kotlin.jvm.internal.s.f(rect2);
        rect2.left = l6.o.i(dstOffset);
        rect2.top = l6.o.j(dstOffset);
        rect2.right = l6.o.i(dstOffset) + ((int) (dstSize >> 32));
        rect2.bottom = l6.o.j(dstOffset) + ((int) (dstSize & 4294967295L));
        canvas.drawBitmap(bitmapB, rect, rect2, paint.q());
    }

    @Override // v4.l1
    public void h(u4.g bounds, o3 paint) {
        this.internalCanvas.saveLayer(bounds.getLeft(), bounds.getTop(), bounds.getRight(), bounds.getBottom(), paint.q(), 31);
    }

    @Override // v4.l1
    public void i(q3 path, o3 paint) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof s0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((s0) path).getInternalPath(), paint.q());
    }

    @Override // v4.l1
    public void m(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, o3 paint) {
        this.internalCanvas.drawArc(left, top, right, bottom, startAngle, sweepAngle, useCenter, paint.q());
    }

    @Override // v4.l1
    public void n() {
        this.internalCanvas.restore();
    }

    @Override // v4.l1
    public void o() {
        o1.f79949a.a(this.internalCanvas, true);
    }

    @Override // v4.l1
    public void p(float degrees) {
        this.internalCanvas.rotate(degrees);
    }

    @Override // v4.l1
    public void q() {
        this.internalCanvas.save();
    }

    @Override // v4.l1
    public void r(f3 image, long topLeftOffset, o3 paint) {
        this.internalCanvas.drawBitmap(o0.b(image), Float.intBitsToFloat((int) (topLeftOffset >> 32)), Float.intBitsToFloat((int) (topLeftOffset & 4294967295L)), paint.q());
    }

    @Override // v4.l1
    public void s() {
        o1.f79949a.a(this.internalCanvas, false);
    }

    @Override // v4.l1
    public void t(float[] matrix) {
        if (l3.a(matrix)) {
            return;
        }
        Matrix matrix2 = new Matrix();
        p0.a(matrix2, matrix);
        this.internalCanvas.concat(matrix2);
    }

    @Override // v4.l1
    public void u(long p12, long p22, o3 paint) {
        this.internalCanvas.drawLine(Float.intBitsToFloat((int) (p12 >> 32)), Float.intBitsToFloat((int) (p12 & 4294967295L)), Float.intBitsToFloat((int) (p22 >> 32)), Float.intBitsToFloat((int) (p22 & 4294967295L)), paint.q());
    }

    @Override // v4.l1
    public void v(float left, float top, float right, float bottom, float radiusX, float radiusY, o3 paint) {
        this.internalCanvas.drawRoundRect(left, top, right, bottom, radiusX, radiusY, paint.q());
    }

    @Override // v4.l1
    public void w(long center, float radius, o3 paint) {
        this.internalCanvas.drawCircle(Float.intBitsToFloat((int) (center >> 32)), Float.intBitsToFloat((int) (center & 4294967295L)), radius, paint.q());
    }

    @Override // v4.l1
    public void y(float left, float top, float right, float bottom, o3 paint) {
        this.internalCanvas.drawRect(left, top, right, bottom, paint.q());
    }

    public final Region.Op z(int i11) {
        return q1.d(i11, q1.INSTANCE.a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }
}
