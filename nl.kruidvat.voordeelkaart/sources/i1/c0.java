package i1;

import android.content.Context;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CameraFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface c0 extends g0 {

    /* JADX INFO: compiled from: CameraFactory.java */
    public interface a {
        c0 a(Context context, u0 u0Var, b1.s sVar, long j11, b1.c0 c0Var, m1.k kVar) throws InitializationException;
    }

    Object a();

    e0 b(String str) throws CameraUnavailableException;

    v1<List<b1.o>> c();

    Set<String> d();

    c1.a f();

    default void shutdown() {
    }
}
