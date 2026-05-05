package w50;

import java.util.Collections;
import java.util.List;
import k60.e1;
import k60.f2;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.w0;
import p40.b;
import p40.b1;
import p40.e0;
import p40.f1;
import p40.g1;
import p40.h0;
import p40.l1;
import p40.y0;
import p40.z;
import q40.h;
import s40.k0;
import s40.l0;
import s40.m0;
import s40.n0;
import s40.o0;
import s40.u0;

/* JADX INFO: compiled from: DescriptorFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: compiled from: DescriptorFactory.java */
    private static class a extends s40.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p40.e eVar, g1 g1Var, boolean z11) {
            super(eVar, null, q40.h.f62446x0.b(), true, b.a.DECLARATION, g1Var);
            if (eVar == null) {
                e0(0);
            }
            if (g1Var == null) {
                e0(1);
            }
            p1(Collections.EMPTY_LIST, i.k(eVar, z11));
        }

        private static /* synthetic */ void e0(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    private static /* synthetic */ void a(int i11) {
        String str = (i11 == 12 || i11 == 23 || i11 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 12 || i11 == 23 || i11 == 25) ? 2 : 3];
        switch (i11) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i11 == 12) {
            objArr[1] = "createSetter";
        } else if (i11 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i11 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i11) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 12 && i11 != 23 && i11 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b1 b(p40.a aVar, t0 t0Var, t50.f fVar, q40.h hVar, int i11) {
        if (aVar == null) {
            a(32);
        }
        if (hVar == null) {
            a(33);
        }
        if (t0Var == null) {
            return null;
        }
        return new n0(aVar, new e60.c(aVar, t0Var, fVar, null), hVar, t50.g.a(i11));
    }

    public static b1 c(p40.e eVar, t0 t0Var, t50.f fVar, q40.h hVar, int i11) {
        if (eVar == null) {
            a(34);
        }
        if (hVar == null) {
            a(35);
        }
        if (t0Var == null) {
            return null;
        }
        return new n0(eVar, new e60.b(eVar, t0Var, fVar, null), hVar, t50.g.a(i11));
    }

    public static l0 d(y0 y0Var, q40.h hVar) {
        if (y0Var == null) {
            a(13);
        }
        if (hVar == null) {
            a(14);
        }
        return j(y0Var, hVar, true, false, false);
    }

    public static m0 e(y0 y0Var, q40.h hVar, q40.h hVar2) {
        if (y0Var == null) {
            a(0);
        }
        if (hVar == null) {
            a(1);
        }
        if (hVar2 == null) {
            a(2);
        }
        return n(y0Var, hVar, hVar2, true, false, false, y0Var.g());
    }

    public static y0 f(p40.e eVar) {
        if (eVar == null) {
            a(26);
        }
        h0 h0VarG = i.g(eVar);
        p40.e eVarA = w.a(h0VarG).a(h0VarG);
        if (eVarA == null) {
            return null;
        }
        h.a aVar = q40.h.f62446x0;
        q40.h hVarB = aVar.b();
        e0 e0Var = e0.FINAL;
        p40.u uVar = p40.t.f60943e;
        t50.f fVar = m40.p.f49237e;
        b.a aVar2 = b.a.SYNTHESIZED;
        k0 k0VarN0 = k0.N0(eVar, hVarB, e0Var, uVar, false, fVar, aVar2, eVar.g(), false, false, false, false, false, false);
        l0 l0Var = new l0(k0VarN0, aVar.b(), e0Var, uVar, false, false, false, aVar2, null, eVar.g());
        k0VarN0.T0(l0Var, null);
        e1 e1VarI = w0.i(t1.f43260b.k(), eVarA.j(), Collections.singletonList(new f2(eVar.o())), false);
        List<? extends l1> list = Collections.EMPTY_LIST;
        k0VarN0.a1(e1VarI, list, null, null, list);
        l0Var.P0(k0VarN0.getReturnType());
        return k0VarN0;
    }

    public static f1 g(p40.e eVar) {
        if (eVar == null) {
            a(24);
        }
        h.a aVar = q40.h.f62446x0;
        o0 o0VarK1 = o0.k1(eVar, aVar.b(), m40.p.f49238f, b.a.SYNTHESIZED, eVar.g());
        u0 u0Var = new u0(o0VarK1, null, 0, aVar.b(), t50.f.i("value"), a60.e.m(eVar).X(), false, false, false, null, eVar.g());
        List<b1> list = Collections.EMPTY_LIST;
        o0 o0VarM1 = o0VarK1.Q0(null, null, list, list, Collections.singletonList(u0Var), eVar.o(), e0.FINAL, p40.t.f60943e);
        if (o0VarM1 == null) {
            a(25);
        }
        return o0VarM1;
    }

    public static f1 h(p40.e eVar) {
        if (eVar == null) {
            a(22);
        }
        o0 o0VarK1 = o0.k1(eVar, q40.h.f62446x0.b(), m40.p.f49236d, b.a.SYNTHESIZED, eVar.g());
        List<b1> list = Collections.EMPTY_LIST;
        o0 o0VarM1 = o0VarK1.Q0(null, null, list, list, list, a60.e.m(eVar).m(p2.INVARIANT, eVar.o()), e0.FINAL, p40.t.f60943e);
        if (o0VarM1 == null) {
            a(23);
        }
        return o0VarM1;
    }

    public static b1 i(p40.a aVar, t0 t0Var, q40.h hVar) {
        if (aVar == null) {
            a(30);
        }
        if (hVar == null) {
            a(31);
        }
        if (t0Var == null) {
            return null;
        }
        return new n0(aVar, new e60.d(aVar, t0Var, null), hVar);
    }

    public static l0 j(y0 y0Var, q40.h hVar, boolean z11, boolean z12, boolean z13) {
        if (y0Var == null) {
            a(15);
        }
        if (hVar == null) {
            a(16);
        }
        return k(y0Var, hVar, z11, z12, z13, y0Var.g());
    }

    public static l0 k(y0 y0Var, q40.h hVar, boolean z11, boolean z12, boolean z13, g1 g1Var) {
        if (y0Var == null) {
            a(17);
        }
        if (hVar == null) {
            a(18);
        }
        if (g1Var == null) {
            a(19);
        }
        return new l0(y0Var, hVar, y0Var.q(), y0Var.getVisibility(), z11, z12, z13, b.a.DECLARATION, null, g1Var);
    }

    public static s40.i l(p40.e eVar, g1 g1Var) {
        if (eVar == null) {
            a(20);
        }
        if (g1Var == null) {
            a(21);
        }
        return new a(eVar, g1Var, false);
    }

    public static m0 m(y0 y0Var, q40.h hVar, q40.h hVar2, boolean z11, boolean z12, boolean z13, p40.u uVar, g1 g1Var) {
        if (y0Var == null) {
            a(7);
        }
        if (hVar == null) {
            a(8);
        }
        if (hVar2 == null) {
            a(9);
        }
        if (uVar == null) {
            a(10);
        }
        if (g1Var == null) {
            a(11);
        }
        m0 m0Var = new m0(y0Var, hVar, y0Var.q(), uVar, z11, z12, z13, b.a.DECLARATION, null, g1Var);
        m0Var.Q0(m0.O0(m0Var, y0Var.getType(), hVar2));
        return m0Var;
    }

    public static m0 n(y0 y0Var, q40.h hVar, q40.h hVar2, boolean z11, boolean z12, boolean z13, g1 g1Var) {
        if (y0Var == null) {
            a(3);
        }
        if (hVar == null) {
            a(4);
        }
        if (hVar2 == null) {
            a(5);
        }
        if (g1Var == null) {
            a(6);
        }
        return m(y0Var, hVar, hVar2, z11, z12, z13, y0Var.getVisibility(), g1Var);
    }

    private static boolean o(z zVar) {
        if (zVar == null) {
            a(29);
        }
        return zVar.getKind() == b.a.SYNTHESIZED && i.A(zVar.b());
    }

    public static boolean p(z zVar) {
        if (zVar == null) {
            a(28);
        }
        return zVar.getName().equals(m40.p.f49238f) && o(zVar);
    }

    public static boolean q(z zVar) {
        if (zVar == null) {
            a(27);
        }
        return zVar.getName().equals(m40.p.f49236d) && o(zVar);
    }
}
