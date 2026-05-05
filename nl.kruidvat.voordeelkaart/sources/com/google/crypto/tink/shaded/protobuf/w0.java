package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes4.dex */
final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u0 f18922a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u0 f18923b = new v0();

    static u0 a() {
        return f18922a;
    }

    static u0 b() {
        return f18923b;
    }

    private static u0 c() {
        try {
            return (u0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
