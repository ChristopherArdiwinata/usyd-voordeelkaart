package com.google.firebase.perf.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Timer.java */
/* JADX INFO: loaded from: classes4.dex */
public class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20015b;

    /* JADX INFO: compiled from: Timer.java */
    class a implements Parcelable.Creator<l> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i11) {
            return new l[i11];
        }
    }

    /* synthetic */ l(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static long a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    public static l k(long j11) {
        long micros = TimeUnit.MILLISECONDS.toMicros(j11);
        return new l(u() + (micros - a()), micros);
    }

    private static long u() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        return this.f20014a + f();
    }

    public long f() {
        return g(new l());
    }

    public long g(@NonNull l lVar) {
        return lVar.f20015b - this.f20015b;
    }

    public long i() {
        return this.f20014a;
    }

    public void s() {
        this.f20014a = u();
        this.f20015b = a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f20014a);
        parcel.writeLong(this.f20015b);
    }

    public l() {
        this(u(), a());
    }

    l(long j11, long j12) {
        this.f20014a = j11;
        this.f20015b = j12;
    }

    private l(Parcel parcel) {
        this(parcel.readLong(), parcel.readLong());
    }
}
