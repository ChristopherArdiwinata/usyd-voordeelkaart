package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0 f7453a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0 f7454b = new l0();

    static k0 a() {
        return f7453a;
    }

    static k0 b() {
        return f7454b;
    }

    private static k0 c() {
        if (a1.f7347d) {
            return null;
        }
        try {
            return (k0) Class.forName("androidx.glance.appwidget.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
