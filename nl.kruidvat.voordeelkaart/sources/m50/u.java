package m50;

import kotlin.NoWhenBranchMatchedException;
import m50.s;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
final class u implements t<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f49443a = new u();

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49444a;

        static {
            int[] iArr = new int[m40.m.values().length];
            try {
                iArr[m40.m.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m40.m.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m40.m.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m40.m.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m40.m.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m40.m.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m40.m.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m40.m.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f49444a = iArr;
        }
    }

    private u() {
    }

    @Override // m50.t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s c(s possiblyPrimitiveType) {
        kotlin.jvm.internal.s.i(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof s.d)) {
            return possiblyPrimitiveType;
        }
        s.d dVar = (s.d) possiblyPrimitiveType;
        if (dVar.i() == null) {
            return possiblyPrimitiveType;
        }
        String strF = b60.d.c(dVar.i().j()).f();
        kotlin.jvm.internal.s.h(strF, "getInternalName(...)");
        return e(strF);
    }

    @Override // m50.t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s a(String representation) {
        b60.e eVar;
        kotlin.jvm.internal.s.i(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        b60.e[] eVarArrValues = b60.e.values();
        int length = eVarArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i11];
            if (eVar.d().charAt(0) == cCharAt) {
                break;
            }
            i11++;
        }
        if (eVar != null) {
            return new s.d(eVar);
        }
        if (cCharAt == 'V') {
            return new s.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            return new s.a(a(strSubstring));
        }
        if (cCharAt == 'L') {
            x60.r.e0(representation, ';', false, 2, null);
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        kotlin.jvm.internal.s.h(strSubstring2, "substring(...)");
        return new s.c(strSubstring2);
    }

    @Override // m50.t
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public s.c e(String internalName) {
        kotlin.jvm.internal.s.i(internalName, "internalName");
        return new s.c(internalName);
    }

    @Override // m50.t
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public s b(m40.m primitiveType) {
        kotlin.jvm.internal.s.i(primitiveType, "primitiveType");
        switch (a.f49444a[primitiveType.ordinal()]) {
            case 1:
                return s.f49431a.a();
            case 2:
                return s.f49431a.c();
            case 3:
                return s.f49431a.b();
            case 4:
                return s.f49431a.h();
            case 5:
                return s.f49431a.f();
            case 6:
                return s.f49431a.e();
            case 7:
                return s.f49431a.g();
            case 8:
                return s.f49431a.d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // m50.t
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public s f() {
        return e("java/lang/Class");
    }

    @Override // m50.t
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String d(s type) {
        String strD;
        kotlin.jvm.internal.s.i(type, "type");
        if (type instanceof s.a) {
            return '[' + d(((s.a) type).i());
        }
        if (type instanceof s.d) {
            b60.e eVarI = ((s.d) type).i();
            return (eVarI == null || (strD = eVarI.d()) == null) ? "V" : strD;
        }
        if (!(type instanceof s.c)) {
            throw new NoWhenBranchMatchedException();
        }
        return 'L' + ((s.c) type).i() + ';';
    }
}
