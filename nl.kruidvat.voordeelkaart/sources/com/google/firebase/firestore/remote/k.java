package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.remote.b0;

/* JADX INFO: compiled from: AutoValue_TestingHooks_ExistenceFilterBloomFilterInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class k extends b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BloomFilter f19508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f19512e;

    k(BloomFilter bloomFilter, boolean z11, int i11, int i12, int i13) {
        this.f19508a = bloomFilter;
        this.f19509b = z11;
        this.f19510c = i11;
        this.f19511d = i12;
        this.f19512e = i13;
    }

    @Override // com.google.firebase.firestore.remote.b0.a
    boolean a() {
        return this.f19509b;
    }

    @Override // com.google.firebase.firestore.remote.b0.a
    int b() {
        return this.f19511d;
    }

    @Override // com.google.firebase.firestore.remote.b0.a
    BloomFilter c() {
        return this.f19508a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0.a) {
            b0.a aVar = (b0.a) obj;
            BloomFilter bloomFilter = this.f19508a;
            if (bloomFilter != null ? bloomFilter.equals(aVar.c()) : aVar.c() == null) {
                if (this.f19509b == aVar.a() && this.f19510c == aVar.f() && this.f19511d == aVar.b() && this.f19512e == aVar.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.firestore.remote.b0.a
    int f() {
        return this.f19510c;
    }

    @Override // com.google.firebase.firestore.remote.b0.a
    int g() {
        return this.f19512e;
    }

    public int hashCode() {
        BloomFilter bloomFilter = this.f19508a;
        return (((((((((bloomFilter == null ? 0 : bloomFilter.hashCode()) ^ 1000003) * 1000003) ^ (this.f19509b ? 1231 : 1237)) * 1000003) ^ this.f19510c) * 1000003) ^ this.f19511d) * 1000003) ^ this.f19512e;
    }

    public String toString() {
        return "ExistenceFilterBloomFilterInfo{bloomFilter=" + this.f19508a + ", applied=" + this.f19509b + ", hashCount=" + this.f19510c + ", bitmapLength=" + this.f19511d + ", padding=" + this.f19512e + "}";
    }
}
