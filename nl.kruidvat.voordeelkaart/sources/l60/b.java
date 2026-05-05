package l60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import k60.b1;
import k60.d1;
import k60.d2;
import k60.e1;
import k60.h1;
import k60.i2;
import k60.j2;
import k60.k0;
import k60.l2;
import k60.o2;
import k60.p2;
import k60.s0;
import k60.t0;
import k60.w0;
import k60.w1;
import k60.x0;
import k60.x1;
import k60.y1;
import kotlin.collections.r0;
import kotlin.jvm.internal.o0;
import m40.p;
import p40.f0;
import p40.k1;
import p40.l1;

/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface b extends j2, o60.v {

    /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
    public static final class a {

        /* JADX INFO: renamed from: l60.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
        public static final class C0661a extends w1.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f46340a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i2 f46341b;

            C0661a(b bVar, i2 i2Var) {
                this.f46340a = bVar;
                this.f46341b = i2Var;
            }

            @Override // k60.w1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public o60.k a(w1 state, o60.i type) {
                kotlin.jvm.internal.s.i(state, "state");
                kotlin.jvm.internal.s.i(type, "type");
                b bVar = this.f46340a;
                i2 i2Var = this.f46341b;
                o60.i iVarX0 = bVar.x0(type);
                kotlin.jvm.internal.s.g(iVarX0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                t0 t0VarO = i2Var.o((t0) iVarX0, p2.INVARIANT);
                kotlin.jvm.internal.s.h(t0VarO, "safeSubstitute(...)");
                o60.k kVarA = bVar.a((o60.i) t0VarO);
                kotlin.jvm.internal.s.f(kVarA);
                return kVarA;
            }
        }

        public static o60.i A(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return w50.k.j((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static List<o60.i> B(b bVar, o60.q receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof l1) {
                List<t0> upperBounds = ((l1) receiver).getUpperBounds();
                kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.y C(b bVar, o60.m receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof d2) {
                p2 p2VarB = ((d2) receiver).b();
                kotlin.jvm.internal.s.h(p2VarB, "getProjectionKind(...)");
                return o60.u.a(p2VarB);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.y D(b bVar, o60.q receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof l1) {
                p2 p2VarK = ((l1) receiver).k();
                kotlin.jvm.internal.s.h(p2VarK, "getVariance(...)");
                return o60.u.a(p2VarK);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean E(b bVar, o60.i receiver, t50.c fqName) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            kotlin.jvm.internal.s.i(fqName, "fqName");
            if (receiver instanceof t0) {
                return ((t0) receiver).getAnnotations().v0(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean F(b bVar, o60.q receiver, o60.p pVar) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (!(receiver instanceof l1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
            }
            l1 l1Var = (l1) receiver;
            if (pVar == null ? true : pVar instanceof x1) {
                return p60.d.r(l1Var, (x1) pVar, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + l1Var + ", " + o0.c(l1Var.getClass())).toString());
        }

        public static boolean G(b bVar, o60.j a11, o60.j b11) {
            kotlin.jvm.internal.s.i(a11, "a");
            kotlin.jvm.internal.s.i(b11, "b");
            if (!(a11 instanceof e1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a11 + ", " + o0.c(a11.getClass())).toString());
            }
            if (b11 instanceof e1) {
                return ((e1) a11).K0() == ((e1) b11).K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b11 + ", " + o0.c(b11.getClass())).toString());
        }

        public static o60.i H(b bVar, Collection<? extends o60.i> types) {
            kotlin.jvm.internal.s.i(types, "types");
            return d.a(types);
        }

        public static boolean I(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return m40.j.x0((x1) receiver, p.a.f49261b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean J(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return m40.j.d0((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean K(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return ((x1) receiver).h() instanceof p40.e;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean L(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
                return (eVar == null || !f0.a(eVar) || eVar.getKind() == p40.f.ENUM_ENTRY || eVar.getKind() == p40.f.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean M(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return ((x1) receiver).i();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean N(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return x0.a((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean O(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
                return (eVar != null ? eVar.S() : null) instanceof p40.a0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean P(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return receiver instanceof y50.q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean Q(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return receiver instanceof s0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean R(b bVar) {
            return false;
        }

        public static boolean S(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            return (receiver instanceof e1) && ((e1) receiver).N0();
        }

        public static boolean T(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            return receiver instanceof b1;
        }

        public static boolean U(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return m40.j.x0((x1) receiver, p.a.f49263c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean V(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return l2.l((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean W(b bVar, o60.d receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            return receiver instanceof x50.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean X(b bVar, o60.k receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return m40.j.t0((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean Y(b bVar, o60.d receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).Y0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean Z(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return receiver instanceof d1;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean a(b bVar, o60.p c12, o60.p c22) {
            kotlin.jvm.internal.s.i(c12, "c1");
            kotlin.jvm.internal.s.i(c22, "c2");
            if (!(c12 instanceof x1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c12 + ", " + o0.c(c12.getClass())).toString());
            }
            if (c22 instanceof x1) {
                return kotlin.jvm.internal.s.e(c12, c22);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c22 + ", " + o0.c(c22.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean a0(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                if (x0.a((t0) receiver)) {
                    return false;
                }
                e1 e1Var = (e1) receiver;
                if (e1Var.M0().h() instanceof k1) {
                    return false;
                }
                return e1Var.M0().h() != null || (receiver instanceof x50.a) || (receiver instanceof i) || (receiver instanceof k60.z) || (e1Var.M0() instanceof y50.q) || b0(bVar, (o60.k) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static int b(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return ((t0) receiver).K0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        private static boolean b0(b bVar, o60.k kVar) {
            return (kVar instanceof h1) && bVar.b(((h1) kVar).F0());
        }

        public static o60.k c(b bVar, o60.i componentType) {
            kotlin.jvm.internal.s.i(componentType, "componentType");
            if (componentType instanceof t0) {
                e1 e1VarM = bVar.f().m(p2.INVARIANT, (t0) componentType);
                kotlin.jvm.internal.s.h(e1VarM, "getArrayType(...)");
                return e1VarM;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + o0.c(bVar.getClass())).toString());
        }

        public static boolean c0(b bVar, o60.m receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof d2) {
                return ((d2) receiver).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.l d(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                return (o60.l) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean d0(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                return p60.d.u((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.d e(b bVar, o60.k receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                if (receiver instanceof h1) {
                    return bVar.d(((h1) receiver).F0());
                }
                if (receiver instanceof i) {
                    return (i) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean e0(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                return p60.d.v((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.e f(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                if (receiver instanceof k60.z) {
                    return (k60.z) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean f0(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            return (receiver instanceof o2) && (((o2) receiver).M0() instanceof r);
        }

        public static o60.f g(b bVar, o60.g receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof k0) {
                if (receiver instanceof k60.f0) {
                    return (k60.f0) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static boolean g0(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                return hVarH != null && m40.j.C0(hVarH);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.g h(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                o2 o2VarP0 = ((t0) receiver).P0();
                if (o2VarP0 instanceof k0) {
                    return (k0) o2VarP0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.k h0(b bVar, o60.g receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof k0) {
                return ((k0) receiver).U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.k i(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                o2 o2VarP0 = ((t0) receiver).P0();
                if (o2VarP0 instanceof e1) {
                    return (e1) o2VarP0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.i i0(b bVar, o60.d receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).X0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.m j(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return p60.d.d((t0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.i j0(b bVar, o60.i receiver, boolean z11) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof o2) {
                return c.b((o2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static e1 k(b bVar, o60.j type, o60.b status) {
            kotlin.jvm.internal.s.i(type, "type");
            kotlin.jvm.internal.s.i(status, "status");
            if (type instanceof e1) {
                return o.b((e1) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + o0.c(type.getClass())).toString());
        }

        public static w1 k0(b bVar, boolean z11, boolean z12, boolean z13) {
            return l60.a.b(z11, z12, bVar, null, null, 24, null);
        }

        public static o60.b l(b bVar, o60.d receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.k l0(b bVar) {
            e1 e1VarJ = bVar.f().J();
            kotlin.jvm.internal.s.h(e1VarJ, "getNullableAnyType(...)");
            return e1VarJ;
        }

        public static o60.i m(b bVar, o60.j lowerBound, o60.j upperBound) {
            kotlin.jvm.internal.s.i(lowerBound, "lowerBound");
            kotlin.jvm.internal.s.i(upperBound, "upperBound");
            if (!(lowerBound instanceof e1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + o0.c(bVar.getClass())).toString());
            }
            if (upperBound instanceof e1) {
                return w0.e((e1) lowerBound, (e1) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + o0.c(bVar.getClass())).toString());
        }

        public static o60.k m0(b bVar, o60.e receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof k60.z) {
                return ((k60.z) receiver).Y0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.m n(b bVar, o60.i receiver, int i11) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return ((t0) receiver).K0().get(i11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static int n0(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                return ((x1) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static List<o60.m> o(b bVar, o60.i receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof t0) {
                return ((t0) receiver).K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static Collection<o60.i> o0(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            o60.p pVarC = bVar.c(receiver);
            if (pVarC instanceof y50.q) {
                return ((y50.q) pVarC).j();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static m40.j p(b bVar) {
            throw new UnsupportedOperationException("Not supported");
        }

        public static o60.m p0(b bVar, o60.c receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof n) {
                return ((n) receiver).s();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static t50.d q(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                kotlin.jvm.internal.s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return a60.e.p((p40.e) hVarH);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.i q0(b bVar, o60.r receiver, o60.i type) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            kotlin.jvm.internal.s.i(type, "type");
            if (!(type instanceof o2)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + o0.c(type.getClass())).toString());
            }
            if (receiver instanceof i2) {
                t0 t0VarO = ((i2) receiver).o((t0) type, p2.INVARIANT);
                kotlin.jvm.internal.s.h(t0VarO, "safeSubstitute(...)");
                return t0VarO;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.q r(b bVar, o60.p receiver, int i11) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                l1 l1Var = ((x1) receiver).getParameters().get(i11);
                kotlin.jvm.internal.s.h(l1Var, "get(...)");
                return l1Var;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static w1.c r0(b bVar, o60.j type) {
            kotlin.jvm.internal.s.i(type, "type");
            if (type instanceof e1) {
                return new C0661a(bVar, y1.f43300c.a((t0) type).c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + o0.c(type.getClass())).toString());
        }

        public static List<o60.q> s(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                List<l1> parameters = ((x1) receiver).getParameters();
                kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static Collection<o60.i> s0(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                Collection<t0> collectionM = ((x1) receiver).m();
                kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
                return collectionM;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static m40.m t(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                kotlin.jvm.internal.s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return m40.j.Q((p40.e) hVarH);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.c t0(b bVar, o60.d receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof i) {
                return ((i) receiver).M0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static m40.m u(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                kotlin.jvm.internal.s.g(hVarH, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return m40.j.T((p40.e) hVarH);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.p u0(b bVar, o60.j receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                return ((e1) receiver).M0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.i v(b bVar, o60.q receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof l1) {
                return p60.d.o((l1) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.r v0(b bVar, Map<o60.p, ? extends o60.i> map) {
            kotlin.jvm.internal.s.i(map, "map");
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<o60.p, ? extends o60.i> entry : map.entrySet()) {
                o60.p key = entry.getKey();
                o60.i value = entry.getValue();
                kotlin.jvm.internal.s.g(key, "null cannot be cast to non-null type org.jetbrains.kotlin.types.TypeConstructor");
                kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                arrayList.add(l30.z.a((x1) key, p60.d.d((t0) value)));
            }
            i2 i2VarF = i2.f(r0.s(arrayList));
            kotlin.jvm.internal.s.h(i2VarF, "let(...)");
            return i2VarF;
        }

        public static o60.i w(b bVar, o60.m receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (bVar.e(receiver)) {
                return null;
            }
            if (receiver instanceof d2) {
                return ((d2) receiver).getType().P0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.k w0(b bVar, o60.g receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof k0) {
                return ((k0) receiver).V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.p x(b bVar, o60.q receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof l1) {
                x1 x1VarJ = ((l1) receiver).j();
                kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
                return x1VarJ;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.i x0(b bVar, o60.i receiver, boolean z11) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof o60.j) {
                return bVar.h((o60.j) receiver, z11);
            }
            if (!(receiver instanceof o60.g)) {
                throw new IllegalStateException("sealed");
            }
            o60.g gVar = (o60.g) receiver;
            return bVar.c0(bVar.h((o60.j) bVar.i(gVar), z11), bVar.h((o60.j) bVar.g(gVar), z11));
        }

        public static o60.q y(b bVar, o60.x receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof r) {
                return ((r) receiver).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.k y0(b bVar, o60.j receiver, boolean z11) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof e1) {
                return ((e1) receiver).Q0(z11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }

        public static o60.q z(b bVar, o60.p receiver) {
            kotlin.jvm.internal.s.i(receiver, "$receiver");
            if (receiver instanceof x1) {
                p40.h hVarH = ((x1) receiver).h();
                if (hVarH instanceof l1) {
                    return (l1) hVarH;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + o0.c(receiver.getClass())).toString());
        }
    }

    @Override // o60.s
    o60.k a(o60.i iVar);

    @Override // o60.s
    boolean b(o60.j jVar);

    @Override // o60.s
    o60.p c(o60.j jVar);

    o60.i c0(o60.j jVar, o60.j jVar2);

    @Override // o60.s
    o60.d d(o60.k kVar);

    @Override // o60.s
    boolean e(o60.m mVar);

    m40.j f();

    @Override // o60.s
    o60.k g(o60.g gVar);

    @Override // o60.s
    o60.k h(o60.j jVar, boolean z11);

    @Override // o60.s
    o60.k i(o60.g gVar);
}
