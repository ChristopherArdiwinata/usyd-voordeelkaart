package t50;

import kotlin.jvm.internal.s;
import x60.o;

/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f71106a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f71107b = new o("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f71108c = "$context_receiver";

    private g() {
    }

    public static final f a(int i11) {
        f fVarI = f.i(f71108c + '_' + i11);
        s.h(fVarI, "identifier(...)");
        return fVarI;
    }

    public static final String b(String name) {
        s.i(name, "name");
        return f71107b.k(name, "_");
    }
}
