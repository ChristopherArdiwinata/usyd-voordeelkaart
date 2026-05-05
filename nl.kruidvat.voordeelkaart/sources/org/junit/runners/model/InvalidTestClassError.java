package org.junit.runners.model;

/* JADX INFO: loaded from: classes6.dex */
public class InvalidTestClassError extends InitializationError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59010a;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f59010a;
    }
}
