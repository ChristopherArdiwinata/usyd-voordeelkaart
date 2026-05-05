package gc;

import com.adyen.threeds2.R;
import gc.d;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: RealMemoryCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0018\u0010!\u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0015\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\"R$\u0010$\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010\"\"\u0004\b\u001f\u0010\u0017R\u0014\u0010&\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\"¨\u0006'"}, d2 = {"Lgc/f;", "Lgc/d;", "Lgc/i;", "strongMemoryCache", "Lgc/j;", "weakMemoryCache", "<init>", "(Lgc/i;Lgc/j;)V", "Lgc/d$b;", "key", "Lgc/d$c;", "b", "(Lgc/d$b;)Lgc/d$c;", "value", "Ll30/j0;", "i", "(Lgc/d$b;Lgc/d$c;)V", "", "f", "(Lgc/d$b;)Z", "", "size", "h", "(J)V", "clear", "()V", "a", "Lgc/i;", "Lgc/j;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "()J", "e", "maxSize", "d", "initialMaxSize", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i strongMemoryCache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final j weakMemoryCache;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    public f(i iVar, j jVar) {
        this.strongMemoryCache = iVar;
        this.weakMemoryCache = jVar;
    }

    @Override // gc.d
    public long a() {
        long jA;
        synchronized (this.lock) {
            jA = this.strongMemoryCache.a();
        }
        return jA;
    }

    @Override // gc.d
    public d.Value b(d.Key key) {
        d.Value valueB;
        synchronized (this.lock) {
            try {
                valueB = this.strongMemoryCache.b(key);
                if (valueB == null) {
                    valueB = this.weakMemoryCache.b(key);
                }
                if (valueB != null && !valueB.getImage().getShareable()) {
                    f(key);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return valueB;
    }

    @Override // gc.d
    public void c(long j11) {
        synchronized (this.lock) {
            this.strongMemoryCache.c(j11);
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // gc.d
    public void clear() {
        synchronized (this.lock) {
            this.strongMemoryCache.clear();
            this.weakMemoryCache.clear();
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // gc.d
    public long d() {
        long jD;
        synchronized (this.lock) {
            jD = this.strongMemoryCache.getInitialMaxSize();
        }
        return jD;
    }

    @Override // gc.d
    public long e() {
        long maxSize;
        synchronized (this.lock) {
            maxSize = this.strongMemoryCache.getMaxSize();
        }
        return maxSize;
    }

    public boolean f(d.Key key) {
        boolean z11;
        synchronized (this.lock) {
            z11 = this.strongMemoryCache.f(key) || this.weakMemoryCache.f(key);
        }
        return z11;
    }

    @Override // gc.d
    public void h(long size) {
        synchronized (this.lock) {
            this.strongMemoryCache.h(size);
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // gc.d
    public void i(d.Key key, d.Value value) {
        synchronized (this.lock) {
            long jA = value.getImage().a();
            if (jA < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jA).toString());
            }
            this.strongMemoryCache.g(key, value.getImage(), value.a(), jA);
            j0 j0Var = j0.f45804a;
        }
    }
}
