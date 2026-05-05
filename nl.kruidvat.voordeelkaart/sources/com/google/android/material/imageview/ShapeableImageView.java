package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import ns.c;
import qs.h;
import qs.l;
import qs.m;
import qs.o;
import xr.k;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends AppCompatImageView implements o {
    private static final int B = k.A;
    private boolean A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f17806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f17807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f17808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f17809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f17810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Path f17811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f17812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h f17813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f17814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f17815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Path f17816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f17817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f17819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f17820r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f17821x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f17822y;

    class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f17823a = new Rect();

        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f17814l == null) {
                return;
            }
            if (ShapeableImageView.this.f17813k == null) {
                ShapeableImageView.this.f17813k = new h(ShapeableImageView.this.f17814l);
            }
            ShapeableImageView.this.f17807e.round(this.f17823a);
            ShapeableImageView.this.f17813k.setBounds(this.f17823a);
            ShapeableImageView.this.f17813k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    private void g(Canvas canvas) {
        if (this.f17812j == null) {
            return;
        }
        this.f17809g.setStrokeWidth(this.f17815m);
        int colorForState = this.f17812j.getColorForState(getDrawableState(), this.f17812j.getDefaultColor());
        if (this.f17815m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f17809g.setColor(colorForState);
        canvas.drawPath(this.f17811i, this.f17809g);
    }

    private boolean h() {
        return (this.f17821x == Integer.MIN_VALUE && this.f17822y == Integer.MIN_VALUE) ? false : true;
    }

    private boolean i() {
        return getLayoutDirection() == 1;
    }

    private void j(int i11, int i12) {
        this.f17807e.set(getPaddingLeft(), getPaddingTop(), i11 - getPaddingRight(), i12 - getPaddingBottom());
        this.f17806d.d(this.f17814l, 1.0f, this.f17807e, this.f17811i);
        this.f17816n.rewind();
        this.f17816n.addPath(this.f17811i);
        this.f17808f.set(0.0f, 0.0f, i11, i12);
        this.f17816n.addRect(this.f17808f, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f17820r;
    }

    public final int getContentPaddingEnd() {
        int i11 = this.f17822y;
        return i11 != Integer.MIN_VALUE ? i11 : i() ? this.f17817o : this.f17819q;
    }

    public int getContentPaddingLeft() {
        int i11;
        int i12;
        if (h()) {
            if (i() && (i12 = this.f17822y) != Integer.MIN_VALUE) {
                return i12;
            }
            if (!i() && (i11 = this.f17821x) != Integer.MIN_VALUE) {
                return i11;
            }
        }
        return this.f17817o;
    }

    public int getContentPaddingRight() {
        int i11;
        int i12;
        if (h()) {
            if (i() && (i12 = this.f17821x) != Integer.MIN_VALUE) {
                return i12;
            }
            if (!i() && (i11 = this.f17822y) != Integer.MIN_VALUE) {
                return i11;
            }
        }
        return this.f17819q;
    }

    public final int getContentPaddingStart() {
        int i11 = this.f17821x;
        return i11 != Integer.MIN_VALUE ? i11 : i() ? this.f17819q : this.f17817o;
    }

    public int getContentPaddingTop() {
        return this.f17818p;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public l getShapeAppearanceModel() {
        return this.f17814l;
    }

    public ColorStateList getStrokeColor() {
        return this.f17812j;
    }

    public float getStrokeWidth() {
        return this.f17815m;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f17816n, this.f17810h);
        g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (!this.A && isLayoutDirectionResolved()) {
            this.A = true;
            if (isPaddingRelative() || h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        j(i11, i12);
    }

    public void setContentPadding(int i11, int i12, int i13, int i14) {
        this.f17821x = Integer.MIN_VALUE;
        this.f17822y = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.f17817o) + i11, (super.getPaddingTop() - this.f17818p) + i12, (super.getPaddingRight() - this.f17819q) + i13, (super.getPaddingBottom() - this.f17820r) + i14);
        this.f17817o = i11;
        this.f17818p = i12;
        this.f17819q = i13;
        this.f17820r = i14;
    }

    public void setContentPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i11, (super.getPaddingTop() - this.f17818p) + i12, (super.getPaddingEnd() - getContentPaddingEnd()) + i13, (super.getPaddingBottom() - this.f17820r) + i14);
        this.f17817o = i() ? i13 : i11;
        this.f17818p = i12;
        if (!i()) {
            i11 = i13;
        }
        this.f17819q = i11;
        this.f17820r = i14;
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        super.setPadding(i11 + getContentPaddingLeft(), i12 + getContentPaddingTop(), i13 + getContentPaddingRight(), i14 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative(i11 + getContentPaddingStart(), i12 + getContentPaddingTop(), i13 + getContentPaddingEnd(), i14 + getContentPaddingBottom());
    }

    @Override // qs.o
    public void setShapeAppearanceModel(@NonNull l lVar) {
        this.f17814l = lVar;
        h hVar = this.f17813k;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(lVar);
        }
        j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f17812j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i11) {
        setStrokeColor(i0.a.a(getContext(), i11));
    }

    public void setStrokeWidth(float f11) {
        if (this.f17815m != f11) {
            this.f17815m = f11;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i11) {
        setStrokeWidth(getResources().getDimensionPixelSize(i11));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i11) {
        int i12 = B;
        super(ts.a.d(context, attributeSet, i11, i12), attributeSet, i11);
        this.f17806d = m.l();
        this.f17811i = new Path();
        this.A = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f17810h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f17807e = new RectF();
        this.f17808f = new RectF();
        this.f17816n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, xr.l.f88110f6, i11, i12);
        setLayerType(2, null);
        this.f17812j = c.a(context2, typedArrayObtainStyledAttributes, xr.l.f88190n6);
        this.f17815m = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88200o6, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88120g6, 0);
        this.f17817o = dimensionPixelSize;
        this.f17818p = dimensionPixelSize;
        this.f17819q = dimensionPixelSize;
        this.f17820r = dimensionPixelSize;
        this.f17817o = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88150j6, dimensionPixelSize);
        this.f17818p = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88180m6, dimensionPixelSize);
        this.f17819q = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88160k6, dimensionPixelSize);
        this.f17820r = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88130h6, dimensionPixelSize);
        this.f17821x = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88170l6, Integer.MIN_VALUE);
        this.f17822y = typedArrayObtainStyledAttributes.getDimensionPixelSize(xr.l.f88140i6, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f17809g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f17814l = l.e(context2, attributeSet, i11, i12).m();
        setOutlineProvider(new a());
    }
}
