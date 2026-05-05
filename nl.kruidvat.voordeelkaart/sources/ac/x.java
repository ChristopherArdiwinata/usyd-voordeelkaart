package ac;

import ac.u;
import com.adyen.threeds2.R;
import jf0.f0;
import kotlin.Metadata;
import l30.j0;
import sc.g0;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u00060\u001bj\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lac/x;", "Lac/u;", "Ljf0/g;", "source", "Ljf0/k;", "fileSystem", "Lac/u$a;", "metadata", "<init>", "(Ljf0/g;Ljf0/k;Lac/u$a;)V", "Ll30/j0;", "e", "()V", "G1", "()Ljf0/g;", "Ljf0/f0;", "z1", "()Ljf0/f0;", "close", "a", "Ljf0/k;", "getFileSystem", "()Ljf0/k;", "b", "Lac/u$a;", "i", "()Lac/u$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "", "d", "Z", "isClosed", "Ljf0/g;", "f", "Ljf0/f0;", "file", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jf0.k fileSystem;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u.a metadata;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private jf0.g source;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private f0 file;

    public x(jf0.g gVar, jf0.k kVar, u.a aVar) {
        this.fileSystem = kVar;
        this.metadata = aVar;
        this.source = gVar;
    }

    private final void e() {
        if (this.isClosed) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // ac.u
    public jf0.g G1() {
        synchronized (this.lock) {
            e();
            jf0.g gVar = this.source;
            if (gVar != null) {
                return gVar;
            }
            jf0.k fileSystem = getFileSystem();
            f0 f0Var = this.file;
            kotlin.jvm.internal.s.f(f0Var);
            jf0.g gVarC = jf0.z.c(fileSystem.p0(f0Var));
            this.source = gVarC;
            return gVarC;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                this.isClosed = true;
                jf0.g gVar = this.source;
                if (gVar != null) {
                    g0.h(gVar);
                }
                f0 f0Var = this.file;
                if (f0Var != null) {
                    getFileSystem().A(f0Var);
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ac.u
    public jf0.k getFileSystem() {
        return this.fileSystem;
    }

    @Override // ac.u
    /* JADX INFO: renamed from: i, reason: from getter */
    public u.a getMetadata() {
        return this.metadata;
    }

    @Override // ac.u
    public f0 z1() {
        f0 f0Var;
        synchronized (this.lock) {
            e();
            f0Var = this.file;
        }
        return f0Var;
    }
}
