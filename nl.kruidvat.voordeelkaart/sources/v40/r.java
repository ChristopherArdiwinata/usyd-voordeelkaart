package v40;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends h implements k50.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f80095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t50.f fVar, Class<?> klass) {
        super(fVar, null);
        kotlin.jvm.internal.s.i(klass, "klass");
        this.f80095c = klass;
    }

    @Override // k50.h
    public k50.x b() {
        return e0.f80064a.a(this.f80095c);
    }
}
