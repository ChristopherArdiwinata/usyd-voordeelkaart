package io.grpc;

import c30.g0;
import io.grpc.q;

/* JADX INFO: compiled from: ForwardingChannelBuilder2.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f<T extends q<T>> extends q<T> {
    protected f() {
    }

    @Override // io.grpc.q
    public g0 a() {
        return e().a();
    }

    protected abstract q<?> e();

    public String toString() {
        return ct.i.c(this).d("delegate", e()).toString();
    }
}
