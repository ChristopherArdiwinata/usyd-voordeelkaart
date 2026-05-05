package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f4281h = {R.attr.colorBackground};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f4282i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f4287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Rect f4288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f4289g;

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f4290a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(int i11, int i12, int i13, int i14) {
            CardView.this.f4288f.set(i11, i12, i13, i14);
            CardView cardView = CardView.this;
            Rect rect = cardView.f4287e;
            CardView.super.setPadding(i11 + rect.left, i12 + rect.top, i13 + rect.right, i14 + rect.bottom);
        }

        @Override // androidx.cardview.widget.b
        public void b(Drawable drawable) {
            this.f4290a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public boolean c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public Drawable d() {
            return this.f4290a;
        }

        @Override // androidx.cardview.widget.b
        public boolean e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public View f() {
            return CardView.this;
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        f4282i = aVar;
        aVar.l();
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f4282i.e(this.f4289g);
    }

    public float getCardElevation() {
        return f4282i.i(this.f4289g);
    }

    public int getContentPaddingBottom() {
        return this.f4287e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f4287e.left;
    }

    public int getContentPaddingRight() {
        return this.f4287e.right;
    }

    public int getContentPaddingTop() {
        return this.f4287e.top;
    }

    public float getMaxCardElevation() {
        return f4282i.d(this.f4289g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f4284b;
    }

    public float getRadius() {
        return f4282i.b(this.f4289g);
    }

    public boolean getUseCompatPadding() {
        return this.f4283a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        if (f4282i instanceof androidx.cardview.widget.a) {
            super.onMeasure(i11, i12);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.m(this.f4289g)), View.MeasureSpec.getSize(i11)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i12);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i12 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.f(this.f4289g)), View.MeasureSpec.getSize(i12)), mode2);
        }
        super.onMeasure(i11, i12);
    }

    public void setCardBackgroundColor(int i11) {
        f4282i.n(this.f4289g, ColorStateList.valueOf(i11));
    }

    public void setCardElevation(float f11) {
        f4282i.c(this.f4289g, f11);
    }

    public void setContentPadding(int i11, int i12, int i13, int i14) {
        this.f4287e.set(i11, i12, i13, i14);
        f4282i.k(this.f4289g);
    }

    public void setMaxCardElevation(float f11) {
        f4282i.o(this.f4289g, f11);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i11) {
        this.f4286d = i11;
        super.setMinimumHeight(i11);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i11) {
        this.f4285c = i11;
        super.setMinimumWidth(i11);
    }

    public void setPreventCornerOverlap(boolean z11) {
        if (z11 != this.f4284b) {
            this.f4284b = z11;
            f4282i.g(this.f4289g);
        }
    }

    public void setRadius(float f11) {
        f4282i.a(this.f4289g, f11);
    }

    public void setUseCompatPadding(boolean z11) {
        if (this.f4283a != z11) {
            this.f4283a = z11;
            f4282i.j(this.f4289g);
        }
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e2.a.f24687a);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f4282i.n(this.f4289g, colorStateList);
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i11);
        Rect rect = new Rect();
        this.f4287e = rect;
        this.f4288f = new Rect();
        a aVar = new a();
        this.f4289g = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e2.d.f24691a, i11, e2.c.f24690a);
        int i12 = e2.d.f24694d;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(i12);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f4281h);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(e2.b.f24689b);
            } else {
                color = getResources().getColor(e2.b.f24688a);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(e2.d.f24695e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(e2.d.f24696f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(e2.d.f24697g, 0.0f);
        this.f4283a = typedArrayObtainStyledAttributes.getBoolean(e2.d.f24699i, false);
        this.f4284b = typedArrayObtainStyledAttributes.getBoolean(e2.d.f24698h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24700j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24702l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24704n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24703m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24701k, dimensionPixelSize);
        float f11 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f4285c = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24692b, 0);
        this.f4286d = typedArrayObtainStyledAttributes.getDimensionPixelSize(e2.d.f24693c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f4282i.h(aVar, context, colorStateList, dimension, dimension2, f11);
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i11, int i12, int i13, int i14) {
    }
}
