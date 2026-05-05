package com.google.protobuf;

/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes4.dex */
class x implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x f20511a = new x();

    private x() {
    }

    public static x a() {
        return f20511a;
    }

    @Override // com.google.protobuf.t0
    public boolean isSupported(Class<?> cls) {
        return y.class.isAssignableFrom(cls);
    }

    @Override // com.google.protobuf.t0
    public s0 messageInfoFor(Class<?> cls) {
        if (!y.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (s0) y.A(cls.asSubclass(y.class)).n();
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e11);
        }
    }
}
