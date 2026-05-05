package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class Scope extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f15047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15048b;

    Scope(int i11, String str) {
        q.g(str, "scopeUri must not be null or empty");
        this.f15047a = i11;
        this.f15048b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f15048b.equals(((Scope) obj).f15048b);
        }
        return false;
    }

    @NonNull
    public String f() {
        return this.f15048b;
    }

    public int hashCode() {
        return this.f15048b.hashCode();
    }

    @NonNull
    public String toString() {
        return this.f15048b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int i12 = this.f15047a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.u(parcel, 2, f(), false);
        lq.b.b(parcel, iA);
    }

    public Scope(@NonNull String str) {
        this(1, str);
    }
}
