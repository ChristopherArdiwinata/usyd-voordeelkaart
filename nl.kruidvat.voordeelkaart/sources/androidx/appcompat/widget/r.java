package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppCompatRatingBar.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3700a;

    public r(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        Bitmap bitmapB = this.f3700a.b();
        if (bitmapB != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapB.getWidth() * getNumStars(), i11, 0), getMeasuredHeight());
        }
    }

    public r(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.L);
    }

    public r(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        n0.a(this, getContext());
        p pVar = new p(this);
        this.f3700a = pVar;
        pVar.c(attributeSet, i11);
    }
}
