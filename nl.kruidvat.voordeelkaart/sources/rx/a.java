package rx;

import androidx.annotation.NonNull;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue f66354a = new ReferenceQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f66355b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: rx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public interface InterfaceC1036a {
        void a();
    }

    private a() {
    }

    @NonNull
    public static a a() {
        a aVar = new a();
        aVar.b(aVar, new Runnable() { // from class: rx.p
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = aVar.f66354a;
        final Set set = aVar.f66355b;
        Thread thread = new Thread(new Runnable() { // from class: rx.q
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((s) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return aVar;
    }

    @NonNull
    public InterfaceC1036a b(@NonNull Object obj, @NonNull Runnable runnable) {
        s sVar = new s(obj, this.f66354a, this.f66355b, runnable, null);
        this.f66355b.add(sVar);
        return sVar;
    }
}
