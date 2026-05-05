package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f1 implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f15354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f15355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f15356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ g1 f15357d;

    /* synthetic */ f1(g1 g1Var, byte[] bArr) {
        Objects.requireNonNull(g1Var);
        this.f15357d = g1Var;
        this.f15354a = false;
        this.f15355b = new HashSet();
        this.f15356c = new HashMap();
    }

    private final void a(String str, Object obj) {
        if (obj != null) {
            this.f15356c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f15354a = true;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.f15354a) {
            this.f15357d.a().clear();
        }
        g1 g1Var = this.f15357d;
        Set set = this.f15355b;
        g1Var.a().keySet().removeAll(set);
        Map map = this.f15356c;
        for (Map.Entry entry : map.entrySet()) {
            g1Var.a().put((String) entry.getKey(), entry.getValue());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : g1Var.b()) {
            dt.d0 it = dt.a0.c(set, map.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(g1Var, (String) it.next());
            }
        }
        return (!this.f15354a && set.isEmpty() && map.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z11) {
        a(str, Boolean.valueOf(z11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f11) {
        a(str, Float.valueOf(f11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i11) {
        a(str, Integer.valueOf(i11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j11) {
        a(str, Long.valueOf(j11));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.f15355b.add(str);
        return this;
    }
}
