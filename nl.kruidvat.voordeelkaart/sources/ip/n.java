package ip;

/* JADX INFO: compiled from: ExceptionUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {
    private static boolean a(Throwable th2) {
        return (th2 instanceof VirtualMachineError) || (th2 instanceof ThreadDeath) || (th2 instanceof InterruptedException) || (th2 instanceof ClassCircularityError) || (th2 instanceof ClassFormatError) || (th2 instanceof IncompatibleClassChangeError) || m.a(th2) || (th2 instanceof VerifyError);
    }

    public static void b(Throwable th2) throws Error, RuntimeException {
        if (a(th2)) {
            if (th2 instanceof Error) {
                throw ((Error) th2);
            }
            if (!(th2 instanceof RuntimeException)) {
                throw new RuntimeException(th2);
            }
            throw ((RuntimeException) th2);
        }
    }
}
