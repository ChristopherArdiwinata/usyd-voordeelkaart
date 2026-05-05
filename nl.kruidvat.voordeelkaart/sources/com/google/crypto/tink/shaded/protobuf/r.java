package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes4.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p<?> f18883a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p<?> f18884b = c();

    static p<?> a() {
        p<?> pVar = f18884b;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p<?> b() {
        return f18883a;
    }

    private static p<?> c() {
        try {
            return (p) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
