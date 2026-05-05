package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends v<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static j f19889a;

    private j() {
    }

    public static synchronized j e() {
        try {
            if (f19889a == null) {
                f19889a = new j();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19889a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.TimeLimitSec";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_rl_time_limit_sec";
    }

    protected Long d() {
        return 600L;
    }
}
