package com.google.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes4.dex */
final class m0 implements n1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t0 f20429b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f20430a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    class a implements t0 {
        a() {
        }

        @Override // com.google.protobuf.t0
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.google.protobuf.t0
        public s0 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20431a;

        static {
            int[] iArr = new int[g1.values().length];
            f20431a = iArr;
            try {
                iArr[g1.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class c implements t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private t0[] f20432a;

        c(t0... t0VarArr) {
            this.f20432a = t0VarArr;
        }

        @Override // com.google.protobuf.t0
        public boolean isSupported(Class<?> cls) {
            for (t0 t0Var : this.f20432a) {
                if (t0Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.t0
        public s0 messageInfoFor(Class<?> cls) {
            for (t0 t0Var : this.f20432a) {
                if (t0Var.isSupported(cls)) {
                    return t0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public m0() {
        this(b());
    }

    private static boolean a(s0 s0Var) {
        return b.f20431a[s0Var.getSyntax().ordinal()] != 1;
    }

    private static t0 b() {
        return new c(x.a(), c());
    }

    private static t0 c() {
        try {
            return (t0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f20429b;
        }
    }

    private static <T> m1<T> d(Class<T> cls, s0 s0Var) {
        return y.class.isAssignableFrom(cls) ? a(s0Var) ? x0.M(cls, s0Var, b1.b(), k0.b(), o1.L(), s.b(), r0.b()) : x0.M(cls, s0Var, b1.b(), k0.b(), o1.L(), null, r0.b()) : a(s0Var) ? x0.M(cls, s0Var, b1.a(), k0.a(), o1.K(), s.a(), r0.a()) : x0.M(cls, s0Var, b1.a(), k0.a(), o1.K(), null, r0.a());
    }

    @Override // com.google.protobuf.n1
    public <T> m1<T> createSchema(Class<T> cls) {
        o1.H(cls);
        s0 s0VarMessageInfoFor = this.f20430a.messageInfoFor(cls);
        return s0VarMessageInfoFor.isMessageSetWireFormat() ? y.class.isAssignableFrom(cls) ? y0.f(o1.L(), s.b(), s0VarMessageInfoFor.getDefaultInstance()) : y0.f(o1.K(), s.a(), s0VarMessageInfoFor.getDefaultInstance()) : d(cls, s0VarMessageInfoFor);
    }

    private m0(t0 t0Var) {
        this.f20430a = (t0) b0.b(t0Var, "messageInfoFactory");
    }
}
