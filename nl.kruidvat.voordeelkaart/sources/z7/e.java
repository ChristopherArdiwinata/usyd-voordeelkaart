package z7;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiKeyListener.java */
/* JADX INFO: loaded from: classes3.dex */
final class e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyListener f92007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f92008b;

    /* JADX INFO: compiled from: EmojiKeyListener.java */
    public static class a {
        public boolean a(@NonNull Editable editable, int i11, @NonNull KeyEvent keyEvent) {
            return androidx.emoji2.text.e.i(editable, i11, keyEvent);
        }
    }

    e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i11) {
        this.f92007a.clearMetaKeyState(view, editable, i11);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f92007a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i11, KeyEvent keyEvent) {
        return this.f92008b.a(editable, i11, keyEvent) || this.f92007a.onKeyDown(view, editable, i11, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f92007a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i11, KeyEvent keyEvent) {
        return this.f92007a.onKeyUp(view, editable, i11, keyEvent);
    }

    e(KeyListener keyListener, a aVar) {
        this.f92007a = keyListener;
        this.f92008b = aVar;
    }
}
