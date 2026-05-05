package com.google.crypto.tink.shaded.protobuf;

import com.adyen.threeds2.R;
import com.google.crypto.tink.shaded.protobuf.e;
import com.google.crypto.tink.shaded.protobuf.h;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.z;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes4.dex */
final class s0<T> implements e1<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f18886r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f18887s = o1.D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f18888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f18889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p0 f18892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f18893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f18894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f18895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f18896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f18897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f18898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f18899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u0 f18900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f0 f18901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k1<?, ?> f18902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p<?> f18903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k0 f18904q;

    private s0(int[] iArr, Object[] objArr, int i11, int i12, p0 p0Var, boolean z11, boolean z12, int[] iArr2, int i13, int i14, u0 u0Var, f0 f0Var, k1<?, ?> k1Var, p<?> pVar, k0 k0Var) {
        this.f18888a = iArr;
        this.f18889b = objArr;
        this.f18890c = i11;
        this.f18891d = i12;
        this.f18894g = p0Var instanceof x;
        this.f18895h = z11;
        this.f18893f = pVar != null && pVar.e(p0Var);
        this.f18896i = z12;
        this.f18897j = iArr2;
        this.f18898k = i13;
        this.f18899l = i14;
        this.f18900m = u0Var;
        this.f18901n = f0Var;
        this.f18902o = k1Var;
        this.f18903p = pVar;
        this.f18892e = p0Var;
        this.f18904q = k0Var;
    }

    private static boolean A(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof x) {
            return ((x) obj).x();
        }
        return true;
    }

    private boolean B(T t11, T t12, int i11) {
        long jE0 = e0(i11) & 1048575;
        return o1.z(t11, jE0) == o1.z(t12, jE0);
    }

    private boolean C(T t11, int i11, int i12) {
        return o1.z(t11, (long) (e0(i12) & 1048575)) == i11;
    }

    private static boolean D(int i11) {
        return (i11 & 268435456) != 0;
    }

    private static List<?> E(Object obj, long j11) {
        return (List) o1.C(obj, j11);
    }

    private static <T> long F(T t11, long j11) {
        return o1.A(t11, j11);
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.t.b<ET>> void G(com.google.crypto.tink.shaded.protobuf.k1<UT, UB> r17, com.google.crypto.tink.shaded.protobuf.p<ET> r18, T r19, com.google.crypto.tink.shaded.protobuf.d1 r20, com.google.crypto.tink.shaded.protobuf.o r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.G(com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p, java.lang.Object, com.google.crypto.tink.shaded.protobuf.d1, com.google.crypto.tink.shaded.protobuf.o):void");
    }

    private final <K, V> void H(Object obj, int i11, Object obj2, o oVar, d1 d1Var) throws IOException {
        long jR = R(q0(i11));
        Object objC = o1.C(obj, jR);
        if (objC == null) {
            objC = this.f18904q.newMapField(obj2);
            o1.R(obj, jR, objC);
        } else if (this.f18904q.isImmutable(objC)) {
            Object objNewMapField = this.f18904q.newMapField(obj2);
            this.f18904q.mergeFrom(objNewMapField, objC);
            o1.R(obj, jR, objNewMapField);
            objC = objNewMapField;
        }
        Map<?, ?> mapForMutableMapData = this.f18904q.forMutableMapData(objC);
        this.f18904q.forMapMetadata(obj2);
        d1Var.c(mapForMutableMapData, null, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void I(T t11, T t12, int i11) {
        if (v(t12, i11)) {
            long jR = R(q0(i11));
            Unsafe unsafe = f18887s;
            Object object = unsafe.getObject(t12, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i11) + " is present but null: " + t12);
            }
            e1 e1VarO = o(i11);
            if (!v(t11, i11)) {
                if (A(object)) {
                    Object objNewInstance = e1VarO.newInstance();
                    e1VarO.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t11, jR, objNewInstance);
                } else {
                    unsafe.putObject(t11, jR, object);
                }
                k0(t11, i11);
                return;
            }
            Object object2 = unsafe.getObject(t11, jR);
            if (!A(object2)) {
                Object objNewInstance2 = e1VarO.newInstance();
                e1VarO.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t11, jR, objNewInstance2);
                object2 = objNewInstance2;
            }
            e1VarO.mergeFrom(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void J(T t11, T t12, int i11) {
        int iQ = Q(i11);
        if (C(t12, iQ, i11)) {
            long jR = R(q0(i11));
            Unsafe unsafe = f18887s;
            Object object = unsafe.getObject(t12, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i11) + " is present but null: " + t12);
            }
            e1 e1VarO = o(i11);
            if (!C(t11, iQ, i11)) {
                if (A(object)) {
                    Object objNewInstance = e1VarO.newInstance();
                    e1VarO.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t11, jR, objNewInstance);
                } else {
                    unsafe.putObject(t11, jR, object);
                }
                l0(t11, iQ, i11);
                return;
            }
            Object object2 = unsafe.getObject(t11, jR);
            if (!A(object2)) {
                Object objNewInstance2 = e1VarO.newInstance();
                e1VarO.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t11, jR, objNewInstance2);
                object2 = objNewInstance2;
            }
            e1VarO.mergeFrom(object2, object);
        }
    }

    private void K(T t11, T t12, int i11) {
        int iQ0 = q0(i11);
        long jR = R(iQ0);
        int iQ = Q(i11);
        switch (p0(iQ0)) {
            case 0:
                if (v(t12, i11)) {
                    o1.N(t11, jR, o1.x(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 1:
                if (v(t12, i11)) {
                    o1.O(t11, jR, o1.y(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 2:
                if (v(t12, i11)) {
                    o1.Q(t11, jR, o1.A(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 3:
                if (v(t12, i11)) {
                    o1.Q(t11, jR, o1.A(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 4:
                if (v(t12, i11)) {
                    o1.P(t11, jR, o1.z(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 5:
                if (v(t12, i11)) {
                    o1.Q(t11, jR, o1.A(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 6:
                if (v(t12, i11)) {
                    o1.P(t11, jR, o1.z(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 7:
                if (v(t12, i11)) {
                    o1.H(t11, jR, o1.r(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 8:
                if (v(t12, i11)) {
                    o1.R(t11, jR, o1.C(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 9:
                I(t11, t12, i11);
                break;
            case 10:
                if (v(t12, i11)) {
                    o1.R(t11, jR, o1.C(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 11:
                if (v(t12, i11)) {
                    o1.P(t11, jR, o1.z(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 12:
                if (v(t12, i11)) {
                    o1.P(t11, jR, o1.z(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 13:
                if (v(t12, i11)) {
                    o1.P(t11, jR, o1.z(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 14:
                if (v(t12, i11)) {
                    o1.Q(t11, jR, o1.A(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 15:
                if (v(t12, i11)) {
                    o1.P(t11, jR, o1.z(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 16:
                if (v(t12, i11)) {
                    o1.Q(t11, jR, o1.A(t12, jR));
                    k0(t11, i11);
                }
                break;
            case 17:
                I(t11, t12, i11);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case 44:
            case 45:
            case 46:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
            case 49:
                this.f18901n.d(t11, t12, jR);
                break;
            case 50:
                g1.F(this.f18904q, t11, t12, jR);
                break;
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
            case R.styleable.AppCompatTheme_colorError /* 56 */:
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                if (C(t12, iQ, i11)) {
                    o1.R(t11, jR, o1.C(t12, jR));
                    l0(t11, iQ, i11);
                }
                break;
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                J(t11, t12, i11);
                break;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
            case 64:
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                if (C(t12, iQ, i11)) {
                    o1.R(t11, jR, o1.C(t12, jR));
                    l0(t11, iQ, i11);
                }
                break;
            case 68:
                J(t11, t12, i11);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object L(T t11, int i11) {
        e1 e1VarO = o(i11);
        long jR = R(q0(i11));
        if (!v(t11, i11)) {
            return e1VarO.newInstance();
        }
        Object object = f18887s.getObject(t11, jR);
        if (A(object)) {
            return object;
        }
        Object objNewInstance = e1VarO.newInstance();
        if (object != null) {
            e1VarO.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object M(T t11, int i11, int i12) {
        e1 e1VarO = o(i12);
        if (!C(t11, i11, i12)) {
            return e1VarO.newInstance();
        }
        Object object = f18887s.getObject(t11, R(q0(i12)));
        if (A(object)) {
            return object;
        }
        Object objNewInstance = e1VarO.newInstance();
        if (object != null) {
            e1VarO.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> s0<T> N(Class<T> cls, n0 n0Var, u0 u0Var, f0 f0Var, k1<?, ?> k1Var, p<?> pVar, k0 k0Var) {
        return n0Var instanceof c1 ? P((c1) n0Var, u0Var, f0Var, k1Var, pVar, k0Var) : O((i1) n0Var, u0Var, f0Var, k1Var, pVar, k0Var);
    }

    static <T> s0<T> O(i1 i1Var, u0 u0Var, f0 f0Var, k1<?, ?> k1Var, p<?> pVar, k0 k0Var) {
        boolean z11 = i1Var.getSyntax() == z0.PROTO3;
        s[] sVarArrB = i1Var.b();
        if (sVarArrB.length != 0) {
            s sVar = sVarArrB[0];
            throw null;
        }
        int length = sVarArrB.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (sVarArrB.length > 0) {
            s sVar2 = sVarArrB[0];
            throw null;
        }
        int[] iArrA = i1Var.a();
        if (iArrA == null) {
            iArrA = f18886r;
        }
        if (sVarArrB.length > 0) {
            s sVar3 = sVarArrB[0];
            throw null;
        }
        int[] iArr2 = f18886r;
        int[] iArr3 = f18886r;
        int[] iArr4 = new int[iArrA.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrA, 0, iArr4, 0, iArrA.length);
        System.arraycopy(iArr2, 0, iArr4, iArrA.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrA.length + iArr2.length, iArr3.length);
        return new s0<>(iArr, objArr, 0, 0, i1Var.getDefaultInstance(), z11, true, iArr4, iArrA.length, iArrA.length + iArr2.length, u0Var, f0Var, k1Var, pVar, k0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0365  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.crypto.tink.shaded.protobuf.s0<T> P(com.google.crypto.tink.shaded.protobuf.c1 r33, com.google.crypto.tink.shaded.protobuf.u0 r34, com.google.crypto.tink.shaded.protobuf.f0 r35, com.google.crypto.tink.shaded.protobuf.k1<?, ?> r36, com.google.crypto.tink.shaded.protobuf.p<?> r37, com.google.crypto.tink.shaded.protobuf.k0 r38) {
        /*
            Method dump skipped, instruction units count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.P(com.google.crypto.tink.shaded.protobuf.c1, com.google.crypto.tink.shaded.protobuf.u0, com.google.crypto.tink.shaded.protobuf.f0, com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p, com.google.crypto.tink.shaded.protobuf.k0):com.google.crypto.tink.shaded.protobuf.s0");
    }

    private int Q(int i11) {
        return this.f18888a[i11];
    }

    private static long R(int i11) {
        return i11 & 1048575;
    }

    private static <T> boolean S(T t11, long j11) {
        return ((Boolean) o1.C(t11, j11)).booleanValue();
    }

    private static <T> double T(T t11, long j11) {
        return ((Double) o1.C(t11, j11)).doubleValue();
    }

    private static <T> float U(T t11, long j11) {
        return ((Float) o1.C(t11, j11)).floatValue();
    }

    private static <T> int V(T t11, long j11) {
        return ((Integer) o1.C(t11, j11)).intValue();
    }

    private static <T> long W(T t11, long j11) {
        return ((Long) o1.C(t11, j11)).longValue();
    }

    private <K, V> int X(T t11, byte[] bArr, int i11, int i12, int i13, long j11, e.b bVar) throws IOException {
        Unsafe unsafe = f18887s;
        Object objN = n(i13);
        Object object = unsafe.getObject(t11, j11);
        if (this.f18904q.isImmutable(object)) {
            Object objNewMapField = this.f18904q.newMapField(objN);
            this.f18904q.mergeFrom(objNewMapField, object);
            unsafe.putObject(t11, j11, objNewMapField);
            object = objNewMapField;
        }
        this.f18904q.forMapMetadata(objN);
        return g(bArr, i11, i12, null, this.f18904q.forMutableMapData(object), bVar);
    }

    private int Y(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, e.b bVar) throws IOException {
        Unsafe unsafe = f18887s;
        long j12 = this.f18888a[i18 + 2] & 1048575;
        switch (i17) {
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Double.valueOf(e.d(bArr, i11)));
                int i19 = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return i19;
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Float.valueOf(e.l(bArr, i11)));
                int i21 = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return i21;
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                if (i15 != 0) {
                    return i11;
                }
                int iL = e.L(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Long.valueOf(bVar.f18740b));
                unsafe.putInt(t11, j12, i14);
                return iL;
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                if (i15 != 0) {
                    return i11;
                }
                int I = e.I(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Integer.valueOf(bVar.f18739a));
                unsafe.putInt(t11, j12, i14);
                return I;
            case R.styleable.AppCompatTheme_colorError /* 56 */:
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Long.valueOf(e.j(bArr, i11)));
                int i22 = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return i22;
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(e.h(bArr, i11)));
                int i23 = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return i23;
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                if (i15 != 0) {
                    return i11;
                }
                int iL2 = e.L(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Boolean.valueOf(bVar.f18740b != 0));
                unsafe.putInt(t11, j12, i14);
                return iL2;
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                if (i15 != 2) {
                    return i11;
                }
                int I2 = e.I(bArr, i11, bVar);
                int i24 = bVar.f18739a;
                if (i24 == 0) {
                    unsafe.putObject(t11, j11, "");
                } else {
                    if ((i16 & 536870912) != 0 && !p1.n(bArr, I2, I2 + i24)) {
                        throw InvalidProtocolBufferException.d();
                    }
                    unsafe.putObject(t11, j11, new String(bArr, I2, i24, z.f18938b));
                    I2 += i24;
                }
                unsafe.putInt(t11, j12, i14);
                return I2;
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                if (i15 != 2) {
                    return i11;
                }
                Object objM = M(t11, i14, i18);
                int iO = e.O(objM, o(i18), bArr, i11, i12, bVar);
                o0(t11, i14, i18, objM);
                return iO;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                if (i15 != 2) {
                    return i11;
                }
                int iB = e.b(bArr, i11, bVar);
                unsafe.putObject(t11, j11, bVar.f18741c);
                unsafe.putInt(t11, j12, i14);
                return iB;
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int I3 = e.I(bArr, i11, bVar);
                int i25 = bVar.f18739a;
                z.e eVarM = m(i18);
                if (eVarM != null && !eVarM.isInRange(i25)) {
                    p(t11).n(i13, Long.valueOf(i25));
                    return I3;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(i25));
                unsafe.putInt(t11, j12, i14);
                return I3;
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                if (i15 != 0) {
                    return i11;
                }
                int I4 = e.I(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Integer.valueOf(i.b(bVar.f18739a)));
                unsafe.putInt(t11, j12, i14);
                return I4;
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                if (i15 != 0) {
                    return i11;
                }
                int iL3 = e.L(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Long.valueOf(i.c(bVar.f18740b)));
                unsafe.putInt(t11, j12, i14);
                return iL3;
            case 68:
                if (i15 == 3) {
                    Object objM2 = M(t11, i14, i18);
                    int iN = e.N(objM2, o(i18), bArr, i11, i12, (i13 & (-8)) | 4, bVar);
                    o0(t11, i14, i18, objM2);
                    return iN;
                }
                break;
        }
        return i11;
    }

    private int a0(T t11, byte[] bArr, int i11, int i12, e.b bVar) throws IOException {
        T t12;
        Unsafe unsafe;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        byte[] bArr2;
        e.b bVar2;
        int i18;
        int i19;
        int I;
        T t13;
        Unsafe unsafe2;
        int i21;
        e.b bVar3;
        byte[] bArr3;
        int iL;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        s0<T> s0Var = this;
        T t14 = t11;
        byte[] bArr4 = bArr;
        int i28 = i12;
        e.b bVar4 = bVar;
        f(t14);
        Unsafe unsafe3 = f18887s;
        int i29 = -1;
        int i31 = i11;
        int i32 = -1;
        int i33 = 0;
        int i34 = 0;
        int i35 = 1048575;
        while (i31 < i28) {
            int iH = i31 + 1;
            int i36 = bArr4[i31];
            if (i36 < 0) {
                iH = e.H(i36, bArr4, iH, bVar4);
                i36 = bVar4.f18739a;
            }
            int i37 = i36 >>> 3;
            int i38 = i36 & 7;
            int iD0 = i37 > i32 ? s0Var.d0(i37, i33 / 3) : s0Var.c0(i37);
            if (iD0 == i29) {
                t12 = t14;
                unsafe = unsafe3;
                i13 = i36;
                i14 = iH;
                i15 = i29;
                i16 = i37;
                i17 = 0;
            } else {
                int i39 = s0Var.f18888a[iD0 + 1];
                int iP0 = p0(i39);
                i13 = i36;
                int i41 = iD0;
                long jR = R(i39);
                if (iP0 <= 17) {
                    int i42 = s0Var.f18888a[i41 + 2];
                    int i43 = 1 << (i42 >>> 20);
                    int i44 = i42 & 1048575;
                    if (i44 != i35) {
                        if (i35 != 1048575) {
                            unsafe3.putInt(t14, i35, i34);
                            i23 = i44;
                            i22 = 1048575;
                        } else {
                            i22 = 1048575;
                            i23 = i44;
                        }
                        if (i23 != i22) {
                            i34 = unsafe3.getInt(t14, i23);
                        }
                        i35 = i23;
                    }
                    switch (iP0) {
                        case 0:
                            byte[] bArr5 = bArr4;
                            i18 = iH;
                            i19 = i41;
                            if (i38 != 1) {
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                o1.N(t14, jR, e.d(bArr5, i18));
                                i31 = i18 + 8;
                                i34 |= i43;
                                i28 = i12;
                                i33 = i19;
                                i32 = i37;
                                bArr4 = bArr5;
                                i29 = -1;
                                bVar4 = bVar;
                            }
                            break;
                        case 1:
                            e.b bVar5 = bVar4;
                            bArr2 = bArr4;
                            bVar2 = bVar5;
                            i18 = iH;
                            i19 = i41;
                            if (i38 != 5) {
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                o1.O(t14, jR, e.l(bArr2, i18));
                                i31 = i18 + 4;
                                i34 |= i43;
                                byte[] bArr6 = bArr2;
                                bVar4 = bVar2;
                                bArr4 = bArr6;
                                i28 = i12;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            e.b bVar6 = bVar4;
                            byte[] bArr7 = bArr4;
                            i18 = iH;
                            i19 = i41;
                            if (i38 != 0) {
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                int iL2 = e.L(bArr7, i18, bVar6);
                                Unsafe unsafe4 = unsafe3;
                                T t15 = t14;
                                unsafe4.putLong(t15, jR, bVar6.f18740b);
                                unsafe3 = unsafe4;
                                t14 = t15;
                                i34 |= i43;
                                bVar4 = bVar6;
                                bArr4 = bArr7;
                                i31 = iL2;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                                i28 = i12;
                            }
                            break;
                        case 4:
                        case 11:
                            e.b bVar7 = bVar4;
                            byte[] bArr8 = bArr4;
                            i18 = iH;
                            i19 = i41;
                            if (i38 != 0) {
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                I = e.I(bArr8, i18, bVar7);
                                unsafe3.putInt(t14, jR, bVar7.f18739a);
                                i34 |= i43;
                                bVar4 = bVar7;
                                bArr4 = bArr8;
                                i28 = i12;
                                i31 = I;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            byte[] bArr9 = bArr4;
                            T t16 = t14;
                            e.b bVar8 = bVar4;
                            bArr2 = bArr9;
                            Unsafe unsafe5 = unsafe3;
                            int i45 = iH;
                            i19 = i41;
                            if (i38 != 1) {
                                t14 = t16;
                                i18 = i45;
                                unsafe3 = unsafe5;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                bVar2 = bVar8;
                                unsafe5.putLong(t16, jR, e.j(bArr2, i45));
                                unsafe3 = unsafe5;
                                t14 = t16;
                                i31 = i45 + 8;
                                i34 |= i43;
                                byte[] bArr62 = bArr2;
                                bVar4 = bVar2;
                                bArr4 = bArr62;
                                i28 = i12;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            byte[] bArr10 = bArr4;
                            t13 = t14;
                            e.b bVar9 = bVar4;
                            unsafe2 = unsafe3;
                            i21 = iH;
                            i19 = i41;
                            if (i38 != 5) {
                                Unsafe unsafe6 = unsafe2;
                                i18 = i21;
                                unsafe3 = unsafe6;
                                t14 = t13;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                unsafe2.putInt(t13, jR, e.h(bArr10, i21));
                                i31 = i21 + 4;
                                i34 |= i43;
                                bVar4 = bVar9;
                                t14 = t13;
                                bArr4 = bArr10;
                                unsafe3 = unsafe2;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                                i28 = i12;
                            }
                            break;
                        case 7:
                            byte[] bArr11 = bArr4;
                            t13 = t14;
                            bVar3 = bVar4;
                            bArr3 = bArr11;
                            unsafe2 = unsafe3;
                            i21 = iH;
                            i19 = i41;
                            if (i38 != 0) {
                                Unsafe unsafe62 = unsafe2;
                                i18 = i21;
                                unsafe3 = unsafe62;
                                t14 = t13;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                iL = e.L(bArr3, i21, bVar3);
                                o1.H(t13, jR, bVar3.f18740b != 0);
                                i34 |= i43;
                                byte[] bArr12 = bArr3;
                                bVar4 = bVar3;
                                t14 = t13;
                                bArr4 = bArr12;
                                i31 = iL;
                                unsafe3 = unsafe2;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                                i28 = i12;
                            }
                            break;
                        case 8:
                            byte[] bArr13 = bArr4;
                            t13 = t14;
                            bVar3 = bVar4;
                            bArr3 = bArr13;
                            unsafe2 = unsafe3;
                            i21 = iH;
                            i19 = i41;
                            if (i38 != 2) {
                                Unsafe unsafe622 = unsafe2;
                                i18 = i21;
                                unsafe3 = unsafe622;
                                t14 = t13;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                iL = (i39 & 536870912) == 0 ? e.C(bArr3, i21, bVar3) : e.F(bArr3, i21, bVar3);
                                unsafe2.putObject(t13, jR, bVar3.f18741c);
                                i34 |= i43;
                                byte[] bArr122 = bArr3;
                                bVar4 = bVar3;
                                t14 = t13;
                                bArr4 = bArr122;
                                i31 = iL;
                                unsafe3 = unsafe2;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                                i28 = i12;
                            }
                            break;
                        case 9:
                            i19 = i41;
                            if (i38 != 2) {
                                t14 = t14;
                                i18 = iH;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                T t17 = t14;
                                Object objL = s0Var.L(t17, i19);
                                byte[] bArr14 = bArr4;
                                t13 = t17;
                                int i46 = i28;
                                unsafe2 = unsafe3;
                                int i47 = iH;
                                e.b bVar10 = bVar4;
                                iL = e.O(objL, s0Var.o(i19), bArr14, i47, i46, bVar10);
                                bArr3 = bArr14;
                                bVar3 = bVar10;
                                s0Var.n0(t13, i19, objL);
                                i34 |= i43;
                                byte[] bArr1222 = bArr3;
                                bVar4 = bVar3;
                                t14 = t13;
                                bArr4 = bArr1222;
                                i31 = iL;
                                unsafe3 = unsafe2;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                                i28 = i12;
                            }
                            break;
                        case 10:
                            i19 = i41;
                            if (i38 != 2) {
                                i18 = iH;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                I = e.b(bArr4, iH, bVar4);
                                unsafe3.putObject(t14, jR, bVar4.f18741c);
                                i34 |= i43;
                                i31 = I;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                            }
                            break;
                        case 12:
                            i19 = i41;
                            if (i38 != 0) {
                                i18 = iH;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                I = e.I(bArr4, iH, bVar4);
                                unsafe3.putInt(t14, jR, bVar4.f18739a);
                                i34 |= i43;
                                i31 = I;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                            }
                            break;
                        case 15:
                            i19 = i41;
                            if (i38 != 0) {
                                i18 = iH;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                I = e.I(bArr4, iH, bVar4);
                                unsafe3.putInt(t14, jR, i.b(bVar4.f18739a));
                                i34 |= i43;
                                i31 = I;
                                i33 = i19;
                                i32 = i37;
                                i29 = -1;
                            }
                            break;
                        case 16:
                            if (i38 != 0) {
                                i18 = iH;
                                i19 = i41;
                                unsafe = unsafe3;
                                i14 = i18;
                                i17 = i19;
                                i16 = i37;
                                i15 = -1;
                                t12 = t14;
                            } else {
                                int iL3 = e.L(bArr4, iH, bVar4);
                                Unsafe unsafe7 = unsafe3;
                                T t18 = t14;
                                unsafe7.putLong(t18, jR, i.c(bVar4.f18740b));
                                unsafe3 = unsafe7;
                                t14 = t18;
                                i34 |= i43;
                                i31 = iL3;
                                i32 = i37;
                                i33 = i41;
                                i29 = -1;
                            }
                            break;
                        default:
                            i18 = iH;
                            i19 = i41;
                            unsafe = unsafe3;
                            i14 = i18;
                            i17 = i19;
                            i16 = i37;
                            i15 = -1;
                            t12 = t14;
                            break;
                    }
                } else {
                    int i48 = iH;
                    byte[] bArr15 = bArr4;
                    if (iP0 != 27) {
                        Unsafe unsafe8 = unsafe3;
                        if (iP0 <= 49) {
                            i25 = i34;
                            unsafe = unsafe8;
                            i15 = -1;
                            i27 = i35;
                            int iB0 = s0Var.b0(t11, bArr, i48, i12, i13 == true ? 1 : 0, i37, i38, i41, i39, iP0, jR, bVar);
                            i26 = i37;
                            i17 = i41;
                            if (iB0 != i48) {
                                s0Var = this;
                                t14 = t11;
                                i28 = i12;
                                bVar4 = bVar;
                                i31 = iB0;
                                i32 = i26;
                                i35 = i27;
                                i29 = -1;
                                i33 = i17;
                                i34 = i25;
                                unsafe3 = unsafe;
                                bArr4 = bArr;
                            } else {
                                t12 = t11;
                                i14 = iB0;
                                i16 = i26;
                            }
                        } else {
                            unsafe = unsafe8;
                            i25 = i34;
                            i17 = i41;
                            i15 = -1;
                            i27 = i35;
                            i26 = i37;
                            i24 = i48;
                            if (iP0 != 50) {
                                i16 = i26;
                                int iY = Y(t11, bArr, i24, i12, i13 == true ? 1 : 0, i16, i38, i39, iP0, jR, i17, bVar);
                                t12 = t11;
                                if (iY != i24) {
                                    s0Var = this;
                                    bVar4 = bVar;
                                    i32 = i16;
                                    i31 = iY;
                                    t14 = t12;
                                    i35 = i27;
                                    i29 = -1;
                                    i33 = i17;
                                    i34 = i25;
                                    unsafe3 = unsafe;
                                    bArr4 = bArr;
                                    i28 = i12;
                                } else {
                                    i14 = iY;
                                }
                            } else if (i38 == 2) {
                                int iX = X(t11, bArr, i24, i12, i17, jR, bVar);
                                if (iX != i24) {
                                    s0Var = this;
                                    t14 = t11;
                                    bArr4 = bArr;
                                    i28 = i12;
                                    bVar4 = bVar;
                                    i31 = iX;
                                    i32 = i26;
                                    i35 = i27;
                                    i29 = -1;
                                    i33 = i17;
                                    i34 = i25;
                                    unsafe3 = unsafe;
                                } else {
                                    t12 = t11;
                                    i14 = iX;
                                    i16 = i26;
                                }
                            } else {
                                t12 = t11;
                                i14 = i24;
                                i16 = i26;
                            }
                        }
                    } else if (i38 == 2) {
                        z.i iVarMutableCopyWithCapacity = (z.i) unsafe3.getObject(t14, jR);
                        if (!iVarMutableCopyWithCapacity.isModifiable()) {
                            int size = iVarMutableCopyWithCapacity.size();
                            iVarMutableCopyWithCapacity = iVarMutableCopyWithCapacity.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                            unsafe3.putObject(t14, jR, iVarMutableCopyWithCapacity);
                        }
                        int iQ = e.q(s0Var.o(i41), i13 == true ? 1 : 0, bArr15, i48, i12, iVarMutableCopyWithCapacity, bVar);
                        bArr4 = bArr;
                        bVar4 = bVar;
                        i31 = iQ;
                        unsafe3 = unsafe3;
                        i32 = i37;
                        i33 = i41;
                        i29 = -1;
                        t14 = t11;
                        i28 = i12;
                    } else {
                        i24 = i48;
                        unsafe = unsafe3;
                        i25 = i34;
                        i26 = i37;
                        i17 = i41;
                        i15 = -1;
                        i27 = i35;
                        t12 = t11;
                        i14 = i24;
                        i16 = i26;
                    }
                    i35 = i27;
                    i34 = i25;
                }
            }
            int iG = e.G(i13 == true ? 1 : 0, bArr, i14, i12, p(t12), bVar);
            bArr4 = bArr;
            bVar4 = bVar;
            i32 = i16;
            t14 = t12;
            i29 = i15;
            i33 = i17;
            unsafe3 = unsafe;
            i28 = i12;
            i31 = iG;
            s0Var = this;
        }
        Unsafe unsafe9 = unsafe3;
        int i49 = i28;
        int i51 = i35;
        int i52 = i34;
        T t19 = t14;
        if (i51 != 1048575) {
            unsafe9.putInt(t19, i51, i52);
        }
        if (i31 == i49) {
            return i31;
        }
        throw InvalidProtocolBufferException.h();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int b0(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, e.b bVar) throws IOException {
        int iJ;
        Unsafe unsafe = f18887s;
        z.i iVarMutableCopyWithCapacity = (z.i) unsafe.getObject(t11, j12);
        if (!iVarMutableCopyWithCapacity.isModifiable()) {
            int size = iVarMutableCopyWithCapacity.size();
            iVarMutableCopyWithCapacity = iVarMutableCopyWithCapacity.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            unsafe.putObject(t11, j12, iVarMutableCopyWithCapacity);
        }
        z.i iVar = iVarMutableCopyWithCapacity;
        switch (i17) {
            case 18:
            case 35:
                if (i15 == 2) {
                    return e.s(bArr, i11, iVar, bVar);
                }
                if (i15 == 1) {
                    return e.e(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 19:
            case 36:
                if (i15 == 2) {
                    return e.v(bArr, i11, iVar, bVar);
                }
                if (i15 == 5) {
                    return e.m(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i15 == 2) {
                    return e.z(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return e.M(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 22:
            case 29:
            case 39:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                if (i15 == 2) {
                    return e.y(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return e.J(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 == 2) {
                    return e.u(bArr, i11, iVar, bVar);
                }
                if (i15 == 1) {
                    return e.k(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 == 2) {
                    return e.t(bArr, i11, iVar, bVar);
                }
                if (i15 == 5) {
                    return e.i(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 25:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                if (i15 == 2) {
                    return e.r(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return e.a(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 26:
                if (i15 == 2) {
                    return (j11 & 536870912) == 0 ? e.D(i13, bArr, i11, i12, iVar, bVar) : e.E(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 27:
                if (i15 == 2) {
                    return e.q(o(i16), i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    return e.c(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 30:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iJ = e.J(i13, bArr, i11, i12, iVar, bVar);
                    }
                    return i11;
                }
                iJ = e.y(bArr, i11, iVar, bVar);
                g1.A(t11, i14, iVar, m(i16), null, this.f18902o);
                return iJ;
            case 33:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                if (i15 == 2) {
                    return e.w(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return e.A(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 34:
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                if (i15 == 2) {
                    return e.x(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return e.B(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 49:
                if (i15 == 3) {
                    return e.o(o(i16), i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            default:
                return i11;
        }
    }

    private int c0(int i11) {
        if (i11 < this.f18890c || i11 > this.f18891d) {
            return -1;
        }
        return m0(i11, 0);
    }

    private boolean d(T t11, T t12, int i11) {
        return v(t11, i11) == v(t12, i11);
    }

    private int d0(int i11, int i12) {
        if (i11 < this.f18890c || i11 > this.f18891d) {
            return -1;
        }
        return m0(i11, i12);
    }

    private static <T> boolean e(T t11, long j11) {
        return o1.r(t11, j11);
    }

    private int e0(int i11) {
        return this.f18888a[i11 + 2];
    }

    private static void f(Object obj) {
        if (A(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private <E> void f0(Object obj, long j11, d1 d1Var, e1<E> e1Var, o oVar) throws IOException {
        d1Var.g(this.f18901n.e(obj, j11), e1Var, oVar);
    }

    private <K, V> int g(byte[] bArr, int i11, int i12, i0.a<K, V> aVar, Map<K, V> map, e.b bVar) throws IOException {
        int I = e.I(bArr, i11, bVar);
        int i13 = bVar.f18739a;
        if (i13 < 0 || i13 > i12 - I) {
            throw InvalidProtocolBufferException.m();
        }
        throw null;
    }

    private <E> void g0(Object obj, int i11, d1 d1Var, e1<E> e1Var, o oVar) throws IOException {
        d1Var.e(this.f18901n.e(obj, R(i11)), e1Var, oVar);
    }

    private static <T> double h(T t11, long j11) {
        return o1.x(t11, j11);
    }

    private void h0(Object obj, int i11, d1 d1Var) throws IOException {
        if (u(i11)) {
            o1.R(obj, R(i11), d1Var.readStringRequireUtf8());
        } else if (this.f18894g) {
            o1.R(obj, R(i11), d1Var.readString());
        } else {
            o1.R(obj, R(i11), d1Var.readBytes());
        }
    }

    private boolean i(T t11, T t12, int i11) {
        int iQ0 = q0(i11);
        long jR = R(iQ0);
        switch (p0(iQ0)) {
            case 0:
                if (!d(t11, t12, i11) || Double.doubleToLongBits(o1.x(t11, jR)) != Double.doubleToLongBits(o1.x(t12, jR))) {
                }
                break;
            case 1:
                if (!d(t11, t12, i11) || Float.floatToIntBits(o1.y(t11, jR)) != Float.floatToIntBits(o1.y(t12, jR))) {
                }
                break;
            case 2:
                if (!d(t11, t12, i11) || o1.A(t11, jR) != o1.A(t12, jR)) {
                }
                break;
            case 3:
                if (!d(t11, t12, i11) || o1.A(t11, jR) != o1.A(t12, jR)) {
                }
                break;
            case 4:
                if (!d(t11, t12, i11) || o1.z(t11, jR) != o1.z(t12, jR)) {
                }
                break;
            case 5:
                if (!d(t11, t12, i11) || o1.A(t11, jR) != o1.A(t12, jR)) {
                }
                break;
            case 6:
                if (!d(t11, t12, i11) || o1.z(t11, jR) != o1.z(t12, jR)) {
                }
                break;
            case 7:
                if (!d(t11, t12, i11) || o1.r(t11, jR) != o1.r(t12, jR)) {
                }
                break;
            case 8:
                if (!d(t11, t12, i11) || !g1.K(o1.C(t11, jR), o1.C(t12, jR))) {
                }
                break;
            case 9:
                if (!d(t11, t12, i11) || !g1.K(o1.C(t11, jR), o1.C(t12, jR))) {
                }
                break;
            case 10:
                if (!d(t11, t12, i11) || !g1.K(o1.C(t11, jR), o1.C(t12, jR))) {
                }
                break;
            case 11:
                if (!d(t11, t12, i11) || o1.z(t11, jR) != o1.z(t12, jR)) {
                }
                break;
            case 12:
                if (!d(t11, t12, i11) || o1.z(t11, jR) != o1.z(t12, jR)) {
                }
                break;
            case 13:
                if (!d(t11, t12, i11) || o1.z(t11, jR) != o1.z(t12, jR)) {
                }
                break;
            case 14:
                if (!d(t11, t12, i11) || o1.A(t11, jR) != o1.A(t12, jR)) {
                }
                break;
            case 15:
                if (!d(t11, t12, i11) || o1.z(t11, jR) != o1.z(t12, jR)) {
                }
                break;
            case 16:
                if (!d(t11, t12, i11) || o1.A(t11, jR) != o1.A(t12, jR)) {
                }
                break;
            case 17:
                if (!d(t11, t12, i11) || !g1.K(o1.C(t11, jR), o1.C(t12, jR))) {
                }
                break;
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
            case R.styleable.AppCompatTheme_colorError /* 56 */:
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
            case 64:
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
            case 68:
                if (!B(t11, t12, i11) || !g1.K(o1.C(t11, jR), o1.C(t12, jR))) {
                }
                break;
        }
        return true;
    }

    private void i0(Object obj, int i11, d1 d1Var) throws IOException {
        if (u(i11)) {
            d1Var.readStringListRequireUtf8(this.f18901n.e(obj, R(i11)));
        } else {
            d1Var.readStringList(this.f18901n.e(obj, R(i11)));
        }
    }

    private <UT, UB> UB j(Object obj, int i11, UB ub2, k1<UT, UB> k1Var, Object obj2) {
        z.e eVarM;
        int iQ = Q(i11);
        Object objC = o1.C(obj, R(q0(i11)));
        return (objC == null || (eVarM = m(i11)) == null) ? ub2 : (UB) k(i11, iQ, this.f18904q.forMutableMapData(objC), eVarM, ub2, k1Var, obj2);
    }

    private static Field j0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private <K, V, UT, UB> UB k(int i11, int i12, Map<K, V> map, z.e eVar, UB ub2, k1<UT, UB> k1Var, Object obj) {
        this.f18904q.forMapMetadata(n(i11));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = k1Var.f(obj);
                }
                h.C0263h c0263hN = h.n(i0.b(null, next.getKey(), next.getValue()));
                try {
                    i0.d(c0263hN.b(), null, next.getKey(), next.getValue());
                    k1Var.d(ub2, i12, c0263hN.a());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return ub2;
    }

    private void k0(T t11, int i11) {
        int iE0 = e0(i11);
        long j11 = 1048575 & iE0;
        if (j11 == 1048575) {
            return;
        }
        o1.P(t11, j11, (1 << (iE0 >>> 20)) | o1.z(t11, j11));
    }

    private static <T> float l(T t11, long j11) {
        return o1.y(t11, j11);
    }

    private void l0(T t11, int i11, int i12) {
        o1.P(t11, e0(i12) & 1048575, i11);
    }

    private z.e m(int i11) {
        return (z.e) this.f18889b[((i11 / 3) * 2) + 1];
    }

    private int m0(int i11, int i12) {
        int length = (this.f18888a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int iQ = Q(i14);
            if (i11 == iQ) {
                return i14;
            }
            if (i11 < iQ) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    private Object n(int i11) {
        return this.f18889b[(i11 / 3) * 2];
    }

    private void n0(T t11, int i11, Object obj) {
        f18887s.putObject(t11, R(q0(i11)), obj);
        k0(t11, i11);
    }

    private e1 o(int i11) {
        int i12 = (i11 / 3) * 2;
        e1 e1Var = (e1) this.f18889b[i12];
        if (e1Var != null) {
            return e1Var;
        }
        e1<T> e1VarC = a1.a().c((Class) this.f18889b[i12 + 1]);
        this.f18889b[i12] = e1VarC;
        return e1VarC;
    }

    private void o0(T t11, int i11, int i12, Object obj) {
        f18887s.putObject(t11, R(q0(i12)), obj);
        l0(t11, i11, i12);
    }

    static l1 p(Object obj) {
        x xVar = (x) obj;
        l1 l1Var = xVar.unknownFields;
        if (l1Var != l1.c()) {
            return l1Var;
        }
        l1 l1VarK = l1.k();
        xVar.unknownFields = l1VarK;
        return l1VarK;
    }

    private static int p0(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int q(T t11) {
        int i11;
        int i12;
        int i13;
        int iD;
        boolean z11;
        int iF;
        int i14;
        int iT;
        int iV;
        Unsafe unsafe = f18887s;
        int i15 = 1048575;
        int i16 = 1048575;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < this.f18888a.length) {
            int iQ0 = q0(i17);
            int iQ = Q(i17);
            int iP0 = p0(iQ0);
            if (iP0 <= 17) {
                i11 = this.f18888a[i17 + 2];
                int i21 = i11 & i15;
                i12 = 1 << (i11 >>> 20);
                if (i21 != i16) {
                    i19 = unsafe.getInt(t11, i21);
                    i16 = i21;
                }
            } else {
                i11 = (!this.f18896i || iP0 < u.DOUBLE_LIST_PACKED.a() || iP0 > u.SINT64_LIST_PACKED.a()) ? 0 : this.f18888a[i17 + 2] & i15;
                i12 = 0;
            }
            long jR = R(iQ0);
            switch (iP0) {
                case 0:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.i(iQ, 0.0d);
                        i18 += i13;
                    }
                    break;
                case 1:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.q(iQ, 0.0f);
                        i18 += i13;
                    }
                    break;
                case 2:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.x(iQ, unsafe.getLong(t11, jR));
                        i18 += i13;
                    }
                    break;
                case 3:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.W(iQ, unsafe.getLong(t11, jR));
                        i18 += i13;
                    }
                    break;
                case 4:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.v(iQ, unsafe.getInt(t11, jR));
                        i18 += i13;
                    }
                    break;
                case 5:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.o(iQ, 0L);
                        i18 += i13;
                    }
                    break;
                case 6:
                    if ((i19 & i12) != 0) {
                        i13 = CodedOutputStream.m(iQ, 0);
                        i18 += i13;
                    }
                    break;
                case 7:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.d(iQ, true);
                        i18 += iD;
                    }
                    break;
                case 8:
                    if ((i19 & i12) != 0) {
                        Object object = unsafe.getObject(t11, jR);
                        iD = object instanceof h ? CodedOutputStream.g(iQ, (h) object) : CodedOutputStream.R(iQ, (String) object);
                        i18 += iD;
                    }
                    break;
                case 9:
                    if ((i19 & i12) != 0) {
                        iD = g1.o(iQ, unsafe.getObject(t11, jR), o(i17));
                        i18 += iD;
                    }
                    break;
                case 10:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.g(iQ, (h) unsafe.getObject(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 11:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.U(iQ, unsafe.getInt(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 12:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.k(iQ, unsafe.getInt(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 13:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.J(iQ, 0);
                        i18 += iD;
                    }
                    break;
                case 14:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.L(iQ, 0L);
                        i18 += iD;
                    }
                    break;
                case 15:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.N(iQ, unsafe.getInt(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 16:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.P(iQ, unsafe.getLong(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 17:
                    if ((i19 & i12) != 0) {
                        iD = CodedOutputStream.s(iQ, (p0) unsafe.getObject(t11, jR), o(i17));
                        i18 += iD;
                    }
                    break;
                case 18:
                    iD = g1.h(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iD;
                    break;
                case 19:
                    z11 = false;
                    iF = g1.f(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 20:
                    z11 = false;
                    iF = g1.m(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 21:
                    z11 = false;
                    iF = g1.x(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 22:
                    z11 = false;
                    iF = g1.k(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 23:
                    z11 = false;
                    iF = g1.h(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 24:
                    z11 = false;
                    iF = g1.f(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 25:
                    z11 = false;
                    iF = g1.a(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 26:
                    iD = g1.u(iQ, (List) unsafe.getObject(t11, jR));
                    i18 += iD;
                    break;
                case 27:
                    iD = g1.p(iQ, (List) unsafe.getObject(t11, jR), o(i17));
                    i18 += iD;
                    break;
                case 28:
                    iD = g1.c(iQ, (List) unsafe.getObject(t11, jR));
                    i18 += iD;
                    break;
                case 29:
                    iD = g1.v(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iD;
                    break;
                case 30:
                    z11 = false;
                    iF = g1.d(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 31:
                    z11 = false;
                    iF = g1.f(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 32:
                    z11 = false;
                    iF = g1.h(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 33:
                    z11 = false;
                    iF = g1.q(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 34:
                    z11 = false;
                    iF = g1.s(iQ, (List) unsafe.getObject(t11, jR), false);
                    i18 += iF;
                    break;
                case 35:
                    i14 = g1.i((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 36:
                    i14 = g1.g((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 37:
                    i14 = g1.n((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 38:
                    i14 = g1.y((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 39:
                    i14 = g1.l((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 40:
                    i14 = g1.i((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 41:
                    i14 = g1.g((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    i14 = g1.b((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    i14 = g1.w((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 44:
                    i14 = g1.e((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 45:
                    i14 = g1.g((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 46:
                    i14 = g1.i((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    i14 = g1.r((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    i14 = g1.t((List) unsafe.getObject(t11, jR));
                    if (i14 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i11, i14);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i14);
                        i18 += iT + iV + i14;
                    }
                    break;
                case 49:
                    iD = g1.j(iQ, (List) unsafe.getObject(t11, jR), o(i17));
                    i18 += iD;
                    break;
                case 50:
                    iD = this.f18904q.getSerializedSize(iQ, unsafe.getObject(t11, jR), n(i17));
                    i18 += iD;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.i(iQ, 0.0d);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.q(iQ, 0.0f);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.x(iQ, W(t11, jR));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.W(iQ, W(t11, jR));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.v(iQ, V(t11, jR));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.o(iQ, 0L);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.m(iQ, 0);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.d(iQ, true);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (C(t11, iQ, i17)) {
                        Object object2 = unsafe.getObject(t11, jR);
                        iD = object2 instanceof h ? CodedOutputStream.g(iQ, (h) object2) : CodedOutputStream.R(iQ, (String) object2);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (C(t11, iQ, i17)) {
                        iD = g1.o(iQ, unsafe.getObject(t11, jR), o(i17));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.g(iQ, (h) unsafe.getObject(t11, jR));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.U(iQ, V(t11, jR));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.k(iQ, V(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 64:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.J(iQ, 0);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.L(iQ, 0L);
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.N(iQ, V(t11, jR));
                        i18 += iD;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.P(iQ, W(t11, jR));
                        i18 += iD;
                    }
                    break;
                case 68:
                    if (C(t11, iQ, i17)) {
                        iD = CodedOutputStream.s(iQ, (p0) unsafe.getObject(t11, jR), o(i17));
                        i18 += iD;
                    }
                    break;
            }
            i17 += 3;
            i15 = 1048575;
        }
        int iS = i18 + s(this.f18902o, t11);
        return this.f18893f ? iS + this.f18903p.c(t11).l() : iS;
    }

    private int q0(int i11) {
        return this.f18888a[i11 + 1];
    }

    private int r(T t11) {
        int i11;
        int i12;
        int iT;
        int iV;
        Unsafe unsafe = f18887s;
        int i13 = 0;
        for (int i14 = 0; i14 < this.f18888a.length; i14 += 3) {
            int iQ0 = q0(i14);
            int iP0 = p0(iQ0);
            int iQ = Q(i14);
            long jR = R(iQ0);
            int i15 = (iP0 < u.DOUBLE_LIST_PACKED.a() || iP0 > u.SINT64_LIST_PACKED.a()) ? 0 : this.f18888a[i14 + 2] & 1048575;
            switch (iP0) {
                case 0:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.i(iQ, 0.0d);
                        i13 += i11;
                    }
                    break;
                case 1:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.q(iQ, 0.0f);
                        i13 += i11;
                    }
                    break;
                case 2:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.x(iQ, o1.A(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 3:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.W(iQ, o1.A(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 4:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.v(iQ, o1.z(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 5:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.o(iQ, 0L);
                        i13 += i11;
                    }
                    break;
                case 6:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.m(iQ, 0);
                        i13 += i11;
                    }
                    break;
                case 7:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.d(iQ, true);
                        i13 += i11;
                    }
                    break;
                case 8:
                    if (v(t11, i14)) {
                        Object objC = o1.C(t11, jR);
                        i11 = objC instanceof h ? CodedOutputStream.g(iQ, (h) objC) : CodedOutputStream.R(iQ, (String) objC);
                        i13 += i11;
                    }
                    break;
                case 9:
                    if (v(t11, i14)) {
                        i11 = g1.o(iQ, o1.C(t11, jR), o(i14));
                        i13 += i11;
                    }
                    break;
                case 10:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.g(iQ, (h) o1.C(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 11:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.U(iQ, o1.z(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 12:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.k(iQ, o1.z(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 13:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.J(iQ, 0);
                        i13 += i11;
                    }
                    break;
                case 14:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.L(iQ, 0L);
                        i13 += i11;
                    }
                    break;
                case 15:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.N(iQ, o1.z(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 16:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.P(iQ, o1.A(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 17:
                    if (v(t11, i14)) {
                        i11 = CodedOutputStream.s(iQ, (p0) o1.C(t11, jR), o(i14));
                        i13 += i11;
                    }
                    break;
                case 18:
                    i11 = g1.h(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 19:
                    i11 = g1.f(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 20:
                    i11 = g1.m(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 21:
                    i11 = g1.x(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 22:
                    i11 = g1.k(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 23:
                    i11 = g1.h(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 24:
                    i11 = g1.f(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 25:
                    i11 = g1.a(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 26:
                    i11 = g1.u(iQ, E(t11, jR));
                    i13 += i11;
                    break;
                case 27:
                    i11 = g1.p(iQ, E(t11, jR), o(i14));
                    i13 += i11;
                    break;
                case 28:
                    i11 = g1.c(iQ, E(t11, jR));
                    i13 += i11;
                    break;
                case 29:
                    i11 = g1.v(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 30:
                    i11 = g1.d(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 31:
                    i11 = g1.f(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 32:
                    i11 = g1.h(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 33:
                    i11 = g1.q(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 34:
                    i11 = g1.s(iQ, E(t11, jR), false);
                    i13 += i11;
                    break;
                case 35:
                    i12 = g1.i((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 36:
                    i12 = g1.g((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 37:
                    i12 = g1.n((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 38:
                    i12 = g1.y((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 39:
                    i12 = g1.l((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 40:
                    i12 = g1.i((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 41:
                    i12 = g1.g((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    i12 = g1.b((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    i12 = g1.w((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 44:
                    i12 = g1.e((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 45:
                    i12 = g1.g((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 46:
                    i12 = g1.i((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    i12 = g1.r((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    i12 = g1.t((List) unsafe.getObject(t11, jR));
                    if (i12 > 0) {
                        if (this.f18896i) {
                            unsafe.putInt(t11, i15, i12);
                        }
                        iT = CodedOutputStream.T(iQ);
                        iV = CodedOutputStream.V(i12);
                        i11 = iT + iV + i12;
                        i13 += i11;
                    }
                    break;
                case 49:
                    i11 = g1.j(iQ, E(t11, jR), o(i14));
                    i13 += i11;
                    break;
                case 50:
                    i11 = this.f18904q.getSerializedSize(iQ, o1.C(t11, jR), n(i14));
                    i13 += i11;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.i(iQ, 0.0d);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.q(iQ, 0.0f);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.x(iQ, W(t11, jR));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.W(iQ, W(t11, jR));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.v(iQ, V(t11, jR));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.o(iQ, 0L);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.m(iQ, 0);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.d(iQ, true);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (C(t11, iQ, i14)) {
                        Object objC2 = o1.C(t11, jR);
                        i11 = objC2 instanceof h ? CodedOutputStream.g(iQ, (h) objC2) : CodedOutputStream.R(iQ, (String) objC2);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (C(t11, iQ, i14)) {
                        i11 = g1.o(iQ, o1.C(t11, jR), o(i14));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.g(iQ, (h) o1.C(t11, jR));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.U(iQ, V(t11, jR));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.k(iQ, V(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 64:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.J(iQ, 0);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.L(iQ, 0L);
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.N(iQ, V(t11, jR));
                        i13 += i11;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.P(iQ, W(t11, jR));
                        i13 += i11;
                    }
                    break;
                case 68:
                    if (C(t11, iQ, i14)) {
                        i11 = CodedOutputStream.s(iQ, (p0) o1.C(t11, jR), o(i14));
                        i13 += i11;
                    }
                    break;
            }
        }
        return i13 + s(this.f18902o, t11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r0(T r19, com.google.crypto.tink.shaded.protobuf.r1 r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.r0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.r1):void");
    }

    private <UT, UB> int s(k1<UT, UB> k1Var, T t11) {
        return k1Var.h(k1Var.g(t11));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void s0(T r13, com.google.crypto.tink.shaded.protobuf.r1 r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.s0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.r1):void");
    }

    private static <T> int t(T t11, long j11) {
        return o1.z(t11, j11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void t0(T r11, com.google.crypto.tink.shaded.protobuf.r1 r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.t0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.r1):void");
    }

    private static boolean u(int i11) {
        return (i11 & 536870912) != 0;
    }

    private <K, V> void u0(r1 r1Var, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            this.f18904q.forMapMetadata(n(i12));
            r1Var.a(i11, null, this.f18904q.forMapData(obj));
        }
    }

    private boolean v(T t11, int i11) {
        boolean zEquals;
        int iE0 = e0(i11);
        long j11 = 1048575 & iE0;
        if (j11 != 1048575) {
            return (o1.z(t11, j11) & (1 << (iE0 >>> 20))) != 0;
        }
        int iQ0 = q0(i11);
        long jR = R(iQ0);
        switch (p0(iQ0)) {
            case 0:
                return Double.doubleToRawLongBits(o1.x(t11, jR)) != 0;
            case 1:
                return Float.floatToRawIntBits(o1.y(t11, jR)) != 0;
            case 2:
                return o1.A(t11, jR) != 0;
            case 3:
                return o1.A(t11, jR) != 0;
            case 4:
                return o1.z(t11, jR) != 0;
            case 5:
                return o1.A(t11, jR) != 0;
            case 6:
                return o1.z(t11, jR) != 0;
            case 7:
                return o1.r(t11, jR);
            case 8:
                Object objC = o1.C(t11, jR);
                if (objC instanceof String) {
                    zEquals = ((String) objC).isEmpty();
                } else {
                    if (!(objC instanceof h)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = h.f18756b.equals(objC);
                }
                break;
            case 9:
                return o1.C(t11, jR) != null;
            case 10:
                zEquals = h.f18756b.equals(o1.C(t11, jR));
                break;
            case 11:
                return o1.z(t11, jR) != 0;
            case 12:
                return o1.z(t11, jR) != 0;
            case 13:
                return o1.z(t11, jR) != 0;
            case 14:
                return o1.A(t11, jR) != 0;
            case 15:
                return o1.z(t11, jR) != 0;
            case 16:
                return o1.A(t11, jR) != 0;
            case 17:
                return o1.C(t11, jR) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private void v0(int i11, Object obj, r1 r1Var) throws IOException {
        if (obj instanceof String) {
            r1Var.writeString(i11, (String) obj);
        } else {
            r1Var.d(i11, (h) obj);
        }
    }

    private boolean w(T t11, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? v(t11, i11) : (i13 & i14) != 0;
    }

    private <UT, UB> void w0(k1<UT, UB> k1Var, T t11, r1 r1Var) throws IOException {
        k1Var.t(k1Var.g(t11), r1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean x(Object obj, int i11, e1 e1Var) {
        return e1Var.isInitialized(o1.C(obj, R(i11)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean y(Object obj, int i11, int i12) {
        List list = (List) o1.C(obj, R(i11));
        if (list.isEmpty()) {
            return true;
        }
        e1 e1VarO = o(i12);
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (!e1VarO.isInitialized(list.get(i13))) {
                return false;
            }
        }
        return true;
    }

    private boolean z(T t11, int i11, int i12) {
        if (this.f18904q.forMapData(o1.C(t11, R(i11))).isEmpty()) {
            return true;
        }
        this.f18904q.forMapMetadata(n(i12));
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0094. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x041c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int Z(T r26, byte[] r27, int r28, int r29, int r30, com.google.crypto.tink.shaded.protobuf.e.b r31) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.Z(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.e$b):int");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void a(T t11, byte[] bArr, int i11, int i12, e.b bVar) throws IOException {
        if (this.f18895h) {
            a0(t11, bArr, i11, i12, bVar);
        } else {
            Z(t11, bArr, i11, i12, 0, bVar);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void b(T t11, d1 d1Var, o oVar) throws IOException {
        oVar.getClass();
        f(t11);
        G(this.f18902o, this.f18903p, t11, d1Var, oVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void c(T t11, r1 r1Var) throws IOException {
        if (r1Var.fieldOrder() == r1.a.DESCENDING) {
            t0(t11, r1Var);
        } else if (this.f18895h) {
            s0(t11, r1Var);
        } else {
            r0(t11, r1Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public boolean equals(T t11, T t12) {
        int length = this.f18888a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            if (!i(t11, t12, i11)) {
                return false;
            }
        }
        if (!this.f18902o.g(t11).equals(this.f18902o.g(t12))) {
            return false;
        }
        if (this.f18893f) {
            return this.f18903p.c(t11).equals(this.f18903p.c(t12));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public int getSerializedSize(T t11) {
        return this.f18895h ? r(t11) : q(t11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public int hashCode(T t11) {
        int i11;
        int iF;
        int length = this.f18888a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iQ0 = q0(i13);
            int iQ = Q(i13);
            long jR = R(iQ0);
            int iHashCode = 37;
            switch (p0(iQ0)) {
                case 0:
                    i11 = i12 * 53;
                    iF = z.f(Double.doubleToLongBits(o1.x(t11, jR)));
                    i12 = i11 + iF;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iF = Float.floatToIntBits(o1.y(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iF = z.f(o1.A(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iF = z.f(o1.A(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iF = o1.z(t11, jR);
                    i12 = i11 + iF;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iF = z.f(o1.A(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iF = o1.z(t11, jR);
                    i12 = i11 + iF;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iF = z.c(o1.r(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iF = ((String) o1.C(t11, jR)).hashCode();
                    i12 = i11 + iF;
                    break;
                case 9:
                    Object objC = o1.C(t11, jR);
                    if (objC != null) {
                        iHashCode = objC.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iF = o1.C(t11, jR).hashCode();
                    i12 = i11 + iF;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iF = o1.z(t11, jR);
                    i12 = i11 + iF;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iF = o1.z(t11, jR);
                    i12 = i11 + iF;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iF = o1.z(t11, jR);
                    i12 = i11 + iF;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iF = z.f(o1.A(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iF = o1.z(t11, jR);
                    i12 = i11 + iF;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iF = z.f(o1.A(t11, jR));
                    i12 = i11 + iF;
                    break;
                case 17:
                    Object objC2 = o1.C(t11, jR);
                    if (objC2 != null) {
                        iHashCode = objC2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                case 44:
                case 45:
                case 46:
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                case 49:
                    i11 = i12 * 53;
                    iF = o1.C(t11, jR).hashCode();
                    i12 = i11 + iF;
                    break;
                case 50:
                    i11 = i12 * 53;
                    iF = o1.C(t11, jR).hashCode();
                    i12 = i11 + iF;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.f(Double.doubleToLongBits(T(t11, jR)));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = Float.floatToIntBits(U(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.f(W(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.f(W(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = V(t11, jR);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.f(W(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = V(t11, jR);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.c(S(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = ((String) o1.C(t11, jR)).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = o1.C(t11, jR).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = o1.C(t11, jR).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = V(t11, jR);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = V(t11, jR);
                        i12 = i11 + iF;
                    }
                    break;
                case 64:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = V(t11, jR);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.f(W(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = V(t11, jR);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = z.f(W(t11, jR));
                        i12 = i11 + iF;
                    }
                    break;
                case 68:
                    if (C(t11, iQ, i13)) {
                        i11 = i12 * 53;
                        iF = o1.C(t11, jR).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + this.f18902o.g(t11).hashCode();
        return this.f18893f ? (iHashCode2 * 53) + this.f18903p.c(t11).hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // com.google.crypto.tink.shaded.protobuf.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInitialized(T r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r3 = r0
            r2 = r1
            r4 = r2
        L7:
            int r5 = r14.f18898k
            r6 = 1
            if (r2 >= r5) goto L9b
            int[] r5 = r14.f18897j
            r9 = r5[r2]
            int r5 = r14.Q(r9)
            int r13 = r14.q0(r9)
            int[] r7 = r14.f18888a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = com.google.crypto.tink.shaded.protobuf.s0.f18887s
            long r6 = (long) r8
            int r4 = r3.getInt(r15, r6)
        L2f:
            r11 = r4
            r10 = r8
            goto L34
        L32:
            r10 = r3
            r11 = r4
        L34:
            boolean r3 = D(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r15 = r7.w(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L43
            return r1
        L43:
            int r15 = p0(r13)
            r3 = 9
            if (r15 == r3) goto L83
            r3 = 17
            if (r15 == r3) goto L83
            r3 = 27
            if (r15 == r3) goto L7c
            r3 = 60
            if (r15 == r3) goto L6b
            r3 = 68
            if (r15 == r3) goto L6b
            r3 = 49
            if (r15 == r3) goto L7c
            r3 = 50
            if (r15 == r3) goto L64
            goto L94
        L64:
            boolean r15 = r14.z(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L6b:
            boolean r15 = r14.C(r8, r5, r9)
            if (r15 == 0) goto L94
            com.google.crypto.tink.shaded.protobuf.e1 r15 = r14.o(r9)
            boolean r15 = x(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L7c:
            boolean r15 = r14.y(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L83:
            boolean r15 = r7.w(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L94
            com.google.crypto.tink.shaded.protobuf.e1 r15 = r14.o(r9)
            boolean r15 = x(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L94:
            int r2 = r2 + 1
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        L9b:
            r7 = r14
            r8 = r15
            boolean r15 = r7.f18893f
            if (r15 == 0) goto Lae
            com.google.crypto.tink.shaded.protobuf.p<?> r15 = r7.f18903p
            com.google.crypto.tink.shaded.protobuf.t r15 = r15.c(r8)
            boolean r15 = r15.o()
            if (r15 != 0) goto Lae
            return r1
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    @Override // com.google.crypto.tink.shaded.protobuf.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void makeImmutable(T r8) {
        /*
            r7 = this;
            boolean r0 = A(r8)
            if (r0 != 0) goto L7
            goto L6d
        L7:
            boolean r0 = r8 instanceof com.google.crypto.tink.shaded.protobuf.x
            if (r0 == 0) goto L17
            r0 = r8
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.x) r0
            r0.j()
            r0.i()
            r0.z()
        L17:
            int[] r0 = r7.f18888a
            int r0 = r0.length
            r1 = 0
        L1b:
            if (r1 >= r0) goto L5f
            int r2 = r7.q0(r1)
            long r3 = R(r2)
            int r2 = p0(r2)
            r5 = 9
            if (r2 == r5) goto L49
            switch(r2) {
                case 17: goto L49;
                case 18: goto L43;
                case 19: goto L43;
                case 20: goto L43;
                case 21: goto L43;
                case 22: goto L43;
                case 23: goto L43;
                case 24: goto L43;
                case 25: goto L43;
                case 26: goto L43;
                case 27: goto L43;
                case 28: goto L43;
                case 29: goto L43;
                case 30: goto L43;
                case 31: goto L43;
                case 32: goto L43;
                case 33: goto L43;
                case 34: goto L43;
                case 35: goto L43;
                case 36: goto L43;
                case 37: goto L43;
                case 38: goto L43;
                case 39: goto L43;
                case 40: goto L43;
                case 41: goto L43;
                case 42: goto L43;
                case 43: goto L43;
                case 44: goto L43;
                case 45: goto L43;
                case 46: goto L43;
                case 47: goto L43;
                case 48: goto L43;
                case 49: goto L43;
                case 50: goto L31;
                default: goto L30;
            }
        L30:
            goto L5c
        L31:
            sun.misc.Unsafe r2 = com.google.crypto.tink.shaded.protobuf.s0.f18887s
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.k0 r6 = r7.f18904q
            java.lang.Object r5 = r6.toImmutable(r5)
            r2.putObject(r8, r3, r5)
            goto L5c
        L43:
            com.google.crypto.tink.shaded.protobuf.f0 r2 = r7.f18901n
            r2.c(r8, r3)
            goto L5c
        L49:
            boolean r2 = r7.v(r8, r1)
            if (r2 == 0) goto L5c
            com.google.crypto.tink.shaded.protobuf.e1 r2 = r7.o(r1)
            sun.misc.Unsafe r5 = com.google.crypto.tink.shaded.protobuf.s0.f18887s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.makeImmutable(r3)
        L5c:
            int r1 = r1 + 3
            goto L1b
        L5f:
            com.google.crypto.tink.shaded.protobuf.k1<?, ?> r0 = r7.f18902o
            r0.j(r8)
            boolean r0 = r7.f18893f
            if (r0 == 0) goto L6d
            com.google.crypto.tink.shaded.protobuf.p<?> r0 = r7.f18903p
            r0.f(r8)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.s0.makeImmutable(java.lang.Object):void");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void mergeFrom(T t11, T t12) {
        f(t11);
        t12.getClass();
        for (int i11 = 0; i11 < this.f18888a.length; i11 += 3) {
            K(t11, t12, i11);
        }
        g1.G(this.f18902o, t11, t12);
        if (this.f18893f) {
            g1.E(this.f18903p, t11, t12);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public T newInstance() {
        return (T) this.f18900m.newInstance(this.f18892e);
    }
}
