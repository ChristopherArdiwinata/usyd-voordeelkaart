package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppCompatEmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final EditText f3612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final z7.a f3613b;

    j(@NonNull EditText editText) {
        this.f3612a = editText;
        this.f3613b = new z7.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f3613b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f3612a.getContext().obtainStyledAttributes(attributeSet, h0.j.f33284g0, i11, 0);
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

    InputConnection d(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        return this.f3613b.b(inputConnection, editorInfo);
    }

    void e(boolean z11) {
        this.f3613b.c(z11);
    }
}
