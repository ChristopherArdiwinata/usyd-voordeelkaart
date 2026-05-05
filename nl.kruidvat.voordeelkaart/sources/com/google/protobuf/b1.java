package com.google.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes4.dex */
final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z0 f20293a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z0 f20294b = new a1();

    static z0 a() {
        return f20293a;
    }

    static z0 b() {
        return f20294b;
    }

    private static z0 c() {
        try {
            return (z0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
