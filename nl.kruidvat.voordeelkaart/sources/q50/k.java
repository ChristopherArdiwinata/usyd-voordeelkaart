package q50;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: versionSpecificBehavior.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public static final boolean a(a version) {
        s.i(version, "version");
        return (version.a() == 1 && version.b() >= 4) || version.a() > 1;
    }

    public static final boolean b(a version) {
        s.i(version, "version");
        return a(version);
    }
}
