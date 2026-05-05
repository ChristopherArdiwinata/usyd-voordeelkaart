package cx;

import com.google.protobuf.e1;
import com.google.protobuf.v0;
import com.google.protobuf.y;

/* JADX INFO: compiled from: ListenResponse.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.protobuf.y<p, b> implements v0 {
    private static final p DEFAULT_INSTANCE;
    public static final int DOCUMENT_CHANGE_FIELD_NUMBER = 3;
    public static final int DOCUMENT_DELETE_FIELD_NUMBER = 4;
    public static final int DOCUMENT_REMOVE_FIELD_NUMBER = 6;
    public static final int FILTER_FIELD_NUMBER = 5;
    private static volatile e1<p> PARSER = null;
    public static final int TARGET_CHANGE_FIELD_NUMBER = 2;
    private int responseTypeCase_ = 0;
    private Object responseType_;

    /* JADX INFO: compiled from: ListenResponse.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22861a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22861a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22861a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22861a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22861a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22861a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22861a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22861a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ListenResponse.java */
    public static final class b extends y.a<p, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            super(p.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: ListenResponse.java */
    public enum c {
        TARGET_CHANGE(2),
        DOCUMENT_CHANGE(3),
        DOCUMENT_DELETE(4),
        DOCUMENT_REMOVE(6),
        FILTER(5),
        RESPONSETYPE_NOT_SET(0);

        private final int value;

        c(int i11) {
            this.value = i11;
        }

        public static c b(int i11) {
            if (i11 == 0) {
                return RESPONSETYPE_NOT_SET;
            }
            if (i11 == 2) {
                return TARGET_CHANGE;
            }
            if (i11 == 3) {
                return DOCUMENT_CHANGE;
            }
            if (i11 == 4) {
                return DOCUMENT_DELETE;
            }
            if (i11 == 5) {
                return FILTER;
            }
            if (i11 != 6) {
                return null;
            }
            return DOCUMENT_REMOVE;
        }
    }

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        com.google.protobuf.y.U(p.class, pVar);
    }

    private p() {
    }

    public static p Y() {
        return DEFAULT_INSTANCE;
    }

    public g Z() {
        return this.responseTypeCase_ == 3 ? (g) this.responseType_ : g.Y();
    }

    public h c0() {
        return this.responseTypeCase_ == 4 ? (h) this.responseType_ : h.Y();
    }

    public j d0() {
        return this.responseTypeCase_ == 6 ? (j) this.responseType_ : j.Y();
    }

    public l e0() {
        return this.responseTypeCase_ == 5 ? (l) this.responseType_ : l.Z();
    }

    public c f0() {
        return c.b(this.responseTypeCase_);
    }

    public w g0() {
        return this.responseTypeCase_ == 2 ? (w) this.responseType_ : w.Z();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22861a[fVar.ordinal()]) {
            case 1:
                return new p();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"responseType_", "responseTypeCase_", w.class, g.class, h.class, l.class, j.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<p> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (p.class) {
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
