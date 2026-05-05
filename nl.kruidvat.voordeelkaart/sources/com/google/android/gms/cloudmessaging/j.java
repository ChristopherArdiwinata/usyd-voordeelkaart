package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f15015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final sr.k f15016b = new sr.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f15017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f15018d;

    j(int i11, int i12, Bundle bundle) {
        this.f15015a = i11;
        this.f15017c = i12;
        this.f15018d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + zztVar.toString());
        }
        this.f15016b.b(zztVar);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f15016b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f15017c + " id=" + this.f15015a + " oneWay=" + b() + "}";
    }
}
