package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.util.e;
import com.google.android.gms.common.util.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kq.q;
import lq.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GoogleSignInAccount extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public static final e f14986m = h.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f14990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri f14991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f14992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f14993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f14994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List f14995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f14996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f14997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f14998l = new HashSet();

    GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j11, String str6, List list, String str7, String str8) {
        this.f14987a = str;
        this.f14988b = str2;
        this.f14989c = str3;
        this.f14990d = str4;
        this.f14991e = uri;
        this.f14992f = str5;
        this.f14993g = j11;
        this.f14994h = str6;
        this.f14995i = list;
        this.f14996j = str7;
        this.f14997k = str8;
    }

    public static GoogleSignInAccount J(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j11 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            hashSet.add(new Scope(jSONArray.getString(i11)));
        }
        GoogleSignInAccount googleSignInAccountK = K(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j11), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountK.f14992f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountK;
    }

    @NonNull
    public static GoogleSignInAccount K(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l11, @NonNull String str7, @NonNull Set set) {
        return new GoogleSignInAccount(str, str2, str3, str4, uri, null, l11.longValue(), q.f(str7), new ArrayList((Collection) q.l(set)), str5, str6);
    }

    public String A() {
        return this.f14987a;
    }

    public String C() {
        return this.f14988b;
    }

    public Uri D() {
        return this.f14991e;
    }

    @NonNull
    public Set<Scope> H() {
        HashSet hashSet = new HashSet(this.f14995i);
        hashSet.addAll(this.f14998l);
        return hashSet;
    }

    public String I() {
        return this.f14992f;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f14994h.equals(this.f14994h) && googleSignInAccount.H().equals(H());
    }

    public Account f() {
        String str = this.f14989c;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public String g() {
        return this.f14990d;
    }

    public int hashCode() {
        return ((this.f14994h.hashCode() + 527) * 31) + H().hashCode();
    }

    public String i() {
        return this.f14989c;
    }

    public String w() {
        return this.f14997k;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = b.a(parcel);
        b.u(parcel, 2, A(), false);
        b.u(parcel, 3, C(), false);
        b.u(parcel, 4, i(), false);
        b.u(parcel, 5, g(), false);
        b.t(parcel, 6, D(), i11, false);
        b.u(parcel, 7, I(), false);
        b.r(parcel, 8, this.f14993g);
        b.u(parcel, 9, this.f14994h, false);
        b.y(parcel, 10, this.f14995i, false);
        b.u(parcel, 11, y(), false);
        b.u(parcel, 12, w(), false);
        b.b(parcel, iA);
    }

    public String y() {
        return this.f14996j;
    }
}
