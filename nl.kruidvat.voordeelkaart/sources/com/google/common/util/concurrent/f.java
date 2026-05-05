package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ListenableFuture.java */
/* JADX INFO: loaded from: classes4.dex */
public interface f<V> extends Future<V> {
    void h(Runnable runnable, Executor executor);
}
