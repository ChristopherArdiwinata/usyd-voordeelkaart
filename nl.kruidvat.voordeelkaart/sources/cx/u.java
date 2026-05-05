package cx;

import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z;
import cx.e;
import java.util.List;

/* JADX INFO: compiled from: StructuredQuery.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends com.google.protobuf.y<u, b> implements v0 {
    private static final u DEFAULT_INSTANCE;
    public static final int END_AT_FIELD_NUMBER = 8;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int LIMIT_FIELD_NUMBER = 5;
    public static final int OFFSET_FIELD_NUMBER = 6;
    public static final int ORDER_BY_FIELD_NUMBER = 4;
    private static volatile e1<u> PARSER = null;
    public static final int SELECT_FIELD_NUMBER = 1;
    public static final int START_AT_FIELD_NUMBER = 7;
    public static final int WHERE_FIELD_NUMBER = 3;
    private int bitField0_;
    private cx.e endAt_;
    private com.google.protobuf.z limit_;
    private int offset_;
    private j select_;
    private cx.e startAt_;
    private h where_;
    private b0.i<c> from_ = com.google.protobuf.y.z();
    private b0.i<i> orderBy_ = com.google.protobuf.y.z();

    /* JADX INFO: compiled from: StructuredQuery.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22869a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22869a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22869a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22869a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22869a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22869a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22869a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22869a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class b extends y.a<u, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(c.a aVar) {
            s();
            ((u) this.f20557b).g0(aVar.build());
            return this;
        }

        public b C(i iVar) {
            s();
            ((u) this.f20557b).h0(iVar);
            return this;
        }

        public b D(e.b bVar) {
            s();
            ((u) this.f20557b).y0(bVar.build());
            return this;
        }

        public b E(z.b bVar) {
            s();
            ((u) this.f20557b).z0(bVar.build());
            return this;
        }

        public b F(e.b bVar) {
            s();
            ((u) this.f20557b).A0(bVar.build());
            return this;
        }

        public b G(h hVar) {
            s();
            ((u) this.f20557b).B0(hVar);
            return this;
        }

        private b() {
            super(u.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class c extends com.google.protobuf.y<c, a> implements v0 {
        public static final int ALL_DESCENDANTS_FIELD_NUMBER = 3;
        public static final int COLLECTION_ID_FIELD_NUMBER = 2;
        private static final c DEFAULT_INSTANCE;
        private static volatile e1<c> PARSER;
        private boolean allDescendants_;
        private String collectionId_ = "";

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<c, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(boolean z11) {
                s();
                ((c) this.f20557b).f0(z11);
                return this;
            }

            public a C(String str) {
                s();
                ((c) this.f20557b).g0(str);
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

        public static a e0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f0(boolean z11) {
            this.allDescendants_ = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(String str) {
            str.getClass();
            this.collectionId_ = str;
        }

        public boolean c0() {
            return this.allDescendants_;
        }

        public String d0() {
            return this.collectionId_;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003\u0007", new Object[]{"collectionId_", "allDescendants_"});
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class d extends com.google.protobuf.y<d, a> implements v0 {
        private static final d DEFAULT_INSTANCE;
        public static final int FILTERS_FIELD_NUMBER = 2;
        public static final int OP_FIELD_NUMBER = 1;
        private static volatile e1<d> PARSER;
        private b0.i<h> filters_ = com.google.protobuf.y.z();
        private int op_;

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<d, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(Iterable<? extends h> iterable) {
                s();
                ((d) this.f20557b).c0(iterable);
                return this;
            }

            public a C(b bVar) {
                s();
                ((d) this.f20557b).i0(bVar);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: StructuredQuery.java */
        public enum b implements b0.c {
            OPERATOR_UNSPECIFIED(0),
            AND(1),
            OR(2),
            UNRECOGNIZED(-1);

            public static final int AND_VALUE = 1;
            public static final int OPERATOR_UNSPECIFIED_VALUE = 0;
            public static final int OR_VALUE = 2;
            private static final b0.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: StructuredQuery.java */
            class a implements b0.d<b> {
                a() {
                }

                @Override // com.google.protobuf.b0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public b findValueByNumber(int i11) {
                    return b.b(i11);
                }
            }

            b(int i11) {
                this.value = i11;
            }

            public static b b(int i11) {
                if (i11 == 0) {
                    return OPERATOR_UNSPECIFIED;
                }
                if (i11 == 1) {
                    return AND;
                }
                if (i11 != 2) {
                    return null;
                }
                return OR;
            }

            @Override // com.google.protobuf.b0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            com.google.protobuf.y.U(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0(Iterable<? extends h> iterable) {
            d0();
            com.google.protobuf.a.f(iterable, this.filters_);
        }

        private void d0() {
            b0.i<h> iVar = this.filters_;
            if (iVar.isModifiable()) {
                return;
            }
            this.filters_ = com.google.protobuf.y.K(iVar);
        }

        public static d e0() {
            return DEFAULT_INSTANCE;
        }

        public static a h0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i0(b bVar) {
            this.op_ = bVar.getNumber();
        }

        public List<h> f0() {
            return this.filters_;
        }

        public b g0() {
            b bVarB = b.b(this.op_);
            return bVarB == null ? b.UNRECOGNIZED : bVarB;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", h.class});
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public enum e implements b0.c {
        DIRECTION_UNSPECIFIED(0),
        ASCENDING(1),
        DESCENDING(2),
        UNRECOGNIZED(-1);

        public static final int ASCENDING_VALUE = 1;
        public static final int DESCENDING_VALUE = 2;
        public static final int DIRECTION_UNSPECIFIED_VALUE = 0;
        private static final b0.d<e> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: StructuredQuery.java */
        class a implements b0.d<e> {
            a() {
            }

            @Override // com.google.protobuf.b0.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e findValueByNumber(int i11) {
                return e.b(i11);
            }
        }

        e(int i11) {
            this.value = i11;
        }

        public static e b(int i11) {
            if (i11 == 0) {
                return DIRECTION_UNSPECIFIED;
            }
            if (i11 == 1) {
                return ASCENDING;
            }
            if (i11 != 2) {
                return null;
            }
            return DESCENDING;
        }

        @Override // com.google.protobuf.b0.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class f extends com.google.protobuf.y<f, a> implements v0 {
        private static final f DEFAULT_INSTANCE;
        public static final int FIELD_FIELD_NUMBER = 1;
        public static final int OP_FIELD_NUMBER = 2;
        private static volatile e1<f> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 3;
        private int bitField0_;
        private g field_;
        private int op_;
        private x value_;

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<f, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(g gVar) {
                s();
                ((f) this.f20557b).i0(gVar);
                return this;
            }

            public a C(b bVar) {
                s();
                ((f) this.f20557b).j0(bVar);
                return this;
            }

            public a D(x xVar) {
                s();
                ((f) this.f20557b).k0(xVar);
                return this;
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: StructuredQuery.java */
        public enum b implements b0.c {
            OPERATOR_UNSPECIFIED(0),
            LESS_THAN(1),
            LESS_THAN_OR_EQUAL(2),
            GREATER_THAN(3),
            GREATER_THAN_OR_EQUAL(4),
            EQUAL(5),
            NOT_EQUAL(6),
            ARRAY_CONTAINS(7),
            IN(8),
            ARRAY_CONTAINS_ANY(9),
            NOT_IN(10),
            UNRECOGNIZED(-1);

            public static final int ARRAY_CONTAINS_ANY_VALUE = 9;
            public static final int ARRAY_CONTAINS_VALUE = 7;
            public static final int EQUAL_VALUE = 5;
            public static final int GREATER_THAN_OR_EQUAL_VALUE = 4;
            public static final int GREATER_THAN_VALUE = 3;
            public static final int IN_VALUE = 8;
            public static final int LESS_THAN_OR_EQUAL_VALUE = 2;
            public static final int LESS_THAN_VALUE = 1;
            public static final int NOT_EQUAL_VALUE = 6;
            public static final int NOT_IN_VALUE = 10;
            public static final int OPERATOR_UNSPECIFIED_VALUE = 0;
            private static final b0.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: StructuredQuery.java */
            class a implements b0.d<b> {
                a() {
                }

                @Override // com.google.protobuf.b0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public b findValueByNumber(int i11) {
                    return b.b(i11);
                }
            }

            b(int i11) {
                this.value = i11;
            }

            public static b b(int i11) {
                switch (i11) {
                    case 0:
                        return OPERATOR_UNSPECIFIED;
                    case 1:
                        return LESS_THAN;
                    case 2:
                        return LESS_THAN_OR_EQUAL;
                    case 3:
                        return GREATER_THAN;
                    case 4:
                        return GREATER_THAN_OR_EQUAL;
                    case 5:
                        return EQUAL;
                    case 6:
                        return NOT_EQUAL;
                    case 7:
                        return ARRAY_CONTAINS;
                    case 8:
                        return IN;
                    case 9:
                        return ARRAY_CONTAINS_ANY;
                    case 10:
                        return NOT_IN;
                    default:
                        return null;
                }
            }

            @Override // com.google.protobuf.b0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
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

        public static a h0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i0(g gVar) {
            gVar.getClass();
            this.field_ = gVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j0(b bVar) {
            this.op_ = bVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k0(x xVar) {
            xVar.getClass();
            this.value_ = xVar;
            this.bitField0_ |= 2;
        }

        public g e0() {
            g gVar = this.field_;
            return gVar == null ? g.Z() : gVar;
        }

        public b f0() {
            b bVarB = b.b(this.op_);
            return bVarB == null ? b.UNRECOGNIZED : bVarB;
        }

        public x g0() {
            x xVar = this.value_;
            return xVar == null ? x.q0() : xVar;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class g extends com.google.protobuf.y<g, a> implements v0 {
        private static final g DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 2;
        private static volatile e1<g> PARSER;
        private String fieldPath_ = "";

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<g, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(String str) {
                s();
                ((g) this.f20557b).e0(str);
                return this;
            }

            private a() {
                super(g.DEFAULT_INSTANCE);
            }
        }

        static {
            g gVar = new g();
            DEFAULT_INSTANCE = gVar;
            com.google.protobuf.y.U(g.class, gVar);
        }

        private g() {
        }

        public static g Z() {
            return DEFAULT_INSTANCE;
        }

        public static a d0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e0(String str) {
            str.getClass();
            this.fieldPath_ = str;
        }

        public String c0() {
            return this.fieldPath_;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new g();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<g> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (g.class) {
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class h extends com.google.protobuf.y<h, a> implements v0 {
        public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
        private static final h DEFAULT_INSTANCE;
        public static final int FIELD_FILTER_FIELD_NUMBER = 2;
        private static volatile e1<h> PARSER = null;
        public static final int UNARY_FILTER_FIELD_NUMBER = 3;
        private int filterTypeCase_ = 0;
        private Object filterType_;

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<h, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(d.a aVar) {
                s();
                ((h) this.f20557b).j0(aVar.build());
                return this;
            }

            public a C(f.a aVar) {
                s();
                ((h) this.f20557b).k0(aVar.build());
                return this;
            }

            public a D(k.a aVar) {
                s();
                ((h) this.f20557b).l0(aVar.build());
                return this;
            }

            private a() {
                super(h.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: StructuredQuery.java */
        public enum b {
            COMPOSITE_FILTER(1),
            FIELD_FILTER(2),
            UNARY_FILTER(3),
            FILTERTYPE_NOT_SET(0);

            private final int value;

            b(int i11) {
                this.value = i11;
            }

            public static b b(int i11) {
                if (i11 == 0) {
                    return FILTERTYPE_NOT_SET;
                }
                if (i11 == 1) {
                    return COMPOSITE_FILTER;
                }
                if (i11 == 2) {
                    return FIELD_FILTER;
                }
                if (i11 != 3) {
                    return null;
                }
                return UNARY_FILTER;
            }
        }

        static {
            h hVar = new h();
            DEFAULT_INSTANCE = hVar;
            com.google.protobuf.y.U(h.class, hVar);
        }

        private h() {
        }

        public static h e0() {
            return DEFAULT_INSTANCE;
        }

        public static a i0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j0(d dVar) {
            dVar.getClass();
            this.filterType_ = dVar;
            this.filterTypeCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k0(f fVar) {
            fVar.getClass();
            this.filterType_ = fVar;
            this.filterTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l0(k kVar) {
            kVar.getClass();
            this.filterType_ = kVar;
            this.filterTypeCase_ = 3;
        }

        public d d0() {
            return this.filterTypeCase_ == 1 ? (d) this.filterType_ : d.e0();
        }

        public f f0() {
            return this.filterTypeCase_ == 2 ? (f) this.filterType_ : f.d0();
        }

        public b g0() {
            return b.b(this.filterTypeCase_);
        }

        public k h0() {
            return this.filterTypeCase_ == 3 ? (k) this.filterType_ : k.c0();
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new h();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", d.class, f.class, k.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<h> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (h.class) {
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class i extends com.google.protobuf.y<i, a> implements v0 {
        private static final i DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 2;
        public static final int FIELD_FIELD_NUMBER = 1;
        private static volatile e1<i> PARSER;
        private int bitField0_;
        private int direction_;
        private g field_;

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<i, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(e eVar) {
                s();
                ((i) this.f20557b).f0(eVar);
                return this;
            }

            public a C(g gVar) {
                s();
                ((i) this.f20557b).g0(gVar);
                return this;
            }

            private a() {
                super(i.DEFAULT_INSTANCE);
            }
        }

        static {
            i iVar = new i();
            DEFAULT_INSTANCE = iVar;
            com.google.protobuf.y.U(i.class, iVar);
        }

        private i() {
        }

        public static a e0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f0(e eVar) {
            this.direction_ = eVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(g gVar) {
            gVar.getClass();
            this.field_ = gVar;
            this.bitField0_ |= 1;
        }

        public e c0() {
            e eVarB = e.b(this.direction_);
            return eVarB == null ? e.UNRECOGNIZED : eVarB;
        }

        public g d0() {
            g gVar = this.field_;
            return gVar == null ? g.Z() : gVar;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new i();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<i> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (i.class) {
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class j extends com.google.protobuf.y<j, a> implements v0 {
        private static final j DEFAULT_INSTANCE;
        public static final int FIELDS_FIELD_NUMBER = 2;
        private static volatile e1<j> PARSER;
        private b0.i<g> fields_ = com.google.protobuf.y.z();

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<j, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            private a() {
                super(j.DEFAULT_INSTANCE);
            }
        }

        static {
            j jVar = new j();
            DEFAULT_INSTANCE = jVar;
            com.google.protobuf.y.U(j.class, jVar);
        }

        private j() {
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new j();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"fields_", g.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<j> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (j.class) {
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

    /* JADX INFO: compiled from: StructuredQuery.java */
    public static final class k extends com.google.protobuf.y<k, a> implements v0 {
        private static final k DEFAULT_INSTANCE;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int OP_FIELD_NUMBER = 1;
        private static volatile e1<k> PARSER;
        private int op_;
        private int operandTypeCase_ = 0;
        private Object operandType_;

        /* JADX INFO: compiled from: StructuredQuery.java */
        public static final class a extends y.a<k, a> implements v0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a B(g gVar) {
                s();
                ((k) this.f20557b).g0(gVar);
                return this;
            }

            public a C(b bVar) {
                s();
                ((k) this.f20557b).h0(bVar);
                return this;
            }

            private a() {
                super(k.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: StructuredQuery.java */
        public enum b implements b0.c {
            OPERATOR_UNSPECIFIED(0),
            IS_NAN(2),
            IS_NULL(3),
            IS_NOT_NAN(4),
            IS_NOT_NULL(5),
            UNRECOGNIZED(-1);

            public static final int IS_NAN_VALUE = 2;
            public static final int IS_NOT_NAN_VALUE = 4;
            public static final int IS_NOT_NULL_VALUE = 5;
            public static final int IS_NULL_VALUE = 3;
            public static final int OPERATOR_UNSPECIFIED_VALUE = 0;
            private static final b0.d<b> internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: StructuredQuery.java */
            class a implements b0.d<b> {
                a() {
                }

                @Override // com.google.protobuf.b0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public b findValueByNumber(int i11) {
                    return b.b(i11);
                }
            }

            b(int i11) {
                this.value = i11;
            }

            public static b b(int i11) {
                if (i11 == 0) {
                    return OPERATOR_UNSPECIFIED;
                }
                if (i11 == 2) {
                    return IS_NAN;
                }
                if (i11 == 3) {
                    return IS_NULL;
                }
                if (i11 == 4) {
                    return IS_NOT_NAN;
                }
                if (i11 != 5) {
                    return null;
                }
                return IS_NOT_NULL;
            }

            @Override // com.google.protobuf.b0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
        }

        static {
            k kVar = new k();
            DEFAULT_INSTANCE = kVar;
            com.google.protobuf.y.U(k.class, kVar);
        }

        private k() {
        }

        public static k c0() {
            return DEFAULT_INSTANCE;
        }

        public static a f0() {
            return DEFAULT_INSTANCE.t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(g gVar) {
            gVar.getClass();
            this.operandType_ = gVar;
            this.operandTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h0(b bVar) {
            this.op_ = bVar.getNumber();
        }

        public g d0() {
            return this.operandTypeCase_ == 2 ? (g) this.operandType_ : g.Z();
        }

        public b e0() {
            b bVarB = b.b(this.op_);
            return bVarB == null ? b.UNRECOGNIZED : bVarB;
        }

        @Override // com.google.protobuf.y
        protected final Object x(y.f fVar, Object obj, Object obj2) {
            e1 bVar;
            a aVar = null;
            switch (a.f22869a[fVar.ordinal()]) {
                case 1:
                    return new k();
                case 2:
                    return new a(aVar);
                case 3:
                    return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", g.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    e1<k> e1Var = PARSER;
                    if (e1Var != null) {
                        return e1Var;
                    }
                    synchronized (k.class) {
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
        u uVar = new u();
        DEFAULT_INSTANCE = uVar;
        com.google.protobuf.y.U(u.class, uVar);
    }

    private u() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(cx.e eVar) {
        eVar.getClass();
        this.startAt_ = eVar;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0(h hVar) {
        hVar.getClass();
        this.where_ = hVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(c cVar) {
        cVar.getClass();
        i0();
        this.from_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(i iVar) {
        iVar.getClass();
        j0();
        this.orderBy_.add(iVar);
    }

    private void i0() {
        b0.i<c> iVar = this.from_;
        if (iVar.isModifiable()) {
            return;
        }
        this.from_ = com.google.protobuf.y.K(iVar);
    }

    private void j0() {
        b0.i<i> iVar = this.orderBy_;
        if (iVar.isModifiable()) {
            return;
        }
        this.orderBy_ = com.google.protobuf.y.K(iVar);
    }

    public static u k0() {
        return DEFAULT_INSTANCE;
    }

    public static b x0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(cx.e eVar) {
        eVar.getClass();
        this.endAt_ = eVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(com.google.protobuf.z zVar) {
        zVar.getClass();
        this.limit_ = zVar;
        this.bitField0_ |= 16;
    }

    public cx.e l0() {
        cx.e eVar = this.endAt_;
        return eVar == null ? cx.e.f0() : eVar;
    }

    public c m0(int i11) {
        return this.from_.get(i11);
    }

    public int n0() {
        return this.from_.size();
    }

    public com.google.protobuf.z o0() {
        com.google.protobuf.z zVar = this.limit_;
        return zVar == null ? com.google.protobuf.z.Z() : zVar;
    }

    public i p0(int i11) {
        return this.orderBy_.get(i11);
    }

    public int q0() {
        return this.orderBy_.size();
    }

    public cx.e r0() {
        cx.e eVar = this.startAt_;
        return eVar == null ? cx.e.f0() : eVar;
    }

    public h s0() {
        h hVar = this.where_;
        return hVar == null ? h.e0() : hVar;
    }

    public boolean t0() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean u0() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean v0() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean w0() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22869a[fVar.ordinal()]) {
            case 1:
                return new u();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b\u0005ဉ\u0004\u0006\u0004\u0007ဉ\u0002\bဉ\u0003", new Object[]{"bitField0_", "select_", "from_", c.class, "where_", "orderBy_", i.class, "limit_", "offset_", "startAt_", "endAt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<u> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (u.class) {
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
