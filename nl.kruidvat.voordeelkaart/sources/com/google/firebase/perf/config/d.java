package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends v<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f19882a;

    private d() {
    }

    protected static synchronized d e() {
        try {
            if (f19882a == null) {
                f19882a = new d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19882a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // com.google.firebase.perf.config.v
    protected String b() {
        return "experiment_app_start_ttid";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_experiment_app_start_ttid";
    }

    protected Boolean d() {
        return Boolean.FALSE;
    }
}
