package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: classes4.dex */
final class p implements Comparable<p>, Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Calendar f17632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f17633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f17634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f17635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f17636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f17637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f17638g;

    /* JADX INFO: compiled from: Month.java */
    class a implements Parcelable.Creator<p> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p createFromParcel(@NonNull Parcel parcel) {
            return p.i(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p[] newArray(int i11) {
            return new p[i11];
        }
    }

    private p(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = w.c(calendar);
        this.f17632a = calendarC;
        this.f17633b = calendarC.get(2);
        this.f17634c = calendarC.get(1);
        this.f17635d = calendarC.getMaximum(7);
        this.f17636e = calendarC.getActualMaximum(5);
        this.f17637f = calendarC.getTimeInMillis();
    }

    @NonNull
    static p i(int i11, int i12) {
        Calendar calendarI = w.i();
        calendarI.set(1, i11);
        calendarI.set(2, i12);
        return new p(calendarI);
    }

    @NonNull
    static p k(long j11) {
        Calendar calendarI = w.i();
        calendarI.setTimeInMillis(j11);
        return new p(calendarI);
    }

    @NonNull
    static p s() {
        return new p(w.g());
    }

    long C() {
        return this.f17632a.getTimeInMillis();
    }

    @NonNull
    p D(int i11) {
        Calendar calendarC = w.c(this.f17632a);
        calendarC.add(2, i11);
        return new p(calendarC);
    }

    int E(@NonNull p pVar) {
        if (this.f17632a instanceof GregorianCalendar) {
            return ((pVar.f17634c - this.f17634c) * 12) + (pVar.f17633b - this.f17633b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull p pVar) {
        return this.f17632a.compareTo(pVar.f17632a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f17633b == pVar.f17633b && this.f17634c == pVar.f17634c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17633b), Integer.valueOf(this.f17634c)});
    }

    int u(int i11) {
        int i12 = this.f17632a.get(7);
        if (i11 <= 0) {
            i11 = this.f17632a.getFirstDayOfWeek();
        }
        int i13 = i12 - i11;
        return i13 < 0 ? i13 + this.f17635d : i13;
    }

    long w(int i11) {
        Calendar calendarC = w.c(this.f17632a);
        calendarC.set(5, i11);
        return calendarC.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.f17634c);
        parcel.writeInt(this.f17633b);
    }

    int y(long j11) {
        Calendar calendarC = w.c(this.f17632a);
        calendarC.setTimeInMillis(j11);
        return calendarC.get(5);
    }

    @NonNull
    String z() {
        if (this.f17638g == null) {
            this.f17638g = e.f(this.f17632a.getTimeInMillis());
        }
        return this.f17638g;
    }
}
