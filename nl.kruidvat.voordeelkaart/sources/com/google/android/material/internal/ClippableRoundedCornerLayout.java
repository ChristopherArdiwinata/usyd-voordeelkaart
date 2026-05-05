package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class ClippableRoundedCornerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Path f17833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private float[] f17834b;

    public ClippableRoundedCornerLayout(@NonNull Context context) {
        super(context);
        this.f17834b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    public void a() {
        this.f17833a = null;
        this.f17834b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        invalidate();
    }

    public void b(float f11, float f12, float f13, float f14, @NonNull float[] fArr) {
        d(new RectF(f11, f12, f13, f14), fArr);
    }

    public void c(@NonNull Rect rect, @NonNull float[] fArr) {
        b(rect.left, rect.top, rect.right, rect.bottom, fArr);
    }

    public void d(@NonNull RectF rectF, @NonNull float[] fArr) {
        if (this.f17833a == null) {
            this.f17833a = new Path();
        }
        this.f17834b = fArr;
        this.f17833a.reset();
        this.f17833a.addRoundRect(rectF, fArr, Path.Direction.CW);
        this.f17833a.close();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f17833a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f17833a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void e(@NonNull float[] fArr) {
        b(getLeft(), getTop(), getRight(), getBottom(), fArr);
    }

    @NonNull
    public float[] getCornerRadii() {
        return this.f17834b;
    }

    public ClippableRoundedCornerLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17834b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    public ClippableRoundedCornerLayout(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17834b = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }
}
