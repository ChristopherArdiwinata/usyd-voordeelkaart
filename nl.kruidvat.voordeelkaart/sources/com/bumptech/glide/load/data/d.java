package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: DataFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d<T> {

    /* JADX INFO: compiled from: DataFetcher.java */
    public interface a<T> {
        void c(@NonNull Exception exc);

        void d(T t11);
    }

    @NonNull
    Class<T> a();

    void b();

    void cancel();

    @NonNull
    jn.a e();

    void f(@NonNull com.bumptech.glide.g gVar, @NonNull a<? super T> aVar);
}
