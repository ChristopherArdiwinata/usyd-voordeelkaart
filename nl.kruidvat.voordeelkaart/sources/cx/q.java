package cx;

import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MapValue.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends com.google.protobuf.y<q, b> implements v0 {
    private static final q DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile e1<q> PARSER;
    private o0<String, x> fields_ = o0.e();

    /* JADX INFO: compiled from: MapValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22862a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22862a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22862a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22862a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22862a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22862a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22862a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22862a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MapValue.java */
    public static final class b extends y.a<q, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean B(String str) {
            str.getClass();
            return ((q) this.f20557b).d0().containsKey(str);
        }

        public b C(Map<String, x> map) {
            s();
            ((q) this.f20557b).g0().putAll(map);
            return this;
        }

        public b D(String str, x xVar) {
            str.getClass();
            xVar.getClass();
            s();
            ((q) this.f20557b).g0().put(str, xVar);
            return this;
        }

        public b E(String str) {
            str.getClass();
            s();
            ((q) this.f20557b).g0().remove(str);
            return this;
        }

        private b() {
            super(q.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MapValue.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, x> f22863a = n0.d(z1.b.STRING, "", z1.b.MESSAGE, x.q0());
    }

    static {
        q qVar = new q();
        DEFAULT_INSTANCE = qVar;
        com.google.protobuf.y.U(q.class, qVar);
    }

    private q() {
    }

    public static q Z() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, x> g0() {
        return i0();
    }

    private o0<String, x> h0() {
        return this.fields_;
    }

    private o0<String, x> i0() {
        if (!this.fields_.m()) {
            this.fields_ = this.fields_.p();
        }
        return this.fields_;
    }

    public static b j0() {
        return DEFAULT_INSTANCE.t();
    }

    public int c0() {
        return h0().size();
    }

    public Map<String, x> d0() {
        return Collections.unmodifiableMap(h0());
    }

    public x e0(String str, x xVar) {
        str.getClass();
        o0<String, x> o0VarH0 = h0();
        return o0VarH0.containsKey(str) ? o0VarH0.get(str) : xVar;
    }

    public x f0(String str) {
        str.getClass();
        o0<String, x> o0VarH0 = h0();
        if (o0VarH0.containsKey(str)) {
            return o0VarH0.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22862a[fVar.ordinal()]) {
            case 1:
                return new q();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.f22863a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<q> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (q.class) {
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
