package r60;

import java.util.List;
import k60.t0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.b1;
import p40.k1;
import p40.s1;
import r60.a0;
import r60.k;
import r60.v;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f64766a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<h> f64767b;

    static {
        t50.f fVar = t.f64785k;
        k.b bVar = k.b.f64755b;
        h hVar = new h(fVar, new f[]{bVar, new a0.a(1)}, (z30.l) null, 4, (DefaultConstructorMarker) null);
        h hVar2 = new h(t.f64786l, new f[]{bVar, new a0.a(2)}, p.f64763a);
        t50.f fVar2 = t.f64770b;
        m mVar = m.f64757a;
        a0.a aVar = new a0.a(2);
        j jVar = j.f64751a;
        h hVar3 = new h(fVar2, new f[]{bVar, mVar, aVar, jVar}, (z30.l) null, 4, (DefaultConstructorMarker) null);
        h hVar4 = new h(t.f64772c, new f[]{bVar, mVar, new a0.a(3), jVar}, (z30.l) null, 4, (DefaultConstructorMarker) null);
        h hVar5 = new h(t.f64774d, new f[]{bVar, mVar, new a0.b(2), jVar}, (z30.l) null, 4, (DefaultConstructorMarker) null);
        h hVar6 = new h(t.f64783i, new f[]{bVar}, (z30.l) null, 4, (DefaultConstructorMarker) null);
        t50.f fVar3 = t.f64782h;
        a0.d dVar = a0.d.f64731b;
        v.a aVar2 = v.a.f64805d;
        h hVar7 = new h(fVar3, new f[]{bVar, dVar, mVar, aVar2}, (z30.l) null, 4, (DefaultConstructorMarker) null);
        t50.f fVar4 = t.f64784j;
        a0.c cVar = a0.c.f64730b;
        f64767b = kotlin.collections.u.q(hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, new h(fVar4, new f[]{bVar, cVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.f64787m, new f[]{bVar, cVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.f64788n, new f[]{bVar, cVar, aVar2}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.H, new f[]{bVar, dVar, mVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.I, new f[]{bVar, dVar, mVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.f64776e, new f[]{k.a.f64754b}, q.f64764a), new h(t.f64780g, new f[]{bVar, v.b.f64806d, dVar, mVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.X, new f[]{bVar, dVar, mVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.W, new f[]{bVar, cVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(kotlin.collections.u.q(t.f64798x, t.f64799y), new f[]{bVar}, r.f64765a), new h(t.f64773c0, new f[]{bVar, v.c.f64807d, dVar, mVar}, (z30.l) null, 4, (DefaultConstructorMarker) null), new h(t.f64790p, new f[]{bVar, cVar}, (z30.l) null, 4, (DefaultConstructorMarker) null));
    }

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(p40.z Checks) {
        kotlin.jvm.internal.s.i(Checks, "$this$Checks");
        List<s1> listI = Checks.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        s1 s1Var = (s1) kotlin.collections.u.G0(listI);
        boolean z11 = false;
        if (s1Var != null && !a60.e.f(s1Var) && s1Var.q0() == null) {
            z11 = true;
        }
        if (z11) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[EDGE_INSN: B:27:0x0050->B:17:0x0050 BREAK  A[LOOP:0: B:8:0x002d->B:28:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String g(p40.z r3) {
        /*
            java.lang.String r0 = "$this$Checks"
            kotlin.jvm.internal.s.i(r3, r0)
            p40.m r0 = r3.b()
            java.lang.String r1 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.s.h(r0, r1)
            boolean r0 = h(r0)
            if (r0 != 0) goto L50
            java.util.Collection r0 = r3.d()
            java.lang.String r2 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.s.h(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L29
            goto L47
        L29:
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L47
            java.lang.Object r2 = r0.next()
            p40.z r2 = (p40.z) r2
            p40.m r2 = r2.b()
            kotlin.jvm.internal.s.h(r2, r1)
            boolean r2 = h(r2)
            if (r2 == 0) goto L2d
            goto L50
        L47:
            boolean r0 = p40.s.c(r3)
            if (r0 == 0) goto L4e
            goto L50
        L4e:
            r0 = 0
            goto L51
        L50:
            r0 = 1
        L51:
            if (r0 != 0) goto La6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "must override ''equals()'' in Any"
            r0.append(r2)
            p40.m r2 = r3.b()
            kotlin.jvm.internal.s.h(r2, r1)
            boolean r1 = w50.k.g(r2)
            if (r1 == 0) goto La1
            v50.n r1 = v50.n.f80201j
            p40.m r3 = r3.b()
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.s.g(r3, r2)
            p40.e r3 = (p40.e) r3
            k60.e1 r3 = r3.o()
            java.lang.String r2 = "getDefaultType(...)"
            kotlin.jvm.internal.s.h(r3, r2)
            k60.t0 r3 = p60.d.D(r3)
            java.lang.String r3 = r1.S(r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = " or define ''equals(other: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = "): Boolean''"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.append(r3)
        La1:
            java.lang.String r3 = r0.toString()
            return r3
        La6:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r60.s.g(p40.z):java.lang.String");
    }

    private static final boolean h(p40.m mVar) {
        return (mVar instanceof p40.e) && m40.j.b0((p40.e) mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(p40.z Checks) {
        boolean zW;
        kotlin.jvm.internal.s.i(Checks, "$this$Checks");
        b1 b1VarI = Checks.I();
        if (b1VarI == null) {
            b1VarI = Checks.M();
        }
        s sVar = f64766a;
        boolean z11 = false;
        if (b1VarI != null) {
            t0 returnType = Checks.getReturnType();
            if (returnType != null) {
                t0 type = b1VarI.getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                zW = p60.d.w(returnType, type);
            } else {
                zW = false;
            }
            if (zW || sVar.j(Checks, b1VarI)) {
                z11 = true;
            }
        }
        if (z11) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    private final boolean j(p40.z zVar, b1 b1Var) {
        t50.b bVarN;
        t0 returnType;
        e60.g value = b1Var.getValue();
        kotlin.jvm.internal.s.h(value, "getValue(...)");
        if (!(value instanceof e60.e)) {
            return false;
        }
        p40.e eVarS = ((e60.e) value).s();
        if (!eVarS.g0() || (bVarN = a60.e.n(eVarS)) == null) {
            return false;
        }
        p40.h hVarC = p40.y.c(a60.e.s(eVarS), bVarN);
        k1 k1Var = hVarC instanceof k1 ? (k1) hVarC : null;
        if (k1Var == null || (returnType = zVar.getReturnType()) == null) {
            return false;
        }
        return p60.d.w(returnType, k1Var.C());
    }

    @Override // r60.b
    public List<h> b() {
        return f64767b;
    }
}
