package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: CalendarConstraints.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0254a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final p f17528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final p f17529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final c f17530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f17531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f17533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f17534g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    class C0254a implements Parcelable.Creator<a> {
        C0254a() {
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(@NonNull Parcel parcel) {
            return new a((p) parcel.readParcelable(p.class.getClassLoader()), (p) parcel.readParcelable(p.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (p) parcel.readParcelable(p.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i11) {
            return new a[i11];
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f17535f = w.a(p.i(1900, 0).f17637f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f17536g = w.a(p.i(2100, 11).f17637f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f17537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f17538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f17539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f17540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f17541e;

        b(@NonNull a aVar) {
            this.f17537a = f17535f;
            this.f17538b = f17536g;
            this.f17541e = f.a(Long.MIN_VALUE);
            this.f17537a = aVar.f17528a.f17637f;
            this.f17538b = aVar.f17529b.f17637f;
            this.f17539c = Long.valueOf(aVar.f17531d.f17637f);
            this.f17540d = aVar.f17532e;
            this.f17541e = aVar.f17530c;
        }

        @NonNull
        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f17541e);
            p pVarK = p.k(this.f17537a);
            p pVarK2 = p.k(this.f17538b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l11 = this.f17539c;
            return new a(pVarK, pVarK2, cVar, l11 == null ? null : p.k(l11.longValue()), this.f17540d, null);
        }

        @NonNull
        public b b(long j11) {
            this.f17539c = Long.valueOf(j11);
            return this;
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public interface c extends Parcelable {
        boolean t(long j11);
    }

    /* synthetic */ a(p pVar, p pVar2, c cVar, p pVar3, int i11, C0254a c0254a) {
        this(pVar, pVar2, cVar, pVar3, i11);
    }

    @NonNull
    p A() {
        return this.f17528a;
    }

    int C() {
        return this.f17533f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f17528a.equals(aVar.f17528a) && this.f17529b.equals(aVar.f17529b) && n7.b.a(this.f17531d, aVar.f17531d) && this.f17532e == aVar.f17532e && this.f17530c.equals(aVar.f17530c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17528a, this.f17529b, this.f17531d, Integer.valueOf(this.f17532e), this.f17530c});
    }

    p k(p pVar) {
        return pVar.compareTo(this.f17528a) < 0 ? this.f17528a : pVar.compareTo(this.f17529b) > 0 ? this.f17529b : pVar;
    }

    public c s() {
        return this.f17530c;
    }

    @NonNull
    p u() {
        return this.f17529b;
    }

    int w() {
        return this.f17532e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f17528a, 0);
        parcel.writeParcelable(this.f17529b, 0);
        parcel.writeParcelable(this.f17531d, 0);
        parcel.writeParcelable(this.f17530c, 0);
        parcel.writeInt(this.f17532e);
    }

    int y() {
        return this.f17534g;
    }

    p z() {
        return this.f17531d;
    }

    private a(@NonNull p pVar, @NonNull p pVar2, @NonNull c cVar, p pVar3, int i11) {
        Objects.requireNonNull(pVar, "start cannot be null");
        Objects.requireNonNull(pVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f17528a = pVar;
        this.f17529b = pVar2;
        this.f17531d = pVar3;
        this.f17532e = i11;
        this.f17530c = cVar;
        if (pVar3 != null && pVar.compareTo(pVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (pVar3 != null && pVar3.compareTo(pVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i11 < 0 || i11 > w.i().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f17534g = pVar.E(pVar2) + 1;
        this.f17533f = (pVar2.f17634c - pVar.f17634c) + 1;
    }
}
