package c30;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Context.java */
/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Logger f12220b = Logger.getLogger(p.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f12221c = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f12222a = 0;

    /* JADX INFO: compiled from: Context.java */
    public interface a {
    }

    /* JADX INFO: compiled from: Context.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f12223a;

        static {
            AtomicReference atomicReference = new AtomicReference();
            f12223a = a(atomicReference);
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 != null) {
                p.f12220b.log(Level.FINE, "Storage override doesn't exist. Using default", th2);
            }
        }

        private static c a(AtomicReference<? super ClassNotFoundException> atomicReference) {
            try {
                return (c) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(c.class).getConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e11) {
                atomicReference.set(e11);
                return new o0();
            } catch (Exception e12) {
                throw new RuntimeException("Storage override failed to initialize", e12);
            }
        }
    }

    /* JADX INFO: compiled from: Context.java */
    public static abstract class c {
        public abstract p a();

        public abstract void b(p pVar, p pVar2);

        public abstract p c(p pVar);
    }

    private p() {
        k(0);
    }

    static <T> T d(T t11, Object obj) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static p e() {
        p pVarA = j().a();
        return pVarA == null ? f12221c : pVarA;
    }

    static c j() {
        return b.f12223a;
    }

    private static void k(int i11) {
        if (i11 == 1000) {
            f12220b.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public void a(a aVar, Executor executor) {
        d(aVar, "cancellationListener");
        d(executor, "executor");
    }

    public p b() {
        p pVarC = j().c(this);
        return pVarC == null ? f12221c : pVarC;
    }

    public Throwable c() {
        return null;
    }

    public void f(p pVar) {
        d(pVar, "toAttach");
        j().b(this, pVar);
    }

    public q g() {
        return null;
    }

    public boolean h() {
        return false;
    }

    public void i(a aVar) {
    }
}
