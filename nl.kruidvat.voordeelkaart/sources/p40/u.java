package p40;

/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u {
    protected u() {
    }

    public final Integer a(u visibility) {
        kotlin.jvm.internal.s.i(visibility, "visibility");
        return b().a(visibility.b());
    }

    public abstract w1 b();

    public abstract String c();

    public final boolean d() {
        return b().c();
    }

    public abstract boolean e(e60.g gVar, q qVar, m mVar, boolean z11);

    public abstract u f();

    public final String toString() {
        return b().toString();
    }
}
