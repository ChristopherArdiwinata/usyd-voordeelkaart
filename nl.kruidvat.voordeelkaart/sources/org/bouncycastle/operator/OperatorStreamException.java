package org.bouncycastle.operator;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class OperatorStreamException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f58711a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58711a;
    }
}
