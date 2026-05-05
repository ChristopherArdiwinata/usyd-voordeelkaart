package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends v<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static t f19899a;

    private t() {
    }

    public static synchronized t e() {
        try {
            if (f19899a == null) {
                f19899a = new t();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19899a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.TraceEventCountForeground";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_rl_trace_event_count_fg";
    }

    protected Long d() {
        return 300L;
    }
}
