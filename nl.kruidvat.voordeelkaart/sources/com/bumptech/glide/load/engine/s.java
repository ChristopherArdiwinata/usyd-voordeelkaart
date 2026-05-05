package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import java.io.File;
import java.util.List;
import pn.o;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
class s implements f, d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f14260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f14261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14263d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jn.e f14264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<pn.o<File, ?>> f14265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile o.a<?> f14267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f14268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t f14269j;

    s(g<?> gVar, f.a aVar) {
        this.f14261b = gVar;
        this.f14260a = aVar;
    }

    private boolean a() {
        return this.f14266g < this.f14265f.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        go.b.a("ResourceCacheGenerator.startNext");
        try {
            List<jn.e> listC = this.f14261b.c();
            boolean z11 = false;
            if (listC.isEmpty()) {
                go.b.e();
                return false;
            }
            List<Class<?>> listM = this.f14261b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f14261b.r())) {
                    go.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f14261b.i() + " to " + this.f14261b.r());
            }
            while (true) {
                if (this.f14265f != null && a()) {
                    this.f14267h = null;
                    while (!z11 && a()) {
                        List<pn.o<File, ?>> list = this.f14265f;
                        int i11 = this.f14266g;
                        this.f14266g = i11 + 1;
                        this.f14267h = list.get(i11).b(this.f14268i, this.f14261b.t(), this.f14261b.f(), this.f14261b.k());
                        if (this.f14267h != null && this.f14261b.u(this.f14267h.f61724c.a())) {
                            this.f14267h.f61724c.f(this.f14261b.l(), this);
                            z11 = true;
                        }
                    }
                    go.b.e();
                    return z11;
                }
                int i12 = this.f14263d + 1;
                this.f14263d = i12;
                if (i12 >= listM.size()) {
                    int i13 = this.f14262c + 1;
                    this.f14262c = i13;
                    if (i13 >= listC.size()) {
                        go.b.e();
                        return false;
                    }
                    this.f14263d = 0;
                }
                jn.e eVar = listC.get(this.f14262c);
                Class<?> cls = listM.get(this.f14263d);
                this.f14269j = new t(this.f14261b.b(), eVar, this.f14261b.p(), this.f14261b.t(), this.f14261b.f(), this.f14261b.s(cls), cls, this.f14261b.k());
                File fileB = this.f14261b.d().b(this.f14269j);
                this.f14268i = fileB;
                if (fileB != null) {
                    this.f14264e = eVar;
                    this.f14265f = this.f14261b.j(fileB);
                    this.f14266g = 0;
                }
            }
        } catch (Throwable th2) {
            go.b.e();
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(@NonNull Exception exc) {
        this.f14260a.d(this.f14269j, exc, this.f14267h.f61724c, jn.a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        o.a<?> aVar = this.f14267h;
        if (aVar != null) {
            aVar.f61724c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void d(Object obj) {
        this.f14260a.a(this.f14264e, obj, this.f14267h.f61724c, jn.a.RESOURCE_DISK_CACHE, this.f14269j);
    }
}
