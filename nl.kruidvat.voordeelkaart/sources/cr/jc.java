package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jc f22143a;

    private jc() {
    }

    public static synchronized jc a() {
        try {
            if (f22143a == null) {
                f22143a = new jc();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f22143a;
    }

    public static final boolean b() {
        return ic.a("mlkit-dev-profiling");
    }
}
