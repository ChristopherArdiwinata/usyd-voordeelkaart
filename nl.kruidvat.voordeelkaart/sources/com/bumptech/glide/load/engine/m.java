package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: classes3.dex */
class m implements jn.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<?> f14236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f14237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final jn.e f14238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Class<?>, jn.k<?>> f14239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final jn.g f14240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f14241j;

    m(Object obj, jn.e eVar, int i11, int i12, Map<Class<?>, jn.k<?>> map, Class<?> cls, Class<?> cls2, jn.g gVar) {
        this.f14233b = fo.k.e(obj);
        this.f14238g = (jn.e) fo.k.f(eVar, "Signature must not be null");
        this.f14234c = i11;
        this.f14235d = i12;
        this.f14239h = (Map) fo.k.e(map);
        this.f14236e = (Class) fo.k.f(cls, "Resource class must not be null");
        this.f14237f = (Class) fo.k.f(cls2, "Transcode class must not be null");
        this.f14240i = (jn.g) fo.k.e(gVar);
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f14233b.equals(mVar.f14233b) && this.f14238g.equals(mVar.f14238g) && this.f14235d == mVar.f14235d && this.f14234c == mVar.f14234c && this.f14239h.equals(mVar.f14239h) && this.f14236e.equals(mVar.f14236e) && this.f14237f.equals(mVar.f14237f) && this.f14240i.equals(mVar.f14240i)) {
                return true;
            }
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        if (this.f14241j == 0) {
            int iHashCode = this.f14233b.hashCode();
            this.f14241j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f14238g.hashCode()) * 31) + this.f14234c) * 31) + this.f14235d;
            this.f14241j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f14239h.hashCode();
            this.f14241j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f14236e.hashCode();
            this.f14241j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f14237f.hashCode();
            this.f14241j = iHashCode5;
            this.f14241j = (iHashCode5 * 31) + this.f14240i.hashCode();
        }
        return this.f14241j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f14233b + ", width=" + this.f14234c + ", height=" + this.f14235d + ", resourceClass=" + this.f14236e + ", transcodeClass=" + this.f14237f + ", signature=" + this.f14238g + ", hashCode=" + this.f14241j + ", transformations=" + this.f14239h + ", options=" + this.f14240i + '}';
    }
}
