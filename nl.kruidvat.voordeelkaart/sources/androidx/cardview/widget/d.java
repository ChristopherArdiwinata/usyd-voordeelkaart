package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: RoundRectDrawable.java */
/* JADX INFO: loaded from: classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f4292a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f4294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f4295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4296e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f4299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f4300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f4301j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4297f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4298g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f4302k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f4293b = new Paint(5);

    d(ColorStateList colorStateList, float f11) {
        this.f4292a = f11;
        e(colorStateList);
        this.f4294c = new RectF();
        this.f4295d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f4299h = colorStateList;
        this.f4293b.setColor(colorStateList.getColorForState(getState(), this.f4299h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f4294c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f4295d.set(rect);
        if (this.f4297f) {
            this.f4295d.inset((int) Math.ceil(e.a(this.f4296e, this.f4292a, this.f4298g)), (int) Math.ceil(e.b(this.f4296e, this.f4292a, this.f4298g)));
            this.f4294c.set(this.f4295d);
        }
    }

    public ColorStateList b() {
        return this.f4299h;
    }

    float c() {
        return this.f4296e;
    }

    public float d() {
        return this.f4292a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z11;
        Paint paint = this.f4293b;
        if (this.f4300i == null || paint.getColorFilter() != null) {
            z11 = false;
        } else {
            paint.setColorFilter(this.f4300i);
            z11 = true;
        }
        RectF rectF = this.f4294c;
        float f11 = this.f4292a;
        canvas.drawRoundRect(rectF, f11, f11, paint);
        if (z11) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f11, boolean z11, boolean z12) {
        if (f11 == this.f4296e && this.f4297f == z11 && this.f4298g == z12) {
            return;
        }
        this.f4296e = f11;
        this.f4297f = z11;
        this.f4298g = z12;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f4295d, this.f4292a);
    }

    void h(float f11) {
        if (f11 == this.f4292a) {
            return;
        }
        this.f4292a = f11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f4301j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f4299h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f4299h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z11 = colorForState != this.f4293b.getColor();
        if (z11) {
            this.f4293b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f4301j;
        if (colorStateList2 == null || (mode = this.f4302k) == null) {
            return z11;
        }
        this.f4300i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f4293b.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4293b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4301j = colorStateList;
        this.f4300i = a(colorStateList, this.f4302k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f4302k = mode;
        this.f4300i = a(this.f4301j, mode);
        invalidateSelf();
    }
}
