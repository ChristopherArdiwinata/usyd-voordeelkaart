package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TopicOperation.java */
/* JADX INFO: loaded from: classes4.dex */
final class y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f19830d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19833c;

    private y0(String str, String str2) {
        this.f19831a = d(str2, str);
        this.f19832b = str;
        this.f19833c = str + "!" + str2;
    }

    static y0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new y0(strArrSplit[0], strArrSplit[1]);
    }

    @NonNull
    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f19830d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public String b() {
        return this.f19832b;
    }

    public String c() {
        return this.f19831a;
    }

    public String e() {
        return this.f19833c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f19831a.equals(y0Var.f19831a) && this.f19832b.equals(y0Var.f19832b);
    }

    public int hashCode() {
        return kq.p.b(this.f19832b, this.f19831a);
    }
}
