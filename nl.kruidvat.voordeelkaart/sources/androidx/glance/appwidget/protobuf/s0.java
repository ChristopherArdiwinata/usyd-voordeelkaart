package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.g;
import androidx.glance.appwidget.protobuf.q1;
import androidx.glance.appwidget.protobuf.y;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes3.dex */
final class s0<T> implements e1<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f7499r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f7500s = n1.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f7501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f7502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p0 f7505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f7507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final z0 f7508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f7509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f7510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f7511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u0 f7513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d0 f7514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k1<?, ?> f7515o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o<?> f7516p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k0 f7517q;

    private s0(int[] iArr, Object[] objArr, int i11, int i12, p0 p0Var, z0 z0Var, boolean z11, int[] iArr2, int i13, int i14, u0 u0Var, d0 d0Var, k1<?, ?> k1Var, o<?> oVar, k0 k0Var) {
        this.f7501a = iArr;
        this.f7502b = objArr;
        this.f7503c = i11;
        this.f7504d = i12;
        this.f7507g = p0Var instanceof w;
        this.f7508h = z0Var;
        this.f7506f = oVar != null && oVar.e(p0Var);
        this.f7509i = z11;
        this.f7510j = iArr2;
        this.f7511k = i13;
        this.f7512l = i14;
        this.f7513m = u0Var;
        this.f7514n = d0Var;
        this.f7515o = k1Var;
        this.f7516p = oVar;
        this.f7505e = p0Var;
        this.f7517q = k0Var;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private <UT, UB, ET extends androidx.glance.appwidget.protobuf.s.b<ET>> void A(androidx.glance.appwidget.protobuf.k1<UT, UB> r18, androidx.glance.appwidget.protobuf.o<ET> r19, T r20, androidx.glance.appwidget.protobuf.d1 r21, androidx.glance.appwidget.protobuf.n r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.s0.A(androidx.glance.appwidget.protobuf.k1, androidx.glance.appwidget.protobuf.o, java.lang.Object, androidx.glance.appwidget.protobuf.d1, androidx.glance.appwidget.protobuf.n):void");
    }

    private final <K, V> void B(Object obj, int i11, Object obj2, n nVar, d1 d1Var) throws IOException {
        long jL = L(e0(i11));
        Object objZ = n1.z(obj, jL);
        if (objZ == null) {
            objZ = this.f7517q.newMapField(obj2);
            n1.O(obj, jL, objZ);
        } else if (this.f7517q.isImmutable(objZ)) {
            Object objNewMapField = this.f7517q.newMapField(obj2);
            this.f7517q.mergeFrom(objNewMapField, objZ);
            n1.O(obj, jL, objNewMapField);
            objZ = objNewMapField;
        }
        Map<?, ?> mapForMutableMapData = this.f7517q.forMutableMapData(objZ);
        this.f7517q.forMapMetadata(obj2);
        d1Var.a(mapForMutableMapData, null, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void C(T t11, T t12, int i11) {
        if (q(t12, i11)) {
            long jL = L(e0(i11));
            Unsafe unsafe = f7500s;
            Object object = unsafe.getObject(t12, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + K(i11) + " is present but null: " + t12);
            }
            e1 e1VarM = m(i11);
            if (!q(t11, i11)) {
                if (v(object)) {
                    Object objNewInstance = e1VarM.newInstance();
                    e1VarM.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t11, jL, objNewInstance);
                } else {
                    unsafe.putObject(t11, jL, object);
                }
                Y(t11, i11);
                return;
            }
            Object object2 = unsafe.getObject(t11, jL);
            if (!v(object2)) {
                Object objNewInstance2 = e1VarM.newInstance();
                e1VarM.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t11, jL, objNewInstance2);
                object2 = objNewInstance2;
            }
            e1VarM.mergeFrom(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void D(T t11, T t12, int i11) {
        int iK = K(i11);
        if (x(t12, iK, i11)) {
            long jL = L(e0(i11));
            Unsafe unsafe = f7500s;
            Object object = unsafe.getObject(t12, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + K(i11) + " is present but null: " + t12);
            }
            e1 e1VarM = m(i11);
            if (!x(t11, iK, i11)) {
                if (v(object)) {
                    Object objNewInstance = e1VarM.newInstance();
                    e1VarM.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t11, jL, objNewInstance);
                } else {
                    unsafe.putObject(t11, jL, object);
                }
                Z(t11, iK, i11);
                return;
            }
            Object object2 = unsafe.getObject(t11, jL);
            if (!v(object2)) {
                Object objNewInstance2 = e1VarM.newInstance();
                e1VarM.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t11, jL, objNewInstance2);
                object2 = objNewInstance2;
            }
            e1VarM.mergeFrom(object2, object);
        }
    }

    private void E(T t11, T t12, int i11) {
        int iE0 = e0(i11);
        long jL = L(iE0);
        int iK = K(i11);
        switch (d0(iE0)) {
            case 0:
                if (q(t12, i11)) {
                    n1.K(t11, jL, n1.u(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 1:
                if (q(t12, i11)) {
                    n1.L(t11, jL, n1.v(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 2:
                if (q(t12, i11)) {
                    n1.N(t11, jL, n1.x(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 3:
                if (q(t12, i11)) {
                    n1.N(t11, jL, n1.x(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 4:
                if (q(t12, i11)) {
                    n1.M(t11, jL, n1.w(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 5:
                if (q(t12, i11)) {
                    n1.N(t11, jL, n1.x(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 6:
                if (q(t12, i11)) {
                    n1.M(t11, jL, n1.w(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 7:
                if (q(t12, i11)) {
                    n1.E(t11, jL, n1.p(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 8:
                if (q(t12, i11)) {
                    n1.O(t11, jL, n1.z(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 9:
                C(t11, t12, i11);
                break;
            case 10:
                if (q(t12, i11)) {
                    n1.O(t11, jL, n1.z(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 11:
                if (q(t12, i11)) {
                    n1.M(t11, jL, n1.w(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 12:
                if (q(t12, i11)) {
                    n1.M(t11, jL, n1.w(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 13:
                if (q(t12, i11)) {
                    n1.M(t11, jL, n1.w(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 14:
                if (q(t12, i11)) {
                    n1.N(t11, jL, n1.x(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 15:
                if (q(t12, i11)) {
                    n1.M(t11, jL, n1.w(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 16:
                if (q(t12, i11)) {
                    n1.N(t11, jL, n1.x(t12, jL));
                    Y(t11, i11);
                }
                break;
            case 17:
                C(t11, t12, i11);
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
                this.f7514n.mergeListsAt(t11, t12, jL);
                break;
            case 50:
                g1.F(this.f7517q, t11, t12, jL);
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
                if (x(t12, iK, i11)) {
                    n1.O(t11, jL, n1.z(t12, jL));
                    Z(t11, iK, i11);
                }
                break;
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                D(t11, t12, i11);
                break;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
            case 64:
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                if (x(t12, iK, i11)) {
                    n1.O(t11, jL, n1.z(t12, jL));
                    Z(t11, iK, i11);
                }
                break;
            case 68:
                D(t11, t12, i11);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object F(T t11, int i11) {
        e1 e1VarM = m(i11);
        long jL = L(e0(i11));
        if (!q(t11, i11)) {
            return e1VarM.newInstance();
        }
        Object object = f7500s.getObject(t11, jL);
        if (v(object)) {
            return object;
        }
        Object objNewInstance = e1VarM.newInstance();
        if (object != null) {
            e1VarM.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object G(T t11, int i11, int i12) {
        e1 e1VarM = m(i12);
        if (!x(t11, i11, i12)) {
            return e1VarM.newInstance();
        }
        Object object = f7500s.getObject(t11, L(e0(i12)));
        if (v(object)) {
            return object;
        }
        Object objNewInstance = e1VarM.newInstance();
        if (object != null) {
            e1VarM.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> s0<T> H(Class<T> cls, n0 n0Var, u0 u0Var, d0 d0Var, k1<?, ?> k1Var, o<?> oVar, k0 k0Var) {
        return n0Var instanceof c1 ? J((c1) n0Var, u0Var, d0Var, k1Var, oVar, k0Var) : I((i1) n0Var, u0Var, d0Var, k1Var, oVar, k0Var);
    }

    static <T> s0<T> I(i1 i1Var, u0 u0Var, d0 d0Var, k1<?, ?> k1Var, o<?> oVar, k0 k0Var) {
        r[] rVarArrB = i1Var.b();
        if (rVarArrB.length != 0) {
            r rVar = rVarArrB[0];
            throw null;
        }
        int length = rVarArrB.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (rVarArrB.length > 0) {
            r rVar2 = rVarArrB[0];
            throw null;
        }
        int[] iArrA = i1Var.a();
        if (iArrA == null) {
            iArrA = f7499r;
        }
        if (rVarArrB.length > 0) {
            r rVar3 = rVarArrB[0];
            throw null;
        }
        int[] iArr2 = f7499r;
        int[] iArr3 = f7499r;
        int[] iArr4 = new int[iArrA.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrA, 0, iArr4, 0, iArrA.length);
        System.arraycopy(iArr2, 0, iArr4, iArrA.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrA.length + iArr2.length, iArr3.length);
        return new s0<>(iArr, objArr, 0, 0, i1Var.getDefaultInstance(), i1Var.getSyntax(), true, iArr4, iArrA.length, iArrA.length + iArr2.length, u0Var, d0Var, k1Var, oVar, k0Var);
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
    static <T> androidx.glance.appwidget.protobuf.s0<T> J(androidx.glance.appwidget.protobuf.c1 r33, androidx.glance.appwidget.protobuf.u0 r34, androidx.glance.appwidget.protobuf.d0 r35, androidx.glance.appwidget.protobuf.k1<?, ?> r36, androidx.glance.appwidget.protobuf.o<?> r37, androidx.glance.appwidget.protobuf.k0 r38) {
        /*
            Method dump skipped, instruction units count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.s0.J(androidx.glance.appwidget.protobuf.c1, androidx.glance.appwidget.protobuf.u0, androidx.glance.appwidget.protobuf.d0, androidx.glance.appwidget.protobuf.k1, androidx.glance.appwidget.protobuf.o, androidx.glance.appwidget.protobuf.k0):androidx.glance.appwidget.protobuf.s0");
    }

    private int K(int i11) {
        return this.f7501a[i11];
    }

    private static long L(int i11) {
        return i11 & 1048575;
    }

    private static <T> boolean M(T t11, long j11) {
        return ((Boolean) n1.z(t11, j11)).booleanValue();
    }

    private static <T> double N(T t11, long j11) {
        return ((Double) n1.z(t11, j11)).doubleValue();
    }

    private static <T> float O(T t11, long j11) {
        return ((Float) n1.z(t11, j11)).floatValue();
    }

    private static <T> int P(T t11, long j11) {
        return ((Integer) n1.z(t11, j11)).intValue();
    }

    private static <T> long Q(T t11, long j11) {
        return ((Long) n1.z(t11, j11)).longValue();
    }

    private int R(int i11) {
        if (i11 < this.f7503c || i11 > this.f7504d) {
            return -1;
        }
        return a0(i11, 0);
    }

    private int S(int i11) {
        return this.f7501a[i11 + 2];
    }

    private <E> void T(Object obj, long j11, d1 d1Var, e1<E> e1Var, n nVar) throws IOException {
        d1Var.b(this.f7514n.mutableListAt(obj, j11), e1Var, nVar);
    }

    private <E> void U(Object obj, int i11, d1 d1Var, e1<E> e1Var, n nVar) throws IOException {
        d1Var.d(this.f7514n.mutableListAt(obj, L(i11)), e1Var, nVar);
    }

    private void V(Object obj, int i11, d1 d1Var) throws IOException {
        if (p(i11)) {
            n1.O(obj, L(i11), d1Var.readStringRequireUtf8());
        } else if (this.f7507g) {
            n1.O(obj, L(i11), d1Var.readString());
        } else {
            n1.O(obj, L(i11), d1Var.readBytes());
        }
    }

    private void W(Object obj, int i11, d1 d1Var) throws IOException {
        if (p(i11)) {
            d1Var.readStringListRequireUtf8(this.f7514n.mutableListAt(obj, L(i11)));
        } else {
            d1Var.readStringList(this.f7514n.mutableListAt(obj, L(i11)));
        }
    }

    private static Field X(Class<?> cls, String str) {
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

    private void Y(T t11, int i11) {
        int iS = S(i11);
        long j11 = 1048575 & iS;
        if (j11 == 1048575) {
            return;
        }
        n1.M(t11, j11, (1 << (iS >>> 20)) | n1.w(t11, j11));
    }

    private void Z(T t11, int i11, int i12) {
        n1.M(t11, S(i12) & 1048575, i11);
    }

    private int a0(int i11, int i12) {
        int length = (this.f7501a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int iK = K(i14);
            if (i11 == iK) {
                return i14;
            }
            if (i11 < iK) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    private void b0(T t11, int i11, Object obj) {
        f7500s.putObject(t11, L(e0(i11)), obj);
        Y(t11, i11);
    }

    private boolean c(T t11, T t12, int i11) {
        return q(t11, i11) == q(t12, i11);
    }

    private void c0(T t11, int i11, int i12, Object obj) {
        f7500s.putObject(t11, L(e0(i12)), obj);
        Z(t11, i11, i12);
    }

    private static <T> boolean d(T t11, long j11) {
        return n1.p(t11, j11);
    }

    private static int d0(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    private static void e(Object obj) {
        if (v(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private int e0(int i11) {
        return this.f7501a[i11 + 1];
    }

    private static <T> double f(T t11, long j11) {
        return n1.u(t11, j11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0(T r19, androidx.glance.appwidget.protobuf.q1 r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.s0.f0(java.lang.Object, androidx.glance.appwidget.protobuf.q1):void");
    }

    private boolean g(T t11, T t12, int i11) {
        int iE0 = e0(i11);
        long jL = L(iE0);
        switch (d0(iE0)) {
            case 0:
                if (!c(t11, t12, i11) || Double.doubleToLongBits(n1.u(t11, jL)) != Double.doubleToLongBits(n1.u(t12, jL))) {
                }
                break;
            case 1:
                if (!c(t11, t12, i11) || Float.floatToIntBits(n1.v(t11, jL)) != Float.floatToIntBits(n1.v(t12, jL))) {
                }
                break;
            case 2:
                if (!c(t11, t12, i11) || n1.x(t11, jL) != n1.x(t12, jL)) {
                }
                break;
            case 3:
                if (!c(t11, t12, i11) || n1.x(t11, jL) != n1.x(t12, jL)) {
                }
                break;
            case 4:
                if (!c(t11, t12, i11) || n1.w(t11, jL) != n1.w(t12, jL)) {
                }
                break;
            case 5:
                if (!c(t11, t12, i11) || n1.x(t11, jL) != n1.x(t12, jL)) {
                }
                break;
            case 6:
                if (!c(t11, t12, i11) || n1.w(t11, jL) != n1.w(t12, jL)) {
                }
                break;
            case 7:
                if (!c(t11, t12, i11) || n1.p(t11, jL) != n1.p(t12, jL)) {
                }
                break;
            case 8:
                if (!c(t11, t12, i11) || !g1.I(n1.z(t11, jL), n1.z(t12, jL))) {
                }
                break;
            case 9:
                if (!c(t11, t12, i11) || !g1.I(n1.z(t11, jL), n1.z(t12, jL))) {
                }
                break;
            case 10:
                if (!c(t11, t12, i11) || !g1.I(n1.z(t11, jL), n1.z(t12, jL))) {
                }
                break;
            case 11:
                if (!c(t11, t12, i11) || n1.w(t11, jL) != n1.w(t12, jL)) {
                }
                break;
            case 12:
                if (!c(t11, t12, i11) || n1.w(t11, jL) != n1.w(t12, jL)) {
                }
                break;
            case 13:
                if (!c(t11, t12, i11) || n1.w(t11, jL) != n1.w(t12, jL)) {
                }
                break;
            case 14:
                if (!c(t11, t12, i11) || n1.x(t11, jL) != n1.x(t12, jL)) {
                }
                break;
            case 15:
                if (!c(t11, t12, i11) || n1.w(t11, jL) != n1.w(t12, jL)) {
                }
                break;
            case 16:
                if (!c(t11, t12, i11) || n1.x(t11, jL) != n1.x(t12, jL)) {
                }
                break;
            case 17:
                if (!c(t11, t12, i11) || !g1.I(n1.z(t11, jL), n1.z(t12, jL))) {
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
                if (!w(t11, t12, i11) || !g1.I(n1.z(t11, jL), n1.z(t12, jL))) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g0(T r11, androidx.glance.appwidget.protobuf.q1 r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.s0.g0(java.lang.Object, androidx.glance.appwidget.protobuf.q1):void");
    }

    private <UT, UB> UB h(Object obj, int i11, UB ub2, k1<UT, UB> k1Var, Object obj2) {
        y.c cVarK;
        int iK = K(i11);
        Object objZ = n1.z(obj, L(e0(i11)));
        return (objZ == null || (cVarK = k(i11)) == null) ? ub2 : (UB) i(i11, iK, this.f7517q.forMutableMapData(objZ), cVarK, ub2, k1Var, obj2);
    }

    private <K, V> void h0(q1 q1Var, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            this.f7517q.forMapMetadata(l(i12));
            q1Var.e(i11, null, this.f7517q.forMapData(obj));
        }
    }

    private <K, V, UT, UB> UB i(int i11, int i12, Map<K, V> map, y.c cVar, UB ub2, k1<UT, UB> k1Var, Object obj) {
        this.f7517q.forMapMetadata(l(i11));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!cVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = k1Var.f(obj);
                }
                g.h hVarL = g.l(i0.b(null, next.getKey(), next.getValue()));
                try {
                    i0.d(hVarL.b(), null, next.getKey(), next.getValue());
                    k1Var.d(ub2, i12, hVarL.a());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return ub2;
    }

    private void i0(int i11, Object obj, q1 q1Var) throws IOException {
        if (obj instanceof String) {
            q1Var.writeString(i11, (String) obj);
        } else {
            q1Var.c(i11, (g) obj);
        }
    }

    private static <T> float j(T t11, long j11) {
        return n1.v(t11, j11);
    }

    private <UT, UB> void j0(k1<UT, UB> k1Var, T t11, q1 q1Var) throws IOException {
        k1Var.t(k1Var.g(t11), q1Var);
    }

    private y.c k(int i11) {
        return (y.c) this.f7502b[((i11 / 3) * 2) + 1];
    }

    private Object l(int i11) {
        return this.f7502b[(i11 / 3) * 2];
    }

    private e1 m(int i11) {
        int i12 = (i11 / 3) * 2;
        e1 e1Var = (e1) this.f7502b[i12];
        if (e1Var != null) {
            return e1Var;
        }
        e1<T> e1VarC = a1.a().c((Class) this.f7502b[i12 + 1]);
        this.f7502b[i12] = e1VarC;
        return e1VarC;
    }

    private <UT, UB> int n(k1<UT, UB> k1Var, T t11) {
        return k1Var.h(k1Var.g(t11));
    }

    private static <T> int o(T t11, long j11) {
        return n1.w(t11, j11);
    }

    private static boolean p(int i11) {
        return (i11 & 536870912) != 0;
    }

    private boolean q(T t11, int i11) {
        boolean zEquals;
        int iS = S(i11);
        long j11 = 1048575 & iS;
        if (j11 != 1048575) {
            return (n1.w(t11, j11) & (1 << (iS >>> 20))) != 0;
        }
        int iE0 = e0(i11);
        long jL = L(iE0);
        switch (d0(iE0)) {
            case 0:
                return Double.doubleToRawLongBits(n1.u(t11, jL)) != 0;
            case 1:
                return Float.floatToRawIntBits(n1.v(t11, jL)) != 0;
            case 2:
                return n1.x(t11, jL) != 0;
            case 3:
                return n1.x(t11, jL) != 0;
            case 4:
                return n1.w(t11, jL) != 0;
            case 5:
                return n1.x(t11, jL) != 0;
            case 6:
                return n1.w(t11, jL) != 0;
            case 7:
                return n1.p(t11, jL);
            case 8:
                Object objZ = n1.z(t11, jL);
                if (objZ instanceof String) {
                    zEquals = ((String) objZ).isEmpty();
                } else {
                    if (!(objZ instanceof g)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = g.f7368b.equals(objZ);
                }
                break;
            case 9:
                return n1.z(t11, jL) != null;
            case 10:
                zEquals = g.f7368b.equals(n1.z(t11, jL));
                break;
            case 11:
                return n1.w(t11, jL) != 0;
            case 12:
                return n1.w(t11, jL) != 0;
            case 13:
                return n1.w(t11, jL) != 0;
            case 14:
                return n1.x(t11, jL) != 0;
            case 15:
                return n1.w(t11, jL) != 0;
            case 16:
                return n1.x(t11, jL) != 0;
            case 17:
                return n1.z(t11, jL) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean r(T t11, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? q(t11, i11) : (i13 & i14) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean s(Object obj, int i11, e1 e1Var) {
        return e1Var.isInitialized(n1.z(obj, L(i11)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean t(Object obj, int i11, int i12) {
        List list = (List) n1.z(obj, L(i11));
        if (list.isEmpty()) {
            return true;
        }
        e1 e1VarM = m(i12);
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (!e1VarM.isInitialized(list.get(i13))) {
                return false;
            }
        }
        return true;
    }

    private boolean u(T t11, int i11, int i12) {
        if (this.f7517q.forMapData(n1.z(t11, L(i11))).isEmpty()) {
            return true;
        }
        this.f7517q.forMapMetadata(l(i12));
        throw null;
    }

    private static boolean v(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof w) {
            return ((w) obj).z();
        }
        return true;
    }

    private boolean w(T t11, T t12, int i11) {
        long jS = S(i11) & 1048575;
        return n1.w(t11, jS) == n1.w(t12, jS);
    }

    private boolean x(T t11, int i11, int i12) {
        return n1.w(t11, (long) (S(i12) & 1048575)) == i11;
    }

    private static boolean y(int i11) {
        return (i11 & 268435456) != 0;
    }

    private static <T> long z(T t11, long j11) {
        return n1.x(t11, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void a(T t11, q1 q1Var) throws IOException {
        if (q1Var.fieldOrder() == q1.a.DESCENDING) {
            g0(t11, q1Var);
        } else {
            f0(t11, q1Var);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void b(T t11, d1 d1Var, n nVar) throws IOException {
        nVar.getClass();
        e(t11);
        A(this.f7515o, this.f7516p, t11, d1Var, nVar);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public boolean equals(T t11, T t12) {
        int length = this.f7501a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            if (!g(t11, t12, i11)) {
                return false;
            }
        }
        if (!this.f7515o.g(t11).equals(this.f7515o.g(t12))) {
            return false;
        }
        if (this.f7506f) {
            return this.f7516p.c(t11).equals(this.f7516p.c(t12));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.glance.appwidget.protobuf.e1
    public int getSerializedSize(T t11) {
        int i11;
        int i12;
        int iQ;
        int iX;
        int i13;
        int iU;
        int iW;
        s0<T> s0Var = this;
        T t12 = t11;
        Unsafe unsafe = f7500s;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1048575;
        while (i15 < s0Var.f7501a.length) {
            int iE0 = s0Var.e0(i15);
            int iD0 = d0(iE0);
            int iK = s0Var.K(i15);
            int i19 = s0Var.f7501a[i15 + 2];
            int i21 = i19 & i14;
            if (iD0 <= 17) {
                if (i21 != i18) {
                    i16 = i21 == i14 ? 0 : unsafe.getInt(t12, i21);
                    i18 = i21;
                }
                i11 = 1 << (i19 >>> 20);
            } else {
                i11 = 0;
            }
            int i22 = i17;
            long jL = L(iE0);
            if (iD0 < t.DOUBLE_LIST_PACKED.a() || iD0 > t.SINT64_LIST_PACKED.a()) {
                i21 = 0;
            }
            switch (iD0) {
                case 0:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        i12 = CodedOutputStream.i(iK, 0.0d);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case 1:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iQ = CodedOutputStream.q(iK, 0.0f);
                        i17 = i22 + iQ;
                        s0Var = this;
                        t12 = t11;
                    }
                    s0Var = this;
                    t12 = t11;
                    i17 = i22;
                    break;
                case 2:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.x(iK, unsafe.getLong(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 3:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.X(iK, unsafe.getLong(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 4:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.v(iK, unsafe.getInt(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 5:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iQ = CodedOutputStream.o(iK, 0L);
                        i17 = i22 + iQ;
                        s0Var = this;
                        t12 = t11;
                    }
                    s0Var = this;
                    t12 = t11;
                    i17 = i22;
                    break;
                case 6:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iQ = CodedOutputStream.m(iK, 0);
                        i17 = i22 + iQ;
                        s0Var = this;
                        t12 = t11;
                    }
                    s0Var = this;
                    t12 = t11;
                    i17 = i22;
                    break;
                case 7:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iQ = CodedOutputStream.d(iK, true);
                        i17 = i22 + iQ;
                        s0Var = this;
                        t12 = t11;
                    }
                    s0Var = this;
                    t12 = t11;
                    i17 = i22;
                    break;
                case 8:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        Object object = unsafe.getObject(t12, jL);
                        iX = object instanceof g ? CodedOutputStream.g(iK, (g) object) : CodedOutputStream.S(iK, (String) object);
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 9:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        i12 = g1.o(iK, unsafe.getObject(t12, jL), s0Var.m(i15));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case 10:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.g(iK, (g) unsafe.getObject(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 11:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.V(iK, unsafe.getInt(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 12:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.k(iK, unsafe.getInt(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 13:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iQ = CodedOutputStream.K(iK, 0);
                        i17 = i22 + iQ;
                        s0Var = this;
                        t12 = t11;
                    }
                    s0Var = this;
                    t12 = t11;
                    i17 = i22;
                    break;
                case 14:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iQ = CodedOutputStream.M(iK, 0L);
                        i17 = i22 + iQ;
                        s0Var = this;
                        t12 = t11;
                    }
                    s0Var = this;
                    t12 = t11;
                    i17 = i22;
                    break;
                case 15:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.O(iK, unsafe.getInt(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 16:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        iX = CodedOutputStream.Q(iK, unsafe.getLong(t12, jL));
                        i17 = i22 + iX;
                        s0Var = this;
                    }
                    s0Var = this;
                    i17 = i22;
                    break;
                case 17:
                    if (s0Var.r(t12, i15, i18, i16, i11)) {
                        i12 = CodedOutputStream.s(iK, (p0) unsafe.getObject(t12, jL), s0Var.m(i15));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case 18:
                    i12 = g1.h(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 19:
                    i12 = g1.f(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 20:
                    i12 = g1.m(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 21:
                    i12 = g1.x(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 22:
                    i12 = g1.k(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 23:
                    i12 = g1.h(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 24:
                    i12 = g1.f(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 25:
                    i12 = g1.a(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 26:
                    i12 = g1.u(iK, (List) unsafe.getObject(t12, jL));
                    i17 = i22 + i12;
                    break;
                case 27:
                    i12 = g1.p(iK, (List) unsafe.getObject(t12, jL), s0Var.m(i15));
                    i17 = i22 + i12;
                    break;
                case 28:
                    i12 = g1.c(iK, (List) unsafe.getObject(t12, jL));
                    i17 = i22 + i12;
                    break;
                case 29:
                    i12 = g1.v(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 30:
                    i12 = g1.d(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 31:
                    i12 = g1.f(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 32:
                    i12 = g1.h(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 33:
                    i12 = g1.q(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 34:
                    i12 = g1.s(iK, (List) unsafe.getObject(t12, jL), false);
                    i17 = i22 + i12;
                    break;
                case 35:
                    i13 = g1.i((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 36:
                    i13 = g1.g((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 37:
                    i13 = g1.n((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 38:
                    i13 = g1.y((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 39:
                    i13 = g1.l((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 40:
                    i13 = g1.i((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 41:
                    i13 = g1.g((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    i13 = g1.b((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                    i13 = g1.w((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 44:
                    i13 = g1.e((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 45:
                    i13 = g1.g((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 46:
                    i13 = g1.i((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    i13 = g1.r((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    i13 = g1.t((List) unsafe.getObject(t12, jL));
                    if (i13 > 0) {
                        if (s0Var.f7509i) {
                            unsafe.putInt(t12, i21, i13);
                        }
                        iU = CodedOutputStream.U(iK);
                        iW = CodedOutputStream.W(i13);
                        i17 = i22 + iU + iW + i13;
                    }
                    i17 = i22;
                    break;
                case 49:
                    i12 = g1.j(iK, (List) unsafe.getObject(t12, jL), s0Var.m(i15));
                    i17 = i22 + i12;
                    break;
                case 50:
                    i12 = s0Var.f7517q.getSerializedSize(iK, unsafe.getObject(t12, jL), s0Var.l(i15));
                    i17 = i22 + i12;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.i(iK, 0.0d);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.q(iK, 0.0f);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.x(iK, Q(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.X(iK, Q(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.v(iK, P(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.o(iK, 0L);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.m(iK, 0);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.d(iK, true);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (s0Var.x(t12, iK, i15)) {
                        Object object2 = unsafe.getObject(t12, jL);
                        i12 = object2 instanceof g ? CodedOutputStream.g(iK, (g) object2) : CodedOutputStream.S(iK, (String) object2);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = g1.o(iK, unsafe.getObject(t12, jL), s0Var.m(i15));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.g(iK, (g) unsafe.getObject(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.V(iK, P(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.k(iK, P(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case 64:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.K(iK, 0);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.M(iK, 0L);
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.O(iK, P(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.Q(iK, Q(t12, jL));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                case 68:
                    if (s0Var.x(t12, iK, i15)) {
                        i12 = CodedOutputStream.s(iK, (p0) unsafe.getObject(t12, jL), s0Var.m(i15));
                        i17 = i22 + i12;
                    }
                    i17 = i22;
                    break;
                default:
                    i17 = i22;
                    break;
            }
            i15 += 3;
            i14 = 1048575;
        }
        int iN = i17 + s0Var.n(s0Var.f7515o, t12);
        return s0Var.f7506f ? iN + s0Var.f7516p.c(t12).l() : iN;
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public int hashCode(T t11) {
        int i11;
        int iF;
        int length = this.f7501a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iE0 = e0(i13);
            int iK = K(i13);
            long jL = L(iE0);
            int iHashCode = 37;
            switch (d0(iE0)) {
                case 0:
                    i11 = i12 * 53;
                    iF = y.f(Double.doubleToLongBits(n1.u(t11, jL)));
                    i12 = i11 + iF;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iF = Float.floatToIntBits(n1.v(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iF = y.f(n1.x(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iF = y.f(n1.x(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iF = n1.w(t11, jL);
                    i12 = i11 + iF;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iF = y.f(n1.x(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iF = n1.w(t11, jL);
                    i12 = i11 + iF;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iF = y.c(n1.p(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iF = ((String) n1.z(t11, jL)).hashCode();
                    i12 = i11 + iF;
                    break;
                case 9:
                    Object objZ = n1.z(t11, jL);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iF = n1.z(t11, jL).hashCode();
                    i12 = i11 + iF;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iF = n1.w(t11, jL);
                    i12 = i11 + iF;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iF = n1.w(t11, jL);
                    i12 = i11 + iF;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iF = n1.w(t11, jL);
                    i12 = i11 + iF;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iF = y.f(n1.x(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iF = n1.w(t11, jL);
                    i12 = i11 + iF;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iF = y.f(n1.x(t11, jL));
                    i12 = i11 + iF;
                    break;
                case 17:
                    Object objZ2 = n1.z(t11, jL);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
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
                    iF = n1.z(t11, jL).hashCode();
                    i12 = i11 + iF;
                    break;
                case 50:
                    i11 = i12 * 53;
                    iF = n1.z(t11, jL).hashCode();
                    i12 = i11 + iF;
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.f(Double.doubleToLongBits(N(t11, jL)));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = Float.floatToIntBits(O(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.f(Q(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.f(Q(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = P(t11, jL);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.f(Q(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = P(t11, jL);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.c(M(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = ((String) n1.z(t11, jL)).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = n1.z(t11, jL).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = n1.z(t11, jL).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = P(t11, jL);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = P(t11, jL);
                        i12 = i11 + iF;
                    }
                    break;
                case 64:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = P(t11, jL);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.f(Q(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = P(t11, jL);
                        i12 = i11 + iF;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = y.f(Q(t11, jL));
                        i12 = i11 + iF;
                    }
                    break;
                case 68:
                    if (x(t11, iK, i13)) {
                        i11 = i12 * 53;
                        iF = n1.z(t11, jL).hashCode();
                        i12 = i11 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + this.f7515o.g(t11).hashCode();
        return this.f7506f ? (iHashCode2 * 53) + this.f7516p.c(t11).hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // androidx.glance.appwidget.protobuf.e1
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
            int r5 = r14.f7511k
            r6 = 1
            if (r2 >= r5) goto L9b
            int[] r5 = r14.f7510j
            r9 = r5[r2]
            int r5 = r14.K(r9)
            int r13 = r14.e0(r9)
            int[] r7 = r14.f7501a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = androidx.glance.appwidget.protobuf.s0.f7500s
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
            boolean r3 = y(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r15 = r7.r(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L43
            return r1
        L43:
            int r15 = d0(r13)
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
            boolean r15 = r14.u(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L6b:
            boolean r15 = r14.x(r8, r5, r9)
            if (r15 == 0) goto L94
            androidx.glance.appwidget.protobuf.e1 r15 = r14.m(r9)
            boolean r15 = s(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L7c:
            boolean r15 = r14.t(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L83:
            boolean r15 = r7.r(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L94
            androidx.glance.appwidget.protobuf.e1 r15 = r14.m(r9)
            boolean r15 = s(r8, r13, r15)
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
            boolean r15 = r7.f7506f
            if (r15 == 0) goto Lae
            androidx.glance.appwidget.protobuf.o<?> r15 = r7.f7516p
            androidx.glance.appwidget.protobuf.s r15 = r15.c(r8)
            boolean r15 = r15.o()
            if (r15 != 0) goto Lae
            return r1
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.s0.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // androidx.glance.appwidget.protobuf.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void makeImmutable(T r8) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.s0.makeImmutable(java.lang.Object):void");
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void mergeFrom(T t11, T t12) {
        e(t11);
        t12.getClass();
        for (int i11 = 0; i11 < this.f7501a.length; i11 += 3) {
            E(t11, t12, i11);
        }
        g1.G(this.f7515o, t11, t12);
        if (this.f7506f) {
            g1.E(this.f7516p, t11, t12);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public T newInstance() {
        return (T) this.f7513m.newInstance(this.f7505e);
    }
}
