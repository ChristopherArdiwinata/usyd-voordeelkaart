package com.google.protobuf;

import com.adyen.threeds2.R;
import com.google.protobuf.a2;
import com.google.protobuf.b0;
import com.google.protobuf.f;
import com.google.protobuf.i;
import com.google.protobuf.n0;
import com.google.protobuf.z1;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes4.dex */
final class x0<T> implements m1<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f20512r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f20513s = x1.H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f20514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f20515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u0 f20518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f20520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g1 f20521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f20522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f20523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f20524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f20525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z0 f20526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k0 f20527n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final t1<?, ?> f20528o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q<?> f20529p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p0 f20530q;

    /* JADX INFO: compiled from: MessageSchema.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20531a;

        static {
            int[] iArr = new int[z1.b.values().length];
            f20531a = iArr;
            try {
                iArr[z1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20531a[z1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20531a[z1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20531a[z1.b.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20531a[z1.b.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20531a[z1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20531a[z1.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20531a[z1.b.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20531a[z1.b.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20531a[z1.b.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20531a[z1.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20531a[z1.b.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20531a[z1.b.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20531a[z1.b.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20531a[z1.b.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20531a[z1.b.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20531a[z1.b.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private x0(int[] iArr, Object[] objArr, int i11, int i12, u0 u0Var, g1 g1Var, boolean z11, int[] iArr2, int i13, int i14, z0 z0Var, k0 k0Var, t1<?, ?> t1Var, q<?> qVar, p0 p0Var) {
        this.f20514a = iArr;
        this.f20515b = objArr;
        this.f20516c = i11;
        this.f20517d = i12;
        this.f20520g = u0Var instanceof y;
        this.f20521h = g1Var;
        this.f20519f = qVar != null && qVar.e(u0Var);
        this.f20522i = z11;
        this.f20523j = iArr2;
        this.f20524k = i13;
        this.f20525l = i14;
        this.f20526m = z0Var;
        this.f20527n = k0Var;
        this.f20528o = t1Var;
        this.f20529p = qVar;
        this.f20518e = u0Var;
        this.f20530q = p0Var;
    }

    private static boolean A(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof y) {
            return ((y) obj).G();
        }
        return true;
    }

    private boolean B(T t11, T t12, int i11) {
        long jC0 = c0(i11) & 1048575;
        return x1.C(t11, jC0) == x1.C(t12, jC0);
    }

    private boolean C(T t11, int i11, int i12) {
        return x1.C(t11, (long) (c0(i12) & 1048575)) == i11;
    }

    private static boolean D(int i11) {
        return (i11 & 268435456) != 0;
    }

    private static <T> long E(T t11, long j11) {
        return x1.E(t11, j11);
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private <UT, UB, ET extends com.google.protobuf.u.b<ET>> void F(com.google.protobuf.t1<UT, UB> r18, com.google.protobuf.q<ET> r19, T r20, com.google.protobuf.k1 r21, com.google.protobuf.p r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.F(com.google.protobuf.t1, com.google.protobuf.q, java.lang.Object, com.google.protobuf.k1, com.google.protobuf.p):void");
    }

    private final <K, V> void G(Object obj, int i11, Object obj2, p pVar, k1 k1Var) throws IOException {
        long jQ = Q(o0(i11));
        Object objG = x1.G(obj, jQ);
        if (objG == null) {
            objG = this.f20530q.newMapField(obj2);
            x1.V(obj, jQ, objG);
        } else if (this.f20530q.isImmutable(objG)) {
            Object objNewMapField = this.f20530q.newMapField(obj2);
            this.f20530q.mergeFrom(objNewMapField, objG);
            x1.V(obj, jQ, objNewMapField);
            objG = objNewMapField;
        }
        k1Var.d(this.f20530q.forMutableMapData(objG), this.f20530q.forMapMetadata(obj2), pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H(T t11, T t12, int i11) {
        if (u(t12, i11)) {
            long jQ = Q(o0(i11));
            Unsafe unsafe = f20513s;
            Object object = unsafe.getObject(t12, jQ);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + P(i11) + " is present but null: " + t12);
            }
            m1 m1VarP = p(i11);
            if (!u(t11, i11)) {
                if (A(object)) {
                    Object objNewInstance = m1VarP.newInstance();
                    m1VarP.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t11, jQ, objNewInstance);
                } else {
                    unsafe.putObject(t11, jQ, object);
                }
                i0(t11, i11);
                return;
            }
            Object object2 = unsafe.getObject(t11, jQ);
            if (!A(object2)) {
                Object objNewInstance2 = m1VarP.newInstance();
                m1VarP.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t11, jQ, objNewInstance2);
                object2 = objNewInstance2;
            }
            m1VarP.mergeFrom(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void I(T t11, T t12, int i11) {
        int iP = P(i11);
        if (C(t12, iP, i11)) {
            long jQ = Q(o0(i11));
            Unsafe unsafe = f20513s;
            Object object = unsafe.getObject(t12, jQ);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + P(i11) + " is present but null: " + t12);
            }
            m1 m1VarP = p(i11);
            if (!C(t11, iP, i11)) {
                if (A(object)) {
                    Object objNewInstance = m1VarP.newInstance();
                    m1VarP.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t11, jQ, objNewInstance);
                } else {
                    unsafe.putObject(t11, jQ, object);
                }
                j0(t11, iP, i11);
                return;
            }
            Object object2 = unsafe.getObject(t11, jQ);
            if (!A(object2)) {
                Object objNewInstance2 = m1VarP.newInstance();
                m1VarP.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t11, jQ, objNewInstance2);
                object2 = objNewInstance2;
            }
            m1VarP.mergeFrom(object2, object);
        }
    }

    private void J(T t11, T t12, int i11) {
        int iO0 = o0(i11);
        long jQ = Q(iO0);
        int iP = P(i11);
        switch (n0(iO0)) {
            case 0:
                if (u(t12, i11)) {
                    x1.R(t11, jQ, x1.A(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 1:
                if (u(t12, i11)) {
                    x1.S(t11, jQ, x1.B(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 2:
                if (u(t12, i11)) {
                    x1.U(t11, jQ, x1.E(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 3:
                if (u(t12, i11)) {
                    x1.U(t11, jQ, x1.E(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 4:
                if (u(t12, i11)) {
                    x1.T(t11, jQ, x1.C(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 5:
                if (u(t12, i11)) {
                    x1.U(t11, jQ, x1.E(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 6:
                if (u(t12, i11)) {
                    x1.T(t11, jQ, x1.C(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 7:
                if (u(t12, i11)) {
                    x1.L(t11, jQ, x1.t(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 8:
                if (u(t12, i11)) {
                    x1.V(t11, jQ, x1.G(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 9:
                H(t11, t12, i11);
                break;
            case 10:
                if (u(t12, i11)) {
                    x1.V(t11, jQ, x1.G(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 11:
                if (u(t12, i11)) {
                    x1.T(t11, jQ, x1.C(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 12:
                if (u(t12, i11)) {
                    x1.T(t11, jQ, x1.C(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 13:
                if (u(t12, i11)) {
                    x1.T(t11, jQ, x1.C(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 14:
                if (u(t12, i11)) {
                    x1.U(t11, jQ, x1.E(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 15:
                if (u(t12, i11)) {
                    x1.T(t11, jQ, x1.C(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 16:
                if (u(t12, i11)) {
                    x1.U(t11, jQ, x1.E(t12, jQ));
                    i0(t11, i11);
                }
                break;
            case 17:
                H(t11, t12, i11);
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
                this.f20527n.d(t11, t12, jQ);
                break;
            case 50:
                o1.F(this.f20530q, t11, t12, jQ);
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
                if (C(t12, iP, i11)) {
                    x1.V(t11, jQ, x1.G(t12, jQ));
                    j0(t11, iP, i11);
                }
                break;
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                I(t11, t12, i11);
                break;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
            case 64:
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                if (C(t12, iP, i11)) {
                    x1.V(t11, jQ, x1.G(t12, jQ));
                    j0(t11, iP, i11);
                }
                break;
            case 68:
                I(t11, t12, i11);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object K(T t11, int i11) {
        m1 m1VarP = p(i11);
        long jQ = Q(o0(i11));
        if (!u(t11, i11)) {
            return m1VarP.newInstance();
        }
        Object object = f20513s.getObject(t11, jQ);
        if (A(object)) {
            return object;
        }
        Object objNewInstance = m1VarP.newInstance();
        if (object != null) {
            m1VarP.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object L(T t11, int i11, int i12) {
        m1 m1VarP = p(i12);
        if (!C(t11, i11, i12)) {
            return m1VarP.newInstance();
        }
        Object object = f20513s.getObject(t11, Q(o0(i12)));
        if (A(object)) {
            return object;
        }
        Object objNewInstance = m1VarP.newInstance();
        if (object != null) {
            m1VarP.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> x0<T> M(Class<T> cls, s0 s0Var, z0 z0Var, k0 k0Var, t1<?, ?> t1Var, q<?> qVar, p0 p0Var) {
        return s0Var instanceof j1 ? O((j1) s0Var, z0Var, k0Var, t1Var, qVar, p0Var) : N((q1) s0Var, z0Var, k0Var, t1Var, qVar, p0Var);
    }

    static <T> x0<T> N(q1 q1Var, z0 z0Var, k0 k0Var, t1<?, ?> t1Var, q<?> qVar, p0 p0Var) {
        t[] tVarArrB = q1Var.b();
        if (tVarArrB.length != 0) {
            t tVar = tVarArrB[0];
            throw null;
        }
        int length = tVarArrB.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (tVarArrB.length > 0) {
            t tVar2 = tVarArrB[0];
            throw null;
        }
        int[] iArrA = q1Var.a();
        if (iArrA == null) {
            iArrA = f20512r;
        }
        if (tVarArrB.length > 0) {
            t tVar3 = tVarArrB[0];
            throw null;
        }
        int[] iArr2 = f20512r;
        int[] iArr3 = f20512r;
        int[] iArr4 = new int[iArrA.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrA, 0, iArr4, 0, iArrA.length);
        System.arraycopy(iArr2, 0, iArr4, iArrA.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrA.length + iArr2.length, iArr3.length);
        return new x0<>(iArr, objArr, 0, 0, q1Var.getDefaultInstance(), q1Var.getSyntax(), true, iArr4, iArrA.length, iArrA.length + iArr2.length, z0Var, k0Var, t1Var, qVar, p0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.protobuf.x0<T> O(com.google.protobuf.j1 r33, com.google.protobuf.z0 r34, com.google.protobuf.k0 r35, com.google.protobuf.t1<?, ?> r36, com.google.protobuf.q<?> r37, com.google.protobuf.p0 r38) {
        /*
            Method dump skipped, instruction units count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.O(com.google.protobuf.j1, com.google.protobuf.z0, com.google.protobuf.k0, com.google.protobuf.t1, com.google.protobuf.q, com.google.protobuf.p0):com.google.protobuf.x0");
    }

    private int P(int i11) {
        return this.f20514a[i11];
    }

    private static long Q(int i11) {
        return i11 & 1048575;
    }

    private static <T> boolean R(T t11, long j11) {
        return ((Boolean) x1.G(t11, j11)).booleanValue();
    }

    private static <T> double S(T t11, long j11) {
        return ((Double) x1.G(t11, j11)).doubleValue();
    }

    private static <T> float T(T t11, long j11) {
        return ((Float) x1.G(t11, j11)).floatValue();
    }

    private static <T> int U(T t11, long j11) {
        return ((Integer) x1.G(t11, j11)).intValue();
    }

    private static <T> long V(T t11, long j11) {
        return ((Long) x1.G(t11, j11)).longValue();
    }

    private <K, V> int W(T t11, byte[] bArr, int i11, int i12, int i13, long j11, f.b bVar) throws IOException {
        Unsafe unsafe = f20513s;
        Object objO = o(i13);
        Object object = unsafe.getObject(t11, j11);
        if (this.f20530q.isImmutable(object)) {
            Object objNewMapField = this.f20530q.newMapField(objO);
            this.f20530q.mergeFrom(objNewMapField, object);
            unsafe.putObject(t11, j11, objNewMapField);
            object = objNewMapField;
        }
        return g(bArr, i11, i12, this.f20530q.forMapMetadata(objO), this.f20530q.forMutableMapData(object), bVar);
    }

    private int Y(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, f.b bVar) throws IOException {
        Unsafe unsafe = f20513s;
        long j12 = this.f20514a[i18 + 2] & 1048575;
        switch (i17) {
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Double.valueOf(f.e(bArr, i11)));
                int i19 = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return i19;
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Float.valueOf(f.m(bArr, i11)));
                int i21 = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return i21;
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM = f.M(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Long.valueOf(bVar.f20313b));
                unsafe.putInt(t11, j12, i14);
                return iM;
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                if (i15 != 0) {
                    return i11;
                }
                int iJ = f.J(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Integer.valueOf(bVar.f20312a));
                unsafe.putInt(t11, j12, i14);
                return iJ;
            case R.styleable.AppCompatTheme_colorError /* 56 */:
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Long.valueOf(f.k(bArr, i11)));
                int i22 = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return i22;
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(f.i(bArr, i11)));
                int i23 = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return i23;
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM2 = f.M(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Boolean.valueOf(bVar.f20313b != 0));
                unsafe.putInt(t11, j12, i14);
                return iM2;
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                if (i15 != 2) {
                    return i11;
                }
                int iJ2 = f.J(bArr, i11, bVar);
                int i24 = bVar.f20312a;
                if (i24 == 0) {
                    unsafe.putObject(t11, j11, "");
                } else {
                    if ((i16 & 536870912) != 0 && !y1.t(bArr, iJ2, iJ2 + i24)) {
                        throw InvalidProtocolBufferException.d();
                    }
                    unsafe.putObject(t11, j11, new String(bArr, iJ2, i24, b0.f20288b));
                    iJ2 += i24;
                }
                unsafe.putInt(t11, j12, i14);
                return iJ2;
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                if (i15 != 2) {
                    return i11;
                }
                Object objL = L(t11, i14, i18);
                int iP = f.P(objL, p(i18), bArr, i11, i12, bVar);
                m0(t11, i14, i18, objL);
                return iP;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                if (i15 != 2) {
                    return i11;
                }
                int iC = f.c(bArr, i11, bVar);
                unsafe.putObject(t11, j11, bVar.f20314c);
                unsafe.putInt(t11, j12, i14);
                return iC;
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int iJ3 = f.J(bArr, i11, bVar);
                int i25 = bVar.f20312a;
                b0.e eVarN = n(i18);
                if (eVarN != null && !eVarN.isInRange(i25)) {
                    q(t11).n(i13, Long.valueOf(i25));
                    return iJ3;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(i25));
                unsafe.putInt(t11, j12, i14);
                return iJ3;
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                if (i15 != 0) {
                    return i11;
                }
                int iJ4 = f.J(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Integer.valueOf(j.c(bVar.f20312a)));
                unsafe.putInt(t11, j12, i14);
                return iJ4;
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM3 = f.M(bArr, i11, bVar);
                unsafe.putObject(t11, j11, Long.valueOf(j.d(bVar.f20313b)));
                unsafe.putInt(t11, j12, i14);
                return iM3;
            case 68:
                if (i15 == 3) {
                    Object objL2 = L(t11, i14, i18);
                    int iO = f.O(objL2, p(i18), bArr, i11, i12, (i13 & (-8)) | 4, bVar);
                    m0(t11, i14, i18, objL2);
                    return iO;
                }
                break;
        }
        return i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int Z(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, f.b bVar) throws IOException {
        int iK;
        Unsafe unsafe = f20513s;
        b0.i iVarMutableCopyWithCapacity2 = (b0.i) unsafe.getObject(t11, j12);
        if (!iVarMutableCopyWithCapacity2.isModifiable()) {
            int size = iVarMutableCopyWithCapacity2.size();
            iVarMutableCopyWithCapacity2 = iVarMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t11, j12, iVarMutableCopyWithCapacity2);
        }
        b0.i iVar = iVarMutableCopyWithCapacity2;
        switch (i17) {
            case 18:
            case 35:
                if (i15 == 2) {
                    return f.t(bArr, i11, iVar, bVar);
                }
                if (i15 == 1) {
                    return f.f(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 19:
            case 36:
                if (i15 == 2) {
                    return f.w(bArr, i11, iVar, bVar);
                }
                if (i15 == 5) {
                    return f.n(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i15 == 2) {
                    return f.A(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return f.N(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 22:
            case 29:
            case 39:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                if (i15 == 2) {
                    return f.z(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return f.K(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 == 2) {
                    return f.v(bArr, i11, iVar, bVar);
                }
                if (i15 == 1) {
                    return f.l(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 == 2) {
                    return f.u(bArr, i11, iVar, bVar);
                }
                if (i15 == 5) {
                    return f.j(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 25:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                if (i15 == 2) {
                    return f.s(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return f.b(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 26:
                if (i15 == 2) {
                    return (j11 & 536870912) == 0 ? f.E(i13, bArr, i11, i12, iVar, bVar) : f.F(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 27:
                if (i15 == 2) {
                    return f.r(p(i16), i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    return f.d(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 30:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iK = f.K(i13, bArr, i11, i12, iVar, bVar);
                    }
                    return i11;
                }
                iK = f.z(bArr, i11, iVar, bVar);
                o1.A(t11, i14, iVar, n(i16), null, this.f20528o);
                return iK;
            case 33:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                if (i15 == 2) {
                    return f.x(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return f.B(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 34:
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                if (i15 == 2) {
                    return f.y(bArr, i11, iVar, bVar);
                }
                if (i15 == 0) {
                    return f.C(i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            case 49:
                if (i15 == 3) {
                    return f.p(p(i16), i13, bArr, i11, i12, iVar, bVar);
                }
                return i11;
            default:
                return i11;
        }
    }

    private int a0(int i11) {
        if (i11 < this.f20516c || i11 > this.f20517d) {
            return -1;
        }
        return k0(i11, 0);
    }

    private int b0(int i11, int i12) {
        if (i11 < this.f20516c || i11 > this.f20517d) {
            return -1;
        }
        return k0(i11, i12);
    }

    private int c0(int i11) {
        return this.f20514a[i11 + 2];
    }

    private boolean d(T t11, T t12, int i11) {
        return u(t11, i11) == u(t12, i11);
    }

    private <E> void d0(Object obj, long j11, k1 k1Var, m1<E> m1Var, p pVar) throws IOException {
        k1Var.a(this.f20527n.e(obj, j11), m1Var, pVar);
    }

    private static <T> boolean e(T t11, long j11) {
        return x1.t(t11, j11);
    }

    private <E> void e0(Object obj, int i11, k1 k1Var, m1<E> m1Var, p pVar) throws IOException {
        k1Var.b(this.f20527n.e(obj, Q(i11)), m1Var, pVar);
    }

    private static void f(Object obj) {
        if (A(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private void f0(Object obj, int i11, k1 k1Var) throws IOException {
        if (t(i11)) {
            x1.V(obj, Q(i11), k1Var.readStringRequireUtf8());
        } else if (this.f20520g) {
            x1.V(obj, Q(i11), k1Var.readString());
        } else {
            x1.V(obj, Q(i11), k1Var.readBytes());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int g(byte[] bArr, int i11, int i12, n0.a<K, V> aVar, Map<K, V> map, f.b bVar) throws IOException {
        int iJ = f.J(bArr, i11, bVar);
        int i13 = bVar.f20312a;
        if (i13 < 0 || i13 > i12 - iJ) {
            throw InvalidProtocolBufferException.m();
        }
        int i14 = iJ + i13;
        Object obj = aVar.f20437b;
        Object obj2 = aVar.f20439d;
        while (iJ < i14) {
            int I = iJ + 1;
            int i15 = bArr[iJ];
            if (i15 < 0) {
                I = f.I(i15, bArr, I, bVar);
                i15 = bVar.f20312a;
            }
            int i16 = I;
            int i17 = i15 >>> 3;
            int i18 = i15 & 7;
            if (i17 != 1) {
                if (i17 == 2 && i18 == aVar.f20438c.b()) {
                    iJ = h(bArr, i16, i12, aVar.f20438c, aVar.f20439d.getClass(), bVar);
                    obj2 = bVar.f20314c;
                } else {
                    iJ = f.Q(i15, bArr, i16, i12, bVar);
                }
            } else if (i18 == aVar.f20436a.b()) {
                iJ = h(bArr, i16, i12, aVar.f20436a, null, bVar);
                obj = bVar.f20314c;
            } else {
                iJ = f.Q(i15, bArr, i16, i12, bVar);
            }
        }
        if (iJ != i14) {
            throw InvalidProtocolBufferException.h();
        }
        map.put(obj, obj2);
        return i14;
    }

    private void g0(Object obj, int i11, k1 k1Var) throws IOException {
        if (t(i11)) {
            k1Var.readStringListRequireUtf8(this.f20527n.e(obj, Q(i11)));
        } else {
            k1Var.readStringList(this.f20527n.e(obj, Q(i11)));
        }
    }

    private int h(byte[] bArr, int i11, int i12, z1.b bVar, Class<?> cls, f.b bVar2) throws IOException {
        switch (a.f20531a[bVar.ordinal()]) {
            case 1:
                int iM = f.M(bArr, i11, bVar2);
                bVar2.f20314c = Boolean.valueOf(bVar2.f20313b != 0);
                return iM;
            case 2:
                return f.c(bArr, i11, bVar2);
            case 3:
                bVar2.f20314c = Double.valueOf(f.e(bArr, i11));
                return i11 + 8;
            case 4:
            case 5:
                bVar2.f20314c = Integer.valueOf(f.i(bArr, i11));
                return i11 + 4;
            case 6:
            case 7:
                bVar2.f20314c = Long.valueOf(f.k(bArr, i11));
                return i11 + 8;
            case 8:
                bVar2.f20314c = Float.valueOf(f.m(bArr, i11));
                return i11 + 4;
            case 9:
            case 10:
            case 11:
                int iJ = f.J(bArr, i11, bVar2);
                bVar2.f20314c = Integer.valueOf(bVar2.f20312a);
                return iJ;
            case 12:
            case 13:
                int iM2 = f.M(bArr, i11, bVar2);
                bVar2.f20314c = Long.valueOf(bVar2.f20313b);
                return iM2;
            case 14:
                return f.q(h1.a().c(cls), bArr, i11, i12, bVar2);
            case 15:
                int iJ2 = f.J(bArr, i11, bVar2);
                bVar2.f20314c = Integer.valueOf(j.c(bVar2.f20312a));
                return iJ2;
            case 16:
                int iM3 = f.M(bArr, i11, bVar2);
                bVar2.f20314c = Long.valueOf(j.d(bVar2.f20313b));
                return iM3;
            case 17:
                return f.G(bArr, i11, bVar2);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static Field h0(Class<?> cls, String str) {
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

    private static <T> double i(T t11, long j11) {
        return x1.A(t11, j11);
    }

    private void i0(T t11, int i11) {
        int iC0 = c0(i11);
        long j11 = 1048575 & iC0;
        if (j11 == 1048575) {
            return;
        }
        x1.T(t11, j11, (1 << (iC0 >>> 20)) | x1.C(t11, j11));
    }

    private boolean j(T t11, T t12, int i11) {
        int iO0 = o0(i11);
        long jQ = Q(iO0);
        switch (n0(iO0)) {
            case 0:
                if (!d(t11, t12, i11) || Double.doubleToLongBits(x1.A(t11, jQ)) != Double.doubleToLongBits(x1.A(t12, jQ))) {
                }
                break;
            case 1:
                if (!d(t11, t12, i11) || Float.floatToIntBits(x1.B(t11, jQ)) != Float.floatToIntBits(x1.B(t12, jQ))) {
                }
                break;
            case 2:
                if (!d(t11, t12, i11) || x1.E(t11, jQ) != x1.E(t12, jQ)) {
                }
                break;
            case 3:
                if (!d(t11, t12, i11) || x1.E(t11, jQ) != x1.E(t12, jQ)) {
                }
                break;
            case 4:
                if (!d(t11, t12, i11) || x1.C(t11, jQ) != x1.C(t12, jQ)) {
                }
                break;
            case 5:
                if (!d(t11, t12, i11) || x1.E(t11, jQ) != x1.E(t12, jQ)) {
                }
                break;
            case 6:
                if (!d(t11, t12, i11) || x1.C(t11, jQ) != x1.C(t12, jQ)) {
                }
                break;
            case 7:
                if (!d(t11, t12, i11) || x1.t(t11, jQ) != x1.t(t12, jQ)) {
                }
                break;
            case 8:
                if (!d(t11, t12, i11) || !o1.I(x1.G(t11, jQ), x1.G(t12, jQ))) {
                }
                break;
            case 9:
                if (!d(t11, t12, i11) || !o1.I(x1.G(t11, jQ), x1.G(t12, jQ))) {
                }
                break;
            case 10:
                if (!d(t11, t12, i11) || !o1.I(x1.G(t11, jQ), x1.G(t12, jQ))) {
                }
                break;
            case 11:
                if (!d(t11, t12, i11) || x1.C(t11, jQ) != x1.C(t12, jQ)) {
                }
                break;
            case 12:
                if (!d(t11, t12, i11) || x1.C(t11, jQ) != x1.C(t12, jQ)) {
                }
                break;
            case 13:
                if (!d(t11, t12, i11) || x1.C(t11, jQ) != x1.C(t12, jQ)) {
                }
                break;
            case 14:
                if (!d(t11, t12, i11) || x1.E(t11, jQ) != x1.E(t12, jQ)) {
                }
                break;
            case 15:
                if (!d(t11, t12, i11) || x1.C(t11, jQ) != x1.C(t12, jQ)) {
                }
                break;
            case 16:
                if (!d(t11, t12, i11) || x1.E(t11, jQ) != x1.E(t12, jQ)) {
                }
                break;
            case 17:
                if (!d(t11, t12, i11) || !o1.I(x1.G(t11, jQ), x1.G(t12, jQ))) {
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
                if (!B(t11, t12, i11) || !o1.I(x1.G(t11, jQ), x1.G(t12, jQ))) {
                }
                break;
        }
        return true;
    }

    private void j0(T t11, int i11, int i12) {
        x1.T(t11, c0(i12) & 1048575, i11);
    }

    private <UT, UB> UB k(Object obj, int i11, UB ub2, t1<UT, UB> t1Var, Object obj2) {
        b0.e eVarN;
        int iP = P(i11);
        Object objG = x1.G(obj, Q(o0(i11)));
        return (objG == null || (eVarN = n(i11)) == null) ? ub2 : (UB) l(i11, iP, this.f20530q.forMutableMapData(objG), eVarN, ub2, t1Var, obj2);
    }

    private int k0(int i11, int i12) {
        int length = (this.f20514a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int iP = P(i14);
            if (i11 == iP) {
                return i14;
            }
            if (i11 < iP) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    private <K, V, UT, UB> UB l(int i11, int i12, Map<K, V> map, b0.e eVar, UB ub2, t1<UT, UB> t1Var, Object obj) {
        n0.a<?, ?> aVarForMapMetadata = this.f20530q.forMapMetadata(o(i11));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = t1Var.f(obj);
                }
                i.h hVarX = i.x(n0.b(aVarForMapMetadata, next.getKey(), next.getValue()));
                try {
                    n0.e(hVarX.b(), aVarForMapMetadata, next.getKey(), next.getValue());
                    t1Var.d(ub2, i12, hVarX.a());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return ub2;
    }

    private void l0(T t11, int i11, Object obj) {
        f20513s.putObject(t11, Q(o0(i11)), obj);
        i0(t11, i11);
    }

    private static <T> float m(T t11, long j11) {
        return x1.B(t11, j11);
    }

    private void m0(T t11, int i11, int i12, Object obj) {
        f20513s.putObject(t11, Q(o0(i12)), obj);
        j0(t11, i11, i12);
    }

    private b0.e n(int i11) {
        return (b0.e) this.f20515b[((i11 / 3) * 2) + 1];
    }

    private static int n0(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    private Object o(int i11) {
        return this.f20515b[(i11 / 3) * 2];
    }

    private int o0(int i11) {
        return this.f20514a[i11 + 1];
    }

    private m1 p(int i11) {
        int i12 = (i11 / 3) * 2;
        m1 m1Var = (m1) this.f20515b[i12];
        if (m1Var != null) {
            return m1Var;
        }
        m1<T> m1VarC = h1.a().c((Class) this.f20515b[i12 + 1]);
        this.f20515b[i12] = m1VarC;
        return m1VarC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void p0(T r19, com.google.protobuf.a2 r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.p0(java.lang.Object, com.google.protobuf.a2):void");
    }

    static u1 q(Object obj) {
        y yVar = (y) obj;
        u1 u1Var = yVar.unknownFields;
        if (u1Var != u1.c()) {
            return u1Var;
        }
        u1 u1VarK = u1.k();
        yVar.unknownFields = u1VarK;
        return u1VarK;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q0(T r11, com.google.protobuf.a2 r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.q0(java.lang.Object, com.google.protobuf.a2):void");
    }

    private <UT, UB> int r(t1<UT, UB> t1Var, T t11) {
        return t1Var.h(t1Var.g(t11));
    }

    private <K, V> void r0(a2 a2Var, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            a2Var.f(i11, this.f20530q.forMapMetadata(o(i12)), this.f20530q.forMapData(obj));
        }
    }

    private static <T> int s(T t11, long j11) {
        return x1.C(t11, j11);
    }

    private void s0(int i11, Object obj, a2 a2Var) throws IOException {
        if (obj instanceof String) {
            a2Var.writeString(i11, (String) obj);
        } else {
            a2Var.c(i11, (i) obj);
        }
    }

    private static boolean t(int i11) {
        return (i11 & 536870912) != 0;
    }

    private <UT, UB> void t0(t1<UT, UB> t1Var, T t11, a2 a2Var) throws IOException {
        t1Var.t(t1Var.g(t11), a2Var);
    }

    private boolean u(T t11, int i11) {
        boolean zEquals;
        int iC0 = c0(i11);
        long j11 = 1048575 & iC0;
        if (j11 != 1048575) {
            return (x1.C(t11, j11) & (1 << (iC0 >>> 20))) != 0;
        }
        int iO0 = o0(i11);
        long jQ = Q(iO0);
        switch (n0(iO0)) {
            case 0:
                return Double.doubleToRawLongBits(x1.A(t11, jQ)) != 0;
            case 1:
                return Float.floatToRawIntBits(x1.B(t11, jQ)) != 0;
            case 2:
                return x1.E(t11, jQ) != 0;
            case 3:
                return x1.E(t11, jQ) != 0;
            case 4:
                return x1.C(t11, jQ) != 0;
            case 5:
                return x1.E(t11, jQ) != 0;
            case 6:
                return x1.C(t11, jQ) != 0;
            case 7:
                return x1.t(t11, jQ);
            case 8:
                Object objG = x1.G(t11, jQ);
                if (objG instanceof String) {
                    zEquals = ((String) objG).isEmpty();
                } else {
                    if (!(objG instanceof i)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = i.f20331b.equals(objG);
                }
                break;
            case 9:
                return x1.G(t11, jQ) != null;
            case 10:
                zEquals = i.f20331b.equals(x1.G(t11, jQ));
                break;
            case 11:
                return x1.C(t11, jQ) != 0;
            case 12:
                return x1.C(t11, jQ) != 0;
            case 13:
                return x1.C(t11, jQ) != 0;
            case 14:
                return x1.E(t11, jQ) != 0;
            case 15:
                return x1.C(t11, jQ) != 0;
            case 16:
                return x1.E(t11, jQ) != 0;
            case 17:
                return x1.G(t11, jQ) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean v(T t11, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? u(t11, i11) : (i13 & i14) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean w(Object obj, int i11, m1 m1Var) {
        return m1Var.isInitialized(x1.G(obj, Q(i11)));
    }

    private static boolean x(int i11) {
        return (i11 & Integer.MIN_VALUE) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean y(Object obj, int i11, int i12) {
        List list = (List) x1.G(obj, Q(i11));
        if (list.isEmpty()) {
            return true;
        }
        m1 m1VarP = p(i12);
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (!m1VarP.isInitialized(list.get(i13))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.m1] */
    private boolean z(T t11, int i11, int i12) {
        Map<?, ?> mapForMapData = this.f20530q.forMapData(x1.G(t11, Q(i11)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.f20530q.forMapMetadata(o(i12)).f20438c.a() != z1.c.MESSAGE) {
            return true;
        }
        ?? C = 0;
        for (Object obj : mapForMapData.values()) {
            C = C;
            if (C == 0) {
                C = h1.a().c(obj.getClass());
            }
            if (!C.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0410 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x043e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int X(T r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.f.b r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.X(java.lang.Object, byte[], int, int, int, com.google.protobuf.f$b):int");
    }

    @Override // com.google.protobuf.m1
    public void a(T t11, a2 a2Var) throws IOException {
        if (a2Var.fieldOrder() == a2.a.DESCENDING) {
            q0(t11, a2Var);
        } else {
            p0(t11, a2Var);
        }
    }

    @Override // com.google.protobuf.m1
    public void b(T t11, k1 k1Var, p pVar) throws IOException {
        pVar.getClass();
        f(t11);
        F(this.f20528o, this.f20529p, t11, k1Var, pVar);
    }

    @Override // com.google.protobuf.m1
    public void c(T t11, byte[] bArr, int i11, int i12, f.b bVar) throws IOException {
        X(t11, bArr, i11, i12, 0, bVar);
    }

    @Override // com.google.protobuf.m1
    public boolean equals(T t11, T t12) {
        int length = this.f20514a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            if (!j(t11, t12, i11)) {
                return false;
            }
        }
        if (!this.f20528o.g(t11).equals(this.f20528o.g(t12))) {
            return false;
        }
        if (this.f20519f) {
            return this.f20529p.c(t11).equals(this.f20529p.c(t12));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.m1
    public int getSerializedSize(T t11) {
        int i11;
        int iJ;
        int iR;
        int iY;
        int i12;
        int iV;
        int iX;
        x0<T> x0Var = this;
        T t12 = t11;
        Unsafe unsafe = f20513s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1048575;
        while (i14 < x0Var.f20514a.length) {
            int iO0 = x0Var.o0(i14);
            int iN0 = n0(iO0);
            int iP = x0Var.P(i14);
            int i18 = x0Var.f20514a[i14 + 2];
            int i19 = i18 & i13;
            if (iN0 <= 17) {
                if (i19 != i17) {
                    i15 = i19 == i13 ? 0 : unsafe.getInt(t12, i19);
                    i17 = i19;
                }
                i11 = 1 << (i18 >>> 20);
            } else {
                i11 = 0;
            }
            int i21 = i16;
            long jQ = Q(iO0);
            if (iN0 < v.DOUBLE_LIST_PACKED.a() || iN0 > v.SINT64_LIST_PACKED.a()) {
                i19 = 0;
            }
            switch (iN0) {
                case 0:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iJ = CodedOutputStream.j(iP, 0.0d);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case 1:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iR = CodedOutputStream.r(iP, 0.0f);
                        i16 = i21 + iR;
                        x0Var = this;
                        t12 = t11;
                    }
                    x0Var = this;
                    t12 = t11;
                    i16 = i21;
                    break;
                case 2:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.y(iP, unsafe.getLong(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 3:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.Y(iP, unsafe.getLong(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 4:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.w(iP, unsafe.getInt(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 5:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iR = CodedOutputStream.p(iP, 0L);
                        i16 = i21 + iR;
                        x0Var = this;
                        t12 = t11;
                    }
                    x0Var = this;
                    t12 = t11;
                    i16 = i21;
                    break;
                case 6:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iR = CodedOutputStream.n(iP, 0);
                        i16 = i21 + iR;
                        x0Var = this;
                        t12 = t11;
                    }
                    x0Var = this;
                    t12 = t11;
                    i16 = i21;
                    break;
                case 7:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iR = CodedOutputStream.e(iP, true);
                        i16 = i21 + iR;
                        x0Var = this;
                        t12 = t11;
                    }
                    x0Var = this;
                    t12 = t11;
                    i16 = i21;
                    break;
                case 8:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        Object object = unsafe.getObject(t12, jQ);
                        iY = object instanceof i ? CodedOutputStream.h(iP, (i) object) : CodedOutputStream.T(iP, (String) object);
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 9:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iJ = o1.o(iP, unsafe.getObject(t12, jQ), x0Var.p(i14));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case 10:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.h(iP, (i) unsafe.getObject(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 11:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.W(iP, unsafe.getInt(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 12:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.l(iP, unsafe.getInt(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 13:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iR = CodedOutputStream.L(iP, 0);
                        i16 = i21 + iR;
                        x0Var = this;
                        t12 = t11;
                    }
                    x0Var = this;
                    t12 = t11;
                    i16 = i21;
                    break;
                case 14:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iR = CodedOutputStream.N(iP, 0L);
                        i16 = i21 + iR;
                        x0Var = this;
                        t12 = t11;
                    }
                    x0Var = this;
                    t12 = t11;
                    i16 = i21;
                    break;
                case 15:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.P(iP, unsafe.getInt(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 16:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iY = CodedOutputStream.R(iP, unsafe.getLong(t12, jQ));
                        i16 = i21 + iY;
                        x0Var = this;
                    }
                    x0Var = this;
                    i16 = i21;
                    break;
                case 17:
                    if (x0Var.v(t12, i14, i17, i15, i11)) {
                        iJ = CodedOutputStream.t(iP, (u0) unsafe.getObject(t12, jQ), x0Var.p(i14));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case 18:
                    iJ = o1.h(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 19:
                    iJ = o1.f(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 20:
                    iJ = o1.m(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 21:
                    iJ = o1.x(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 22:
                    iJ = o1.k(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 23:
                    iJ = o1.h(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 24:
                    iJ = o1.f(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 25:
                    iJ = o1.a(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 26:
                    iJ = o1.u(iP, (List) unsafe.getObject(t12, jQ));
                    i16 = i21 + iJ;
                    break;
                case 27:
                    iJ = o1.p(iP, (List) unsafe.getObject(t12, jQ), x0Var.p(i14));
                    i16 = i21 + iJ;
                    break;
                case 28:
                    iJ = o1.c(iP, (List) unsafe.getObject(t12, jQ));
                    i16 = i21 + iJ;
                    break;
                case 29:
                    iJ = o1.v(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 30:
                    iJ = o1.d(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 31:
                    iJ = o1.f(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 32:
                    iJ = o1.h(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 33:
                    iJ = o1.q(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 34:
                    iJ = o1.s(iP, (List) unsafe.getObject(t12, jQ), false);
                    i16 = i21 + iJ;
                    break;
                case 35:
                    i12 = o1.i((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 36:
                    i12 = o1.g((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 37:
                    i12 = o1.n((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 38:
                    i12 = o1.y((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 39:
                    i12 = o1.l((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 40:
                    i12 = o1.i((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 41:
                    i12 = o1.g((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    i12 = o1.b((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    i12 = o1.w((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 44:
                    i12 = o1.e((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 45:
                    i12 = o1.g((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 46:
                    i12 = o1.i((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    i12 = o1.r((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    i12 = o1.t((List) unsafe.getObject(t12, jQ));
                    if (i12 > 0) {
                        if (x0Var.f20522i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iV = CodedOutputStream.V(iP);
                        iX = CodedOutputStream.X(i12);
                        i16 = i21 + iV + iX + i12;
                    }
                    i16 = i21;
                    break;
                case 49:
                    iJ = o1.j(iP, (List) unsafe.getObject(t12, jQ), x0Var.p(i14));
                    i16 = i21 + iJ;
                    break;
                case 50:
                    iJ = x0Var.f20530q.getSerializedSize(iP, unsafe.getObject(t12, jQ), x0Var.o(i14));
                    i16 = i21 + iJ;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.j(iP, 0.0d);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.r(iP, 0.0f);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.y(iP, V(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.Y(iP, V(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.w(iP, U(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.p(iP, 0L);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.n(iP, 0);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.e(iP, true);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (x0Var.C(t12, iP, i14)) {
                        Object object2 = unsafe.getObject(t12, jQ);
                        iJ = object2 instanceof i ? CodedOutputStream.h(iP, (i) object2) : CodedOutputStream.T(iP, (String) object2);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = o1.o(iP, unsafe.getObject(t12, jQ), x0Var.p(i14));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.h(iP, (i) unsafe.getObject(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.W(iP, U(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.l(iP, U(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case 64:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.L(iP, 0);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.N(iP, 0L);
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.P(iP, U(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.R(iP, V(t12, jQ));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                case 68:
                    if (x0Var.C(t12, iP, i14)) {
                        iJ = CodedOutputStream.t(iP, (u0) unsafe.getObject(t12, jQ), x0Var.p(i14));
                        i16 = i21 + iJ;
                    }
                    i16 = i21;
                    break;
                default:
                    i16 = i21;
                    break;
            }
            i14 += 3;
            i13 = 1048575;
        }
        int iR2 = i16 + x0Var.r(x0Var.f20528o, t12);
        return x0Var.f20519f ? iR2 + x0Var.f20529p.c(t12).l() : iR2;
    }

    @Override // com.google.protobuf.m1
    public int hashCode(T t11) {
        int i11;
        int iF;
        int length = this.f20514a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iO0 = o0(i13);
            int iP = P(i13);
            long jQ = Q(iO0);
            int iHashCode = 37;
            switch (n0(iO0)) {
                case 0:
                    i11 = i12 * 53;
                    iF = b0.f(Double.doubleToLongBits(x1.A(t11, jQ)));
                    i12 = i11 + iF;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iF = Float.floatToIntBits(x1.B(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iF = b0.f(x1.E(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iF = b0.f(x1.E(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iF = x1.C(t11, jQ);
                    i12 = i11 + iF;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iF = b0.f(x1.E(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iF = x1.C(t11, jQ);
                    i12 = i11 + iF;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iF = b0.c(x1.t(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iF = ((String) x1.G(t11, jQ)).hashCode();
                    i12 = i11 + iF;
                    break;
                case 9:
                    Object objG = x1.G(t11, jQ);
                    if (objG != null) {
                        iHashCode = objG.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iF = x1.G(t11, jQ).hashCode();
                    i12 = i11 + iF;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iF = x1.C(t11, jQ);
                    i12 = i11 + iF;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iF = x1.C(t11, jQ);
                    i12 = i11 + iF;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iF = x1.C(t11, jQ);
                    i12 = i11 + iF;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iF = b0.f(x1.E(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iF = x1.C(t11, jQ);
                    i12 = i11 + iF;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iF = b0.f(x1.E(t11, jQ));
                    i12 = i11 + iF;
                    break;
                case 17:
                    Object objG2 = x1.G(t11, jQ);
                    if (objG2 != null) {
                        iHashCode = objG2.hashCode();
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
                    iF = x1.G(t11, jQ).hashCode();
                    i12 = i11 + iF;
                    break;
                case 50:
                    i11 = i12 * 53;
                    iF = x1.G(t11, jQ).hashCode();
                    i12 = i11 + iF;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.f(Double.doubleToLongBits(S(t11, jQ)));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = Float.floatToIntBits(T(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.f(V(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.f(V(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = U(t11, jQ);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.f(V(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = U(t11, jQ);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.c(R(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = ((String) x1.G(t11, jQ)).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = x1.G(t11, jQ).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = x1.G(t11, jQ).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = U(t11, jQ);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = U(t11, jQ);
                        i12 = i11 + iF;
                    }
                    break;
                case 64:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = U(t11, jQ);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.f(V(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = U(t11, jQ);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = b0.f(V(t11, jQ));
                        i12 = i11 + iF;
                    }
                    break;
                case 68:
                    if (C(t11, iP, i13)) {
                        i11 = i12 * 53;
                        iF = x1.G(t11, jQ).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + this.f20528o.g(t11).hashCode();
        return this.f20519f ? (iHashCode2 * 53) + this.f20529p.c(t11).hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // com.google.protobuf.m1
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
            int r5 = r14.f20524k
            r6 = 1
            if (r2 >= r5) goto L9b
            int[] r5 = r14.f20523j
            r9 = r5[r2]
            int r5 = r14.P(r9)
            int r13 = r14.o0(r9)
            int[] r7 = r14.f20514a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = com.google.protobuf.x0.f20513s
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
            boolean r15 = r7.v(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L43
            return r1
        L43:
            int r15 = n0(r13)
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
            com.google.protobuf.m1 r15 = r14.p(r9)
            boolean r15 = w(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L7c:
            boolean r15 = r14.y(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L83:
            boolean r15 = r7.v(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L94
            com.google.protobuf.m1 r15 = r14.p(r9)
            boolean r15 = w(r8, r13, r15)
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
            boolean r15 = r7.f20519f
            if (r15 == 0) goto Lae
            com.google.protobuf.q<?> r15 = r7.f20529p
            com.google.protobuf.u r15 = r15.c(r8)
            boolean r15 = r15.p()
            if (r15 != 0) goto Lae
            return r1
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // com.google.protobuf.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void makeImmutable(T r8) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x0.makeImmutable(java.lang.Object):void");
    }

    @Override // com.google.protobuf.m1
    public void mergeFrom(T t11, T t12) {
        f(t11);
        t12.getClass();
        for (int i11 = 0; i11 < this.f20514a.length; i11 += 3) {
            J(t11, t12, i11);
        }
        o1.G(this.f20528o, t11, t12);
        if (this.f20519f) {
            o1.E(this.f20529p, t11, t12);
        }
    }

    @Override // com.google.protobuf.m1
    public T newInstance() {
        return (T) this.f20526m.newInstance(this.f20518e);
    }
}
