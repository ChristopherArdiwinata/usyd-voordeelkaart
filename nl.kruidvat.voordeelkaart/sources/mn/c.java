package mn;

import java.util.Queue;
import mn.l;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f49943a = fo.l.g(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f49943a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t11) {
        if (this.f49943a.size() < 20) {
            this.f49943a.offer(t11);
        }
    }
}
