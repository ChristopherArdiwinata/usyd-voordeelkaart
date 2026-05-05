package a50;

import java.util.Collection;
import kotlin.jvm.internal.s;
import y40.r;
import y40.u;
import y40.w;

/* JADX INFO: compiled from: ExtensionNodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final b a(y40.f fVar, f type) {
        s.i(fVar, "<this>");
        s.i(type, "type");
        return (b) g(fVar.h(), type);
    }

    public static final c b(y40.i iVar, f type) {
        s.i(iVar, "<this>");
        s.i(type, "type");
        return (c) g(iVar.b(), type);
    }

    public static final g c(r rVar, f type) {
        s.i(rVar, "<this>");
        s.i(type, "type");
        return (g) g(rVar.d(), type);
    }

    public static final h d(y40.s sVar, f type) {
        s.i(sVar, "<this>");
        s.i(type, "type");
        return (h) g(sVar.f(), type);
    }

    public static final j e(u uVar, f type) {
        s.i(uVar, "<this>");
        s.i(type, "type");
        return (j) g(uVar.c(), type);
    }

    public static final k f(w wVar, f type) {
        s.i(wVar, "<this>");
        s.i(type, "type");
        return (k) g(wVar.a(), type);
    }

    private static final <N extends e> N g(Collection<? extends N> collection, f fVar) {
        N n11 = null;
        for (N n12 : collection) {
            if (s.e(n12.getType(), fVar)) {
                if (n11 != null) {
                    throw new IllegalStateException("Multiple extensions handle the same extension type: " + fVar);
                }
                n11 = n12;
            }
        }
        if (n11 != null) {
            return n11;
        }
        throw new IllegalStateException("No extensions handle the extension type: " + fVar);
    }
}
