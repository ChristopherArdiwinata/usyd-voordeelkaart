package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.io.File;
import nn.a;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: classes3.dex */
class e<DataType> implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jn.d<DataType> f14122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f14123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jn.g f14124c;

    e(jn.d<DataType> dVar, DataType datatype, jn.g gVar) {
        this.f14122a = dVar;
        this.f14123b = datatype;
        this.f14124c = gVar;
    }

    @Override // nn.a.b
    public boolean a(@NonNull File file) {
        return this.f14122a.a(this.f14123b, file, this.f14124c);
    }
}
