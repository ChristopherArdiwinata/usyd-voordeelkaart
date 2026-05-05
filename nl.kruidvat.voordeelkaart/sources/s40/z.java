package s40;

import k60.g2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z implements p40.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f67306a = new a(null);

    /* JADX INFO: compiled from: ModuleAwareClassDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d60.k a(p40.e eVar, g2 typeSubstitution, l60.g kotlinTypeRefiner) {
            d60.k kVarE0;
            kotlin.jvm.internal.s.i(eVar, "<this>");
            kotlin.jvm.internal.s.i(typeSubstitution, "typeSubstitution");
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            z zVar = eVar instanceof z ? (z) eVar : null;
            if (zVar != null && (kVarE0 = zVar.e0(typeSubstitution, kotlinTypeRefiner)) != null) {
                return kVarE0;
            }
            d60.k kVarD = eVar.D(typeSubstitution);
            kotlin.jvm.internal.s.h(kVarD, "getMemberScope(...)");
            return kVarD;
        }

        public final d60.k b(p40.e eVar, l60.g kotlinTypeRefiner) {
            d60.k kVarZ0;
            kotlin.jvm.internal.s.i(eVar, "<this>");
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            z zVar = eVar instanceof z ? (z) eVar : null;
            if (zVar != null && (kVarZ0 = zVar.z0(kotlinTypeRefiner)) != null) {
                return kVarZ0;
            }
            d60.k kVarU = eVar.U();
            kotlin.jvm.internal.s.h(kVarU, "getUnsubstitutedMemberScope(...)");
            return kVarU;
        }

        private a() {
        }
    }

    @Override // p40.e, p40.m
    public /* bridge */ /* synthetic */ p40.h a() {
        return a();
    }

    protected abstract d60.k e0(g2 g2Var, l60.g gVar);

    protected abstract d60.k z0(l60.g gVar);

    @Override // p40.m
    public /* bridge */ /* synthetic */ p40.m a() {
        return a();
    }
}
