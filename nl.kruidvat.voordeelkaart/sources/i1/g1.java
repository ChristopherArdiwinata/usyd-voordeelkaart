package i1;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface g1 {

    /* JADX INFO: compiled from: ImageReaderProxy.java */
    public interface a {
        void a(g1 g1Var);
    }

    androidx.camera.core.o a();

    int b();

    int c();

    void close();

    int e();

    void f();

    int g();

    Surface getSurface();

    void h(a aVar, Executor executor);

    androidx.camera.core.o i();
}
