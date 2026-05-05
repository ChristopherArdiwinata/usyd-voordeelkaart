package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.adyen.threeds2.R;
import kl.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: RoundCornerImageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 72\u00020\u0001:\u00018B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0015¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R*\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010'\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R*\u0010.\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00106\u001a\u00020/2\u0006\u0010\u001c\u001a\u00020/8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/RoundCornerImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "typedArrayAttrs", "Ll30/j0;", "c", "(Landroid/content/res/TypedArray;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "d", "Landroid/graphics/Paint;", "strokePaint", "", "value", "e", "F", "getRadius", "()F", "setRadius", "(F)V", "radius", "f", "getStrokeWidth", "setStrokeWidth", "strokeWidth", "g", "I", "getStrokeColor", "()I", "setStrokeColor", "(I)V", "strokeColor", "", "h", "Z", "getBorderEnabled", "()Z", "setBorderEnabled", "(Z)V", "borderEnabled", "i", "a", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RoundCornerImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint strokePaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float radius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float strokeWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int strokeColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean borderEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void c(TypedArray typedArrayAttrs) {
        try {
            setStrokeColor(typedArrayAttrs.getColor(j.f44886c, -16777216));
            setStrokeWidth(typedArrayAttrs.getDimension(j.f44887d, 4.0f));
            setRadius(typedArrayAttrs.getDimension(j.f44885b, 9.0f));
        } finally {
            typedArrayAttrs.recycle();
        }
    }

    public final boolean getBorderEnabled() {
        return this.borderEnabled;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        s.i(canvas, "canvas");
        if (!this.borderEnabled) {
            super.onDraw(canvas);
            return;
        }
        float f11 = this.strokeWidth;
        float f12 = 2;
        RectF rectF = new RectF(f11 / f12, f11 / f12, getWidth() - (this.strokeWidth / f12), getHeight() - (this.strokeWidth / f12));
        this.strokePaint.reset();
        if (this.strokeWidth > 0.0f) {
            this.strokePaint.setStyle(Paint.Style.STROKE);
            this.strokePaint.setAntiAlias(true);
            this.strokePaint.setColor(this.strokeColor);
            this.strokePaint.setStrokeWidth(this.strokeWidth);
            float f13 = this.radius;
            canvas.drawRoundRect(rectF, f13, f13, this.strokePaint);
        }
        Path path = new Path();
        float f14 = this.radius;
        path.addRoundRect(rectF, f14, f14, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float f11 = this.strokeWidth;
        super.onMeasure(widthMeasureSpec + (((int) f11) * 2), heightMeasureSpec + (((int) f11) * 2));
    }

    public final void setBorderEnabled(boolean z11) {
        this.borderEnabled = z11;
        invalidate();
    }

    public final void setRadius(float f11) {
        this.radius = f11;
        invalidate();
    }

    public final void setStrokeColor(int i11) {
        this.strokeColor = i11;
        invalidate();
    }

    public final void setStrokeWidth(float f11) {
        this.strokeWidth = f11;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ RoundCornerImageView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        this.strokePaint = new Paint();
        this.borderEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j.f44884a, 0, 0);
        s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        c(typedArrayObtainStyledAttributes);
    }
}
