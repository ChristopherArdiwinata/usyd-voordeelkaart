package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mr.q f15973a;

    c3(mr.q qVar) {
        this.f15973a = qVar;
    }

    static c3 c(String str) {
        return new c3((TextUtils.isEmpty(str) || str.length() > 1) ? mr.q.UNINITIALIZED : d8.j(str.charAt(0)));
    }

    final mr.q a() {
        return this.f15973a;
    }

    final String b() {
        return String.valueOf(d8.m(this.f15973a));
    }
}
