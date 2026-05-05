package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ya implements hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ya f15774a = new ya();

    private ya() {
    }

    public static ya c() {
        return f15774a;
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final boolean a(Class cls) {
        return db.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final gc b(Class cls) {
        if (!db.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (gc) db.s(cls.asSubclass(db.class)).D(3, null, null);
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e11);
        }
    }
}
