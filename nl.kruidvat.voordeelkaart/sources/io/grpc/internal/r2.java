package io.grpc.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: TimeProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public interface r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r2 f39463a = new a();

    /* JADX INFO: compiled from: TimeProvider.java */
    class a implements r2 {
        a() {
        }

        @Override // io.grpc.internal.r2
        public long a() {
            return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        }
    }

    long a();
}
