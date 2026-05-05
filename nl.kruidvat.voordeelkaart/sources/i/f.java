package i;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class f implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f35764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f35765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f35766c;

    public f(@NonNull Context context, @NonNull SharedPreferences sharedPreferences, @NonNull String str) {
        this.f35765b = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new j.d(context).q(str), 0);
        this.f35766c = sharedPreferences2;
        this.f35764a = new c(sharedPreferences, sharedPreferences2);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).contains(str);
    }

    @Override // android.content.SharedPreferences
    @NonNull
    public SharedPreferences.Editor edit() {
        return this.f35764a;
    }

    @Override // android.content.SharedPreferences
    @Deprecated
    public Map<String, ?> getAll() {
        return null;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z11) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).getBoolean(str, z11);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f11) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).getFloat(str, f11);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i11) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).getInt(str, i11);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j11) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).getLong(str, j11);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return (d.a.f22928a.contains(str) ? this.f35766c : this.f35765b).getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f35765b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        this.f35766c.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f35765b.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        this.f35766c.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
