package p40;

/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f60972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f60973b;

    protected w1(String name, boolean z11) {
        kotlin.jvm.internal.s.i(name, "name");
        this.f60972a = name;
        this.f60973b = z11;
    }

    public Integer a(w1 visibility) {
        kotlin.jvm.internal.s.i(visibility, "visibility");
        return v1.f60957a.a(this, visibility);
    }

    public String b() {
        return this.f60972a;
    }

    public final boolean c() {
        return this.f60973b;
    }

    public final String toString() {
        return b();
    }

    public w1 d() {
        return this;
    }
}
