package org.bouncycastle.tsp;

/* JADX INFO: loaded from: classes6.dex */
public class TSPException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Throwable f58715a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58715a;
    }
}
