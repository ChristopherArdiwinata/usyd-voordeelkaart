package b1;

import androidx.core.util.Consumer;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraEffect.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<Integer> f9451h = Arrays.asList(1, 2, 3, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f9455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o1 f9456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u0 f9457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Consumer<Throwable> f9458g;

    public r1.r0 a() {
        return new r1.y0(this);
    }

    public Consumer<Throwable> b() {
        return this.f9458g;
    }

    public Executor c() {
        return this.f9455d;
    }

    public u0 d() {
        return this.f9457f;
    }

    public int e() {
        return this.f9453b;
    }

    public o1 f() {
        return this.f9456e;
    }

    public int g() {
        return this.f9452a;
    }

    public int h() {
        return this.f9454c;
    }
}
