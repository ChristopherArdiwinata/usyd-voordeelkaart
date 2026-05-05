package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f58727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58728b;

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.f58727a + ", URL=" + this.f58728b;
    }
}
