package v40;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends h implements k50.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Enum<?> f80099c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(t50.f fVar, Enum<?> value) {
        super(fVar, null);
        kotlin.jvm.internal.s.i(value, "value");
        this.f80099c = value;
    }

    @Override // k50.m
    public t50.b c() {
        Class<?> enclosingClass = this.f80099c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        kotlin.jvm.internal.s.f(enclosingClass);
        return f.e(enclosingClass);
    }

    @Override // k50.m
    public t50.f d() {
        return t50.f.i(this.f80099c.name());
    }
}
