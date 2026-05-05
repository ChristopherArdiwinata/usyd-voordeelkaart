package g60;

import kotlin.jvm.internal.DefaultConstructorMarker;
import o50.c;
import p40.g1;

/* JADX INFO: compiled from: ProtoContainer.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q50.d f31399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q50.h f31400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g1 f31401c;

    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class a extends o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final o50.c f31402d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f31403e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final t50.b f31404f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final c.EnumC0877c f31405g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f31406h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f31407i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o50.c classProto, q50.d nameResolver, q50.h typeTable, g1 g1Var, a aVar) {
            super(nameResolver, typeTable, g1Var, null);
            kotlin.jvm.internal.s.i(classProto, "classProto");
            kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
            kotlin.jvm.internal.s.i(typeTable, "typeTable");
            this.f31402d = classProto;
            this.f31403e = aVar;
            this.f31404f = m0.a(nameResolver, classProto.D0());
            c.EnumC0877c enumC0877cD = q50.b.f62477f.d(classProto.C0());
            this.f31405g = enumC0877cD == null ? c.EnumC0877c.CLASS : enumC0877cD;
            Boolean boolD = q50.b.f62478g.d(classProto.C0());
            kotlin.jvm.internal.s.h(boolD, "get(...)");
            this.f31406h = boolD.booleanValue();
            Boolean boolD2 = q50.b.f62479h.d(classProto.C0());
            kotlin.jvm.internal.s.h(boolD2, "get(...)");
            this.f31407i = boolD2.booleanValue();
        }

        @Override // g60.o0
        public t50.c a() {
            return this.f31404f.a();
        }

        public final t50.b e() {
            return this.f31404f;
        }

        public final o50.c f() {
            return this.f31402d;
        }

        public final c.EnumC0877c g() {
            return this.f31405g;
        }

        public final a h() {
            return this.f31403e;
        }

        public final boolean i() {
            return this.f31406h;
        }
    }

    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class b extends o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t50.c f31408d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t50.c fqName, q50.d nameResolver, q50.h typeTable, g1 g1Var) {
            super(nameResolver, typeTable, g1Var, null);
            kotlin.jvm.internal.s.i(fqName, "fqName");
            kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
            kotlin.jvm.internal.s.i(typeTable, "typeTable");
            this.f31408d = fqName;
        }

        @Override // g60.o0
        public t50.c a() {
            return this.f31408d;
        }
    }

    public /* synthetic */ o0(q50.d dVar, q50.h hVar, g1 g1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, hVar, g1Var);
    }

    public abstract t50.c a();

    public final q50.d b() {
        return this.f31399a;
    }

    public final g1 c() {
        return this.f31401c;
    }

    public final q50.h d() {
        return this.f31400b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }

    private o0(q50.d dVar, q50.h hVar, g1 g1Var) {
        this.f31399a = dVar;
        this.f31400b = hVar;
        this.f31401c = g1Var;
    }
}
