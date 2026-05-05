package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class pb implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map.Entry f15599a;

    public final rb a() {
        return (rb) this.f15599a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f15599a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((rb) this.f15599a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof jc) {
            return ((rb) this.f15599a.getValue()).a((jc) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
