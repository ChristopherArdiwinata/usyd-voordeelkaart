package l60;

import k60.o2;
import k60.t0;
import k60.w1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l60.f;

/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f46367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f46368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w50.o f46369e;

    public q(g kotlinTypeRefiner, f kotlinTypePreparator) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.s.i(kotlinTypePreparator, "kotlinTypePreparator");
        this.f46367c = kotlinTypeRefiner;
        this.f46368d = kotlinTypePreparator;
        w50.o oVarM = w50.o.m(d());
        kotlin.jvm.internal.s.h(oVarM, "createWithTypeRefiner(...)");
        this.f46369e = oVarM;
    }

    @Override // l60.p
    public w50.o a() {
        return this.f46369e;
    }

    @Override // l60.e
    public boolean b(t0 a11, t0 b11) {
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        return e(a.b(false, false, null, f(), d(), 6, null), a11.P0(), b11.P0());
    }

    @Override // l60.e
    public boolean c(t0 subtype, t0 supertype) {
        kotlin.jvm.internal.s.i(subtype, "subtype");
        kotlin.jvm.internal.s.i(supertype, "supertype");
        return g(a.b(true, false, null, f(), d(), 6, null), subtype.P0(), supertype.P0());
    }

    @Override // l60.p
    public g d() {
        return this.f46367c;
    }

    public final boolean e(w1 w1Var, o2 a11, o2 b11) {
        kotlin.jvm.internal.s.i(w1Var, "<this>");
        kotlin.jvm.internal.s.i(a11, "a");
        kotlin.jvm.internal.s.i(b11, "b");
        return k60.h.f43192a.m(w1Var, a11, b11);
    }

    public f f() {
        return this.f46368d;
    }

    public final boolean g(w1 w1Var, o2 subType, o2 superType) {
        kotlin.jvm.internal.s.i(w1Var, "<this>");
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        return k60.h.w(k60.h.f43192a, w1Var, subType, superType, false, 8, null);
    }

    public /* synthetic */ q(g gVar, f fVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i11 & 2) != 0 ? f.a.f46345a : fVar);
    }
}
