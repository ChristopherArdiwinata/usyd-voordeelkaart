package pp;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes4.dex */
final class q implements np.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<np.c> f61857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f61858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f61859c;

    q(Set<np.c> set, p pVar, t tVar) {
        this.f61857a = set;
        this.f61858b = pVar;
        this.f61859c = tVar;
    }

    @Override // np.j
    public <T> np.i<T> a(String str, Class<T> cls, np.c cVar, np.h<T, byte[]> hVar) {
        if (this.f61857a.contains(cVar)) {
            return new s(this.f61858b, str, cVar, hVar, this.f61859c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f61857a));
    }
}
