package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import kq.p;
import kq.q;
import kq.t;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f19644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f19645g;

    private m(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7) {
        q.q(!com.google.android.gms.common.util.n.b(str), "ApplicationId must be set.");
        this.f19640b = str;
        this.f19639a = str2;
        this.f19641c = str3;
        this.f19642d = str4;
        this.f19643e = str5;
        this.f19644f = str6;
        this.f19645g = str7;
    }

    public static m a(@NonNull Context context) {
        t tVar = new t(context);
        String strA = tVar.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new m(strA, tVar.a("google_api_key"), tVar.a("firebase_database_url"), tVar.a("ga_trackingId"), tVar.a("gcm_defaultSenderId"), tVar.a("google_storage_bucket"), tVar.a("project_id"));
    }

    @NonNull
    public String b() {
        return this.f19639a;
    }

    @NonNull
    public String c() {
        return this.f19640b;
    }

    public String d() {
        return this.f19643e;
    }

    public String e() {
        return this.f19645g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return p.a(this.f19640b, mVar.f19640b) && p.a(this.f19639a, mVar.f19639a) && p.a(this.f19641c, mVar.f19641c) && p.a(this.f19642d, mVar.f19642d) && p.a(this.f19643e, mVar.f19643e) && p.a(this.f19644f, mVar.f19644f) && p.a(this.f19645g, mVar.f19645g);
    }

    public int hashCode() {
        return p.b(this.f19640b, this.f19639a, this.f19641c, this.f19642d, this.f19643e, this.f19644f, this.f19645g);
    }

    public String toString() {
        return p.c(this).a("applicationId", this.f19640b).a("apiKey", this.f19639a).a("databaseUrl", this.f19641c).a("gcmSenderId", this.f19643e).a("storageBucket", this.f19644f).a("projectId", this.f19645g).toString();
    }
}
