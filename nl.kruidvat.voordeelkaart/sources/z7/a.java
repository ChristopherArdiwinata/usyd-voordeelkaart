package z7;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiEditTextHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f91993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f91994b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f91995c = 0;

    /* JADX INFO: renamed from: z7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    private static class C1344a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f91996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f91997b;

        C1344a(@NonNull EditText editText, boolean z11) {
            this.f91996a = editText;
            g gVar = new g(editText, z11);
            this.f91997b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(z7.b.getInstance());
        }

        @Override // z7.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // z7.a.b
        InputConnection b(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f91996a, inputConnection, editorInfo);
        }

        @Override // z7.a.b
        void c(boolean z11) {
            this.f91997b.c(z11);
        }
    }

    /* JADX INFO: compiled from: EmojiEditTextHelper.java */
    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            throw null;
        }

        InputConnection b(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            throw null;
        }

        void c(boolean z11) {
            throw null;
        }
    }

    public a(@NonNull EditText editText, boolean z11) {
        n7.g.h(editText, "editText cannot be null");
        this.f91993a = new C1344a(editText, z11);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f91993a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f91993a.b(inputConnection, editorInfo);
    }

    public void c(boolean z11) {
        this.f91993a.c(z11);
    }
}
