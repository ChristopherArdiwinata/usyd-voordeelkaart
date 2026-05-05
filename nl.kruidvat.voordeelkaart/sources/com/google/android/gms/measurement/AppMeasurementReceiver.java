package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import mr.m;
import mr.n;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementReceiver extends u8.a implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f15858c;

    @Override // mr.m
    public void a(@NonNull Context context, @NonNull Intent intent) {
        u8.a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.f15858c == null) {
            this.f15858c = new n(this);
        }
        this.f15858c.a(context, intent);
    }
}
