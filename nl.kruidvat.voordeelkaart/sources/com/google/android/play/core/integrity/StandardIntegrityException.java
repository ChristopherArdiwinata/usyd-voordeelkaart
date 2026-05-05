package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class StandardIntegrityException extends ApiException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f18623b;

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f18623b;
    }
}
