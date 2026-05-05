package tv;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import cx.f;

/* JADX INFO: compiled from: MaybeDocument.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends y<a, b> implements v0 {
    private static final a DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 2;
    public static final int HAS_COMMITTED_MUTATIONS_FIELD_NUMBER = 4;
    public static final int NO_DOCUMENT_FIELD_NUMBER = 1;
    private static volatile e1<a> PARSER = null;
    public static final int UNKNOWN_DOCUMENT_FIELD_NUMBER = 3;
    private int documentTypeCase_ = 0;
    private Object documentType_;
    private boolean hasCommittedMutations_;

    /* JADX INFO: renamed from: tv.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaybeDocument.java */
    static /* synthetic */ class C1117a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74205a;

        static {
            int[] iArr = new int[y.f.values().length];
            f74205a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74205a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74205a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74205a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74205a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74205a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74205a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MaybeDocument.java */
    public static final class b extends y.a<a, b> implements v0 {
        /* synthetic */ b(C1117a c1117a) {
            this();
        }

        public b B(f fVar) {
            s();
            ((a) this.f20557b).l0(fVar);
            return this;
        }

        public b C(boolean z11) {
            s();
            ((a) this.f20557b).m0(z11);
            return this;
        }

        public b D(tv.b bVar) {
            s();
            ((a) this.f20557b).n0(bVar);
            return this;
        }

        public b E(d dVar) {
            s();
            ((a) this.f20557b).o0(dVar);
            return this;
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MaybeDocument.java */
    public enum c {
        NO_DOCUMENT(1),
        DOCUMENT(2),
        UNKNOWN_DOCUMENT(3),
        DOCUMENTTYPE_NOT_SET(0);

        private final int value;

        c(int i11) {
            this.value = i11;
        }

        public static c b(int i11) {
            if (i11 == 0) {
                return DOCUMENTTYPE_NOT_SET;
            }
            if (i11 == 1) {
                return NO_DOCUMENT;
            }
            if (i11 == 2) {
                return DOCUMENT;
            }
            if (i11 != 3) {
                return null;
            }
            return UNKNOWN_DOCUMENT;
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        y.U(a.class, aVar);
    }

    private a() {
    }

    public static b j0() {
        return DEFAULT_INSTANCE.t();
    }

    public static a k0(byte[] bArr) throws InvalidProtocolBufferException {
        return (a) y.Q(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(f fVar) {
        fVar.getClass();
        this.documentType_ = fVar;
        this.documentTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(boolean z11) {
        this.hasCommittedMutations_ = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(tv.b bVar) {
        bVar.getClass();
        this.documentType_ = bVar;
        this.documentTypeCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(d dVar) {
        dVar.getClass();
        this.documentType_ = dVar;
        this.documentTypeCase_ = 3;
    }

    public f e0() {
        return this.documentTypeCase_ == 2 ? (f) this.documentType_ : f.d0();
    }

    public c f0() {
        return c.b(this.documentTypeCase_);
    }

    public boolean g0() {
        return this.hasCommittedMutations_;
    }

    public tv.b h0() {
        return this.documentTypeCase_ == 1 ? (tv.b) this.documentType_ : tv.b.c0();
    }

    public d i0() {
        return this.documentTypeCase_ == 3 ? (d) this.documentType_ : d.c0();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        C1117a c1117a = null;
        switch (C1117a.f74205a[fVar.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new b(c1117a);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004\u0007", new Object[]{"documentType_", "documentTypeCase_", tv.b.class, f.class, d.class, "hasCommittedMutations_"});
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
