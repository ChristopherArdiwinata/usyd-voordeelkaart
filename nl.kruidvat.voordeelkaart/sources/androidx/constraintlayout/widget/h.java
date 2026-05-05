package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import w6.e;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f5930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5931c;

    public h(Context context) {
        super(context);
        this.f5929a = -1;
        this.f5930b = null;
        this.f5931c = 4;
        a(null);
    }

    private void a(AttributeSet attributeSet) {
        super.setVisibility(this.f5931c);
        this.f5929a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.R2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.S2) {
                    this.f5929a = typedArrayObtainStyledAttributes.getResourceId(index, this.f5929a);
                } else if (index == j.T2) {
                    this.f5931c = typedArrayObtainStyledAttributes.getInt(index, this.f5931c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f5930b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f5930b.getLayoutParams();
        bVar2.f5766v0.q1(0);
        e.b bVarC = bVar.f5766v0.C();
        e.b bVar3 = e.b.FIXED;
        if (bVarC != bVar3) {
            bVar.f5766v0.r1(bVar2.f5766v0.a0());
        }
        if (bVar.f5766v0.X() != bVar3) {
            bVar.f5766v0.S0(bVar2.f5766v0.z());
        }
        bVar2.f5766v0.q1(8);
    }

    public void c(ConstraintLayout constraintLayout) {
        if (this.f5929a == -1 && !isInEditMode()) {
            setVisibility(this.f5931c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f5929a);
        this.f5930b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f5742j0 = true;
            this.f5930b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f5930b;
    }

    public int getEmptyVisibility() {
        return this.f5931c;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i11) {
        View viewFindViewById;
        if (this.f5929a == i11) {
            return;
        }
        View view = this.f5930b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f5930b.getLayoutParams()).f5742j0 = false;
            this.f5930b = null;
        }
        this.f5929a = i11;
        if (i11 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i11)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i11) {
        this.f5931c = i11;
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5929a = -1;
        this.f5930b = null;
        this.f5931c = 4;
        a(attributeSet);
    }

    public h(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5929a = -1;
        this.f5930b = null;
        this.f5931c = 4;
        a(attributeSet);
    }
}
