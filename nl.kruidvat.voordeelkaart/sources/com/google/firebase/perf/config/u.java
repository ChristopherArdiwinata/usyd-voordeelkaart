package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends v<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static u f19900a;

    private u() {
    }

    protected static synchronized u f() {
        try {
            if (f19900a == null) {
                f19900a = new u();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f19900a;
    }

    @Override // com.google.firebase.perf.config.v
    protected String a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    @Override // com.google.firebase.perf.config.v
    protected String c() {
        return "fpr_vc_trace_sampling_rate";
    }

    protected Double d() {
        return Double.valueOf(1.0d);
    }

    protected Double e() {
        return Double.valueOf(d().doubleValue() / 1000.0d);
    }
}
