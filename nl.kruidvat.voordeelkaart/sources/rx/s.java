package rx;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import rx.a;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s extends PhantomReference implements a.InterfaceC1036a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f66417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f66418b;

    /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.f66417a = set;
        this.f66418b = runnable;
    }

    @Override // rx.a.InterfaceC1036a
    public final void a() {
        if (this.f66417a.remove(this)) {
            clear();
            this.f66418b.run();
        }
    }
}
