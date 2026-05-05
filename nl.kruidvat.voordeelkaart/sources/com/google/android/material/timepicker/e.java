package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: TimeModel.java */
/* JADX INFO: loaded from: classes4.dex */
class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f18581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f18582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f18583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f18584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f18585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f18586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f18587g;

    /* JADX INFO: compiled from: TimeModel.java */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i11) {
            return new e[i11];
        }
    }

    public e(int i11, int i12, int i13, int i14) {
        this.f18584d = i11;
        this.f18585e = i12;
        this.f18586f = i13;
        this.f18583c = i14;
        this.f18587g = f(i11);
        this.f18581a = new b(59);
        this.f18582b = new b(i14 == 1 ? 23 : 12);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return e(resources, charSequence, "%02d");
    }

    public static String e(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int f(int i11) {
        return i11 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f18584d == eVar.f18584d && this.f18585e == eVar.f18585e && this.f18583c == eVar.f18583c && this.f18586f == eVar.f18586f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18583c), Integer.valueOf(this.f18584d), Integer.valueOf(this.f18585e), Integer.valueOf(this.f18586f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f18584d);
        parcel.writeInt(this.f18585e);
        parcel.writeInt(this.f18586f);
        parcel.writeInt(this.f18583c);
    }

    protected e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
