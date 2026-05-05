package g60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.e1;
import o50.b;
import p40.g1;
import p40.s1;

/* JADX INFO: compiled from: AnnotationDeserializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p40.h0 f31333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.m0 f31334b;

    /* JADX INFO: compiled from: AnnotationDeserializer.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31335a;

        static {
            int[] iArr = new int[b.C0873b.c.EnumC0876c.values().length];
            try {
                iArr[b.C0873b.c.EnumC0876c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f31335a = iArr;
        }
    }

    public g(p40.h0 module, p40.m0 notFoundClasses) {
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        this.f31333a = module;
        this.f31334b = notFoundClasses;
    }

    private final boolean b(y50.g<?> gVar, k60.t0 t0Var, b.C0873b.c cVar) {
        b.C0873b.c.EnumC0876c enumC0876cO = cVar.O();
        int i11 = enumC0876cO == null ? -1 : a.f31335a[enumC0876cO.ordinal()];
        if (i11 == 10) {
            p40.h hVarH = t0Var.M0().h();
            p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
            return eVar == null || m40.j.m0(eVar);
        }
        if (i11 != 13) {
            return kotlin.jvm.internal.s.e(gVar.a(this.f31333a), t0Var);
        }
        if (!(gVar instanceof y50.b) || ((y50.b) gVar).b().size() != cVar.F().size()) {
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
        }
        k60.t0 t0VarL = c().l(t0Var);
        if (t0VarL == null) {
            return false;
        }
        y50.b bVar = (y50.b) gVar;
        Iterable iterableO = kotlin.collections.u.o(bVar.b());
        if ((iterableO instanceof Collection) && ((Collection) iterableO).isEmpty()) {
            return true;
        }
        Iterator it = iterableO.iterator();
        while (it.hasNext()) {
            int iNextInt = ((kotlin.collections.o0) it).nextInt();
            y50.g<?> gVar2 = bVar.b().get(iNextInt);
            b.C0873b.c cVarD = cVar.D(iNextInt);
            kotlin.jvm.internal.s.h(cVarD, "getArrayElement(...)");
            if (!b(gVar2, t0VarL, cVarD)) {
                return false;
            }
        }
        return true;
    }

    private final m40.j c() {
        return this.f31333a.f();
    }

    private final l30.s<t50.f, y50.g<?>> d(b.C0873b c0873b, Map<t50.f, ? extends s1> map, q50.d dVar) {
        s1 s1Var = map.get(m0.b(dVar, c0873b.q()));
        if (s1Var == null) {
            return null;
        }
        t50.f fVarB = m0.b(dVar, c0873b.q());
        k60.t0 type = s1Var.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        b.C0873b.c cVarR = c0873b.r();
        kotlin.jvm.internal.s.h(cVarR, "getValue(...)");
        return new l30.s<>(fVarB, g(type, cVarR, dVar));
    }

    private final p40.e e(t50.b bVar) {
        return p40.y.d(this.f31333a, bVar, this.f31334b);
    }

    private final y50.g<?> g(k60.t0 t0Var, b.C0873b.c cVar, q50.d dVar) {
        y50.g<?> gVarF = f(t0Var, cVar, dVar);
        if (!b(gVarF, t0Var, cVar)) {
            gVarF = null;
        }
        if (gVarF != null) {
            return gVarF;
        }
        return y50.l.f90026b.a("Unexpected argument value: actual type " + cVar.O() + " != expected type " + t0Var);
    }

    public final q40.c a(o50.b proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        p40.e eVarE = e(m0.a(nameResolver, proto.u()));
        Map mapI = kotlin.collections.r0.i();
        if (proto.r() != 0 && !m60.l.m(eVarE) && w50.i.t(eVarE)) {
            Collection<p40.d> collectionL = eVarE.l();
            kotlin.jvm.internal.s.h(collectionL, "getConstructors(...)");
            p40.d dVar = (p40.d) kotlin.collections.u.U0(collectionL);
            if (dVar != null) {
                List<s1> listI = dVar.i();
                kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(listI, 10)), 16));
                for (Object obj : listI) {
                    linkedHashMap.put(((s1) obj).getName(), obj);
                }
                List<b.C0873b> listS = proto.s();
                kotlin.jvm.internal.s.h(listS, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (b.C0873b c0873b : listS) {
                    kotlin.jvm.internal.s.f(c0873b);
                    l30.s<t50.f, y50.g<?>> sVarD = d(c0873b, linkedHashMap, nameResolver);
                    if (sVarD != null) {
                        arrayList.add(sVarD);
                    }
                }
                mapI = kotlin.collections.r0.s(arrayList);
            }
        }
        return new q40.d(eVarE.o(), mapI, g1.f60915a);
    }

    public final y50.g<?> f(k60.t0 expectedType, b.C0873b.c value, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(expectedType, "expectedType");
        kotlin.jvm.internal.s.i(value, "value");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        Boolean boolD = q50.b.S.d(value.K());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        b.C0873b.c.EnumC0876c enumC0876cO = value.O();
        switch (enumC0876cO == null ? -1 : a.f31335a[enumC0876cO.ordinal()]) {
            case 1:
                byte bM = (byte) value.M();
                return zBooleanValue ? new y50.b0(bM) : new y50.d(bM);
            case 2:
                return new y50.e((char) value.M());
            case 3:
                short sM = (short) value.M();
                return zBooleanValue ? new y50.e0(sM) : new y50.x(sM);
            case 4:
                int iM = (int) value.M();
                return zBooleanValue ? new y50.c0(iM) : new y50.n(iM);
            case 5:
                long jM = value.M();
                return zBooleanValue ? new y50.d0(jM) : new y50.u(jM);
            case 6:
                return new y50.m(value.L());
            case 7:
                return new y50.j(value.I());
            case 8:
                return new y50.c(value.M() != 0);
            case 9:
                return new y50.y(nameResolver.getString(value.N()));
            case 10:
                return new y50.t(m0.a(nameResolver, value.G()), value.C());
            case 11:
                return new y50.k(m0.a(nameResolver, value.G()), m0.b(nameResolver, value.J()));
            case 12:
                o50.b bVarB = value.B();
                kotlin.jvm.internal.s.h(bVarB, "getAnnotation(...)");
                return new y50.a(a(bVarB, nameResolver));
            case 13:
                y50.i iVar = y50.i.f90023a;
                List<b.C0873b.c> listF = value.F();
                kotlin.jvm.internal.s.h(listF, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listF, 10));
                for (b.C0873b.c cVar : listF) {
                    e1 e1VarI = c().i();
                    kotlin.jvm.internal.s.h(e1VarI, "getAnyType(...)");
                    kotlin.jvm.internal.s.f(cVar);
                    arrayList.add(f(e1VarI, cVar, nameResolver));
                }
                return iVar.b(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.O() + " (expected " + expectedType + ')').toString());
        }
    }
}
