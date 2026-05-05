package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f15934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f15937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ d6 f15938e;

    /* synthetic */ b6(d6 d6Var, String str, long j11, byte[] bArr) {
        Objects.requireNonNull(d6Var);
        this.f15938e = d6Var;
        kq.q.f("health_monitor");
        kq.q.a(j11 > 0);
        this.f15934a = "health_monitor:start";
        this.f15935b = "health_monitor:count";
        this.f15936c = "health_monitor:value";
        this.f15937d = j11;
    }

    private final void c() {
        d6 d6Var = this.f15938e;
        d6Var.h();
        long jA = d6Var.f16952a.e().a();
        SharedPreferences.Editor editorEdit = d6Var.p().edit();
        editorEdit.remove(this.f15935b);
        editorEdit.remove(this.f15936c);
        editorEdit.putLong(this.f15934a, jA);
        editorEdit.apply();
    }

    private final long d() {
        return this.f15938e.p().getLong(this.f15934a, 0L);
    }

    public final void a(String str, long j11) {
        d6 d6Var = this.f15938e;
        d6Var.h();
        if (d() == 0) {
            c();
        }
        if (str == null) {
            str = "";
        }
        SharedPreferences sharedPreferencesP = d6Var.p();
        String str2 = this.f15935b;
        long j12 = sharedPreferencesP.getLong(str2, 0L);
        if (j12 <= 0) {
            SharedPreferences.Editor editorEdit = d6Var.p().edit();
            editorEdit.putString(this.f15936c, str);
            editorEdit.putLong(str2, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = d6Var.f16952a.C().q0().nextLong() & Long.MAX_VALUE;
        long j13 = j12 + 1;
        long j14 = Long.MAX_VALUE / j13;
        SharedPreferences.Editor editorEdit2 = d6Var.p().edit();
        if (jNextLong < j14) {
            editorEdit2.putString(this.f15936c, str);
        }
        editorEdit2.putLong(str2, j13);
        editorEdit2.apply();
    }

    public final Pair b() {
        long jAbs;
        d6 d6Var = this.f15938e;
        d6Var.h();
        d6Var.h();
        long jD = d();
        if (jD == 0) {
            c();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jD - d6Var.f16952a.e().a());
        }
        long j11 = this.f15937d;
        if (jAbs < j11) {
            return null;
        }
        if (jAbs > j11 + j11) {
            c();
            return null;
        }
        String string = d6Var.p().getString(this.f15936c, null);
        long j12 = d6Var.p().getLong(this.f15935b, 0L);
        c();
        return (string == null || j12 <= 0) ? d6.A : new Pair(string, Long.valueOf(j12));
    }
}
