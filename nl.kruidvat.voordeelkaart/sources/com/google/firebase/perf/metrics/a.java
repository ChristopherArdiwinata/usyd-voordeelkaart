package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Counter.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0269a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f19947b;

    /* JADX INFO: renamed from: com.google.firebase.perf.metrics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Counter.java */
    class C0269a implements Parcelable.Creator<a> {
        C0269a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i11) {
            return new a[i11];
        }
    }

    /* synthetic */ a(Parcel parcel, C0269a c0269a) {
        this(parcel);
    }

    long a() {
        return this.f19947b.get();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    String e() {
        return this.f19946a;
    }

    public void f(long j11) {
        this.f19947b.addAndGet(j11);
    }

    void g(long j11) {
        this.f19947b.set(j11);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f19946a);
        parcel.writeLong(this.f19947b.get());
    }

    public a(@NonNull String str) {
        this.f19946a = str;
        this.f19947b = new AtomicLong(0L);
    }

    private a(Parcel parcel) {
        this.f19946a = parcel.readString();
        this.f19947b = new AtomicLong(parcel.readLong());
    }
}
