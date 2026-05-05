package com.google.android.material.datepicker;

import android.content.Context;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: DateStrings.java */
/* JADX INFO: loaded from: classes4.dex */
class e {
    static String a(Context context, long j11, boolean z11, boolean z12, boolean z13) {
        String strD = d(j11);
        if (z11) {
            strD = String.format(context.getString(xr.j.f88018q), strD);
        }
        return z12 ? String.format(context.getString(xr.j.f88017p), strD) : z13 ? String.format(context.getString(xr.j.f88014m), strD) : strD;
    }

    static String b(long j11) {
        return c(j11, Locale.getDefault());
    }

    static String c(long j11, Locale locale) {
        return w.d(locale).format(new Date(j11));
    }

    static String d(long j11) {
        return i(j11) ? b(j11) : g(j11);
    }

    static String e(Context context, int i11) {
        return w.g().get(1) == i11 ? String.format(context.getString(xr.j.f88015n), Integer.valueOf(i11)) : String.format(context.getString(xr.j.f88016o), Integer.valueOf(i11));
    }

    static String f(long j11) {
        return w.k(Locale.getDefault()).format(new Date(j11));
    }

    static String g(long j11) {
        return h(j11, Locale.getDefault());
    }

    static String h(long j11, Locale locale) {
        return w.l(locale).format(new Date(j11));
    }

    private static boolean i(long j11) {
        Calendar calendarG = w.g();
        Calendar calendarI = w.i();
        calendarI.setTimeInMillis(j11);
        return calendarG.get(1) == calendarI.get(1);
    }
}
