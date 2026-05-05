package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import sr.e;
import sr.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public class NativeOnCompleteListener implements e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16967a;

    @Override // sr.e
    public void a(@NonNull j<Object> jVar) {
        Object objL;
        String message;
        Exception excK;
        if (jVar.p()) {
            objL = jVar.l();
            message = null;
        } else if (jVar.n() || (excK = jVar.k()) == null) {
            objL = null;
            message = null;
        } else {
            message = excK.getMessage();
            objL = null;
        }
        nativeOnComplete(this.f16967a, objL, jVar.p(), jVar.n(), message);
    }

    public native void nativeOnComplete(long j11, Object obj, boolean z11, boolean z12, String str);
}
