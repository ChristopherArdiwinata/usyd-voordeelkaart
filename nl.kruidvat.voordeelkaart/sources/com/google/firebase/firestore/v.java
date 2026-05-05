package com.google.firebase.firestore;

/* JADX INFO: compiled from: PersistentCacheSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19602a;

    public long a() {
        return this.f19602a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v.class == obj.getClass() && this.f19602a == ((v) obj).f19602a;
    }

    public int hashCode() {
        long j11 = this.f19602a;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public String toString() {
        return "PersistentCacheSettings{sizeBytes=" + this.f19602a + '}';
    }
}
