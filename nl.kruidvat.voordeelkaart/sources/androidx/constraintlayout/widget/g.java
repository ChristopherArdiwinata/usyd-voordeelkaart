package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5928a;

    public g(Context context) {
        super(context);
        this.f5928a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z11) {
        this.f5928a = z11;
    }

    public void setGuidelineBegin(int i11) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        if (this.f5928a && bVar.f5723a == i11) {
            return;
        }
        bVar.f5723a = i11;
        setLayoutParams(bVar);
    }

    public void setGuidelineEnd(int i11) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        if (this.f5928a && bVar.f5725b == i11) {
            return;
        }
        bVar.f5725b = i11;
        setLayoutParams(bVar);
    }

    public void setGuidelinePercent(float f11) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        if (this.f5928a && bVar.f5727c == f11) {
            return;
        }
        bVar.f5727c = f11;
        setLayoutParams(bVar);
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5928a = true;
        super.setVisibility(8);
    }

    public g(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5928a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
    }
}
