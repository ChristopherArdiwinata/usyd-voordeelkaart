package com.google.firebase.firestore;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MemoryLruGcSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f19601a;

    public long a() {
        return this.f19601a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && u.class == obj.getClass() && this.f19601a == ((u) obj).f19601a;
    }

    public int hashCode() {
        long j11 = this.f19601a;
        return (int) (j11 ^ (j11 >>> 32));
    }

    @NonNull
    public String toString() {
        return "MemoryLruGcSettings{cacheSize=" + a() + "}";
    }
}
