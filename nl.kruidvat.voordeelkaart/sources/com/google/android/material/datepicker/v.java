package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeSource.java */
/* JADX INFO: loaded from: classes4.dex */
class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v f17658c = new v(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f17659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f17660b;

    private v(Long l11, TimeZone timeZone) {
        this.f17659a = l11;
        this.f17660b = timeZone;
    }

    static v c() {
        return f17658c;
    }

    Calendar a() {
        return b(this.f17660b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l11 = this.f17659a;
        if (l11 != null) {
            calendar.setTimeInMillis(l11.longValue());
        }
        return calendar;
    }
}
