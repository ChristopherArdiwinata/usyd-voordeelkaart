package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: classes3.dex */
final class t implements jn.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final fo.h<Class<?>, byte[]> f14270j = new fo.h<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.b f14271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jn.e f14272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final jn.e f14273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f14274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f14276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final jn.g f14277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final jn.k<?> f14278i;

    t(mn.b bVar, jn.e eVar, jn.e eVar2, int i11, int i12, jn.k<?> kVar, Class<?> cls, jn.g gVar) {
        this.f14271b = bVar;
        this.f14272c = eVar;
        this.f14273d = eVar2;
        this.f14274e = i11;
        this.f14275f = i12;
        this.f14278i = kVar;
        this.f14276g = cls;
        this.f14277h = gVar;
    }

    private byte[] c() {
        fo.h<Class<?>, byte[]> hVar = f14270j;
        byte[] bArrG = hVar.g(this.f14276g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.f14276g.getName().getBytes(jn.e.f42413a);
        hVar.k(this.f14276g, bytes);
        return bytes;
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f14271b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f14274e).putInt(this.f14275f).array();
        this.f14273d.b(messageDigest);
        this.f14272c.b(messageDigest);
        messageDigest.update(bArr);
        jn.k<?> kVar = this.f14278i;
        if (kVar != null) {
            kVar.b(messageDigest);
        }
        this.f14277h.b(messageDigest);
        messageDigest.update(c());
        this.f14271b.put(bArr);
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f14275f == tVar.f14275f && this.f14274e == tVar.f14274e && fo.l.e(this.f14278i, tVar.f14278i) && this.f14276g.equals(tVar.f14276g) && this.f14272c.equals(tVar.f14272c) && this.f14273d.equals(tVar.f14273d) && this.f14277h.equals(tVar.f14277h)) {
                return true;
            }
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        int iHashCode = (((((this.f14272c.hashCode() * 31) + this.f14273d.hashCode()) * 31) + this.f14274e) * 31) + this.f14275f;
        jn.k<?> kVar = this.f14278i;
        if (kVar != null) {
            iHashCode = (iHashCode * 31) + kVar.hashCode();
        }
        return (((iHashCode * 31) + this.f14276g.hashCode()) * 31) + this.f14277h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f14272c + ", signature=" + this.f14273d + ", width=" + this.f14274e + ", height=" + this.f14275f + ", decodedResourceClass=" + this.f14276g + ", transformation='" + this.f14278i + "', options=" + this.f14277h + '}';
    }
}
