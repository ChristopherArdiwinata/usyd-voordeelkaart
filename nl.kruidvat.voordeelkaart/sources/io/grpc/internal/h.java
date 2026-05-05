package io.grpc.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: AtomicLongCounter.java */
/* JADX INFO: loaded from: classes5.dex */
final class h implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f39186a = new AtomicLong();

    h() {
    }

    @Override // io.grpc.internal.e1
    public void add(long j11) {
        this.f39186a.getAndAdd(j11);
    }
}
