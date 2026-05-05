package cx;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import cx.k;
import java.util.List;

/* JADX INFO: compiled from: Write.java */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.protobuf.y<y, b> implements v0 {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final y DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile e1<y> PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private int bitField0_;
    private s currentDocument_;
    private Object operation_;
    private i updateMask_;
    private int operationCase_ = 0;
    private b0.i<k.c> updateTransforms_ = com.google.protobuf.y.z();

    /* JADX INFO: compiled from: Write.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22873a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22873a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22873a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22873a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22873a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22873a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22873a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22873a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Write.java */
    public static final class b extends y.a<y, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(k.c cVar) {
            s();
            ((y) this.f20557b).g0(cVar);
            return this;
        }

        public b C(s sVar) {
            s();
            ((y) this.f20557b).x0(sVar);
            return this;
        }

        public b D(String str) {
            s();
            ((y) this.f20557b).y0(str);
            return this;
        }

        public b E(f fVar) {
            s();
            ((y) this.f20557b).z0(fVar);
            return this;
        }

        public b F(i iVar) {
            s();
            ((y) this.f20557b).A0(iVar);
            return this;
        }

        public b G(String str) {
            s();
            ((y) this.f20557b).B0(str);
            return this;
        }

        private b() {
            super(y.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Write.java */
    public enum c {
        UPDATE(1),
        DELETE(2),
        VERIFY(5),
        TRANSFORM(6),
        OPERATION_NOT_SET(0);

        private final int value;

        c(int i11) {
            this.value = i11;
        }

        public static c b(int i11) {
            if (i11 == 0) {
                return OPERATION_NOT_SET;
            }
            if (i11 == 1) {
                return UPDATE;
            }
            if (i11 == 2) {
                return DELETE;
            }
            if (i11 == 5) {
                return VERIFY;
            }
            if (i11 != 6) {
                return null;
            }
            return TRANSFORM;
        }
    }

    static {
        y yVar = new y();
        DEFAULT_INSTANCE = yVar;
        com.google.protobuf.y.U(y.class, yVar);
    }

    private y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(i iVar) {
        iVar.getClass();
        this.updateMask_ = iVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0(String str) {
        str.getClass();
        this.operationCase_ = 5;
        this.operation_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(k.c cVar) {
        cVar.getClass();
        h0();
        this.updateTransforms_.add(cVar);
    }

    private void h0() {
        b0.i<k.c> iVar = this.updateTransforms_;
        if (iVar.isModifiable()) {
            return;
        }
        this.updateTransforms_ = com.google.protobuf.y.K(iVar);
    }

    public static b u0() {
        return DEFAULT_INSTANCE.t();
    }

    public static b v0(y yVar) {
        return DEFAULT_INSTANCE.u(yVar);
    }

    public static y w0(byte[] bArr) throws InvalidProtocolBufferException {
        return (y) com.google.protobuf.y.Q(DEFAULT_INSTANCE, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(s sVar) {
        sVar.getClass();
        this.currentDocument_ = sVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(String str) {
        str.getClass();
        this.operationCase_ = 2;
        this.operation_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(f fVar) {
        fVar.getClass();
        this.operation_ = fVar;
        this.operationCase_ = 1;
    }

    public s i0() {
        s sVar = this.currentDocument_;
        return sVar == null ? s.d0() : sVar;
    }

    public String j0() {
        return this.operationCase_ == 2 ? (String) this.operation_ : "";
    }

    public c k0() {
        return c.b(this.operationCase_);
    }

    public k l0() {
        return this.operationCase_ == 6 ? (k) this.operation_ : k.Y();
    }

    public f m0() {
        return this.operationCase_ == 1 ? (f) this.operation_ : f.d0();
    }

    public i n0() {
        i iVar = this.updateMask_;
        return iVar == null ? i.d0() : iVar;
    }

    public List<k.c> o0() {
        return this.updateTransforms_;
    }

    public String p0() {
        return this.operationCase_ == 5 ? (String) this.operation_ : "";
    }

    public boolean q0() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean r0() {
        return this.operationCase_ == 6;
    }

    public boolean s0() {
        return this.operationCase_ == 1;
    }

    public boolean t0() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f22873a[fVar.ordinal()]) {
            case 1:
                return new y();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", "bitField0_", f.class, "updateMask_", "currentDocument_", k.class, "updateTransforms_", k.c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<y> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (y.class) {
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
