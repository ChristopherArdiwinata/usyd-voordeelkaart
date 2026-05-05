package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.util.l;
import iq.f;
import kq.p;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class Status extends lq.a implements f, ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f15059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConnectionResult f15060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final Status f15049e = new Status(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public static final Status f15050f = new Status(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public static final Status f15051g = new Status(14);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public static final Status f15052h = new Status(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public static final Status f15053i = new Status(15);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public static final Status f15054j = new Status(16);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public static final Status f15055k = new Status(17);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public static final Status f15056l = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new e();

    Status(int i11, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f15057a = i11;
        this.f15058b = str;
        this.f15059c = pendingIntent;
        this.f15060d = connectionResult;
    }

    public boolean A() {
        return this.f15057a <= 0;
    }

    public void C(@NonNull Activity activity, int i11) throws IntentSender.SendIntentException {
        if (y()) {
            Bundle bundle = l.i() ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            PendingIntent pendingIntent = this.f15059c;
            q.l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i11, null, 0, 0, 0, bundle);
        }
    }

    @NonNull
    public final String D() {
        String str = this.f15058b;
        return str != null ? str : iq.a.a(this.f15057a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f15057a == status.f15057a && p.a(this.f15058b, status.f15058b) && p.a(this.f15059c, status.f15059c) && p.a(this.f15060d, status.f15060d);
    }

    public ConnectionResult f() {
        return this.f15060d;
    }

    public PendingIntent g() {
        return this.f15059c;
    }

    public int hashCode() {
        return p.b(Integer.valueOf(this.f15057a), this.f15058b, this.f15059c, this.f15060d);
    }

    public int i() {
        return this.f15057a;
    }

    @NonNull
    public String toString() {
        p.a aVarC = p.c(this);
        aVarC.a("statusCode", D());
        aVarC.a("resolution", this.f15059c);
        return aVarC.toString();
    }

    public String w() {
        return this.f15058b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i());
        lq.b.u(parcel, 2, w(), false);
        lq.b.t(parcel, 3, this.f15059c, i11, false);
        lq.b.t(parcel, 4, f(), i11, false);
        lq.b.b(parcel, iA);
    }

    public boolean y() {
        return this.f15059c != null;
    }

    public Status(int i11) {
        this(i11, (String) null);
    }

    public Status(@NonNull ConnectionResult connectionResult, @NonNull String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i11, String str) {
        this(i11, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(@NonNull ConnectionResult connectionResult, @NonNull String str, int i11) {
        this(i11, str, connectionResult.w(), connectionResult);
    }

    public Status(int i11, String str, PendingIntent pendingIntent) {
        this(i11, str, pendingIntent, null);
    }

    @Override // iq.f
    @NonNull
    public Status a() {
        return this;
    }
}
