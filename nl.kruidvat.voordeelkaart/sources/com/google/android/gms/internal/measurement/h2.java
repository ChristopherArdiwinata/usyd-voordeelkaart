package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h2 extends lq.a {
    public static final Parcelable.Creator<h2> CREATOR = new i2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f15400c;

    public h2(int i11, String str, Intent intent) {
        this.f15398a = i11;
        this.f15399b = str;
        this.f15400c = intent;
    }

    public static h2 f(Activity activity) {
        return new h2(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.f15398a == h2Var.f15398a && Objects.equals(this.f15399b, h2Var.f15399b) && Objects.equals(this.f15400c, h2Var.f15400c);
    }

    public final int hashCode() {
        return this.f15398a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int i12 = this.f15398a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.u(parcel, 2, this.f15399b, false);
        lq.b.t(parcel, 3, this.f15400c, i11, false);
        lq.b.b(parcel, iA);
    }
}
