package d50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23104d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f23105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<t50.c, p0> f23106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23107c;

    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p0 c(l30.k kVar, t50.c it) {
            kotlin.jvm.internal.s.i(it, "it");
            return b0.c(it, kVar);
        }

        public final e0 b(l30.k kotlinVersion) {
            kotlin.jvm.internal.s.i(kotlinVersion, "kotlinVersion");
            return new e0(b0.a(kotlinVersion), new d0(kotlinVersion));
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e0(h0 jsr305, z30.l<? super t50.c, ? extends p0> getReportLevelForAnnotation) {
        kotlin.jvm.internal.s.i(jsr305, "jsr305");
        kotlin.jvm.internal.s.i(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f23105a = jsr305;
        this.f23106b = getReportLevelForAnnotation;
        this.f23107c = jsr305.f() || getReportLevelForAnnotation.invoke(b0.d()) == p0.IGNORE;
    }

    public final boolean a() {
        return this.f23107c;
    }

    public final z30.l<t50.c, p0> b() {
        return this.f23106b;
    }

    public final h0 c() {
        return this.f23105a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f23105a + ", getReportLevelForAnnotation=" + this.f23106b + ')';
    }
}
