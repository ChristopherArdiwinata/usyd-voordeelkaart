package com.modiface.mfemakeupkit.video;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f21132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ByteBuffer f21133b;

    d(int i11, ByteBuffer byteBuffer) {
        this.f21132a = i11;
        this.f21133b = byteBuffer;
    }

    boolean a() {
        return this.f21132a >= 0 && this.f21133b != null;
    }
}
