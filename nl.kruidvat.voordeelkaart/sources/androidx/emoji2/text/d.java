package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.emoji2.text.e;

/* JADX INFO: compiled from: DefaultGlyphChecker.java */
/* JADX INFO: loaded from: classes3.dex */
class d implements e.InterfaceC0080e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f6819b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f6820a;

    d() {
        TextPaint textPaint = new TextPaint();
        this.f6820a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal<StringBuilder> threadLocal = f6819b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.e.InterfaceC0080e
    public boolean a(@NonNull CharSequence charSequence, int i11, int i12, int i13) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i11 < i12) {
            sbB.append(charSequence.charAt(i11));
            i11++;
        }
        return e7.e.a(this.f6820a, sbB.toString());
    }
}
