package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import d7.h;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: classes.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f3703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f3704c;

    private s0(Context context, TypedArray typedArray) {
        this.f3702a = context;
        this.f3703b = typedArray;
    }

    public static s0 t(Context context, int i11, int[] iArr) {
        return new s0(context, context.obtainStyledAttributes(i11, iArr));
    }

    public static s0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new s0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static s0 v(Context context, AttributeSet attributeSet, int[] iArr, int i11, int i12) {
        return new s0(context, context.obtainStyledAttributes(attributeSet, iArr, i11, i12));
    }

    public boolean a(int i11, boolean z11) {
        return this.f3703b.getBoolean(i11, z11);
    }

    public int b(int i11, int i12) {
        return this.f3703b.getColor(i11, i12);
    }

    public ColorStateList c(int i11) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f3703b.hasValue(i11) || (resourceId = this.f3703b.getResourceId(i11, 0)) == 0 || (colorStateListA = i0.a.a(this.f3702a, resourceId)) == null) ? this.f3703b.getColorStateList(i11) : colorStateListA;
    }

    public float d(int i11, float f11) {
        return this.f3703b.getDimension(i11, f11);
    }

    public int e(int i11, int i12) {
        return this.f3703b.getDimensionPixelOffset(i11, i12);
    }

    public int f(int i11, int i12) {
        return this.f3703b.getDimensionPixelSize(i11, i12);
    }

    public Drawable g(int i11) {
        int resourceId;
        return (!this.f3703b.hasValue(i11) || (resourceId = this.f3703b.getResourceId(i11, 0)) == 0) ? this.f3703b.getDrawable(i11) : i0.a.b(this.f3702a, resourceId);
    }

    public Drawable h(int i11) {
        int resourceId;
        if (!this.f3703b.hasValue(i11) || (resourceId = this.f3703b.getResourceId(i11, 0)) == 0) {
            return null;
        }
        return h.b().d(this.f3702a, resourceId, true);
    }

    public float i(int i11, float f11) {
        return this.f3703b.getFloat(i11, f11);
    }

    public Typeface j(int i11, int i12, h.e eVar) {
        int resourceId = this.f3703b.getResourceId(i11, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f3704c == null) {
            this.f3704c = new TypedValue();
        }
        return d7.h.i(this.f3702a, resourceId, this.f3704c, i12, eVar);
    }

    public int k(int i11, int i12) {
        return this.f3703b.getInt(i11, i12);
    }

    public int l(int i11, int i12) {
        return this.f3703b.getInteger(i11, i12);
    }

    public int m(int i11, int i12) {
        return this.f3703b.getLayoutDimension(i11, i12);
    }

    public int n(int i11, int i12) {
        return this.f3703b.getResourceId(i11, i12);
    }

    public String o(int i11) {
        return this.f3703b.getString(i11);
    }

    public CharSequence p(int i11) {
        return this.f3703b.getText(i11);
    }

    public CharSequence[] q(int i11) {
        return this.f3703b.getTextArray(i11);
    }

    public TypedArray r() {
        return this.f3703b;
    }

    public boolean s(int i11) {
        return this.f3703b.hasValue(i11);
    }

    public TypedValue w(int i11) {
        return this.f3703b.peekValue(i11);
    }

    public void x() {
        this.f3703b.recycle();
    }
}
