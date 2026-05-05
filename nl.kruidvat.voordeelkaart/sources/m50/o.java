package m50;

/* JADX INFO: compiled from: JavaClassDataFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements g60.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f49420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f49421b;

    public o(v kotlinClassFinder, n deserializedDescriptorResolver) {
        kotlin.jvm.internal.s.i(kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.s.i(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f49420a = kotlinClassFinder;
        this.f49421b = deserializedDescriptorResolver;
    }

    @Override // g60.j
    public g60.i a(t50.b classId) {
        kotlin.jvm.internal.s.i(classId, "classId");
        x xVarB = w.b(this.f49420a, classId, this.f49421b.f().g().d());
        if (xVarB == null) {
            return null;
        }
        kotlin.jvm.internal.s.e(xVarB.a(), classId);
        return this.f49421b.l(xVarB);
    }
}
