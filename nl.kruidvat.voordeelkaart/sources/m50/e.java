package m50;

import g60.o0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import m50.a0;
import m50.e.a;
import m50.x;
import o50.c;
import p40.g1;
import r50.a;
import s50.d;
import t50.b;

/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e<A, S extends a<? extends A>> implements g60.h<A> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f49347b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f49348a;

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static abstract class a<A> {
        public abstract Map<a0, List<A>> a();
    }

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(o0 container, boolean z11, boolean z12, Boolean bool, boolean z13, v kotlinClassFinder, q50.c metadataVersion) {
            o0.a aVarH;
            kotlin.jvm.internal.s.i(container, "container");
            kotlin.jvm.internal.s.i(kotlinClassFinder, "kotlinClassFinder");
            kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
            if (z11) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof o0.a) {
                    o0.a aVar = (o0.a) container;
                    if (aVar.g() == c.EnumC0877c.INTERFACE) {
                        t50.b bVarE = aVar.e();
                        t50.f fVarI = t50.f.i("DefaultImpls");
                        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
                        return w.b(kotlinClassFinder, bVarE.d(fVarI), metadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof o0.b)) {
                    g1 g1VarC = container.c();
                    r rVar = g1VarC instanceof r ? (r) g1VarC : null;
                    b60.d dVarF = rVar != null ? rVar.f() : null;
                    if (dVarF != null) {
                        b.a aVar2 = t50.b.f71088d;
                        String strF = dVarF.f();
                        kotlin.jvm.internal.s.h(strF, "getInternalName(...)");
                        return w.b(kotlinClassFinder, aVar2.c(new t50.c(x60.r.O(strF, '/', com.modiface.mfecommon.utils.h.f20778d, false, 4, null))), metadataVersion);
                    }
                }
            }
            if (z12 && (container instanceof o0.a)) {
                o0.a aVar3 = (o0.a) container;
                if (aVar3.g() == c.EnumC0877c.COMPANION_OBJECT && (aVarH = aVar3.h()) != null && (aVarH.g() == c.EnumC0877c.CLASS || aVarH.g() == c.EnumC0877c.ENUM_CLASS || (z13 && (aVarH.g() == c.EnumC0877c.INTERFACE || aVarH.g() == c.EnumC0877c.ANNOTATION_CLASS)))) {
                    g1 g1VarC2 = aVarH.c();
                    z zVar = g1VarC2 instanceof z ? (z) g1VarC2 : null;
                    if (zVar != null) {
                        return zVar.d();
                    }
                    return null;
                }
            }
            if (!(container instanceof o0.b) || !(container.c() instanceof r)) {
                return null;
            }
            g1 g1VarC3 = container.c();
            kotlin.jvm.internal.s.g(g1VarC3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            r rVar2 = (r) g1VarC3;
            x xVarG = rVar2.g();
            return xVarG == null ? w.b(kotlinClassFinder, rVar2.d(), metadataVersion) : xVarG;
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    private static final class c {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c PROPERTY = new c("PROPERTY", 0);
        public static final c BACKING_FIELD = new c("BACKING_FIELD", 1);
        public static final c DELEGATE_FIELD = new c("DELEGATE_FIELD", 2);

        static {
            c[] cVarArrA = a();
            $VALUES = cVarArrA;
            $ENTRIES = r30.b.a(cVarArrA);
        }

        private c(String str, int i11) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{PROPERTY, BACKING_FIELD, DELEGATE_FIELD};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49349a;

        static {
            int[] iArr = new int[g60.d.values().length];
            try {
                iArr[g60.d.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g60.d.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g60.d.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49349a = iArr;
        }
    }

    public e(v kotlinClassFinder) {
        kotlin.jvm.internal.s.i(kotlinClassFinder, "kotlinClassFinder");
        this.f49348a = kotlinClassFinder;
    }

    private final List<A> B(o0 o0Var, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, g60.d dVar, int i11) {
        a0 a0VarU = u(this, oVar, o0Var.b(), o0Var.d(), dVar, false, 16, null);
        return a0VarU == null ? kotlin.collections.u.n() : p(this, o0Var, a0.f49332b.e(a0VarU, i11), false, false, null, false, 60, null);
    }

    private final List<A> C(o0 o0Var, o50.o oVar, c cVar) {
        Boolean boolD = q50.b.D.d(oVar.D0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        boolD.booleanValue();
        boolean zF = s50.h.f(oVar);
        if (cVar == c.PROPERTY) {
            a0 a0VarB = f.b(oVar, o0Var.b(), o0Var.d(), false, true, false, 40, null);
            return a0VarB == null ? kotlin.collections.u.n() : p(this, o0Var, a0VarB, true, false, boolD, zF, 8, null);
        }
        a0 a0VarB2 = f.b(oVar, o0Var.b(), o0Var.d(), true, false, false, 48, null);
        if (a0VarB2 == null) {
            return kotlin.collections.u.n();
        }
        return x60.r.b0(a0VarB2.a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? kotlin.collections.u.n() : o(o0Var, a0VarB2, true, true, boolD, zF);
    }

    private final x D(o0.a aVar) {
        g1 g1VarC = aVar.c();
        z zVar = g1VarC instanceof z ? (z) g1VarC : null;
        if (zVar != null) {
            return zVar.d();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int n(g60.o0 r5, kotlin.reflect.jvm.internal.impl.protobuf.o r6) {
        /*
            r4 = this;
            int r0 = r4.v(r6)
            boolean r1 = r6 instanceof o50.j
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L14
            o50.j r6 = (o50.j) r6
            boolean r5 = q50.g.g(r6)
            if (r5 == 0) goto L3d
        L12:
            r2 = r3
            goto L3d
        L14:
            boolean r1 = r6 instanceof o50.o
            if (r1 == 0) goto L21
            o50.o r6 = (o50.o) r6
            boolean r5 = q50.g.h(r6)
            if (r5 == 0) goto L3d
            goto L12
        L21:
            boolean r1 = r6 instanceof o50.e
            if (r1 == 0) goto L3f
            java.lang.String r6 = "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class"
            kotlin.jvm.internal.s.g(r5, r6)
            g60.o0$a r5 = (g60.o0.a) r5
            o50.c$c r6 = r5.g()
            o50.c$c r1 = o50.c.EnumC0877c.ENUM_CLASS
            if (r6 != r1) goto L36
            r2 = 2
            goto L3d
        L36:
            boolean r5 = r5.i()
            if (r5 == 0) goto L3d
            goto L12
        L3d:
            int r0 = r0 + r2
            return r0
        L3f:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unsupported message: "
            r0.append(r1)
            java.lang.Class r6 = r6.getClass()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: m50.e.n(g60.o0, kotlin.reflect.jvm.internal.impl.protobuf.o):int");
    }

    private final List<A> o(o0 o0Var, a0 a0Var, boolean z11, boolean z12, Boolean bool, boolean z13) {
        x xVarQ = q(o0Var, f49347b.a(o0Var, z11, z12, bool, z13, this.f49348a, x()));
        if (xVarQ == null) {
            return kotlin.collections.u.n();
        }
        List<A> list = r(xVarQ).a().get(a0Var);
        return list == null ? kotlin.collections.u.n() : list;
    }

    static /* synthetic */ List p(e eVar, o0 o0Var, a0 a0Var, boolean z11, boolean z12, Boolean bool, boolean z13, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        if ((i11 & 16) != 0) {
            bool = null;
        }
        if ((i11 & 32) != 0) {
            z13 = false;
        }
        return eVar.o(o0Var, a0Var, z11, z12, bool, z13);
    }

    public static /* synthetic */ a0 u(e eVar, kotlin.reflect.jvm.internal.impl.protobuf.o oVar, q50.d dVar, q50.h hVar, g60.d dVar2, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return eVar.t(oVar, dVar, hVar, dVar2, z11);
    }

    private final int v(kotlin.reflect.jvm.internal.impl.protobuf.o oVar) {
        if (oVar instanceof o50.j) {
            return ((o50.j) oVar).f0();
        }
        if (oVar instanceof o50.o) {
            return ((o50.o) oVar).p0();
        }
        return 0;
    }

    protected final x.a A(t50.b annotationClassId, g1 source, List<A> result) {
        kotlin.jvm.internal.s.i(annotationClassId, "annotationClassId");
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(result, "result");
        if (l40.a.f45890a.b().contains(annotationClassId)) {
            return null;
        }
        return z(annotationClassId, source, result);
    }

    @Override // g60.h
    public List<A> a(o0 container, o50.o proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        return C(container, proto, c.BACKING_FIELD);
    }

    @Override // g60.h
    public List<A> b(o0 container, o50.o proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        return C(container, proto, c.DELEGATE_FIELD);
    }

    @Override // g60.h
    public List<A> d(o0.a container) {
        kotlin.jvm.internal.s.i(container, "container");
        x xVarD = D(container);
        if (xVarD != null) {
            ArrayList arrayList = new ArrayList(1);
            xVarD.c(new C0728e(this, arrayList), s(xVarD));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.a()).toString());
    }

    @Override // g60.h
    public List<A> e(o50.r proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        Object objO = proto.o(r50.a.f64507f);
        kotlin.jvm.internal.s.h(objO, "getExtension(...)");
        Iterable<o50.b> iterable = (Iterable) objO;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterable, 10));
        for (o50.b bVar : iterable) {
            kotlin.jvm.internal.s.f(bVar);
            arrayList.add(h(bVar, nameResolver));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> f(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o proto, g60.d kind) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(kind, "kind");
        if (kind == g60.d.PROPERTY) {
            return C(container, (o50.o) proto, c.PROPERTY);
        }
        a0 a0VarU = u(this, proto, container.b(), container.d(), kind, false, 16, null);
        return a0VarU == null ? kotlin.collections.u.n() : p(this, container, a0VarU, false, false, null, false, 60, null);
    }

    @Override // g60.h
    public List<A> g(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o proto, g60.d kind) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(kind, "kind");
        return B(container, proto, kind, v(proto));
    }

    @Override // g60.h
    public abstract A h(o50.b bVar, q50.d dVar);

    @Override // g60.h
    public List<A> i(o50.t proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        Object objO = proto.o(r50.a.f64509h);
        kotlin.jvm.internal.s.h(objO, "getExtension(...)");
        Iterable<o50.b> iterable = (Iterable) objO;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterable, 10));
        for (o50.b bVar : iterable) {
            kotlin.jvm.internal.s.f(bVar);
            arrayList.add(h(bVar, nameResolver));
        }
        return arrayList;
    }

    @Override // g60.h
    public List<A> j(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o callableProto, g60.d kind, int i11, o50.v proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(callableProto, "callableProto");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(proto, "proto");
        return B(container, callableProto, kind, i11 + n(container, callableProto));
    }

    @Override // g60.h
    public List<A> k(o0 container, kotlin.reflect.jvm.internal.impl.protobuf.o callableProto, g60.d kind, int i11, o50.v vVar) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(callableProto, "callableProto");
        kotlin.jvm.internal.s.i(kind, "kind");
        return B(container, callableProto, kind, i11);
    }

    @Override // g60.h
    public List<A> l(o0 container, o50.h proto) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        return p(this, container, a0.f49332b.a(container.b().getString(proto.G()), s50.b.b(((o0.a) container).e().b())), false, false, null, false, 60, null);
    }

    protected final x q(o0 container, x xVar) {
        kotlin.jvm.internal.s.i(container, "container");
        if (xVar != null) {
            return xVar;
        }
        if (container instanceof o0.a) {
            return D((o0.a) container);
        }
        return null;
    }

    protected abstract S r(x xVar);

    protected byte[] s(x kotlinClass) {
        kotlin.jvm.internal.s.i(kotlinClass, "kotlinClass");
        return null;
    }

    protected final a0 t(kotlin.reflect.jvm.internal.impl.protobuf.o proto, q50.d nameResolver, q50.h typeTable, g60.d kind, boolean z11) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(kind, "kind");
        if (proto instanceof o50.e) {
            a0.a aVar = a0.f49332b;
            d.b bVarB = s50.h.f67334a.b((o50.e) proto, nameResolver, typeTable);
            if (bVarB == null) {
                return null;
            }
            return aVar.b(bVarB);
        }
        if (proto instanceof o50.j) {
            a0.a aVar2 = a0.f49332b;
            d.b bVarE = s50.h.f67334a.e((o50.j) proto, nameResolver, typeTable);
            if (bVarE == null) {
                return null;
            }
            return aVar2.b(bVarE);
        }
        if (proto instanceof o50.o) {
            h.f<o50.o, a.d> propertySignature = r50.a.f64505d;
            kotlin.jvm.internal.s.h(propertySignature, "propertySignature");
            a.d dVar = (a.d) q50.f.a((h.d) proto, propertySignature);
            if (dVar == null) {
                return null;
            }
            int i11 = d.f49349a[kind.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return null;
                    }
                    return f.a((o50.o) proto, nameResolver, typeTable, true, true, z11);
                }
                if (!dVar.D()) {
                    return null;
                }
                a0.a aVar3 = a0.f49332b;
                a.c cVarX = dVar.x();
                kotlin.jvm.internal.s.h(cVarX, "getSetter(...)");
                return aVar3.c(nameResolver, cVarX);
            }
            if (dVar.C()) {
                a0.a aVar4 = a0.f49332b;
                a.c cVarV = dVar.v();
                kotlin.jvm.internal.s.h(cVarV, "getGetter(...)");
                return aVar4.c(nameResolver, cVarV);
            }
        }
        return null;
    }

    protected final v w() {
        return this.f49348a;
    }

    public abstract q50.c x();

    protected final boolean y(t50.b classId) {
        x xVarB;
        kotlin.jvm.internal.s.i(classId, "classId");
        return classId.e() != null && kotlin.jvm.internal.s.e(classId.h().b(), "Container") && (xVarB = w.b(this.f49348a, classId, x())) != null && l40.a.f45890a.c(xVarB);
    }

    protected abstract x.a z(t50.b bVar, g1 g1Var, List<A> list);

    /* JADX INFO: renamed from: m50.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class C0728e implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e<A, S> f49350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<A> f49351b;

        C0728e(e<A, S> eVar, ArrayList<A> arrayList) {
            this.f49350a = eVar;
            this.f49351b = arrayList;
        }

        @Override // m50.x.c
        public x.a c(t50.b classId, g1 source) {
            kotlin.jvm.internal.s.i(classId, "classId");
            kotlin.jvm.internal.s.i(source, "source");
            return this.f49350a.A(classId, source, this.f49351b);
        }

        @Override // m50.x.c
        public void a() {
        }
    }
}
