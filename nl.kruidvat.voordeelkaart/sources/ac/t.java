package ac;

import ac.u;
import com.adyen.threeds2.R;
import jf0.f0;
import kotlin.Metadata;
import l30.j0;
import sc.g0;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u00060)j\u0002`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010+R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lac/t;", "Lac/u;", "Ljf0/f0;", "file", "Ljf0/k;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Lac/u$a;", "metadata", "<init>", "(Ljf0/f0;Ljf0/k;Ljava/lang/String;Ljava/lang/AutoCloseable;Lac/u$a;)V", "Ll30/j0;", "e", "()V", "Ljf0/g;", "G1", "()Ljf0/g;", "f", "()Ljf0/f0;", "z1", "close", "a", "Ljf0/f0;", "getFile$coil_core_release", "b", "Ljf0/k;", "getFileSystem", "()Ljf0/k;", "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "d", "Ljava/lang/AutoCloseable;", "Lac/u$a;", "i", "()Lac/u$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "Ljava/lang/Object;", "lock", "", "Z", "isClosed", "h", "Ljf0/g;", "source", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f0 file;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final jf0.k fileSystem;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String diskCacheKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AutoCloseable closeable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final u.a metadata;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private jf0.g source;

    public t(f0 f0Var, jf0.k kVar, String str, AutoCloseable autoCloseable, u.a aVar) {
        this.file = f0Var;
        this.fileSystem = kVar;
        this.diskCacheKey = str;
        this.closeable = autoCloseable;
        this.metadata = aVar;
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
            jf0.g gVarC = jf0.z.c(getFileSystem().p0(this.file));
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
                AutoCloseable autoCloseable = this.closeable;
                if (autoCloseable != null) {
                    g0.i(autoCloseable);
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public f0 f() {
        f0 f0Var;
        synchronized (this.lock) {
            e();
            f0Var = this.file;
        }
        return f0Var;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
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
        return f();
    }
}
