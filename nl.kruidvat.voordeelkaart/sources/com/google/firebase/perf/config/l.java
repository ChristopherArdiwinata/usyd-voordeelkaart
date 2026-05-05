package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends v<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f19891a;

    protected l() {
    }

    protected static synchronized l e() {
        try {
            if (f19891a == null) {
                f19891a = new l();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19891a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_enabled";
    }

    protected Boolean d() {
        return Boolean.TRUE;
    }
}
