package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import kq.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ConnectionResult extends lq.a {
    public static final int SUCCESS = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f15025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f15027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f15028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f15029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public static final ConnectionResult f15024f = new ConnectionResult(0);

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new g();

    ConnectionResult(int i11, int i12, PendingIntent pendingIntent, String str, Integer num) {
        this.f15025a = i11;
        this.f15026b = i12;
        this.f15027c = pendingIntent;
        this.f15028d = str;
        this.f15029e = num;
    }

    @NonNull
    static String C(int i11) {
        if (i11 == 99) {
            return "UNFINISHED";
        }
        if (i11 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i11) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i11) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i11);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public boolean A() {
        return this.f15026b == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f15026b == connectionResult.f15026b && kq.p.a(this.f15027c, connectionResult.f15027c) && kq.p.a(this.f15028d, connectionResult.f15028d) && kq.p.a(this.f15029e, connectionResult.f15029e);
    }

    public Integer f() {
        return this.f15029e;
    }

    public int g() {
        return this.f15026b;
    }

    public int hashCode() {
        return kq.p.b(Integer.valueOf(this.f15026b), this.f15027c, this.f15028d, this.f15029e);
    }

    public String i() {
        return this.f15028d;
    }

    @NonNull
    public String toString() {
        p.a aVarC = kq.p.c(this);
        aVarC.a("statusCode", C(this.f15026b));
        aVarC.a("resolution", this.f15027c);
        aVarC.a("message", this.f15028d);
        aVarC.a("clientMethodKey", this.f15029e);
        return aVarC.toString();
    }

    public PendingIntent w() {
        return this.f15027c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int i12 = this.f15025a;
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i12);
        lq.b.n(parcel, 2, g());
        lq.b.t(parcel, 3, w(), i11, false);
        lq.b.u(parcel, 4, i(), false);
        lq.b.q(parcel, 5, f(), false);
        lq.b.b(parcel, iA);
    }

    public boolean y() {
        return (this.f15026b == 0 || this.f15027c == null) ? false : true;
    }

    public ConnectionResult(int i11) {
        this(i11, null, null);
    }

    public ConnectionResult(int i11, PendingIntent pendingIntent) {
        this(i11, pendingIntent, null);
    }

    public ConnectionResult(int i11, PendingIntent pendingIntent, String str) {
        this(1, i11, pendingIntent, str, null);
    }

    public ConnectionResult(int i11, PendingIntent pendingIntent, String str, Integer num) {
        this(1, i11, pendingIntent, str, num);
    }
}
