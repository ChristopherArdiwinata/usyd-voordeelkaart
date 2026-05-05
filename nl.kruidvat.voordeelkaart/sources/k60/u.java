package k60;

/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f43262a = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(u.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c40.c f43263b;

    static {
        c40.c cVarD = t1.f43260b.d(kotlin.jvm.internal.o0.c(t.class));
        kotlin.jvm.internal.s.g(cVarD, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f43263b = cVarD;
    }

    public static final q40.h a(t1 t1Var) {
        q40.h hVarE;
        kotlin.jvm.internal.s.i(t1Var, "<this>");
        t tVarB = b(t1Var);
        return (tVarB == null || (hVarE = tVarB.e()) == null) ? q40.h.f62446x0.b() : hVarE;
    }

    public static final t b(t1 t1Var) {
        kotlin.jvm.internal.s.i(t1Var, "<this>");
        return (t) f43263b.getValue(t1Var, f43262a[0]);
    }
}
