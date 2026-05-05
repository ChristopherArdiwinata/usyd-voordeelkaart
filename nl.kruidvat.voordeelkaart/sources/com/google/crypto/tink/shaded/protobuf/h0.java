package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes4.dex */
final class h0 implements f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o0 f18768b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f18769a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    class a implements o0 {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public n0 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class b implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o0[] f18770a;

        b(o0... o0VarArr) {
            this.f18770a = o0VarArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public boolean isSupported(Class<?> cls) {
            for (o0 o0Var : this.f18770a) {
                if (o0Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0
        public n0 messageInfoFor(Class<?> cls) {
            for (o0 o0Var : this.f18770a) {
                if (o0Var.isSupported(cls)) {
                    return o0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public h0() {
        this(a());
    }

    private static o0 a() {
        return new b(w.a(), b());
    }

    private static o0 b() {
        try {
            return (o0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f18768b;
        }
    }

    private static boolean c(n0 n0Var) {
        return n0Var.getSyntax() == z0.PROTO2;
    }

    private static <T> e1<T> d(Class<T> cls, n0 n0Var) {
        return x.class.isAssignableFrom(cls) ? c(n0Var) ? s0.N(cls, n0Var, w0.b(), f0.b(), g1.M(), r.b(), m0.b()) : s0.N(cls, n0Var, w0.b(), f0.b(), g1.M(), null, m0.b()) : c(n0Var) ? s0.N(cls, n0Var, w0.a(), f0.a(), g1.H(), r.a(), m0.a()) : s0.N(cls, n0Var, w0.a(), f0.a(), g1.I(), null, m0.a());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f1
    public <T> e1<T> createSchema(Class<T> cls) {
        g1.J(cls);
        n0 n0VarMessageInfoFor = this.f18769a.messageInfoFor(cls);
        return n0VarMessageInfoFor.isMessageSetWireFormat() ? x.class.isAssignableFrom(cls) ? t0.f(g1.M(), r.b(), n0VarMessageInfoFor.getDefaultInstance()) : t0.f(g1.H(), r.a(), n0VarMessageInfoFor.getDefaultInstance()) : d(cls, n0VarMessageInfoFor);
    }

    private h0(o0 o0Var) {
        this.f18769a = (o0) z.b(o0Var, "messageInfoFactory");
    }
}
