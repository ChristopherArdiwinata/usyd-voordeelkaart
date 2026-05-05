package nx;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: BubbleDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f55382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Drawable f55383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55384c = -1;

    public a(Context context) {
        this.f55383b = b7.a.f(context, dx.b.f24595a);
        this.f55382a = b7.a.f(context, dx.b.f24596b);
    }

    public void a(int i11) {
        this.f55384c = i11;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f55383b.draw(canvas);
        canvas.drawColor(this.f55384c, PorterDuff.Mode.SRC_IN);
        this.f55382a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f55383b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i11, int i12, int i13, int i14) {
        this.f55383b.setBounds(i11, i12, i13, i14);
        this.f55382a.setBounds(i11, i12, i13, i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        this.f55383b.setBounds(rect);
        this.f55382a.setBounds(rect);
    }
}
