package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import sr.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th2) {
        super(str, th2);
    }

    @NonNull
    public static IllegalStateException a(@NonNull j<?> jVar) {
        if (!jVar.o()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excK = jVar.k();
        return new DuplicateTaskCompletionException("Complete with: ".concat(excK != null ? "failure" : jVar.p() ? "result ".concat(String.valueOf(jVar.l())) : jVar.n() ? "cancellation" : "unknown issue"), excK);
    }
}
