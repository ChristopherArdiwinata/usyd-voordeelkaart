package z40;

import com.modiface.mfecommon.utils.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.a0;
import l30.c0;
import l30.e0;
import l30.h0;
import l30.z;
import o50.b;
import y40.e;

/* JADX INFO: compiled from: ReadUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: compiled from: ReadUtils.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f91946a;

        static {
            int[] iArr = new int[b.C0873b.c.EnumC0876c.values().length];
            try {
                iArr[b.C0873b.c.EnumC0876c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.LONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.C0873b.c.EnumC0876c.CHAR.ordinal()] = 5;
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
            f91946a = iArr;
        }
    }

    public static final String a(q50.d dVar, int i11) {
        s.i(dVar, "<this>");
        String strB = dVar.b(i11);
        if (!dVar.a(i11)) {
            return strB;
        }
        return h.f20778d + strB;
    }

    public static final y40.d b(o50.b bVar, q50.d strings) {
        s.i(bVar, "<this>");
        s.i(strings, "strings");
        String strA = a(strings, bVar.u());
        List<b.C0873b> listS = bVar.s();
        s.h(listS, "getArgumentList(...)");
        ArrayList arrayList = new ArrayList();
        for (b.C0873b c0873b : listS) {
            b.C0873b.c cVarR = c0873b.r();
            s.h(cVarR, "getValue(...)");
            y40.e eVarC = c(cVarR, strings);
            l30.s sVarA = eVarC != null ? z.a(strings.getString(c0873b.q()), eVarC) : null;
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return new y40.d(strA, r0.s(arrayList));
    }

    public static final y40.e c(b.C0873b.c cVar, q50.d strings) {
        s.i(cVar, "<this>");
        s.i(strings, "strings");
        if (q50.b.S.d(cVar.K()).booleanValue()) {
            b.C0873b.c.EnumC0876c enumC0876cO = cVar.O();
            int i11 = enumC0876cO != null ? a.f91946a[enumC0876cO.ordinal()] : -1;
            if (i11 == 1) {
                return new e.p(a0.b((byte) cVar.M()), null);
            }
            if (i11 == 2) {
                return new e.s(h0.b((short) cVar.M()), null);
            }
            if (i11 == 3) {
                return new e.q(c0.b((int) cVar.M()), null);
            }
            if (i11 == 4) {
                return new e.r(e0.b(cVar.M()), null);
            }
            throw new IllegalStateException(("Cannot read value of unsigned type: " + cVar.O()).toString());
        }
        b.C0873b.c.EnumC0876c enumC0876cO2 = cVar.O();
        switch (enumC0876cO2 != null ? a.f91946a[enumC0876cO2.ordinal()] : -1) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return new e.C1313e((byte) cVar.M());
            case 2:
                return new e.n((short) cVar.M());
            case 3:
                return new e.j((int) cVar.M());
            case 4:
                return new e.m(cVar.M());
            case 5:
                return new e.f((char) cVar.M());
            case 6:
                return new e.i(cVar.L());
            case 7:
                return new e.g(cVar.I());
            case 8:
                return new e.d(cVar.M() != 0);
            case 9:
                return new e.o(strings.getString(cVar.N()));
            case 10:
                String strA = a(strings, cVar.G());
                return cVar.C() == 0 ? new e.k(strA) : new e.b(strA, cVar.C());
            case 11:
                return new e.h(a(strings, cVar.G()), strings.getString(cVar.J()));
            case 12:
                o50.b bVarB = cVar.B();
                s.h(bVarB, "getAnnotation(...)");
                return new e.a(b(bVarB, strings));
            case 13:
                List<b.C0873b.c> listF = cVar.F();
                s.h(listF, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList();
                for (b.C0873b.c cVar2 : listF) {
                    s.f(cVar2);
                    y40.e eVarC = c(cVar2, strings);
                    if (eVarC != null) {
                        arrayList.add(eVarC);
                    }
                }
                return new e.c(arrayList);
        }
    }
}
