package bx;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import java.util.List;

/* JADX INFO: compiled from: Index.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends y<a, b> implements v0 {
    private static final a DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile e1<a> PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private int queryScope_;
    private int state_;
    private String name_ = "";
    private b0.i<c> fields_ = y.z();

    /* JADX INFO: renamed from: bx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Index.java */
    static /* synthetic */ class C0173a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11444a;

        static {
            int[] iArr = new int[y.f.values().length];
            f11444a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11444a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11444a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11444a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11444a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11444a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11444a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Index.java */
    public static final class b extends y.a<a, b> implements v0 {
        /* synthetic */ b(C0173a c0173a) {
            this();
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Index.java */
    public static final class c extends y<c, C0174a> implements v0 {
        public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
        private static final c DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 1;
        public static final int ORDER_FIELD_NUMBER = 2;
        private static volatile e1<c> PARSER;
        private Object valueMode_;
        private int valueModeCase_ = 0;
        private String fieldPath_ = "";

        /* JADX INFO: renamed from: bx.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Index.java */
        public static final class C0174a extends y.a<c, C0174a> implements v0 {
            /* synthetic */ C0174a(C0173a c0173a) {
                this();
            }

            private C0174a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Index.java */
        public enum b implements b0.c {
            ORDER_UNSPECIFIED(0),
            ASCENDING(1),
            DESCENDING(2),
            UNRECOGNIZED(-1);

            public static final int ASCENDING_VALUE = 1;
            public static final int DESCENDING_VALUE = 2;
            public static final int ORDER_UNSPECIFIED_VALUE = 0;
            private static final b0.d<b> internalValueMap = new C0175a();
            private final int value;

            /* JADX INFO: renamed from: bx.a$c$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Index.java */
            class C0175a implements b0.d<b> {
                C0175a() {
                }

                @Override // com.google.protobuf.b0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public b findValueByNumber(int i11) {
                    return b.b(i11);
                }
            }

            b(int i11) {
                this.value = i11;
            }

            public static b b(int i11) {
                if (i11 == 0) {
                    return ORDER_UNSPECIFIED;
                }
                if (i11 == 1) {
                    return ASCENDING;
                }
                if (i11 != 2) {
                    return null;
                }
                return DESCENDING;
            }

            @Override // com.google.protobuf.b0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
        }

        /* JADX INFO: renamed from: bx.a$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Index.java */
        public enum EnumC0176c {
            ORDER(2),
            ARRAY_CONFIG(3),
            VALUEMODE_NOT_SET(0);

            private final int value;

            EnumC0176c(int i11) {
                this.value = i11;
            }

            public static EnumC0176c b(int i11) {
                if (i11 == 0) {
                    return VALUEMODE_NOT_SET;
                }
                if (i11 == 2) {
                    return ORDER;
                }
                if (i11 != 3) {
                    return null;
                }
                return ARRAY_CONFIG;
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            y.U(c.class, cVar);
        }

        private c() {
        }

        public String Y() {
            return this.fieldPath_;
        }

        public b Z() {
            if (this.valueModeCase_ != 2) {
                return b.ORDER_UNSPECIFIED;
            }
            b bVarB = b.b(((Integer) this.valueMode_).intValue());
            return bVarB == null ? b.UNRECOGNIZED : bVarB;
        }

        public EnumC0176c c0() {
            return EnumC0176c.b(this.valueModeCase_);
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            C0173a c0173a = null;
            switch (C0173a.f11444a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new C0174a(c0173a);
                case 3:
                    return y.M(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<c> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (c.class) {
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
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        y.U(a.class, aVar);
    }

    private a() {
    }

    public static a Z(byte[] bArr) throws InvalidProtocolBufferException {
        return (a) y.Q(DEFAULT_INSTANCE, bArr);
    }

    public List<c> Y() {
        return this.fields_;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        C0173a c0173a = null;
        switch (C0173a.f11444a[fVar.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new b(c0173a);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", c.class, "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<a> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (a.class) {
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
}
