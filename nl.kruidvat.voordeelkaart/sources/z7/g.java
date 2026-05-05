package z7;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiTextWatcher.java */
/* JADX INFO: loaded from: classes3.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f92014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f92015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e.f f92016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92017d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f92018e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f92019f = true;

    /* JADX INFO: compiled from: EmojiTextWatcher.java */
    static class a extends e.f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<EditText> f92020a;

        a(EditText editText) {
            this.f92020a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            Handler handler;
            super.b();
            EditText editText = this.f92020a.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.b(this.f92020a.get(), 1);
        }
    }

    g(EditText editText, boolean z11) {
        this.f92014a = editText;
        this.f92015b = z11;
    }

    static void b(EditText editText, int i11) {
        if (i11 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.c().r(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f92019f) {
            return (this.f92015b || androidx.emoji2.text.e.k()) ? false : true;
        }
        return true;
    }

    e.f a() {
        if (this.f92016c == null) {
            this.f92016c = new a(this.f92014a);
        }
        return this.f92016c;
    }

    public void c(boolean z11) {
        if (this.f92019f != z11) {
            if (this.f92016c != null) {
                androidx.emoji2.text.e.c().w(this.f92016c);
            }
            this.f92019f = z11;
            if (z11) {
                b(this.f92014a, androidx.emoji2.text.e.c().g());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        if (this.f92014a.isInEditMode() || d() || i12 > i13 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iG = androidx.emoji2.text.e.c().g();
        if (iG != 0) {
            if (iG == 1) {
                androidx.emoji2.text.e.c().u((Spannable) charSequence, i11, i11 + i13, this.f92017d, this.f92018e);
                return;
            } else if (iG != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.c().v(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
