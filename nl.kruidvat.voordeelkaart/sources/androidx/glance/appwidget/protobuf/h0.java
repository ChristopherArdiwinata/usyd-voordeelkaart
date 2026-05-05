package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes3.dex */
final class h0 implements f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o0 f7409b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f7410a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    class a implements o0 {
        a() {
        }

        @Override // androidx.glance.appwidget.protobuf.o0
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // androidx.glance.appwidget.protobuf.o0
        public n0 messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7411a;

        static {
            int[] iArr = new int[z0.values().length];
            f7411a = iArr;
            try {
                iArr[z0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class c implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o0[] f7412a;

        c(o0... o0VarArr) {
            this.f7412a = o0VarArr;
        }

        @Override // androidx.glance.appwidget.protobuf.o0
        public boolean isSupported(Class<?> cls) {
            for (o0 o0Var : this.f7412a) {
                if (o0Var.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.glance.appwidget.protobuf.o0
        public n0 messageInfoFor(Class<?> cls) {
            for (o0 o0Var : this.f7412a) {
                if (o0Var.isSupported(cls)) {
                    return o0Var.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public h0() {
        this(b());
    }

    private static boolean a(n0 n0Var) {
        return b.f7411a[n0Var.getSyntax().ordinal()] != 1;
    }

    private static o0 b() {
        return new c(v.a(), c());
    }

    private static o0 c() {
        if (a1.f7347d) {
            return f7409b;
        }
        try {
            return (o0) Class.forName("androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f7409b;
        }
    }

    private static <T> e1<T> d(Class<T> cls, n0 n0Var) {
        if (e(cls)) {
            return s0.H(cls, n0Var, w0.b(), f0.b(), g1.L(), a(n0Var) ? q.b() : null, m0.b());
        }
        u0 u0VarA = w0.a();
        o<?> oVarA = null;
        d0 d0VarA = f0.a();
        k1<?, ?> k1VarK = g1.K();
        if (a(n0Var)) {
            oVarA = q.a();
        }
        return s0.H(cls, n0Var, u0VarA, d0VarA, k1VarK, oVarA, m0.a());
    }

    private static boolean e(Class<?> cls) {
        return a1.f7347d || w.class.isAssignableFrom(cls);
    }

    @Override // androidx.glance.appwidget.protobuf.f1
    public <T> e1<T> createSchema(Class<T> cls) {
        g1.H(cls);
        n0 n0VarMessageInfoFor = this.f7410a.messageInfoFor(cls);
        return n0VarMessageInfoFor.isMessageSetWireFormat() ? e(cls) ? t0.e(g1.L(), q.b(), n0VarMessageInfoFor.getDefaultInstance()) : t0.e(g1.K(), q.a(), n0VarMessageInfoFor.getDefaultInstance()) : d(cls, n0VarMessageInfoFor);
    }

    private h0(o0 o0Var) {
        this.f7410a = (o0) y.b(o0Var, "messageInfoFactory");
    }
}
