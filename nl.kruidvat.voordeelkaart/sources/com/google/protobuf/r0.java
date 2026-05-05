package com.google.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes4.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p0 f20479a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p0 f20480b = new q0();

    static p0 a() {
        return f20479a;
    }

    static p0 b() {
        return f20480b;
    }

    private static p0 c() {
        try {
            return (p0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
