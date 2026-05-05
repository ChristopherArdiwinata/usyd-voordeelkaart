package tv;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.i;
import com.google.protobuf.s1;
import com.google.protobuf.v0;
import com.google.protobuf.y;

/* JADX INFO: compiled from: WriteBatch.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends y<e, b> implements v0 {
    public static final int BASE_WRITES_FIELD_NUMBER = 4;
    public static final int BATCH_ID_FIELD_NUMBER = 1;
    private static final e DEFAULT_INSTANCE;
    public static final int LOCAL_WRITE_TIME_FIELD_NUMBER = 3;
    private static volatile e1<e> PARSER = null;
    public static final int WRITES_FIELD_NUMBER = 2;
    private int batchId_;
    private int bitField0_;
    private s1 localWriteTime_;
    private b0.i<cx.y> writes_ = y.z();
    private b0.i<cx.y> baseWrites_ = y.z();

    /* JADX INFO: compiled from: WriteBatch.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74209a;

        static {
            int[] iArr = new int[y.f.values().length];
            f74209a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74209a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74209a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74209a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74209a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74209a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74209a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: WriteBatch.java */
    public static final class b extends y.a<e, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(cx.y yVar) {
            s();
            ((e) this.f20557b).e0(yVar);
            return this;
        }

        public b C(cx.y yVar) {
            s();
            ((e) this.f20557b).f0(yVar);
            return this;
        }

        public b D(int i11) {
            s();
            ((e) this.f20557b).r0(i11);
            return this;
        }

        public b E(s1 s1Var) {
            s();
            ((e) this.f20557b).s0(s1Var);
            return this;
        }

        private b() {
            super(e.DEFAULT_INSTANCE);
        }
    }

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        y.U(e.class, eVar);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(cx.y yVar) {
        yVar.getClass();
        g0();
        this.baseWrites_.add(yVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(cx.y yVar) {
        yVar.getClass();
        h0();
        this.writes_.add(yVar);
    }

    private void g0() {
        b0.i<cx.y> iVar = this.baseWrites_;
        if (iVar.isModifiable()) {
            return;
        }
        this.baseWrites_ = y.K(iVar);
    }

    private void h0() {
        b0.i<cx.y> iVar = this.writes_;
        if (iVar.isModifiable()) {
            return;
        }
        this.writes_ = y.K(iVar);
    }

    public static b o0() {
        return DEFAULT_INSTANCE.t();
    }

    public static e p0(i iVar) throws InvalidProtocolBufferException {
        return (e) y.O(DEFAULT_INSTANCE, iVar);
    }

    public static e q0(byte[] bArr) throws InvalidProtocolBufferException {
        return (e) y.Q(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(int i11) {
        this.batchId_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(s1 s1Var) {
        s1Var.getClass();
        this.localWriteTime_ = s1Var;
        this.bitField0_ |= 1;
    }

    public cx.y i0(int i11) {
        return this.baseWrites_.get(i11);
    }

    public int j0() {
        return this.baseWrites_.size();
    }

    public int k0() {
        return this.batchId_;
    }

    public s1 l0() {
        s1 s1Var = this.localWriteTime_;
        return s1Var == null ? s1.c0() : s1Var;
    }

    public cx.y m0(int i11) {
        return this.writes_.get(i11);
    }

    public int n0() {
        return this.writes_.size();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f74209a[fVar.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new b(aVar);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003ဉ\u0000\u0004\u001b", new Object[]{"bitField0_", "batchId_", "writes_", cx.y.class, "localWriteTime_", "baseWrites_", cx.y.class});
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
