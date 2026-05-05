package j40;

import com.adyen.threeds2.R;
import j40.n;
import j40.p;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import m40.p;
import r50.a;
import s50.d;

/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001e\u0010#\u001a\u0004\u0018\u00010 *\u0006\u0012\u0002\b\u00030\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lj40/u3;", "", "<init>", "()V", "Lp40/z;", "descriptor", "", "b", "(Lp40/z;)Z", "Lj40/n$e;", "d", "(Lp40/z;)Lj40/n$e;", "Lp40/b;", "", "e", "(Lp40/b;)Ljava/lang/String;", "possiblySubstitutedFunction", "Lj40/n;", "g", "(Lp40/z;)Lj40/n;", "Lp40/y0;", "possiblyOverriddenProperty", "Lj40/p;", "f", "(Lp40/y0;)Lj40/p;", "Ljava/lang/Class;", "klass", "Lt50/b;", "c", "(Ljava/lang/Class;)Lt50/b;", "Lt50/b;", "JAVA_LANG_VOID", "Lm40/m;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3 f41371a = new u3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final t50.b JAVA_LANG_VOID = t50.b.f71088d.c(new t50.c("java.lang.Void"));

    private u3() {
    }

    private final m40.m a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return b60.e.b(cls.getSimpleName()).i();
        }
        return null;
    }

    private final boolean b(p40.z descriptor) {
        if (w50.h.p(descriptor) || w50.h.q(descriptor)) {
            return true;
        }
        return kotlin.jvm.internal.s.e(descriptor.getName(), o40.a.f56146e.a()) && descriptor.i().isEmpty();
    }

    private final n.e d(p40.z descriptor) {
        return new n.e(new d.b(e(descriptor), m50.c0.c(descriptor, false, false, 1, null)));
    }

    private final String e(p40.b descriptor) {
        String strE = d50.t0.e(descriptor);
        if (strE != null) {
            return strE;
        }
        if (descriptor instanceof p40.z0) {
            String strB = a60.e.w(descriptor).getName().b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            return d50.i0.b(strB);
        }
        if (descriptor instanceof p40.a1) {
            String strB2 = a60.e.w(descriptor).getName().b();
            kotlin.jvm.internal.s.h(strB2, "asString(...)");
            return d50.i0.e(strB2);
        }
        String strB3 = descriptor.getName().b();
        kotlin.jvm.internal.s.h(strB3, "asString(...)");
        return strB3;
    }

    public final t50.b c(Class<?> klass) {
        t50.b bVarM;
        kotlin.jvm.internal.s.i(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            kotlin.jvm.internal.s.h(componentType, "getComponentType(...)");
            m40.m mVarA = a(componentType);
            return mVarA != null ? new t50.b(m40.p.B, mVarA.i()) : t50.b.f71088d.c(p.a.f49275i.m());
        }
        if (kotlin.jvm.internal.s.e(klass, Void.TYPE)) {
            return JAVA_LANG_VOID;
        }
        m40.m mVarA2 = a(klass);
        if (mVarA2 != null) {
            return new t50.b(m40.p.B, mVarA2.k());
        }
        t50.b bVarE = v40.f.e(klass);
        return (bVarE.i() || (bVarM = o40.c.f56150a.m(bVarE.a())) == null) ? bVarE : bVarM;
    }

    public final p f(p40.y0 possiblyOverriddenProperty) {
        kotlin.jvm.internal.s.i(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        p40.y0 y0VarA = ((p40.y0) w50.i.L(possiblyOverriddenProperty)).J0();
        kotlin.jvm.internal.s.h(y0VarA, "getOriginal(...)");
        if (y0VarA instanceof i60.n0) {
            i60.n0 n0Var = (i60.n0) y0VarA;
            o50.o oVarE1 = n0Var.c0();
            h.f<o50.o, a.d> propertySignature = r50.a.f64505d;
            kotlin.jvm.internal.s.h(propertySignature, "propertySignature");
            a.d dVar = (a.d) q50.f.a(oVarE1, propertySignature);
            if (dVar != null) {
                return new p.c(y0VarA, oVarE1, dVar, n0Var.F(), n0Var.A());
            }
        } else if (y0VarA instanceof f50.f) {
            f50.f fVar = (f50.f) y0VarA;
            p40.g1 g1VarG = fVar.g();
            j50.a aVar = g1VarG instanceof j50.a ? (j50.a) g1VarG : null;
            k50.l lVarC = aVar != null ? aVar.c() : null;
            if (lVarC instanceof v40.w) {
                return new p.a(((v40.w) lVarC).P());
            }
            if (lVarC instanceof v40.z) {
                Method methodP = ((v40.z) lVarC).P();
                p40.a1 setter = fVar.getSetter();
                p40.g1 g1VarG2 = setter != null ? setter.g() : null;
                j50.a aVar2 = g1VarG2 instanceof j50.a ? (j50.a) g1VarG2 : null;
                k50.l lVarC2 = aVar2 != null ? aVar2.c() : null;
                v40.z zVar = lVarC2 instanceof v40.z ? (v40.z) lVarC2 : null;
                return new p.b(methodP, zVar != null ? zVar.P() : null);
            }
            throw new i3("Incorrect resolution sequence for Java field " + y0VarA + " (source = " + lVarC + ')');
        }
        p40.z0 getter = y0VarA.getGetter();
        kotlin.jvm.internal.s.f(getter);
        n.e eVarD = d(getter);
        p40.a1 setter2 = y0VarA.getSetter();
        return new p.d(eVarD, setter2 != null ? d(setter2) : null);
    }

    public final n g(p40.z possiblySubstitutedFunction) {
        Method methodP;
        d.b bVarB;
        d.b bVarE;
        kotlin.jvm.internal.s.i(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        p40.z zVarA = ((p40.z) w50.i.L(possiblySubstitutedFunction)).J0();
        kotlin.jvm.internal.s.h(zVarA, "getOriginal(...)");
        if (!(zVarA instanceof i60.b)) {
            if (zVarA instanceof f50.e) {
                p40.g1 g1VarG = ((f50.e) zVarA).g();
                j50.a aVar = g1VarG instanceof j50.a ? (j50.a) g1VarG : null;
                k50.l lVarC = aVar != null ? aVar.c() : null;
                v40.z zVar = lVarC instanceof v40.z ? (v40.z) lVarC : null;
                if (zVar != null && (methodP = zVar.P()) != null) {
                    return new n.c(methodP);
                }
                throw new i3("Incorrect resolution sequence for Java method " + zVarA);
            }
            if (!(zVarA instanceof f50.b)) {
                if (b(zVarA)) {
                    return d(zVarA);
                }
                throw new i3("Unknown origin of " + zVarA + " (" + zVarA.getClass() + ')');
            }
            p40.g1 g1VarG2 = ((f50.b) zVarA).g();
            j50.a aVar2 = g1VarG2 instanceof j50.a ? (j50.a) g1VarG2 : null;
            k50.l lVarC2 = aVar2 != null ? aVar2.c() : null;
            if (lVarC2 instanceof v40.t) {
                return new n.b(((v40.t) lVarC2).P());
            }
            if (lVarC2 instanceof v40.q) {
                v40.q qVar = (v40.q) lVarC2;
                if (qVar.p()) {
                    return new n.a(qVar.s());
                }
            }
            throw new i3("Incorrect resolution sequence for Java constructor " + zVarA + " (" + lVarC2 + ')');
        }
        i60.t tVar = (i60.t) zVarA;
        kotlin.reflect.jvm.internal.impl.protobuf.o oVarC0 = tVar.c0();
        if ((oVarC0 instanceof o50.j) && (bVarE = s50.h.f67334a.e((o50.j) oVarC0, tVar.F(), tVar.A())) != null) {
            return new n.e(bVarE);
        }
        if (!(oVarC0 instanceof o50.e) || (bVarB = s50.h.f67334a.b((o50.e) oVarC0, tVar.F(), tVar.A())) == null) {
            return d(zVarA);
        }
        p40.m mVarB = possiblySubstitutedFunction.b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        if (w50.k.b(mVarB)) {
            return new n.e(bVarB);
        }
        p40.m mVarB2 = possiblySubstitutedFunction.b();
        kotlin.jvm.internal.s.h(mVarB2, "getContainingDeclaration(...)");
        if (!w50.k.d(mVarB2)) {
            return new n.d(bVarB);
        }
        p40.l lVar = (p40.l) possiblySubstitutedFunction;
        if (lVar.Z()) {
            if (!kotlin.jvm.internal.s.e(bVarB.e(), "constructor-impl") || !x60.r.G(bVarB.d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        } else {
            if (!kotlin.jvm.internal.s.e(bVarB.e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
            p40.e eVarA0 = lVar.a0();
            kotlin.jvm.internal.s.h(eVarA0, "getConstructedClass(...)");
            String strU = k40.o.u(eVarA0);
            if (x60.r.G(bVarB.d(), ")V", false, 2, null)) {
                bVarB = d.b.c(bVarB, null, x60.r.I0(bVarB.d(), "V") + strU, 1, null);
            } else if (!x60.r.G(bVarB.d(), strU, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        }
        return new n.e(bVarB);
    }
}
