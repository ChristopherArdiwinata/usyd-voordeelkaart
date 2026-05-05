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

/* JADX INFO: compiled from: Pipeline.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.protobuf.y<r, b> implements v0 {
    private static final r DEFAULT_INSTANCE;
    private static volatile e1<r> PARSER = null;
    public static final int STAGES_FIELD_NUMBER = 1;
    private b0.i<c> stages_ = com.google.protobuf.y.z();

    /* JADX INFO: compiled from: Pipeline.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22864a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22864a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22864a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22864a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22864a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22864a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22864a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22864a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Pipeline.java */
    public static final class b extends y.a<r, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(Iterable<? extends c> iterable) {
            s();
            ((r) this.f20557b).Z(iterable);
            return this;
        }

        private b() {
            super(r.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Pipeline.java */
    public static final class c extends com.google.protobuf.y<c, a> implements v0 {
        public static final int ARGS_FIELD_NUMBER = 2;
        private static final c DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile e1<c> PARSER;
        private o0<String, x> options_ = o0.e();
        private String name_ = "";
        private b0.i<x> args_ = com.google.protobuf.y.z();

        /* JADX INFO: compiled from: Pipeline.java */
        public static final class a extends y.a<c, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(x xVar) {
                s();
                ((c) this.f20557b).d0(xVar);
                return this;
            }

            public a C(String str, x xVar) {
                str.getClass();
                xVar.getClass();
                s();
                ((c) this.f20557b).g0().put(str, xVar);
                return this;
            }

            public a D(String str) {
                s();
                ((c) this.f20557b).k0(str);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Pipeline.java */
        private static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final n0<String, x> f22865a = n0.d(z1.b.STRING, "", z1.b.MESSAGE, x.q0());
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            com.google.protobuf.y.U(c.class, cVar);
        }

        private c() {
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

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, x> g0() {
            return i0();
        }

        private o0<String, x> i0() {
            if (!this.options_.m()) {
                this.options_ = this.options_.p();
            }
            return this.options_;
        }

        public static a j0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k0(String str) {
            str.getClass();
            this.name_ = str;
        }

        public List<x> f0() {
            return this.args_;
        }

        public String h0() {
            return this.name_;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22864a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0001\u0000\u0001Ȉ\u0002\u001b\u00032", new Object[]{"name_", "args_", x.class, "options_", b.f22865a});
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
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        com.google.protobuf.y.U(r.class, rVar);
    }

    private r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(Iterable<? extends c> iterable) {
        c0();
        com.google.protobuf.a.f(iterable, this.stages_);
    }

    private void c0() {
        b0.i<c> iVar = this.stages_;
        if (iVar.isModifiable()) {
            return;
        }
        this.stages_ = com.google.protobuf.y.K(iVar);
    }

    public static r d0() {
        return DEFAULT_INSTANCE;
    }

    public static b f0() {
        return DEFAULT_INSTANCE.t();
    }

    public List<c> e0() {
        return this.stages_;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22864a[fVar.ordinal()]) {
            case 1:
                return new r();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"stages_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<r> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (r.class) {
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
