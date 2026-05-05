package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends v<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f19880a;

    private b() {
    }

    protected static synchronized b e() {
        try {
            if (f19880a == null) {
                f19880a = new b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19880a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String b() {
        return "firebase_performance_collection_deactivated";
    }

    protected Boolean d() {
        return Boolean.FALSE;
    }
}
