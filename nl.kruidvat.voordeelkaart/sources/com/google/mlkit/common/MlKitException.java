package com.google.mlkit.common;

import androidx.annotation.NonNull;
import kq.q;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class MlKitException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20261a;

    public MlKitException(@NonNull String str, int i11) {
        super(q.g(str, "Provided message must not be empty."));
        this.f20261a = i11;
    }

    public int a() {
        return this.f20261a;
    }

    public MlKitException(@NonNull String str, int i11, Throwable th2) {
        super(q.g(str, "Provided message must not be empty."), th2);
        this.f20261a = i11;
    }
}
