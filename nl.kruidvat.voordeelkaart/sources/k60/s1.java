package k60;

/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface s1 {

    /* JADX INFO: compiled from: TypeAttributeTranslator.kt */
    public static final class a {
        public static /* synthetic */ t1 a(s1 s1Var, q40.h hVar, x1 x1Var, p40.m mVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i11 & 2) != 0) {
                x1Var = null;
            }
            if ((i11 & 4) != 0) {
                mVar = null;
            }
            return s1Var.a(hVar, x1Var, mVar);
        }
    }

    t1 a(q40.h hVar, x1 x1Var, p40.m mVar);
}
