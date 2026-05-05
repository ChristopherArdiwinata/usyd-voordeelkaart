package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f15113f;

    o(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f15113f = bArr;
    }

    @Override // com.google.android.gms.common.n
    final byte[] C() {
        return this.f15113f;
    }
}
