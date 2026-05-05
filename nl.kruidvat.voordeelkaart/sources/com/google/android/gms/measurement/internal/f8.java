package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f16171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Boolean f16172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f16173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.gms.internal.measurement.f2 f16174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f16175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Long f16176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f16177g;

    public f8(Context context, com.google.android.gms.internal.measurement.f2 f2Var, Long l11) {
        this.f16175e = true;
        kq.q.l(context);
        Context applicationContext = context.getApplicationContext();
        kq.q.l(applicationContext);
        this.f16171a = applicationContext;
        this.f16176f = l11;
        if (f2Var != null) {
            this.f16174d = f2Var;
            this.f16175e = f2Var.f15360c;
            this.f16173c = f2Var.f15359b;
            this.f16177g = f2Var.f15362e;
            Bundle bundle = f2Var.f15361d;
            if (bundle != null) {
                this.f16172b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
