package org.bouncycastle.tsp;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class TSPIOException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Throwable f58716a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58716a;
    }
}
