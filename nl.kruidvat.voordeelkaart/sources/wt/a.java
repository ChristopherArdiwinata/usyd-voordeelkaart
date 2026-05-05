package wt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.p0;
import com.google.crypto.tink.shaded.protobuf.q0;
import com.google.crypto.tink.shaded.protobuf.x;
import com.google.crypto.tink.shaded.protobuf.x0;
import java.io.IOException;

/* JADX INFO: compiled from: AesCmacKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.crypto.tink.shaded.protobuf.x<a, b> implements q0 {
    private static final a DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile x0<a> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.h keyValue_ = com.google.crypto.tink.shaded.protobuf.h.f18756b;
    private c params_;
    private int version_;

    /* JADX INFO: renamed from: wt.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCmacKey.java */
    static /* synthetic */ class C1256a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84654a;

        static {
            int[] iArr = new int[x.f.values().length];
            f84654a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84654a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84654a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84654a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84654a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f84654a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f84654a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: AesCmacKey.java */
    public static final class b extends x.a<a, b> implements q0 {
        /* synthetic */ b(C1256a c1256a) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0262a, com.google.crypto.tink.shaded.protobuf.p0.a
        public /* bridge */ /* synthetic */ p0.a A0(p0 p0Var) {
            return super.A0(p0Var);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x.a, com.google.crypto.tink.shaded.protobuf.a.AbstractC0262a
        protected /* bridge */ /* synthetic */ a.AbstractC0262a b(com.google.crypto.tink.shaded.protobuf.a aVar) {
            return super.b((com.google.crypto.tink.shaded.protobuf.x) aVar);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x.a, com.google.crypto.tink.shaded.protobuf.p0.a
        public /* bridge */ /* synthetic */ p0 build() {
            return super.build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x.a, com.google.crypto.tink.shaded.protobuf.p0.a
        public /* bridge */ /* synthetic */ p0 buildPartial() {
            return super.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x.a
        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x.a, com.google.crypto.tink.shaded.protobuf.q0
        public /* bridge */ /* synthetic */ p0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.x.a, com.google.crypto.tink.shaded.protobuf.p0.a
        public /* bridge */ /* synthetic */ p0.a o0(com.google.crypto.tink.shaded.protobuf.i iVar, com.google.crypto.tink.shaded.protobuf.o oVar) throws IOException {
            return super.o0(iVar, oVar);
        }

        public b s(com.google.crypto.tink.shaded.protobuf.h hVar) {
            k();
            ((a) this.f18925b).W(hVar);
            return this;
        }

        public b t(c cVar) {
            k();
            ((a) this.f18925b).X(cVar);
            return this;
        }

        public b u(int i11) {
            k();
            ((a) this.f18925b).Y(i11);
            return this;
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        com.google.crypto.tink.shaded.protobuf.x.K(a.class, aVar);
    }

    private a() {
    }

    public static b U() {
        return DEFAULT_INSTANCE.m();
    }

    public static a V(com.google.crypto.tink.shaded.protobuf.h hVar, com.google.crypto.tink.shaded.protobuf.o oVar) throws InvalidProtocolBufferException {
        return (a) com.google.crypto.tink.shaded.protobuf.x.E(DEFAULT_INSTANCE, hVar, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(com.google.crypto.tink.shaded.protobuf.h hVar) {
        hVar.getClass();
        this.keyValue_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(c cVar) {
        cVar.getClass();
        this.params_ = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(int i11) {
        this.version_ = i11;
    }

    public com.google.crypto.tink.shaded.protobuf.h R() {
        return this.keyValue_;
    }

    public c S() {
        c cVar = this.params_;
        return cVar == null ? c.P() : cVar;
    }

    public int T() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x, com.google.crypto.tink.shaded.protobuf.q0
    public /* bridge */ /* synthetic */ p0 getDefaultInstanceForType() {
        return super.getDefaultInstanceForType();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x, com.google.crypto.tink.shaded.protobuf.p0
    public /* bridge */ /* synthetic */ p0.a newBuilderForType() {
        return super.newBuilderForType();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.x
    protected final Object p(x.f fVar, Object obj, Object obj2) {
        x0 bVar;
        C1256a c1256a = null;
        switch (C1256a.f84654a[fVar.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new b(c1256a);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.x.C(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                x0<a> x0Var = PARSER;
                if (x0Var != null) {
                    return x0Var;
                }
                synchronized (a.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new x.b(DEFAULT_INSTANCE);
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

    @Override // com.google.crypto.tink.shaded.protobuf.x, com.google.crypto.tink.shaded.protobuf.p0
    public /* bridge */ /* synthetic */ p0.a toBuilder() {
        return super.toBuilder();
    }
}
