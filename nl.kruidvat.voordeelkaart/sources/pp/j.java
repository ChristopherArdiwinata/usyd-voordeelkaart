package pp;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: compiled from: ExecutionModule.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class j {
    @Singleton
    static Executor a() {
        return new n(Executors.newSingleThreadExecutor());
    }
}
