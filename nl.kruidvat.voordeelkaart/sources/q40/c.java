package q40;

import java.util.Map;
import k60.t0;
import p40.g1;

/* JADX INFO: compiled from: AnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface c {

    /* JADX INFO: compiled from: AnnotationDescriptor.kt */
    public static final class a {
        public static t50.c a(c cVar) {
            p40.e eVarL = a60.e.l(cVar);
            if (eVarL != null) {
                if (m60.l.m(eVarL)) {
                    eVarL = null;
                }
                if (eVarL != null) {
                    return a60.e.k(eVarL);
                }
            }
            return null;
        }
    }

    Map<t50.f, y50.g<?>> a();

    t50.c e();

    g1 g();

    t0 getType();
}
