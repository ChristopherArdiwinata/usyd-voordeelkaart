package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes4.dex */
class w implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f18921a = new w();

    private w() {
    }

    public static w a() {
        return f18921a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public boolean isSupported(Class<?> cls) {
        return x.class.isAssignableFrom(cls);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o0
    public n0 messageInfoFor(Class<?> cls) {
        if (!x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (n0) x.r(cls.asSubclass(x.class)).g();
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e11);
        }
    }
}
