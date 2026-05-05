package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends v<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f19881a;

    private c() {
    }

    protected static synchronized c d() {
        try {
            if (f19881a == null) {
                f19881a = new c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19881a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "isEnabled";
    }

    @Override // com.google.firebase.perf.config.v
    protected String b() {
        return "firebase_performance_collection_enabled";
    }
}
