package r60;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface f {

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a {
        public static String a(f fVar, p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            if (fVar.b(functionDescriptor)) {
                return null;
            }
            return fVar.a();
        }
    }

    String a();

    boolean b(p40.z zVar);

    String c(p40.z zVar);
}
