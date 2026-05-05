package i;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f35754a;

    public a(@NonNull Context context) {
        this.f35754a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public void a(String str) {
        if (this.f35754a.contains(str)) {
            this.f35754a.edit().remove(str).apply();
        }
    }

    public void b(@NonNull String str, int i11) {
        this.f35754a.edit().putInt(str, i11).apply();
    }

    public void c(@NonNull String str, String str2) {
        this.f35754a.edit().putString(str, str2).apply();
    }

    public int d(String str) {
        return this.f35754a.getInt(str, -1);
    }

    public String e(String str) {
        return this.f35754a.getString(str, "");
    }
}
