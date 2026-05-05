package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes3.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o<?> f7490a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o<?> f7491b = c();

    static o<?> a() {
        o<?> oVar = f7491b;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static o<?> b() {
        return f7490a;
    }

    private static o<?> c() {
        if (a1.f7347d) {
            return null;
        }
        try {
            return (o) Class.forName("androidx.glance.appwidget.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
