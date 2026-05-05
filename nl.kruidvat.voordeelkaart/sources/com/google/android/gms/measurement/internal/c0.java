package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f15960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f15961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f15962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f15963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f15964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f15965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f15966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Long f15967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f15968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Long f15969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Boolean f15970k;

    c0(String str, String str2, long j11, long j12, long j13, long j14, long j15, Long l11, Long l12, Long l13, Boolean bool) {
        kq.q.f(str);
        kq.q.f(str2);
        kq.q.a(j11 >= 0);
        kq.q.a(j12 >= 0);
        kq.q.a(j13 >= 0);
        kq.q.a(j15 >= 0);
        this.f15960a = str;
        this.f15961b = str2;
        this.f15962c = j11;
        this.f15963d = j12;
        this.f15964e = j13;
        this.f15965f = j14;
        this.f15966g = j15;
        this.f15967h = l11;
        this.f15968i = l12;
        this.f15969j = l13;
        this.f15970k = bool;
    }

    final c0 a(long j11) {
        return new c0(this.f15960a, this.f15961b, this.f15962c, this.f15963d, this.f15964e, j11, this.f15966g, this.f15967h, this.f15968i, this.f15969j, this.f15970k);
    }

    final c0 b(long j11, long j12) {
        return new c0(this.f15960a, this.f15961b, this.f15962c, this.f15963d, this.f15964e, this.f15965f, j11, Long.valueOf(j12), this.f15968i, this.f15969j, this.f15970k);
    }

    final c0 c(Long l11, Long l12, Boolean bool) {
        return new c0(this.f15960a, this.f15961b, this.f15962c, this.f15963d, this.f15964e, this.f15965f, this.f15966g, this.f15967h, l11, l12, bool);
    }
}
