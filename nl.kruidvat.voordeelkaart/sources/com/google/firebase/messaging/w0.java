package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Store.java */
/* JADX INFO: loaded from: classes4.dex */
class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f19813a;

    /* JADX INFO: compiled from: Store.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f19814d = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f19815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f19816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f19817c;

        private a(String str, String str2, long j11) {
            this.f19815a = str;
            this.f19816b = str2;
            this.f19817c = j11;
        }

        static String a(String str, String str2, long j11) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j11);
                return jSONObject.toString();
            } catch (JSONException e11) {
                Log.w("FirebaseMessaging", "Failed to encode token: " + e11);
                return null;
            }
        }

        static a c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e11) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e11);
                return null;
            }
        }

        boolean b(String str) {
            return System.currentTimeMillis() > this.f19817c + f19814d || !str.equals(this.f19816b);
        }
    }

    public w0(Context context) {
        this.f19813a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a(context, "com.google.android.gms.appid-no-backup");
    }

    private void a(Context context, String str) {
        File file = new File(b7.a.j(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || e()) {
                return;
            }
            Log.i("FirebaseMessaging", "App restored, clearing state");
            c();
        } catch (IOException e11) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e11.getMessage());
            }
        }
    }

    private String b(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    public synchronized void c() {
        this.f19813a.edit().clear().commit();
    }

    public synchronized a d(String str, String str2) {
        return a.c(this.f19813a.getString(b(str, str2), null));
    }

    public synchronized boolean e() {
        return this.f19813a.getAll().isEmpty();
    }

    public synchronized void f(String str, String str2, String str3, String str4) {
        String strA = a.a(str3, str4, System.currentTimeMillis());
        if (strA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f19813a.edit();
        editorEdit.putString(b(str, str2), strA);
        editorEdit.commit();
    }
}
