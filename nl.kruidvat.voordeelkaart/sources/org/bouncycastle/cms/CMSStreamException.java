package org.bouncycastle.cms;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class CMSStreamException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f58671a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f58671a;
    }
}
