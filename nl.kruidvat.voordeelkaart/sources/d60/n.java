package d60;

import java.util.Collection;

/* JADX INFO: compiled from: ResolutionScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface n {

    /* JADX INFO: compiled from: ResolutionScope.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Collection a(n nVar, d dVar, z30.l lVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i11 & 1) != 0) {
                dVar = d.f23251o;
            }
            if ((i11 & 2) != 0) {
                lVar = k.f23277a.c();
            }
            return nVar.e(dVar, lVar);
        }
    }

    Collection<p40.m> e(d dVar, z30.l<? super t50.f, Boolean> lVar);

    p40.h g(t50.f fVar, x40.b bVar);
}
