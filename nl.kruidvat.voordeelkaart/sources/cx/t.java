package cx;

import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;

/* JADX INFO: compiled from: StructuredPipeline.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.protobuf.y<t, b> implements v0 {
    private static final t DEFAULT_INSTANCE;
    public static final int OPTIONS_FIELD_NUMBER = 2;
    private static volatile e1<t> PARSER = null;
    public static final int PIPELINE_FIELD_NUMBER = 1;
    private int bitField0_;
    private o0<String, x> options_ = o0.e();
    private r pipeline_;

    /* JADX INFO: compiled from: StructuredPipeline.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22867a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22867a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22867a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22867a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22867a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22867a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22867a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22867a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: StructuredPipeline.java */
    public static final class b extends y.a<t, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(r rVar) {
            s();
            ((t) this.f20557b).e0(rVar);
            return this;
        }

        private b() {
            super(t.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: StructuredPipeline.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, x> f22868a = n0.d(z1.b.STRING, "", z1.b.MESSAGE, x.q0());
    }

    static {
        t tVar = new t();
        DEFAULT_INSTANCE = tVar;
        com.google.protobuf.y.U(t.class, tVar);
    }

    private t() {
    }

    public static t Z() {
        return DEFAULT_INSTANCE;
    }

    public static b d0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(r rVar) {
        rVar.getClass();
        this.pipeline_ = rVar;
        this.bitField0_ |= 1;
    }

    public r c0() {
        r rVar = this.pipeline_;
        return rVar == null ? r.d0() : rVar;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22867a[fVar.ordinal()]) {
            case 1:
                return new t();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဉ\u0000\u00022", new Object[]{"bitField0_", "pipeline_", "options_", c.f22868a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<t> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (t.class) {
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
