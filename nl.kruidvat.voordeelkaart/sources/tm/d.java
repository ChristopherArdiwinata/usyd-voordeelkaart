package tm;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static <T> List<wm.a<T>> a(um.c cVar, float f11, hm.f fVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, fVar, f11, n0Var, false);
    }

    private static <T> List<wm.a<T>> b(um.c cVar, hm.f fVar, n0<T> n0Var) throws IOException {
        return u.a(cVar, fVar, 1.0f, n0Var, false);
    }

    static pm.a c(um.c cVar, hm.f fVar) throws IOException {
        return new pm.a(b(cVar, fVar, g.f73910a));
    }

    static pm.j d(um.c cVar, hm.f fVar) throws IOException {
        return new pm.j(a(cVar, vm.m.e(), fVar, i.f73915a));
    }

    public static pm.b e(um.c cVar, hm.f fVar) throws IOException {
        return f(cVar, fVar, true);
    }

    public static pm.b f(um.c cVar, hm.f fVar, boolean z11) throws IOException {
        return new pm.b(a(cVar, z11 ? vm.m.e() : 1.0f, fVar, l.f73932a));
    }

    static pm.c g(um.c cVar, hm.f fVar, int i11) throws IOException {
        return new pm.c(b(cVar, fVar, new o(i11)));
    }

    static pm.d h(um.c cVar, hm.f fVar) throws IOException {
        return new pm.d(b(cVar, fVar, r.f73945a));
    }

    static pm.f i(um.c cVar, hm.f fVar) throws IOException {
        return new pm.f(u.a(cVar, fVar, vm.m.e(), b0.f73900a, true));
    }

    static pm.g j(um.c cVar, hm.f fVar) throws IOException {
        return new pm.g(b(cVar, fVar, g0.f73911a));
    }

    static pm.h k(um.c cVar, hm.f fVar) throws IOException {
        return new pm.h(a(cVar, vm.m.e(), fVar, h0.f73913a));
    }
}
