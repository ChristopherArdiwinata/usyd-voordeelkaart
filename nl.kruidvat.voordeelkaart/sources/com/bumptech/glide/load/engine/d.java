package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: classes3.dex */
final class d implements jn.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jn.e f14120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jn.e f14121c;

    d(jn.e eVar, jn.e eVar2) {
        this.f14120b = eVar;
        this.f14121c = eVar2;
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        this.f14120b.b(messageDigest);
        this.f14121c.b(messageDigest);
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f14120b.equals(dVar.f14120b) && this.f14121c.equals(dVar.f14121c)) {
                return true;
            }
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        return (this.f14120b.hashCode() * 31) + this.f14121c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f14120b + ", signature=" + this.f14121c + '}';
    }
}
