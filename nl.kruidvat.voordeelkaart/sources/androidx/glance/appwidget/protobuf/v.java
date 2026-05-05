package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes3.dex */
class v implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v f7525a = new v();

    private v() {
    }

    public static v a() {
        return f7525a;
    }

    @Override // androidx.glance.appwidget.protobuf.o0
    public boolean isSupported(Class<?> cls) {
        return w.class.isAssignableFrom(cls);
    }

    @Override // androidx.glance.appwidget.protobuf.o0
    public n0 messageInfoFor(Class<?> cls) {
        if (!w.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (n0) w.t(cls.asSubclass(w.class)).i();
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e11);
        }
    }
}
