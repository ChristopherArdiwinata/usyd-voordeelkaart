package cx;

import com.google.protobuf.e1;
import com.google.protobuf.s1;
import com.google.protobuf.v0;
import com.google.protobuf.y;

/* JADX INFO: compiled from: Precondition.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends com.google.protobuf.y<s, b> implements v0 {
    private static final s DEFAULT_INSTANCE;
    public static final int EXISTS_FIELD_NUMBER = 1;
    private static volatile e1<s> PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 2;
    private int conditionTypeCase_ = 0;
    private Object conditionType_;

    /* JADX INFO: compiled from: Precondition.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22866a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22866a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22866a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22866a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22866a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22866a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22866a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22866a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Precondition.java */
    public static final class b extends y.a<s, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(boolean z11) {
            s();
            ((s) this.f20557b).h0(z11);
            return this;
        }

        public b C(s1 s1Var) {
            s();
            ((s) this.f20557b).i0(s1Var);
            return this;
        }

        private b() {
            super(s.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Precondition.java */
    public enum c {
        EXISTS(1),
        UPDATE_TIME(2),
        CONDITIONTYPE_NOT_SET(0);

        private final int value;

        c(int i11) {
            this.value = i11;
        }

        public static c b(int i11) {
            if (i11 == 0) {
                return CONDITIONTYPE_NOT_SET;
            }
            if (i11 == 1) {
                return EXISTS;
            }
            if (i11 != 2) {
                return null;
            }
            return UPDATE_TIME;
        }
    }

    static {
        s sVar = new s();
        DEFAULT_INSTANCE = sVar;
        com.google.protobuf.y.U(s.class, sVar);
    }

    private s() {
    }

    public static s d0() {
        return DEFAULT_INSTANCE;
    }

    public static b g0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(boolean z11) {
        this.conditionTypeCase_ = 1;
        this.conditionType_ = Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(s1 s1Var) {
        s1Var.getClass();
        this.conditionType_ = s1Var;
        this.conditionTypeCase_ = 2;
    }

    public c c0() {
        return c.b(this.conditionTypeCase_);
    }

    public boolean e0() {
        if (this.conditionTypeCase_ == 1) {
            return ((Boolean) this.conditionType_).booleanValue();
        }
        return false;
    }

    public s1 f0() {
        return this.conditionTypeCase_ == 2 ? (s1) this.conditionType_ : s1.c0();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22866a[fVar.ordinal()]) {
            case 1:
                return new s();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000", new Object[]{"conditionType_", "conditionTypeCase_", s1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<s> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (s.class) {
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
