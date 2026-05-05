package cx;

import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.s1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z;
import cx.u;

/* JADX INFO: compiled from: Target.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.protobuf.y<v, b> implements v0 {
    private static final v DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 3;
    public static final int EXPECTED_COUNT_FIELD_NUMBER = 12;
    public static final int ONCE_FIELD_NUMBER = 6;
    private static volatile e1<v> PARSER = null;
    public static final int PIPELINE_QUERY_FIELD_NUMBER = 13;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int READ_TIME_FIELD_NUMBER = 11;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_ID_FIELD_NUMBER = 5;
    private int bitField0_;
    private com.google.protobuf.z expectedCount_;
    private boolean once_;
    private Object resumeType_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private int resumeTypeCase_ = 0;

    /* JADX INFO: compiled from: Target.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22870a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22870a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22870a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22870a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22870a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22870a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22870a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22870a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Target.java */
    public static final class b extends y.a<v, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(c cVar) {
            s();
            ((v) this.f20557b).i0(cVar);
            return this;
        }

        public b C(z.b bVar) {
            s();
            ((v) this.f20557b).j0(bVar.build());
            return this;
        }

        public b D(d.a aVar) {
            s();
            ((v) this.f20557b).k0(aVar.build());
            return this;
        }

        public b E(e eVar) {
            s();
            ((v) this.f20557b).l0(eVar);
            return this;
        }

        public b F(s1 s1Var) {
            s();
            ((v) this.f20557b).m0(s1Var);
            return this;
        }

        public b G(com.google.protobuf.i iVar) {
            s();
            ((v) this.f20557b).n0(iVar);
            return this;
        }

        public b H(int i11) {
            s();
            ((v) this.f20557b).o0(i11);
            return this;
        }

        private b() {
            super(v.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Target.java */
    public static final class c extends com.google.protobuf.y<c, a> implements v0 {
        private static final c DEFAULT_INSTANCE;
        public static final int DOCUMENTS_FIELD_NUMBER = 2;
        private static volatile e1<c> PARSER;
        private b0.i<String> documents_ = com.google.protobuf.y.z();

        /* JADX INFO: compiled from: Target.java */
        public static final class a extends y.a<c, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(String str) {
                s();
                ((c) this.f20557b).Z(str);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            com.google.protobuf.y.U(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z(String str) {
            str.getClass();
            c0();
            this.documents_.add(str);
        }

        private void c0() {
            b0.i<String> iVar = this.documents_;
            if (iVar.isModifiable()) {
                return;
            }
            this.documents_ = com.google.protobuf.y.K(iVar);
        }

        public static c d0() {
            return DEFAULT_INSTANCE;
        }

        public static a g0() {
            return DEFAULT_INSTANCE.t();
        }

        public String e0(int i11) {
            return this.documents_.get(i11);
        }

        public int f0() {
            return this.documents_.size();
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22870a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002Ț", new Object[]{"documents_"});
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

    /* JADX INFO: compiled from: Target.java */
    public static final class d extends com.google.protobuf.y<d, a> implements v0 {
        private static final d DEFAULT_INSTANCE;
        private static volatile e1<d> PARSER = null;
        public static final int STRUCTURED_PIPELINE_FIELD_NUMBER = 1;
        private int pipelineTypeCase_ = 0;
        private Object pipelineType_;

        /* JADX INFO: compiled from: Target.java */
        public static final class a extends y.a<d, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(t tVar) {
                s();
                ((d) this.f20557b).f0(tVar);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Target.java */
        public enum b {
            STRUCTURED_PIPELINE(1),
            PIPELINETYPE_NOT_SET(0);

            private final int value;

            b(int i11) {
                this.value = i11;
            }

            public static b b(int i11) {
                if (i11 == 0) {
                    return PIPELINETYPE_NOT_SET;
                }
                if (i11 != 1) {
                    return null;
                }
                return STRUCTURED_PIPELINE;
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            com.google.protobuf.y.U(d.class, dVar);
        }

        private d() {
        }

        public static d Z() {
            return DEFAULT_INSTANCE;
        }

        public static a e0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f0(t tVar) {
            tVar.getClass();
            this.pipelineType_ = tVar;
            this.pipelineTypeCase_ = 1;
        }

        public b c0() {
            return b.b(this.pipelineTypeCase_);
        }

        public t d0() {
            return this.pipelineTypeCase_ == 1 ? (t) this.pipelineType_ : t.Z();
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22870a[fVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"pipelineType_", "pipelineTypeCase_", t.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<d> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (d.class) {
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

    /* JADX INFO: compiled from: Target.java */
    public static final class e extends com.google.protobuf.y<e, a> implements v0 {
        private static final e DEFAULT_INSTANCE;
        public static final int PARENT_FIELD_NUMBER = 1;
        private static volatile e1<e> PARSER = null;
        public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
        private Object queryType_;
        private int queryTypeCase_ = 0;
        private String parent_ = "";

        /* JADX INFO: compiled from: Target.java */
        public static final class a extends y.a<e, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(String str) {
                s();
                ((e) this.f20557b).g0(str);
                return this;
            }

            public a C(u.b bVar) {
                s();
                ((e) this.f20557b).h0(bVar.build());
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            com.google.protobuf.y.U(e.class, eVar);
        }

        private e() {
        }

        public static e c0() {
            return DEFAULT_INSTANCE;
        }

        public static a f0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(String str) {
            str.getClass();
            this.parent_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h0(u uVar) {
            uVar.getClass();
            this.queryType_ = uVar;
            this.queryTypeCase_ = 2;
        }

        public String d0() {
            return this.parent_;
        }

        public u e0() {
            return this.queryTypeCase_ == 2 ? (u) this.queryType_ : u.k0();
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22870a[fVar.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"queryType_", "queryTypeCase_", "parent_", u.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<e> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (e.class) {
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
        v vVar = new v();
        DEFAULT_INSTANCE = vVar;
        com.google.protobuf.y.U(v.class, vVar);
    }

    private v() {
    }

    public static b h0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(c cVar) {
        cVar.getClass();
        this.targetType_ = cVar;
        this.targetTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(com.google.protobuf.z zVar) {
        zVar.getClass();
        this.expectedCount_ = zVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(d dVar) {
        dVar.getClass();
        this.targetType_ = dVar;
        this.targetTypeCase_ = 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(e eVar) {
        eVar.getClass();
        this.targetType_ = eVar;
        this.targetTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(s1 s1Var) {
        s1Var.getClass();
        this.resumeType_ = s1Var;
        this.resumeTypeCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(com.google.protobuf.i iVar) {
        iVar.getClass();
        this.resumeTypeCase_ = 4;
        this.resumeType_ = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(int i11) {
        this.targetId_ = i11;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22870a[fVar.ordinal()]) {
            case 1:
                return new v();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\b\u0002\u0001\u0002\r\b\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004=\u0001\u0005\u0004\u0006\u0007\u000b<\u0001\fဉ\u0000\r<\u0000", new Object[]{"targetType_", "targetTypeCase_", "resumeType_", "resumeTypeCase_", "bitField0_", e.class, c.class, "targetId_", "once_", s1.class, "expectedCount_", d.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<v> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (v.class) {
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
