package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends v<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f19886a;

    private g() {
    }

    public static synchronized g e() {
        try {
            if (f19886a == null) {
                f19886a = new g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19886a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.NetworkEventCountBackground";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_rl_network_event_count_bg";
    }

    protected Long d() {
        return 70L;
    }
}
