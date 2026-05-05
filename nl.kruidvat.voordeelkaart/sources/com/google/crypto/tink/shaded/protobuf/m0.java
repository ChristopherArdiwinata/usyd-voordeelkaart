package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes4.dex */
final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0 f18838a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0 f18839b = new l0();

    static k0 a() {
        return f18838a;
    }

    static k0 b() {
        return f18839b;
    }

    private static k0 c() {
        try {
            return (k0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
