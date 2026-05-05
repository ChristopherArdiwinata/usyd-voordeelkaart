package v40;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends h implements k50.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f80101c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(t50.f fVar, Object value) {
        super(fVar, null);
        kotlin.jvm.internal.s.i(value, "value");
        this.f80101c = value;
    }

    @Override // k50.o
    public Object getValue() {
        return this.f80101c;
    }
}
