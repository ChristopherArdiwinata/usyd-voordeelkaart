package cx;

import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.s1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Document.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.protobuf.y<f, b> implements v0 {
    public static final int CREATE_TIME_FIELD_NUMBER = 3;
    private static final f DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile e1<f> PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private s1 createTime_;
    private o0<String, x> fields_ = o0.e();
    private String name_ = "";
    private s1 updateTime_;

    /* JADX INFO: compiled from: Document.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22847a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22847a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22847a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22847a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22847a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22847a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22847a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22847a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Document.java */
    public static final class b extends y.a<f, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(Map<String, x> map) {
            s();
            ((f) this.f20557b).f0().putAll(map);
            return this;
        }

        public b C(String str) {
            s();
            ((f) this.f20557b).l0(str);
            return this;
        }

        public b D(s1 s1Var) {
            s();
            ((f) this.f20557b).m0(s1Var);
            return this;
        }

        private b() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Document.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, x> f22848a = n0.d(z1.b.STRING, "", z1.b.MESSAGE, x.q0());
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        com.google.protobuf.y.U(f.class, fVar);
    }

    private f() {
    }

    public static f d0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, x> f0() {
        return j0();
    }

    private o0<String, x> i0() {
        return this.fields_;
    }

    private o0<String, x> j0() {
        if (!this.fields_.m()) {
            this.fields_ = this.fields_.p();
        }
        return this.fields_;
    }

    public static b k0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(s1 s1Var) {
        s1Var.getClass();
        this.updateTime_ = s1Var;
        this.bitField0_ |= 2;
    }

    public Map<String, x> e0() {
        return Collections.unmodifiableMap(i0());
    }

    public String g0() {
        return this.name_;
    }

    public s1 h0() {
        s1 s1Var = this.updateTime_;
        return s1Var == null ? s1.c0() : s1Var;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22847a[fVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u00022\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "name_", "fields_", c.f22848a, "createTime_", "updateTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<f> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (f.class) {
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
