package rx;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f66372b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static i f66373c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mu.n f66374a;

    private i() {
    }

    @NonNull
    public static i c() {
        i iVar;
        synchronized (f66372b) {
            kq.q.q(f66373c != null, "MlKitContext has not been initialized");
            iVar = (i) kq.q.l(f66373c);
        }
        return iVar;
    }

    @NonNull
    public static i d(@NonNull Context context) {
        i iVarE;
        synchronized (f66372b) {
            iVarE = e(context, sr.l.f69334a);
        }
        return iVarE;
    }

    @NonNull
    public static i e(@NonNull Context context, @NonNull Executor executor) {
        i iVar;
        synchronized (f66372b) {
            kq.q.q(f66373c == null, "MlKitContext is already initialized");
            i iVar2 = new i();
            f66373c = iVar2;
            Context contextF = f(context);
            mu.n nVarE = mu.n.m(executor).d(mu.f.c(contextF, MlKitComponentDiscoveryService.class).b()).b(mu.c.q(contextF, Context.class, new Class[0])).b(mu.c.q(iVar2, i.class, new Class[0])).e();
            iVar2.f66374a = nVarE;
            nVarE.p(true);
            iVar = f66373c;
        }
        return iVar;
    }

    private static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @NonNull
    public <T> T a(@NonNull Class<T> cls) {
        kq.q.q(f66373c == this, "MlKitContext has been deleted");
        kq.q.l(this.f66374a);
        return (T) this.f66374a.a(cls);
    }

    @NonNull
    public Context b() {
        return (Context) a(Context.class);
    }
}
