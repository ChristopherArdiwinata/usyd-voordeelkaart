package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class q<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69347a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f69349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f69351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Exception f69353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f69354h;

    public q(int i11, l0 l0Var) {
        this.f69348b = i11;
        this.f69349c = l0Var;
    }

    private final void c() {
        int i11 = this.f69350d + this.f69351e + this.f69352f;
        int i12 = this.f69348b;
        if (i11 == i12) {
            if (this.f69353g == null) {
                if (this.f69354h) {
                    this.f69349c.w();
                    return;
                } else {
                    this.f69349c.s(null);
                    return;
                }
            }
            l0 l0Var = this.f69349c;
            int i13 = this.f69351e;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 8 + String.valueOf(i12).length() + 24);
            sb2.append(i13);
            sb2.append(" out of ");
            sb2.append(i12);
            sb2.append(" underlying tasks failed");
            l0Var.u(new ExecutionException(sb2.toString(), this.f69353g));
        }
    }

    @Override // sr.g
    public final void a(T t11) {
        synchronized (this.f69347a) {
            this.f69350d++;
            c();
        }
    }

    @Override // sr.d
    public final void b() {
        synchronized (this.f69347a) {
            this.f69352f++;
            this.f69354h = true;
            c();
        }
    }

    @Override // sr.f
    public final void d(@NonNull Exception exc) {
        synchronized (this.f69347a) {
            this.f69351e++;
            this.f69353g = exc;
            c();
        }
    }
}
