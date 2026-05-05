package cx;

import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Function.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.protobuf.y<n, b> implements v0 {
    public static final int ARGS_FIELD_NUMBER = 2;
    private static final n DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile e1<n> PARSER;
    private o0<String, x> options_ = o0.e();
    private String name_ = "";
    private b0.i<x> args_ = com.google.protobuf.y.z();

    /* JADX INFO: compiled from: Function.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22857a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22857a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22857a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22857a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22857a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22857a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22857a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22857a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Function.java */
    public static final class b extends y.a<n, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(x xVar) {
            s();
            ((n) this.f20557b).d0(xVar);
            return this;
        }

        public b C(String str, x xVar) {
            str.getClass();
            xVar.getClass();
            s();
            ((n) this.f20557b).h0().put(str, xVar);
            return this;
        }

        public b D(String str) {
            s();
            ((n) this.f20557b).l0(str);
            return this;
        }

        private b() {
            super(n.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Function.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, x> f22858a = n0.d(z1.b.STRING, "", z1.b.MESSAGE, x.q0());
    }

    static {
        n nVar = new n();
        DEFAULT_INSTANCE = nVar;
        com.google.protobuf.y.U(n.class, nVar);
    }

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(x xVar) {
        xVar.getClass();
        e0();
        this.args_.add(xVar);
    }

    private void e0() {
        b0.i<x> iVar = this.args_;
        if (iVar.isModifiable()) {
            return;
        }
        this.args_ = com.google.protobuf.y.K(iVar);
    }

    public static n g0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, x> h0() {
        return j0();
    }

    private o0<String, x> j0() {
        if (!this.options_.m()) {
            this.options_ = this.options_.p();
        }
        return this.options_;
    }

    public static b k0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(String str) {
        str.getClass();
        this.name_ = str;
    }

    public List<x> f0() {
        return this.args_;
    }

    public String i0() {
        return this.name_;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22857a[fVar.ordinal()]) {
            case 1:
                return new n();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0001\u0000\u0001Ȉ\u0002\u001b\u00032", new Object[]{"name_", "args_", x.class, "options_", c.f22858a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<n> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (n.class) {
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
