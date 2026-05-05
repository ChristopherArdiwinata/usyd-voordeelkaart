package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends v<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static p f19895a;

    private p() {
    }

    public static synchronized p e() {
        try {
            if (f19895a == null) {
                f19895a = new p();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19895a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    @Override // com.google.firebase.perf.config.v
    protected String b() {
        return "sessions_memory_capture_frequency_bg_ms";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_session_gauge_memory_capture_frequency_bg_ms";
    }

    protected Long d() {
        return 0L;
    }
}
