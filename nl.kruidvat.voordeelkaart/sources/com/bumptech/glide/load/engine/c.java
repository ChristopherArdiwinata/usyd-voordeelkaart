package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import java.io.File;
import java.util.List;
import pn.o;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
class c implements f, d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<jn.e> f14111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f14112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a f14113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jn.e f14115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<pn.o<File, ?>> f14116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile o.a<?> f14118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f14119i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.f14117g < this.f14116f.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (a() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f14116f;
        r3 = r7.f14117g;
        r7.f14117g = r3 + 1;
        r7.f14118h = r0.get(r3).b(r7.f14119i, r7.f14112b.t(), r7.f14112b.f(), r7.f14112b.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.f14118h == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.f14112b.u(r7.f14118h.f61724c.a()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.f14118h.f61724c.f(r7.f14112b.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.f14118h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // com.bumptech.glide.load.engine.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            go.b.a(r0)
        L5:
            java.util.List<pn.o<java.io.File, ?>> r0 = r7.f14116f     // Catch: java.lang.Throwable -> L68
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L6e
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L12
            goto L6e
        L12:
            r0 = 0
            r7.f14118h = r0     // Catch: java.lang.Throwable -> L68
        L15:
            if (r2 != 0) goto L6a
            boolean r0 = r7.a()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L6a
            java.util.List<pn.o<java.io.File, ?>> r0 = r7.f14116f     // Catch: java.lang.Throwable -> L68
            int r3 = r7.f14117g     // Catch: java.lang.Throwable -> L68
            int r4 = r3 + 1
            r7.f14117g = r4     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L68
            pn.o r0 = (pn.o) r0     // Catch: java.lang.Throwable -> L68
            java.io.File r3 = r7.f14119i     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r4 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            int r4 = r4.t()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r5 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            int r5 = r5.f()     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r6 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            jn.g r6 = r6.k()     // Catch: java.lang.Throwable -> L68
            pn.o$a r0 = r0.b(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L68
            r7.f14118h = r0     // Catch: java.lang.Throwable -> L68
            pn.o$a<?> r0 = r7.f14118h     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            com.bumptech.glide.load.engine.g<?> r0 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            pn.o$a<?> r3 = r7.f14118h     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.d<Data> r3 = r3.f61724c     // Catch: java.lang.Throwable -> L68
            java.lang.Class r3 = r3.a()     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0.u(r3)     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            pn.o$a<?> r0 = r7.f14118h     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.d<Data> r0 = r0.f61724c     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r2 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.g r2 = r2.l()     // Catch: java.lang.Throwable -> L68
            r0.f(r2, r7)     // Catch: java.lang.Throwable -> L68
            r2 = r1
            goto L15
        L68:
            r0 = move-exception
            goto Lb0
        L6a:
            go.b.e()
            return r2
        L6e:
            int r0 = r7.f14114d     // Catch: java.lang.Throwable -> L68
            int r0 = r0 + r1
            r7.f14114d = r0     // Catch: java.lang.Throwable -> L68
            java.util.List<jn.e> r1 = r7.f14111a     // Catch: java.lang.Throwable -> L68
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L68
            if (r0 < r1) goto L7f
            go.b.e()
            return r2
        L7f:
            java.util.List<jn.e> r0 = r7.f14111a     // Catch: java.lang.Throwable -> L68
            int r1 = r7.f14114d     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L68
            jn.e r0 = (jn.e) r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.d r1 = new com.bumptech.glide.load.engine.d     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r3 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            jn.e r3 = r3.p()     // Catch: java.lang.Throwable -> L68
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r3 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            nn.a r3 = r3.d()     // Catch: java.lang.Throwable -> L68
            java.io.File r1 = r3.b(r1)     // Catch: java.lang.Throwable -> L68
            r7.f14119i = r1     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L5
            r7.f14115e = r0     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.engine.g<?> r0 = r7.f14112b     // Catch: java.lang.Throwable -> L68
            java.util.List r0 = r0.j(r1)     // Catch: java.lang.Throwable -> L68
            r7.f14116f = r0     // Catch: java.lang.Throwable -> L68
            r7.f14117g = r2     // Catch: java.lang.Throwable -> L68
            goto L5
        Lb0:
            go.b.e()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.c.b():boolean");
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(@NonNull Exception exc) {
        this.f14113c.d(this.f14115e, exc, this.f14118h.f61724c, jn.a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        o.a<?> aVar = this.f14118h;
        if (aVar != null) {
            aVar.f61724c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void d(Object obj) {
        this.f14113c.a(this.f14115e, obj, this.f14118h.f61724c, jn.a.DATA_DISK_CACHE, this.f14115e);
    }

    c(List<jn.e> list, g<?> gVar, f.a aVar) {
        this.f14114d = -1;
        this.f14111a = list;
        this.f14112b = gVar;
        this.f14113c = aVar;
    }
}
