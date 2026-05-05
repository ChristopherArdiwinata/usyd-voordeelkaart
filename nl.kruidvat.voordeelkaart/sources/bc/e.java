package bc;

import bc.a;
import bc.c;
import com.adyen.threeds2.R;
import jf0.f0;
import jf0.k;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: compiled from: RealDiskCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0003\u001a\u0011\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lbc/e;", "Lbc/a;", "", "maxSize", "Ljf0/f0;", "directory", "Ljf0/k;", "fileSystem", "Lp30/h;", "cleanupCoroutineContext", "<init>", "(JLjf0/f0;Ljf0/k;Lp30/h;)V", "", "e", "(Ljava/lang/String;)Ljava/lang/String;", "key", "Lbc/a$c;", "b", "(Ljava/lang/String;)Lbc/a$c;", "Lbc/a$b;", "a", "(Ljava/lang/String;)Lbc/a$b;", "J", "d", "()J", "Ljf0/f0;", "c", "()Ljf0/f0;", "Ljf0/k;", "getFileSystem", "()Ljf0/k;", "Lbc/c;", "Lbc/c;", "cache", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f0 directory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k fileSystem;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bc.c cache;

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lbc/e$b;", "Lbc/a$b;", "Lbc/c$b;", "Lbc/c;", "editor", "<init>", "(Lbc/c$b;)V", "Lbc/e$c;", "b", "()Lbc/e$c;", "Ll30/j0;", "abort", "()V", "a", "Lbc/c$b;", "Ljf0/f0;", "i", "()Ljf0/f0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final c.b editor;

        public b(c.b bVar) {
            this.editor = bVar;
        }

        @Override // bc.a.b
        public void abort() {
            this.editor.a();
        }

        @Override // bc.a.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            c.d dVarC = this.editor.c();
            if (dVarC != null) {
                return new c(dVarC);
            }
            return null;
        }

        @Override // bc.a.b
        public f0 getData() {
            return this.editor.f(1);
        }

        @Override // bc.a.b
        public f0 i() {
            return this.editor.f(0);
        }
    }

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lbc/e$c;", "Lbc/a$c;", "Lbc/c$d;", "Lbc/c;", "snapshot", "<init>", "(Lbc/c$d;)V", "Ll30/j0;", "close", "()V", "Lbc/e$b;", "e", "()Lbc/e$b;", "a", "Lbc/c$d;", "Ljf0/f0;", "i", "()Ljf0/f0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final c.d snapshot;

        public c(c.d dVar) {
            this.snapshot = dVar;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.snapshot.close();
        }

        @Override // bc.a.c
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b i1() {
            c.b bVarE = this.snapshot.e();
            if (bVarE != null) {
                return new b(bVarE);
            }
            return null;
        }

        @Override // bc.a.c
        public f0 getData() {
            return this.snapshot.f(1);
        }

        @Override // bc.a.c
        public f0 i() {
            return this.snapshot.f(0);
        }
    }

    public e(long j11, f0 f0Var, k kVar, h hVar) {
        this.maxSize = j11;
        this.directory = f0Var;
        this.fileSystem = kVar;
        this.cache = new bc.c(getFileSystem(), getDirectory(), hVar, getMaxSize(), 3, 2);
    }

    private final String e(String str) {
        return jf0.h.INSTANCE.c(str).E().n();
    }

    @Override // bc.a
    public a.b a(String key) {
        c.b bVarP0 = this.cache.p0(e(key));
        if (bVarP0 != null) {
            return new b(bVarP0);
        }
        return null;
    }

    @Override // bc.a
    public a.c b(String key) {
        c.d dVarR0 = this.cache.r0(e(key));
        if (dVarR0 != null) {
            return new c(dVarR0);
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public f0 getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public long getMaxSize() {
        return this.maxSize;
    }

    @Override // bc.a
    public k getFileSystem() {
        return this.fileSystem;
    }
}
