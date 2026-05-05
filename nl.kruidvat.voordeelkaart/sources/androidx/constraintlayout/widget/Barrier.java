package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private w6.a f5721l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void x(w6.e eVar, int i11, boolean z11) {
        this.f5720k = i11;
        if (z11) {
            int i12 = this.f5719j;
            if (i12 == 5) {
                this.f5720k = 1;
            } else if (i12 == 6) {
                this.f5720k = 0;
            }
        } else {
            int i13 = this.f5719j;
            if (i13 == 5) {
                this.f5720k = 0;
            } else if (i13 == 6) {
                this.f5720k = 1;
            }
        }
        if (eVar instanceof w6.a) {
            ((w6.a) eVar).H1(this.f5720k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f5721l.B1();
    }

    public int getMargin() {
        return this.f5721l.D1();
    }

    public int getType() {
        return this.f5719j;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f5721l = new w6.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.f6059l1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.f6048k1) {
                    this.f5721l.G1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == j.f6070m1) {
                    this.f5721l.I1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5792d = this.f5721l;
        w();
    }

    @Override // androidx.constraintlayout.widget.b
    public void p(d.a aVar, w6.j jVar, ConstraintLayout.b bVar, SparseArray<w6.e> sparseArray) {
        super.p(aVar, jVar, bVar, sparseArray);
        if (jVar instanceof w6.a) {
            w6.a aVar2 = (w6.a) jVar;
            x(aVar2, aVar.f5829e.f5861h0, ((w6.f) jVar.N()).Y1());
            aVar2.G1(aVar.f5829e.f5877p0);
            aVar2.I1(aVar.f5829e.f5863i0);
        }
    }

    @Override // androidx.constraintlayout.widget.b
    public void q(w6.e eVar, boolean z11) {
        x(eVar, this.f5719j, z11);
    }

    public void setAllowsGoneWidget(boolean z11) {
        this.f5721l.G1(z11);
    }

    public void setDpMargin(int i11) {
        this.f5721l.I1((int) ((i11 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i11) {
        this.f5721l.I1(i11);
    }

    public void setType(int i11) {
        this.f5719j = i11;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        super.setVisibility(8);
    }
}
