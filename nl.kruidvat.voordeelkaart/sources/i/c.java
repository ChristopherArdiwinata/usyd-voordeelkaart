package i;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences.Editor f35756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences.Editor f35757b;

    public c(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences sharedPreferences2) {
        this.f35756a = sharedPreferences.edit();
        this.f35757b = sharedPreferences2.edit();
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.f35756a.apply();
        this.f35757b.apply();
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor clear() {
        this.f35756a.clear();
        this.f35757b.clear();
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return this.f35756a.commit() && this.f35757b.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putBoolean(String str, boolean z11) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).putBoolean(str, z11);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putFloat(String str, float f11) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).putFloat(str, f11);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putInt(String str, int i11) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).putInt(str, i11);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putLong(String str, long j11) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).putLong(str, j11);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putString(String str, String str2) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).putString(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).putStringSet(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor remove(String str) {
        (d.a.f22928a.contains(str) ? this.f35757b : this.f35756a).remove(str);
        return this;
    }
}
