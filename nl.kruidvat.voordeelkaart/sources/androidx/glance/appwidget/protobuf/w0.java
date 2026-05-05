package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u0 f7536a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u0 f7537b = new v0();

    static u0 a() {
        return f7536a;
    }

    static u0 b() {
        return f7537b;
    }

    private static u0 c() {
        if (a1.f7347d) {
            return null;
        }
        try {
            return (u0) Class.forName("androidx.glance.appwidget.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
