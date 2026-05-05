package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
/* JADX INFO: loaded from: classes.dex */
class x {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f3760l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap<String, Method> f3761m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3762a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3763b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3764c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3765d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3766e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f3767f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3768g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f3769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final TextView f3770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f3771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f3772k;

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static final class a {
        @NonNull
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i11, int i12, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i11);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i12 == -1) {
                i12 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i12);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.x.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) x.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.x.b, androidx.appcompat.widget.x.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.x.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class d {
        d() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        boolean b(TextView textView) {
            return ((Boolean) x.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    x(@NonNull TextView textView) {
        this.f3770i = textView;
        this.f3771j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f3772k = new c();
        } else {
            this.f3772k = new b();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i11 : iArr) {
                if (i11 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i11)) < 0) {
                    arrayList.add(Integer.valueOf(i11));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i12 = 0; i12 < size; i12++) {
                    iArr2[i12] = ((Integer) arrayList.get(i12)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f3762a = 0;
        this.f3765d = -1.0f;
        this.f3766e = -1.0f;
        this.f3764c = -1.0f;
        this.f3767f = new int[0];
        this.f3763b = false;
    }

    private int e(RectF rectF) {
        int length = this.f3767f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i11 = 1;
        int i12 = length - 1;
        int i13 = 0;
        while (i11 <= i12) {
            int i14 = (i11 + i12) / 2;
            if (x(this.f3767f[i14], rectF)) {
                int i15 = i14 + 1;
                i13 = i11;
                i11 = i15;
            } else {
                i13 = i14 - 1;
                i12 = i13;
            }
        }
        return this.f3767f[i13];
    }

    private static Method k(@NonNull String str) {
        try {
            Method declaredMethod = f3761m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f3761m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e11) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e11);
            return null;
        }
    }

    static <T> T m(@NonNull Object obj, @NonNull String str, @NonNull T t11) {
        try {
            return (T) k(str).invoke(obj, null);
        } catch (Exception e11) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e11);
            return t11;
        }
    }

    private void s(float f11) {
        if (f11 != this.f3770i.getPaint().getTextSize()) {
            this.f3770i.getPaint().setTextSize(f11);
            boolean zIsInLayout = this.f3770i.isInLayout();
            if (this.f3770i.getLayout() != null) {
                this.f3763b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f3770i, null);
                    }
                } catch (Exception e11) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e11);
                }
                if (zIsInLayout) {
                    this.f3770i.forceLayout();
                } else {
                    this.f3770i.requestLayout();
                }
                this.f3770i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f3762a == 1) {
            if (!this.f3768g || this.f3767f.length == 0) {
                int iFloor = ((int) Math.floor((this.f3766e - this.f3765d) / this.f3764c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i11 = 0; i11 < iFloor; i11++) {
                    iArr[i11] = Math.round(this.f3765d + (i11 * this.f3764c));
                }
                this.f3767f = b(iArr);
            }
            this.f3763b = true;
        } else {
            this.f3763b = false;
        }
        return this.f3763b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = typedArray.getDimensionPixelSize(i11, -1);
            }
            this.f3767f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z11 = this.f3767f.length > 0;
        this.f3768g = z11;
        if (z11) {
            this.f3762a = 1;
            this.f3765d = r0[0];
            this.f3766e = r0[r1 - 1];
            this.f3764c = -1.0f;
        }
        return z11;
    }

    private boolean x(int i11, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f3770i.getText();
        TransformationMethod transformationMethod = this.f3770i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f3770i)) != null) {
            text = transformation;
        }
        int maxLines = this.f3770i.getMaxLines();
        l(i11);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f3770i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f3770i instanceof i);
    }

    private void z(float f11, float f12, float f13) throws IllegalArgumentException {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f11 + "px) is less or equal to (0px)");
        }
        if (f12 <= f11) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f12 + "px) is less or equal to minimum auto-size text size (" + f11 + "px)");
        }
        if (f13 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f13 + "px) is less or equal to (0px)");
        }
        this.f3762a = 1;
        this.f3765d = f11;
        this.f3766e = f12;
        this.f3764c = f13;
        this.f3768g = false;
    }

    void a() {
        if (n()) {
            if (this.f3763b) {
                if (this.f3770i.getMeasuredHeight() <= 0 || this.f3770i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f3772k.b(this.f3770i) ? 1048576 : (this.f3770i.getMeasuredWidth() - this.f3770i.getTotalPaddingLeft()) - this.f3770i.getTotalPaddingRight();
                int height = (this.f3770i.getHeight() - this.f3770i.getCompoundPaddingBottom()) - this.f3770i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f3760l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f3770i.getTextSize()) {
                            t(0, fE);
                        }
                    } finally {
                    }
                }
            }
            this.f3763b = true;
        }
    }

    @NonNull
    StaticLayout d(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i11, int i12) {
        return a.a(charSequence, alignment, i11, i12, this.f3770i, this.f3769h, this.f3772k);
    }

    int f() {
        return Math.round(this.f3766e);
    }

    int g() {
        return Math.round(this.f3765d);
    }

    int h() {
        return Math.round(this.f3764c);
    }

    int[] i() {
        return this.f3767f;
    }

    int j() {
        return this.f3762a;
    }

    void l(int i11) {
        TextPaint textPaint = this.f3769h;
        if (textPaint == null) {
            this.f3769h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f3769h.set(this.f3770i.getPaint());
        this.f3769h.setTextSize(i11);
    }

    boolean n() {
        return y() && this.f3762a != 0;
    }

    void o(AttributeSet attributeSet, int i11) {
        int resourceId;
        Context context = this.f3771j;
        int[] iArr = h0.j.f33284g0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        TextView textView = this.f3770i;
        ViewCompat.h0(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        int i12 = h0.j.f33309l0;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.f3762a = typedArrayObtainStyledAttributes.getInt(i12, 0);
        }
        int i13 = h0.j.f33304k0;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i13) ? typedArrayObtainStyledAttributes.getDimension(i13, -1.0f) : -1.0f;
        int i14 = h0.j.f33294i0;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i14) ? typedArrayObtainStyledAttributes.getDimension(i14, -1.0f) : -1.0f;
        int i15 = h0.j.f33289h0;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i15) ? typedArrayObtainStyledAttributes.getDimension(i15, -1.0f) : -1.0f;
        int i16 = h0.j.f33299j0;
        if (typedArrayObtainStyledAttributes.hasValue(i16) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i16, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f3762a = 0;
            return;
        }
        if (this.f3762a == 1) {
            if (!this.f3768g) {
                DisplayMetrics displayMetrics = this.f3771j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        if (y()) {
            DisplayMetrics displayMetrics = this.f3771j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i14, i11, displayMetrics), TypedValue.applyDimension(i14, i12, displayMetrics), TypedValue.applyDimension(i14, i13, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(@NonNull int[] iArr, int i11) throws IllegalArgumentException {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i11 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f3771j.getResources().getDisplayMetrics();
                    for (int i12 = 0; i12 < length; i12++) {
                        iArrCopyOf[i12] = Math.round(TypedValue.applyDimension(i11, iArr[i12], displayMetrics));
                    }
                }
                this.f3767f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f3768g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i11) {
        if (y()) {
            if (i11 == 0) {
                c();
                return;
            }
            if (i11 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i11);
            }
            DisplayMetrics displayMetrics = this.f3771j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i11, float f11) {
        Context context = this.f3771j;
        s(TypedValue.applyDimension(i11, f11, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
