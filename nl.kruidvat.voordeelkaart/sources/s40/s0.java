package s40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.i1;
import k60.i2;
import k60.p2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.b;
import p40.b1;
import p40.g1;
import p40.k1;
import p40.s1;

/* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends s implements q0 {
    private final j60.n Q;
    private final k1 X;
    private final j60.j Y;
    private p40.d Z;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f67270s1 = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(s0.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final a f67269d1 = new a(null);

    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final i2 c(k1 k1Var) {
            if (k1Var.s() == null) {
                return null;
            }
            return i2.g(k1Var.C());
        }

        public final q0 b(j60.n storageManager, k1 typeAliasDescriptor, p40.d constructor) {
            p40.d dVarC;
            List<b1> listN;
            kotlin.jvm.internal.s.i(storageManager, "storageManager");
            kotlin.jvm.internal.s.i(typeAliasDescriptor, "typeAliasDescriptor");
            kotlin.jvm.internal.s.i(constructor, "constructor");
            i2 i2VarC = c(typeAliasDescriptor);
            if (i2VarC == null || (dVarC = constructor.c(i2VarC)) == null) {
                return null;
            }
            q40.h annotations = constructor.getAnnotations();
            b.a kind = constructor.getKind();
            kotlin.jvm.internal.s.h(kind, "getKind(...)");
            g1 g1VarG = typeAliasDescriptor.g();
            kotlin.jvm.internal.s.h(g1VarG, "getSource(...)");
            s0 s0Var = new s0(storageManager, typeAliasDescriptor, dVarC, null, annotations, kind, g1VarG, null);
            List<s1> listN0 = s.N0(s0Var, constructor.i(), i2VarC);
            if (listN0 == null) {
                return null;
            }
            e1 e1VarC = k60.n0.c(dVarC.getReturnType().P0());
            e1 e1VarO = typeAliasDescriptor.o();
            kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
            e1 e1VarJ = i1.j(e1VarC, e1VarO);
            b1 b1VarI = constructor.I();
            b1 b1VarI2 = b1VarI != null ? w50.h.i(s0Var, i2VarC.o(b1VarI.getType(), p2.INVARIANT), q40.h.f62446x0.b()) : null;
            p40.e eVarS = typeAliasDescriptor.s();
            if (eVarS != null) {
                List<b1> listU0 = constructor.u0();
                kotlin.jvm.internal.s.h(listU0, "getContextReceiverParameters(...)");
                listN = new ArrayList<>(kotlin.collections.u.y(listU0, 10));
                int i11 = 0;
                for (Object obj : listU0) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.u.x();
                    }
                    b1 b1Var = (b1) obj;
                    k60.t0 t0VarO = i2VarC.o(b1Var.getType(), p2.INVARIANT);
                    e60.g value = b1Var.getValue();
                    kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listN.add(w50.h.c(eVarS, t0VarO, ((e60.f) value).a(), q40.h.f62446x0.b(), i11));
                    i11 = i12;
                }
            } else {
                listN = kotlin.collections.u.n();
            }
            s0Var.Q0(b1VarI2, null, listN, typeAliasDescriptor.p(), listN0, e1VarJ, p40.e0.FINAL, typeAliasDescriptor.getVisibility());
            return s0Var;
        }

        private a() {
        }
    }

    public /* synthetic */ s0(j60.n nVar, k1 k1Var, p40.d dVar, q0 q0Var, q40.h hVar, b.a aVar, g1 g1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, k1Var, dVar, q0Var, hVar, aVar, g1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0 q1(s0 s0Var, p40.d dVar) {
        j60.n nVar = s0Var.Q;
        k1 k1VarO1 = s0Var.o1();
        q40.h annotations = dVar.getAnnotations();
        b.a kind = dVar.getKind();
        kotlin.jvm.internal.s.h(kind, "getKind(...)");
        g1 g1VarG = s0Var.o1().g();
        kotlin.jvm.internal.s.h(g1VarG, "getSource(...)");
        s0 s0Var2 = new s0(nVar, k1VarO1, dVar, s0Var, annotations, kind, g1VarG);
        i2 i2VarC = f67269d1.c(s0Var.o1());
        if (i2VarC == null) {
            return null;
        }
        b1 b1VarI = dVar.I();
        b1 b1VarC = b1VarI != null ? b1VarI.c(i2VarC) : null;
        List<b1> listU0 = dVar.u0();
        kotlin.jvm.internal.s.h(listU0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listU0, 10));
        Iterator<T> it = listU0.iterator();
        while (it.hasNext()) {
            arrayList.add(((b1) it.next()).c(i2VarC));
        }
        s0Var2.Q0(null, b1VarC, arrayList, s0Var.o1().p(), s0Var.i(), s0Var.getReturnType(), p40.e0.FINAL, s0Var.o1().getVisibility());
        return s0Var2;
    }

    @Override // s40.q0
    public p40.d P() {
        return this.Z;
    }

    @Override // p40.l
    public boolean Z() {
        return P().Z();
    }

    @Override // p40.l
    public p40.e a0() {
        p40.e eVarA0 = P().a0();
        kotlin.jvm.internal.s.h(eVarA0, "getConstructedClass(...)");
        return eVarA0;
    }

    @Override // s40.s, p40.a
    public k60.t0 getReturnType() {
        k60.t0 returnType = super.getReturnType();
        kotlin.jvm.internal.s.f(returnType);
        return returnType;
    }

    @Override // s40.s, p40.b
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public q0 Q(p40.m newOwner, p40.e0 modality, p40.u visibility, b.a kind, boolean z11) {
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(modality, "modality");
        kotlin.jvm.internal.s.i(visibility, "visibility");
        kotlin.jvm.internal.s.i(kind, "kind");
        p40.z zVarBuild = t().l(newOwner).r(modality).n(visibility).c(kind).o(z11).build();
        kotlin.jvm.internal.s.g(zVarBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (q0) zVarBuild;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.s
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public s0 K0(p40.m newOwner, p40.z zVar, b.a kind, t50.f fVar, q40.h annotations, g1 source) {
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(source, "source");
        b.a aVar = b.a.DECLARATION;
        if (kind != aVar) {
            b.a aVar2 = b.a.SYNTHESIZED;
        }
        return new s0(this.Q, o1(), P(), this, annotations, aVar, source);
    }

    @Override // s40.n, p40.m
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public k1 b() {
        return o1();
    }

    @Override // s40.s, s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public q0 a() {
        p40.z zVarA = super.a();
        kotlin.jvm.internal.s.g(zVarA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (q0) zVarA;
    }

    public k1 o1() {
        return this.X;
    }

    @Override // s40.s, p40.z, p40.i1
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public q0 c(i2 substitutor) {
        kotlin.jvm.internal.s.i(substitutor, "substitutor");
        p40.z zVarC = super.c(substitutor);
        kotlin.jvm.internal.s.g(zVarC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        s0 s0Var = (s0) zVarC;
        i2 i2VarG = i2.g(s0Var.getReturnType());
        kotlin.jvm.internal.s.h(i2VarG, "create(...)");
        p40.d dVarC = P().a().c(i2VarG);
        if (dVarC == null) {
            return null;
        }
        s0Var.Z = dVarC;
        return s0Var;
    }

    private s0(j60.n nVar, k1 k1Var, p40.d dVar, q0 q0Var, q40.h hVar, b.a aVar, g1 g1Var) {
        super(k1Var, q0Var, hVar, t50.h.f71118j, aVar, g1Var);
        this.Q = nVar;
        this.X = k1Var;
        U0(o1().V());
        this.Y = nVar.h(new r0(this, dVar));
        this.Z = dVar;
    }
}
