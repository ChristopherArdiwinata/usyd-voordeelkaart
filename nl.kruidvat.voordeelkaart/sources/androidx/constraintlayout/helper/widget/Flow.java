package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.constraintlayout.widget.j;
import androidx.constraintlayout.widget.m;
import w6.e;
import w6.g;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f5319l;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.m, androidx.constraintlayout.widget.b
    protected void o(AttributeSet attributeSet) {
        super.o(attributeSet);
        this.f5319l = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.W0) {
                    this.f5319l.K2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.X0) {
                    this.f5319l.P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.f6015h1) {
                    this.f5319l.U1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.f6026i1) {
                    this.f5319l.R1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.Y0) {
                    this.f5319l.S1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.Z0) {
                    this.f5319l.V1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.f5936a1) {
                    this.f5319l.T1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.f5948b1) {
                    this.f5319l.Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.H1) {
                    this.f5319l.P2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.f6191x1) {
                    this.f5319l.E2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.G1) {
                    this.f5319l.O2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.f6125r1) {
                    this.f5319l.y2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.f6213z1) {
                    this.f5319l.G2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.f6147t1) {
                    this.f5319l.A2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.B1) {
                    this.f5319l.I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == j.f6169v1) {
                    this.f5319l.C2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == j.f6114q1) {
                    this.f5319l.x2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == j.f6202y1) {
                    this.f5319l.F2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == j.f6136s1) {
                    this.f5319l.z2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == j.A1) {
                    this.f5319l.H2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == j.E1) {
                    this.f5319l.M2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == j.f6158u1) {
                    this.f5319l.B2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == j.D1) {
                    this.f5319l.L2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == j.f6180w1) {
                    this.f5319l.D2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.F1) {
                    this.f5319l.N2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == j.C1) {
                    this.f5319l.J2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5792d = this.f5319l;
        w();
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    protected void onMeasure(int i11, int i12) {
        x(this.f5319l, i11, i12);
    }

    @Override // androidx.constraintlayout.widget.b
    public void p(d.a aVar, w6.j jVar, ConstraintLayout.b bVar, SparseArray<e> sparseArray) {
        super.p(aVar, jVar, bVar, sparseArray);
        if (jVar instanceof g) {
            g gVar = (g) jVar;
            int i11 = bVar.Z;
            if (i11 != -1) {
                gVar.K2(i11);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.b
    public void q(e eVar, boolean z11) {
        this.f5319l.A1(z11);
    }

    public void setFirstHorizontalBias(float f11) {
        this.f5319l.x2(f11);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i11) {
        this.f5319l.y2(i11);
        requestLayout();
    }

    public void setFirstVerticalBias(float f11) {
        this.f5319l.z2(f11);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i11) {
        this.f5319l.A2(i11);
        requestLayout();
    }

    public void setHorizontalAlign(int i11) {
        this.f5319l.B2(i11);
        requestLayout();
    }

    public void setHorizontalBias(float f11) {
        this.f5319l.C2(f11);
        requestLayout();
    }

    public void setHorizontalGap(int i11) {
        this.f5319l.D2(i11);
        requestLayout();
    }

    public void setHorizontalStyle(int i11) {
        this.f5319l.E2(i11);
        requestLayout();
    }

    public void setLastHorizontalBias(float f11) {
        this.f5319l.F2(f11);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i11) {
        this.f5319l.G2(i11);
        requestLayout();
    }

    public void setLastVerticalBias(float f11) {
        this.f5319l.H2(f11);
        requestLayout();
    }

    public void setLastVerticalStyle(int i11) {
        this.f5319l.I2(i11);
        requestLayout();
    }

    public void setMaxElementsWrap(int i11) {
        this.f5319l.J2(i11);
        requestLayout();
    }

    public void setOrientation(int i11) {
        this.f5319l.K2(i11);
        requestLayout();
    }

    public void setPadding(int i11) {
        this.f5319l.P1(i11);
        requestLayout();
    }

    public void setPaddingBottom(int i11) {
        this.f5319l.Q1(i11);
        requestLayout();
    }

    public void setPaddingLeft(int i11) {
        this.f5319l.S1(i11);
        requestLayout();
    }

    public void setPaddingRight(int i11) {
        this.f5319l.T1(i11);
        requestLayout();
    }

    public void setPaddingTop(int i11) {
        this.f5319l.V1(i11);
        requestLayout();
    }

    public void setVerticalAlign(int i11) {
        this.f5319l.L2(i11);
        requestLayout();
    }

    public void setVerticalBias(float f11) {
        this.f5319l.M2(f11);
        requestLayout();
    }

    public void setVerticalGap(int i11) {
        this.f5319l.N2(i11);
        requestLayout();
    }

    public void setVerticalStyle(int i11) {
        this.f5319l.O2(i11);
        requestLayout();
    }

    public void setWrapMode(int i11) {
        this.f5319l.P2(i11);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.m
    public void x(w6.m mVar, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            mVar.J1(mode, size, mode2, size2);
            setMeasuredDimension(mVar.E1(), mVar.D1());
        }
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
