package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.e;
import java.util.Map;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends lq.a {
    public static final Parcelable.Creator<p0> CREATOR = new q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f19789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f19790b;

    public p0(Bundle bundle) {
        this.f19789a = bundle;
    }

    @NonNull
    public Map<String, String> f() {
        if (this.f19790b == null) {
            this.f19790b = e.a.a(this.f19789a);
        }
        return this.f19790b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        q0.c(this, parcel, i11);
    }
}
