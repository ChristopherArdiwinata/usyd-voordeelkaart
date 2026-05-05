package org.bouncycastle.tsp.ers;

/* JADX INFO: loaded from: classes6.dex */
public class ERSException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f58717a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58717a;
    }
}
