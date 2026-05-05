package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Callable f15172f;

    /* synthetic */ z(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f15172f = callable;
    }

    @Override // com.google.android.gms.common.a0
    final String a() {
        try {
            return (String) this.f15172f.call();
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
