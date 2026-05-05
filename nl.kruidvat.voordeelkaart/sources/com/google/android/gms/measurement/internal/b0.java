package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f15915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f15916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f15917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f15918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f15919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final e0 f15920f;

    b0(w6 w6Var, String str, String str2, String str3, long j11, long j12, Bundle bundle) {
        e0 e0Var;
        kq.q.f(str2);
        kq.q.f(str3);
        this.f15915a = str2;
        this.f15916b = str3;
        this.f15917c = true == TextUtils.isEmpty(str) ? null : str;
        this.f15918d = j11;
        this.f15919e = j12;
        if (j12 != 0 && j12 > j11) {
            w6Var.a().r().b("Event created with reverse previous/current timestamps. appId", p5.x(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            e0Var = new e0(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    w6Var.a().o().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objS = w6Var.C().s(next, bundle2.get(next));
                    if (objS == null) {
                        w6Var.a().r().b("Param value can't be null", w6Var.D().b(next));
                        it.remove();
                    } else {
                        w6Var.C().A(bundle2, next, objS);
                    }
                }
            }
            e0Var = new e0(bundle2);
        }
        this.f15920f = e0Var;
    }

    final b0 a(w6 w6Var, long j11) {
        return new b0(w6Var, this.f15917c, this.f15915a, this.f15916b, this.f15918d, j11, this.f15920f);
    }

    public final String toString() {
        String string = this.f15920f.toString();
        String str = this.f15915a;
        int length = String.valueOf(str).length();
        String str2 = this.f15916b;
        StringBuilder sb2 = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        sb2.append("Event{appId='");
        sb2.append(str);
        sb2.append("', name='");
        sb2.append(str2);
        sb2.append("', params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }

    private b0(w6 w6Var, String str, String str2, String str3, long j11, long j12, e0 e0Var) {
        kq.q.f(str2);
        kq.q.f(str3);
        kq.q.l(e0Var);
        this.f15915a = str2;
        this.f15916b = str3;
        this.f15917c = true == TextUtils.isEmpty(str) ? null : str;
        this.f15918d = j11;
        this.f15919e = j12;
        if (j12 != 0 && j12 > j11) {
            w6Var.a().r().c("Event created with reverse previous/current timestamps. appId, name", p5.x(str2), p5.x(str3));
        }
        this.f15920f = e0Var;
    }
}
