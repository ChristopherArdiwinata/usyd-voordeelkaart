package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g1 implements SharedPreferences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f15377a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f15378b = new HashSet();

    private final Object c(String str, Object obj) {
        Object obj2 = this.f15377a.get(str);
        return obj2 != null ? obj2 : obj;
    }

    final /* synthetic */ Map a() {
        return this.f15377a;
    }

    final /* synthetic */ Set b() {
        return this.f15378b;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.f15377a.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new f1(this, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return this.f15377a;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z11) {
        return ((Boolean) c(str, Boolean.valueOf(z11))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f11) {
        return ((Float) c(str, Float.valueOf(f11))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i11) {
        return ((Integer) c(str, Integer.valueOf(i11))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j11) {
        return ((Long) c(str, Long.valueOf(j11))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) c(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return (Set) c(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f15378b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f15378b.remove(onSharedPreferenceChangeListener);
    }
}
