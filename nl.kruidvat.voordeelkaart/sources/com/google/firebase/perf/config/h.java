package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends v<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f19887a;

    private h() {
    }

    public static synchronized h e() {
        try {
            if (f19887a == null) {
                f19887a = new h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19887a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.NetworkEventCountForeground";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_rl_network_event_count_fg";
    }

    protected Long d() {
        return 700L;
    }
}
