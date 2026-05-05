package vn;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends tn.e<c> implements ln.b {
    public e(c cVar) {
        super(cVar);
    }

    @Override // ln.c
    public int a() {
        return ((c) this.f73968a).i();
    }

    @Override // ln.c
    public void b() {
        ((c) this.f73968a).stop();
        ((c) this.f73968a).k();
    }

    @Override // tn.e, ln.b
    public void c() {
        ((c) this.f73968a).e().prepareToDraw();
    }

    @Override // ln.c
    @NonNull
    public Class<c> d() {
        return c.class;
    }
}
