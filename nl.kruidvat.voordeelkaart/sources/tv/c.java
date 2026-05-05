package tv;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e1;
import com.google.protobuf.i;
import com.google.protobuf.s1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import cx.v;

/* JADX INFO: compiled from: Target.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends y<c, b> implements v0 {
    private static final c DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile e1<c> PARSER = null;
    public static final int PIPELINE_QUERY_FIELD_NUMBER = 13;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private s1 lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private s1 snapshotVersion_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private i resumeToken_ = i.f20331b;

    /* JADX INFO: compiled from: Target.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74207a;

        static {
            int[] iArr = new int[y.f.values().length];
            f74207a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74207a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74207a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74207a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74207a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74207a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74207a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Target.java */
    public static final class b extends y.a<c, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B() {
            s();
            ((c) this.f20557b).j0();
            return this;
        }

        public b C(v.c cVar) {
            s();
            ((c) this.f20557b).v0(cVar);
            return this;
        }

        public b D(s1 s1Var) {
            s();
            ((c) this.f20557b).w0(s1Var);
            return this;
        }

        public b E(long j11) {
            s();
            ((c) this.f20557b).x0(j11);
            return this;
        }

        public b F(v.d.a aVar) {
            s();
            ((c) this.f20557b).y0(aVar.build());
            return this;
        }

        public b G(v.e eVar) {
            s();
            ((c) this.f20557b).z0(eVar);
            return this;
        }

        public b H(i iVar) {
            s();
            ((c) this.f20557b).A0(iVar);
            return this;
        }

        public b J(s1 s1Var) {
            s();
            ((c) this.f20557b).B0(s1Var);
            return this;
        }

        public b K(int i11) {
            s();
            ((c) this.f20557b).C0(i11);
            return this;
        }

        private b() {
            super(c.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: tv.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Target.java */
    public enum EnumC1119c {
        QUERY(5),
        DOCUMENTS(6),
        PIPELINE_QUERY(13),
        TARGETTYPE_NOT_SET(0);

        private final int value;

        EnumC1119c(int i11) {
            this.value = i11;
        }

        public static EnumC1119c b(int i11) {
            if (i11 == 0) {
                return TARGETTYPE_NOT_SET;
            }
            if (i11 == 13) {
                return PIPELINE_QUERY;
            }
            if (i11 == 5) {
                return QUERY;
            }
            if (i11 != 6) {
                return null;
            }
            return DOCUMENTS;
        }
    }

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        y.U(c.class, cVar);
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(i iVar) {
        iVar.getClass();
        this.resumeToken_ = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0(s1 s1Var) {
        s1Var.getClass();
        this.snapshotVersion_ = s1Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(int i11) {
        this.targetId_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        this.lastLimboFreeSnapshotVersion_ = null;
        this.bitField0_ &= -3;
    }

    public static b t0() {
        return DEFAULT_INSTANCE.t();
    }

    public static c u0(byte[] bArr) throws InvalidProtocolBufferException {
        return (c) y.Q(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(v.c cVar) {
        cVar.getClass();
        this.targetType_ = cVar;
        this.targetTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(s1 s1Var) {
        s1Var.getClass();
        this.lastLimboFreeSnapshotVersion_ = s1Var;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(long j11) {
        this.lastListenSequenceNumber_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(v.d dVar) {
        dVar.getClass();
        this.targetType_ = dVar;
        this.targetTypeCase_ = 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(v.e eVar) {
        eVar.getClass();
        this.targetType_ = eVar;
        this.targetTypeCase_ = 5;
    }

    public v.c k0() {
        return this.targetTypeCase_ == 6 ? (v.c) this.targetType_ : v.c.d0();
    }

    public s1 l0() {
        s1 s1Var = this.lastLimboFreeSnapshotVersion_;
        return s1Var == null ? s1.c0() : s1Var;
    }

    public long m0() {
        return this.lastListenSequenceNumber_;
    }

    public v.d n0() {
        return this.targetTypeCase_ == 13 ? (v.d) this.targetType_ : v.d.Z();
    }

    public v.e o0() {
        return this.targetTypeCase_ == 5 ? (v.e) this.targetType_ : v.e.c0();
    }

    public i p0() {
        return this.resumeToken_;
    }

    public s1 q0() {
        s1 s1Var = this.snapshotVersion_;
        return s1Var == null ? s1.c0() : s1Var;
    }

    public int r0() {
        return this.targetId_;
    }

    public EnumC1119c s0() {
        return EnumC1119c.b(this.targetTypeCase_);
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f74207a[fVar.ordinal()]) {
            case 1:
                return new c();
            case 2:
                return new b(aVar);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0000\b\u0001\u0001\u0001\r\b\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007ဉ\u0001\r<\u0000", new Object[]{"targetType_", "targetTypeCase_", "bitField0_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", v.e.class, v.c.class, "lastLimboFreeSnapshotVersion_", v.d.class});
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
