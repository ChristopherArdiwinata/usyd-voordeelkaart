package cx;

import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.util.Map;

/* JADX INFO: compiled from: ListenRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.protobuf.y<o, b> implements v0 {
    public static final int ADD_TARGET_FIELD_NUMBER = 2;
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final o DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 4;
    private static volatile e1<o> PARSER = null;
    public static final int REMOVE_TARGET_FIELD_NUMBER = 3;
    private Object targetChange_;
    private int targetChangeCase_ = 0;
    private o0<String, String> labels_ = o0.e();
    private String database_ = "";

    /* JADX INFO: compiled from: ListenRequest.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22859a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22859a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22859a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22859a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22859a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22859a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22859a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22859a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ListenRequest.java */
    public static final class b extends y.a<o, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(Map<String, String> map) {
            s();
            ((o) this.f20557b).f0().putAll(map);
            return this;
        }

        public b C(v vVar) {
            s();
            ((o) this.f20557b).i0(vVar);
            return this;
        }

        public b D(String str) {
            s();
            ((o) this.f20557b).j0(str);
            return this;
        }

        public b E(int i11) {
            s();
            ((o) this.f20557b).k0(i11);
            return this;
        }

        private b() {
            super(o.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: ListenRequest.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, String> f22860a;

        static {
            z1.b bVar = z1.b.STRING;
            f22860a = n0.d(bVar, "", bVar, "");
        }
    }

    static {
        o oVar = new o();
        DEFAULT_INSTANCE = oVar;
        com.google.protobuf.y.U(o.class, oVar);
    }

    private o() {
    }

    public static o e0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> f0() {
        return g0();
    }

    private o0<String, String> g0() {
        if (!this.labels_.m()) {
            this.labels_ = this.labels_.p();
        }
        return this.labels_;
    }

    public static b h0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(v vVar) {
        vVar.getClass();
        this.targetChange_ = vVar;
        this.targetChangeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(String str) {
        str.getClass();
        this.database_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(int i11) {
        this.targetChangeCase_ = 3;
        this.targetChange_ = Integer.valueOf(i11);
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22859a[fVar.ordinal()]) {
            case 1:
                return new o();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002<\u0000\u00037\u0000\u00042", new Object[]{"targetChange_", "targetChangeCase_", "database_", v.class, "labels_", c.f22860a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<o> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (o.class) {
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
