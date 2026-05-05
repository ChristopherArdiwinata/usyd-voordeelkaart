package q40;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public static final h a(h first, h second) {
        s.i(first, "first");
        s.i(second, "second");
        return first.isEmpty() ? second : second.isEmpty() ? first : new o(first, second);
    }
}
