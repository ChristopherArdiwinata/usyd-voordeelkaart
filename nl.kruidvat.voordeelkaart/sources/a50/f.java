package a50;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ExtensionNodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g40.d<? extends e> f854a;

    public f(g40.d<? extends e> klass) {
        s.i(klass, "klass");
        this.f854a = klass;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && s.e(this.f854a, ((f) obj).f854a);
    }

    public int hashCode() {
        return this.f854a.hashCode();
    }

    public String toString() {
        String name = y30.a.b(this.f854a).getName();
        s.h(name, "getName(...)");
        return name;
    }
}
