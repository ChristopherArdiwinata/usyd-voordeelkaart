package io.grpc.internal;

import io.grpc.internal.l2;

/* JADX INFO: compiled from: SharedResourcePool.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m2<T> implements p1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l2.d<T> f39341a;

    private m2(l2.d<T> dVar) {
        this.f39341a = dVar;
    }

    public static <T> m2<T> c(l2.d<T> dVar) {
        return new m2<>(dVar);
    }

    @Override // io.grpc.internal.p1
    public T a() {
        return (T) l2.d(this.f39341a);
    }

    @Override // io.grpc.internal.p1
    public T b(Object obj) {
        l2.f(this.f39341a, obj);
        return null;
    }
}
