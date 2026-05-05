package bp;

import bp.g;
import io.e0;
import java.util.Collection;
import ro.k;
import ro.y;

/* JADX INFO: compiled from: TypeResolverBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public interface g<T extends g<T>> {
    T a(boolean z11);

    T b(e0.b bVar, f fVar);

    T c(String str);

    T d(Class<?> cls);

    e e(ro.f fVar, k kVar, Collection<b> collection);

    h f(y yVar, k kVar, Collection<b> collection);

    default T g(Class<?> cls) {
        return (T) d(cls);
    }

    T h(e0.a aVar);

    Class<?> i();
}
