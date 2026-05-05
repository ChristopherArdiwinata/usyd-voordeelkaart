package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class IntegrityServiceException extends ApiException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f18622b;

    IntegrityServiceException(int i11, Throwable th2) {
        super(new Status(i11, String.format(Locale.ROOT, "Integrity API error (%d): %s.", Integer.valueOf(i11), ws.a.a(i11))));
        if (i11 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f18622b = th2;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f18622b;
    }
}
