package b1;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.core.util.Consumer;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface n1 extends Closeable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class a {
        public static a f(Size size, Rect rect, i1.e0 e0Var, int i11, boolean z11) {
            return new e(size, rect, e0Var, i11, z11);
        }

        public abstract i1.e0 a();

        public abstract Rect b();

        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class b {
        b() {
        }

        public static b c(int i11, n1 n1Var) {
            return new f(i11, n1Var);
        }

        public abstract int a();

        public abstract n1 b();
    }

    void S0(float[] fArr, float[] fArr2);

    Surface U0(Executor executor, Consumer<b> consumer);

    Size a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    default int getFormat() {
        return 34;
    }

    default void K(float[] fArr, float[] fArr2, boolean z11) {
    }
}
