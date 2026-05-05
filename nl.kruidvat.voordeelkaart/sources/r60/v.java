package r60;

import k60.e1;
import k60.t0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r60.f;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<m40.j, t0> f64803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f64804c;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f64805d = new a();

        private a() {
            super("Boolean", u.f64801a, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final t0 d(m40.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            e1 e1VarO = jVar.o();
            kotlin.jvm.internal.s.h(e1VarO, "getBooleanType(...)");
            return e1VarO;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f64806d = new b();

        private b() {
            super("Int", w.f64808a, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final t0 d(m40.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            e1 e1VarE = jVar.E();
            kotlin.jvm.internal.s.h(e1VarE, "getIntType(...)");
            return e1VarE;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends v {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f64807d = new c();

        private c() {
            super("Unit", x.f64809a, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final t0 d(m40.j jVar) {
            kotlin.jvm.internal.s.i(jVar, "<this>");
            e1 e1VarA0 = jVar.a0();
            kotlin.jvm.internal.s.h(e1VarA0, "getUnitType(...)");
            return e1VarA0;
        }
    }

    public /* synthetic */ v(String str, z30.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, lVar);
    }

    @Override // r60.f
    public String a() {
        return this.f64804c;
    }

    @Override // r60.f
    public boolean b(p40.z functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        return kotlin.jvm.internal.s.e(functionDescriptor.getReturnType(), this.f64803b.invoke(a60.e.m(functionDescriptor)));
    }

    @Override // r60.f
    public /* bridge */ String c(p40.z zVar) {
        return f.a.a(this, zVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private v(String str, z30.l<? super m40.j, ? extends t0> lVar) {
        this.f64802a = str;
        this.f64803b = lVar;
        this.f64804c = "must return " + str;
    }
}
