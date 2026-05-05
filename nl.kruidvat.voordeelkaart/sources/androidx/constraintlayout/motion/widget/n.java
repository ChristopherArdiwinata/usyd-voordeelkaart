package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* JADX INFO: compiled from: MotionHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends androidx.constraintlayout.widget.b implements p.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f5477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected View[] f5478m;

    public n(Context context) {
        super(context);
        this.f5475j = false;
        this.f5476k = false;
    }

    public float getProgress() {
        return this.f5477l;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.f6033i8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == androidx.constraintlayout.widget.j.f6055k8) {
                    this.f5475j = typedArrayObtainStyledAttributes.getBoolean(index, this.f5475j);
                } else if (index == androidx.constraintlayout.widget.j.f6044j8) {
                    this.f5476k = typedArrayObtainStyledAttributes.getBoolean(index, this.f5476k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(View view, float f11) {
    }

    public boolean x() {
        return false;
    }

    public boolean y() {
        return this.f5476k;
    }

    public boolean z() {
        return this.f5475j;
    }

    public void setProgress(float f11) {
        this.f5477l = f11;
        int i11 = 0;
        if (this.f5790b > 0) {
            this.f5478m = n((ConstraintLayout) getParent());
            while (i11 < this.f5790b) {
                setProgress(this.f5478m[i11], f11);
                i11++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i11 < childCount) {
            View childAt = viewGroup.getChildAt(i11);
            if (!(childAt instanceof n)) {
                setProgress(childAt, f11);
            }
            i11++;
        }
    }

    public n(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5475j = false;
        this.f5476k = false;
        o(attributeSet);
    }

    public n(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5475j = false;
        this.f5476k = false;
        o(attributeSet);
    }

    public void A(p pVar) {
    }

    public void B(Canvas canvas) {
    }

    public void C(Canvas canvas) {
    }

    public void D(p pVar, HashMap<View, m> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.p.j
    public void b(p pVar, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.p.j
    public void c(p pVar, int i11, int i12) {
    }

    @Override // androidx.constraintlayout.motion.widget.p.j
    public void a(p pVar, int i11, int i12, float f11) {
    }

    @Override // androidx.constraintlayout.motion.widget.p.j
    public void d(p pVar, int i11, boolean z11, float f11) {
    }
}
