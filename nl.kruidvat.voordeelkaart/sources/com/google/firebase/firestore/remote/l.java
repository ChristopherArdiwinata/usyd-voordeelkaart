package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.remote.b0;

/* JADX INFO: compiled from: AutoValue_TestingHooks_ExistenceFilterMismatchInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class l extends b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b0.a f19517e;

    l(int i11, int i12, String str, String str2, b0.a aVar) {
        this.f19513a = i11;
        this.f19514b = i12;
        if (str == null) {
            throw new NullPointerException("Null projectId");
        }
        this.f19515c = str;
        if (str2 == null) {
            throw new NullPointerException("Null databaseId");
        }
        this.f19516d = str2;
        this.f19517e = aVar;
    }

    @Override // com.google.firebase.firestore.remote.b0.b
    b0.a a() {
        return this.f19517e;
    }

    @Override // com.google.firebase.firestore.remote.b0.b
    String c() {
        return this.f19516d;
    }

    @Override // com.google.firebase.firestore.remote.b0.b
    int d() {
        return this.f19514b;
    }

    public boolean equals(Object obj) {
        b0.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0.b) {
            b0.b bVar = (b0.b) obj;
            if (this.f19513a == bVar.f() && this.f19514b == bVar.d() && this.f19515c.equals(bVar.g()) && this.f19516d.equals(bVar.c()) && ((aVar = this.f19517e) != null ? aVar.equals(bVar.a()) : bVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.firestore.remote.b0.b
    int f() {
        return this.f19513a;
    }

    @Override // com.google.firebase.firestore.remote.b0.b
    String g() {
        return this.f19515c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f19513a ^ 1000003) * 1000003) ^ this.f19514b) * 1000003) ^ this.f19515c.hashCode()) * 1000003) ^ this.f19516d.hashCode()) * 1000003;
        b0.a aVar = this.f19517e;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "ExistenceFilterMismatchInfo{localCacheCount=" + this.f19513a + ", existenceFilterCount=" + this.f19514b + ", projectId=" + this.f19515c + ", databaseId=" + this.f19516d + ", bloomFilter=" + this.f19517e + "}";
    }
}
