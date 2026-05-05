package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaf extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectionResult f15111a;

    public zzaf(ConnectionResult connectionResult) {
        q.b(connectionResult.y(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f15111a = connectionResult;
    }
}
