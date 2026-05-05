package com.google.firebase.perf.util;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Rate.java */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeUnit f20011c;

    /* JADX INFO: compiled from: Rate.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20012a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f20012a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20012a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20012a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public i(long j11, long j12, TimeUnit timeUnit) {
        this.f20009a = j11;
        this.f20010b = j12;
        this.f20011c = timeUnit;
    }

    public double a() {
        int i11 = a.f20012a[this.f20011c.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? this.f20009a / this.f20011c.toSeconds(this.f20010b) : (this.f20009a / this.f20010b) * TimeUnit.SECONDS.toMillis(1L) : (this.f20009a / this.f20010b) * TimeUnit.SECONDS.toMicros(1L) : (this.f20009a / this.f20010b) * TimeUnit.SECONDS.toNanos(1L);
    }
}
