package k60;

/* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface q1 {

    /* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
    public static final class a implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f43252a = new a();

        private a() {
        }

        @Override // k60.q1
        public void a(i2 substitutor, t0 unsubstitutedArgument, t0 argument, p40.l1 typeParameter) {
            kotlin.jvm.internal.s.i(substitutor, "substitutor");
            kotlin.jvm.internal.s.i(unsubstitutedArgument, "unsubstitutedArgument");
            kotlin.jvm.internal.s.i(argument, "argument");
            kotlin.jvm.internal.s.i(typeParameter, "typeParameter");
        }

        @Override // k60.q1
        public void b(q40.c annotation) {
            kotlin.jvm.internal.s.i(annotation, "annotation");
        }

        @Override // k60.q1
        public void c(p40.k1 typeAlias, p40.l1 l1Var, t0 substitutedArgument) {
            kotlin.jvm.internal.s.i(typeAlias, "typeAlias");
            kotlin.jvm.internal.s.i(substitutedArgument, "substitutedArgument");
        }

        @Override // k60.q1
        public void d(p40.k1 typeAlias) {
            kotlin.jvm.internal.s.i(typeAlias, "typeAlias");
        }
    }

    void a(i2 i2Var, t0 t0Var, t0 t0Var2, p40.l1 l1Var);

    void b(q40.c cVar);

    void c(p40.k1 k1Var, p40.l1 l1Var, t0 t0Var);

    void d(p40.k1 k1Var);
}
