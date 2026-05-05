package nn;

import androidx.annotation.NonNull;
import nn.h;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends fo.h<jn.e, ln.c<?>> implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f54930e;

    public g(long j11) {
        super(j11);
    }

    @Override // nn.h
    public void a(int i11) {
        if (i11 >= 40) {
            b();
        } else if (i11 >= 20 || i11 == 15) {
            m(h() / 2);
        }
    }

    @Override // nn.h
    public void c(@NonNull h.a aVar) {
        this.f54930e = aVar;
    }

    @Override // nn.h
    public /* bridge */ /* synthetic */ ln.c d(@NonNull jn.e eVar, ln.c cVar) {
        return (ln.c) super.k(eVar, cVar);
    }

    @Override // nn.h
    public /* bridge */ /* synthetic */ ln.c e(@NonNull jn.e eVar) {
        return (ln.c) super.l(eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fo.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(ln.c<?> cVar) {
        return cVar == null ? super.i(null) : cVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fo.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(@NonNull jn.e eVar, ln.c<?> cVar) {
        h.a aVar = this.f54930e;
        if (aVar == null || cVar == null) {
            return;
        }
        aVar.c(cVar);
    }
}
