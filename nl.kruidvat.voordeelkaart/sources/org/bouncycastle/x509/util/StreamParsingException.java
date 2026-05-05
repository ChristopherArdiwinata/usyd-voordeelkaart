package org.bouncycastle.x509.util;

/* JADX INFO: loaded from: classes6.dex */
public class StreamParsingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Throwable f58726a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58726a;
    }
}
