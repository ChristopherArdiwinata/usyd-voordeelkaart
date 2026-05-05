package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppCompatEmojiTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final TextView f3615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final z7.f f3616b;

    k(@NonNull TextView textView) {
        this.f3615a = textView;
        this.f3616b = new z7.f(textView, false);
    }

    @NonNull
    InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f3616b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f3616b.b();
    }

    void c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f3615a.getContext().obtainStyledAttributes(attributeSet, h0.j.f33284g0, i11, 0);
        try {
            int i12 = h0.j.f33354u0;
            boolean z11 = typedArrayObtainStyledAttributes.hasValue(i12) ? typedArrayObtainStyledAttributes.getBoolean(i12, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    void d(boolean z11) {
        this.f3616b.c(z11);
    }

    void e(boolean z11) {
        this.f3616b.d(z11);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f3616b.e(transformationMethod);
    }
}
