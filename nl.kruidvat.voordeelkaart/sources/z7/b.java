package z7;

import android.text.Editable;
import androidx.annotation.NonNull;
import androidx.emoji2.text.n;

/* JADX INFO: compiled from: EmojiEditableFactory.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f91998a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f91999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f92000c;

    private b() {
        try {
            f92000c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f91999b == null) {
            synchronized (f91998a) {
                try {
                    if (f91999b == null) {
                        f91999b = new b();
                    }
                } finally {
                }
            }
        }
        return f91999b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f92000c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
