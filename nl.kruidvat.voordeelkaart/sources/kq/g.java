package kq;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import kq.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class g extends lq.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new h1();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Scope[] f45353o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final hq.c[] f45354p = new hq.c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f45355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f45356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f45357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f45358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IBinder f45359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Scope[] f45360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bundle f45361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Account f45362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    hq.c[] f45363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    hq.c[] f45364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f45365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f45366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f45367m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f45368n;

    g(int i11, int i12, int i13, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, hq.c[] cVarArr, hq.c[] cVarArr2, boolean z11, int i14, boolean z12, String str2) {
        scopeArr = scopeArr == null ? f45353o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        cVarArr = cVarArr == null ? f45354p : cVarArr;
        cVarArr2 = cVarArr2 == null ? f45354p : cVarArr2;
        this.f45355a = i11;
        this.f45356b = i12;
        this.f45357c = i13;
        if ("com.google.android.gms".equals(str)) {
            this.f45358d = "com.google.android.gms";
        } else {
            this.f45358d = str;
        }
        if (i11 < 2) {
            this.f45362h = iBinder != null ? a.C(k.a.A(iBinder)) : null;
        } else {
            this.f45359e = iBinder;
            this.f45362h = account;
        }
        this.f45360f = scopeArr;
        this.f45361g = bundle;
        this.f45363i = cVarArr;
        this.f45364j = cVarArr2;
        this.f45365k = z11;
        this.f45366l = i14;
        this.f45367m = z12;
        this.f45368n = str2;
    }

    public String f() {
        return this.f45368n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        h1.a(this, parcel, i11);
    }
}
