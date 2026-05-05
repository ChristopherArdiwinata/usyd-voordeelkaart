package nx;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: SquareTextView.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55395b;

    public c(Context context) {
        super(context);
        this.f55394a = 0;
        this.f55395b = 0;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.translate(this.f55395b / 2, this.f55394a / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int iMax = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f55394a = measuredWidth - measuredHeight;
            this.f55395b = 0;
        } else {
            this.f55394a = 0;
            this.f55395b = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(iMax, iMax);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55394a = 0;
        this.f55395b = 0;
    }

    public c(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f55394a = 0;
        this.f55395b = 0;
    }
}
