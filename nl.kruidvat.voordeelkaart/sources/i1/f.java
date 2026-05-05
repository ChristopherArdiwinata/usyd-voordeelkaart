package i1;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AutoValue_CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f35865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f35866b;

    f(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f35865a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f35866b = handler;
    }

    @Override // i1.u0
    public Executor b() {
        return this.f35865a;
    }

    @Override // i1.u0
    public Handler c() {
        return this.f35866b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            if (this.f35865a.equals(u0Var.b()) && this.f35866b.equals(u0Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f35865a.hashCode() ^ 1000003) * 1000003) ^ this.f35866b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f35865a + ", schedulerHandler=" + this.f35866b + "}";
    }
}
