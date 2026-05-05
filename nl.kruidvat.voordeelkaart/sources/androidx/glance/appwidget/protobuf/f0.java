package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: ListFieldSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d0 f7366a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d0 f7367b = new e0();

    static d0 a() {
        return f7366a;
    }

    static d0 b() {
        return f7367b;
    }

    private static d0 c() {
        if (a1.f7347d) {
            return null;
        }
        try {
            return (d0) Class.forName("androidx.glance.appwidget.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
