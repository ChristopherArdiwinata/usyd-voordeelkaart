package com.google.android.gms.common.api.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f15097a;

    /* synthetic */ c(BasePendingResult basePendingResult, byte[] bArr) {
        Objects.requireNonNull(basePendingResult);
        this.f15097a = basePendingResult;
    }

    protected final void finalize() throws Throwable {
        BasePendingResult.g(this.f15097a.h());
        super.finalize();
    }
}
