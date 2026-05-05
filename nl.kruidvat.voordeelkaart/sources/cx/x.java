package cx;

import com.google.protobuf.d1;
import com.google.protobuf.e1;
import com.google.protobuf.s1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import cx.a;
import cx.n;
import cx.q;
import cy.a;

/* JADX INFO: compiled from: Value.java */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.protobuf.y<x, b> implements v0 {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final x DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int FIELD_REFERENCE_VALUE_FIELD_NUMBER = 19;
    public static final int FUNCTION_VALUE_FIELD_NUMBER = 20;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile e1<x> PARSER = null;
    public static final int PIPELINE_VALUE_FIELD_NUMBER = 21;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    /* JADX INFO: compiled from: Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22872a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22872a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22872a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22872a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22872a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22872a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22872a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22872a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Value.java */
    public static final class b extends y.a<x, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(a.b bVar) {
            s();
            ((x) this.f20557b).J0(bVar.build());
            return this;
        }

        public b C(cx.a aVar) {
            s();
            ((x) this.f20557b).J0(aVar);
            return this;
        }

        public b D(boolean z11) {
            s();
            ((x) this.f20557b).K0(z11);
            return this;
        }

        public b E(com.google.protobuf.i iVar) {
            s();
            ((x) this.f20557b).L0(iVar);
            return this;
        }

        public b F(double d11) {
            s();
            ((x) this.f20557b).M0(d11);
            return this;
        }

        public b G(String str) {
            s();
            ((x) this.f20557b).N0(str);
            return this;
        }

        public b H(n.b bVar) {
            s();
            ((x) this.f20557b).O0(bVar.build());
            return this;
        }

        public b J(a.b bVar) {
            s();
            ((x) this.f20557b).P0(bVar.build());
            return this;
        }

        public b K(long j11) {
            s();
            ((x) this.f20557b).Q0(j11);
            return this;
        }

        public b L(q.b bVar) {
            s();
            ((x) this.f20557b).R0(bVar.build());
            return this;
        }

        public b M(q qVar) {
            s();
            ((x) this.f20557b).R0(qVar);
            return this;
        }

        public b N(d1 d1Var) {
            s();
            ((x) this.f20557b).S0(d1Var);
            return this;
        }

        public b O(String str) {
            s();
            ((x) this.f20557b).T0(str);
            return this;
        }

        public b P(String str) {
            s();
            ((x) this.f20557b).U0(str);
            return this;
        }

        public b Q(s1.b bVar) {
            s();
            ((x) this.f20557b).V0(bVar.build());
            return this;
        }

        public b R(s1 s1Var) {
            s();
            ((x) this.f20557b).V0(s1Var);
            return this;
        }

        private b() {
            super(x.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Value.java */
    public enum c {
        NULL_VALUE(11),
        BOOLEAN_VALUE(1),
        INTEGER_VALUE(2),
        DOUBLE_VALUE(3),
        TIMESTAMP_VALUE(10),
        STRING_VALUE(17),
        BYTES_VALUE(18),
        REFERENCE_VALUE(5),
        GEO_POINT_VALUE(8),
        ARRAY_VALUE(9),
        MAP_VALUE(6),
        FIELD_REFERENCE_VALUE(19),
        FUNCTION_VALUE(20),
        PIPELINE_VALUE(21),
        VALUETYPE_NOT_SET(0);

        private final int value;

        c(int i11) {
            this.value = i11;
        }

        public static c b(int i11) {
            if (i11 == 0) {
                return VALUETYPE_NOT_SET;
            }
            if (i11 == 1) {
                return BOOLEAN_VALUE;
            }
            if (i11 == 2) {
                return INTEGER_VALUE;
            }
            if (i11 == 3) {
                return DOUBLE_VALUE;
            }
            if (i11 == 5) {
                return REFERENCE_VALUE;
            }
            if (i11 == 6) {
                return MAP_VALUE;
            }
            switch (i11) {
                case 8:
                    return GEO_POINT_VALUE;
                case 9:
                    return ARRAY_VALUE;
                case 10:
                    return TIMESTAMP_VALUE;
                case 11:
                    return NULL_VALUE;
                default:
                    switch (i11) {
                        case 17:
                            return STRING_VALUE;
                        case 18:
                            return BYTES_VALUE;
                        case 19:
                            return FIELD_REFERENCE_VALUE;
                        case 20:
                            return FUNCTION_VALUE;
                        case 21:
                            return PIPELINE_VALUE;
                        default:
                            return null;
                    }
            }
        }
    }

    static {
        x xVar = new x();
        DEFAULT_INSTANCE = xVar;
        com.google.protobuf.y.U(x.class, xVar);
    }

    private x() {
    }

    public static b I0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(cx.a aVar) {
        aVar.getClass();
        this.valueType_ = aVar;
        this.valueTypeCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(boolean z11) {
        this.valueTypeCase_ = 1;
        this.valueType_ = Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(com.google.protobuf.i iVar) {
        iVar.getClass();
        this.valueTypeCase_ = 18;
        this.valueType_ = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(double d11) {
        this.valueTypeCase_ = 3;
        this.valueType_ = Double.valueOf(d11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0(String str) {
        str.getClass();
        this.valueTypeCase_ = 19;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0(n nVar) {
        nVar.getClass();
        this.valueType_ = nVar;
        this.valueTypeCase_ = 20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(cy.a aVar) {
        aVar.getClass();
        this.valueType_ = aVar;
        this.valueTypeCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0(long j11) {
        this.valueTypeCase_ = 2;
        this.valueType_ = Long.valueOf(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(q qVar) {
        qVar.getClass();
        this.valueType_ = qVar;
        this.valueTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(d1 d1Var) {
        this.valueType_ = Integer.valueOf(d1Var.getNumber());
        this.valueTypeCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0(String str) {
        str.getClass();
        this.valueTypeCase_ = 5;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0(String str) {
        str.getClass();
        this.valueTypeCase_ = 17;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(s1 s1Var) {
        s1Var.getClass();
        this.valueType_ = s1Var;
        this.valueTypeCase_ = 10;
    }

    public static x q0() {
        return DEFAULT_INSTANCE;
    }

    public c A0() {
        return c.b(this.valueTypeCase_);
    }

    public boolean B0() {
        return this.valueTypeCase_ == 9;
    }

    public boolean C0() {
        return this.valueTypeCase_ == 3;
    }

    public boolean D0() {
        return this.valueTypeCase_ == 2;
    }

    public boolean E0() {
        return this.valueTypeCase_ == 6;
    }

    public boolean F0() {
        return this.valueTypeCase_ == 11;
    }

    public boolean G0() {
        return this.valueTypeCase_ == 5;
    }

    public boolean H0() {
        return this.valueTypeCase_ == 17;
    }

    public cx.a n0() {
        return this.valueTypeCase_ == 9 ? (cx.a) this.valueType_ : cx.a.g0();
    }

    public boolean o0() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }

    public com.google.protobuf.i p0() {
        return this.valueTypeCase_ == 18 ? (com.google.protobuf.i) this.valueType_ : com.google.protobuf.i.f20331b;
    }

    public double r0() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    public String s0() {
        return this.valueTypeCase_ == 19 ? (String) this.valueType_ : "";
    }

    public n t0() {
        return this.valueTypeCase_ == 20 ? (n) this.valueType_ : n.g0();
    }

    public cy.a u0() {
        return this.valueTypeCase_ == 8 ? (cy.a) this.valueType_ : cy.a.c0();
    }

    public long v0() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    public q w0() {
        return this.valueTypeCase_ == 6 ? (q) this.valueType_ : q.Z();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22872a[fVar.ordinal()]) {
            case 1:
                return new x();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u000e\u0001\u0000\u0001\u0015\u000e\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000\u0013Ȼ\u0000\u0014<\u0000\u0015<\u0000", new Object[]{"valueType_", "valueTypeCase_", q.class, cy.a.class, cx.a.class, s1.class, n.class, r.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<x> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (x.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new y.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public String x0() {
        return this.valueTypeCase_ == 5 ? (String) this.valueType_ : "";
    }

    public String y0() {
        return this.valueTypeCase_ == 17 ? (String) this.valueType_ : "";
    }

    public s1 z0() {
        return this.valueTypeCase_ == 10 ? (s1) this.valueType_ : s1.c0();
    }
}
