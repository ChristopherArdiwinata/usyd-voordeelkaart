package bc;

import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import f70.k0;
import f70.o0;
import f70.p0;
import f70.w2;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jf0.f0;
import jf0.l;
import jf0.m0;
import jf0.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import sc.g0;
import sc.k;
import x60.o;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DiskLruCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\b\u0005*\u0001b\b\u0000\u0018\u0000 e2\u00060\u0001j\u0002`\u0002:\u0004<8:6B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0012J#\u0010 \u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001cR\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001e2\n\u0010%\u001a\u00060$R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b*\u0010#J\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u0019J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\u001e\u00101\u001a\b\u0018\u000100R\u00020\u00002\u0006\u0010-\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0018\u00010\u001cR\u00020\u00002\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010>\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107R\u0014\u0010@\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00107R\u0014\u0010B\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00107R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u00060$R\u00020\u00000C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010O\u001a\u00060Kj\u0002`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00109R\u0016\u0010S\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010;R\u0018\u0010V\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010]\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010XR\u0016\u0010_\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010XR\u0016\u0010a\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010XR\u0014\u0010\u0004\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lbc/c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Ljf0/k;", "fileSystem", "Ljf0/f0;", "directory", "Lp30/h;", "cleanupCoroutineContext", "", "maxSize", "", "appVersion", "valueCount", "<init>", "(Ljf0/k;Ljf0/f0;Lp30/h;JII)V", "Ll30/j0;", "W0", "()V", "Ljf0/f;", "D0", "()Ljf0/f;", "", "line", "X0", "(Ljava/lang/String;)V", "T0", "S1", "Lbc/c$b;", "editor", "", "success", "n0", "(Lbc/c$b;Z)V", "A0", "()Z", "Lbc/c$c;", "entry", "b1", "(Lbc/c$c;)Z", "i0", "d1", "c1", "o0", "C0", "key", "R1", "v0", "Lbc/c$d;", "r0", "(Ljava/lang/String;)Lbc/c$d;", "p0", "(Ljava/lang/String;)Lbc/c$b;", "close", "a", "Ljf0/f0;", "b", "J", "c", "I", "d", "e", "journalFile", "f", "journalFileTmp", "g", "journalFileBackup", "", "h", "Ljava/util/Map;", "lruEntries", "Lf70/o0;", "i", "Lf70/o0;", "cleanupScope", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "j", "Ljava/lang/Object;", "lock", "k", "size", "l", "operationsSinceRewrite", "m", "Ljf0/f;", "journalWriter", "n", "Z", "hasJournalErrors", "o", "initialized", "p", "closed", "q", "mostRecentTrimFailed", "r", "mostRecentRebuildFailed", "bc/c$e", "x", "Lbc/c$e;", "y", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f0 directory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long maxSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int appVersion;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int valueCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f0 journalFile;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f0 journalFileTmp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f0 journalFileBackup;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<String, C0161c> lruEntries;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final o0 cleanupScope;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int operationsSinceRewrite;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private jf0.f journalWriter;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean hasJournalErrors;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mostRecentTrimFailed;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean mostRecentRebuildFailed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final e fileSystem;
    private static final o A = new o("[a-z0-9_-]{1,120}");

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0018\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0015\u001a\b\u0018\u00010\u0014R\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lbc/c$b;", "", "Lbc/c$c;", "Lbc/c;", "entry", "<init>", "(Lbc/c;Lbc/c$c;)V", "", "success", "Ll30/j0;", "d", "(Z)V", "", "index", "Ljf0/f0;", "f", "(I)Ljf0/f0;", "e", "()V", "b", "Lbc/c$d;", "c", "()Lbc/c$d;", "a", "Lbc/c$c;", "g", "()Lbc/c$c;", "Z", "closed", "", "[Z", "h", "()[Z", "written", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C0161c entry;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean[] written;

        public b(C0161c c0161c) {
            this.entry = c0161c;
            this.written = new boolean[c.this.valueCount];
        }

        private final void d(boolean success) {
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    if (this.closed) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (s.e(this.entry.getCurrentEditor(), this)) {
                        cVar.n0(this, success);
                    }
                    this.closed = true;
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void a() {
            d(false);
        }

        public final void b() {
            d(true);
        }

        public final d c() {
            d dVarR0;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                b();
                dVarR0 = cVar.r0(this.entry.getKey());
            }
            return dVarR0;
        }

        public final void e() {
            if (s.e(this.entry.getCurrentEditor(), this)) {
                this.entry.m(true);
            }
        }

        public final f0 f(int index) {
            f0 f0Var;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                if (this.closed) {
                    throw new IllegalStateException("editor is closed");
                }
                this.written[index] = true;
                f0 f0Var2 = this.entry.c().get(index);
                k.b(cVar.fileSystem, f0Var2, false, 2, null);
                f0Var = f0Var2;
            }
            return f0Var;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final C0161c getEntry() {
            return this.entry;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean[] getWritten() {
            return this.written;
        }
    }

    /* JADX INFO: renamed from: bc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u000fR\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0013\u0010\"R'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b \u0010\"R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R(\u00105\u001a\b\u0018\u000100R\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u00101\u001a\u0004\b\u0018\u00102\"\u0004\b3\u00104R\"\u0010;\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lbc/c$c;", "", "", "key", "<init>", "(Lbc/c;Ljava/lang/String;)V", "", "strings", "Ll30/j0;", "j", "(Ljava/util/List;)V", "Ljf0/f;", "writer", "o", "(Ljf0/f;)V", "Lbc/c$d;", "Lbc/c;", "n", "()Lbc/c$d;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "b", "[J", "e", "()[J", "lengths", "Ljava/util/ArrayList;", "Ljf0/f0;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "cleanFiles", "dirtyFiles", "", "Z", "g", "()Z", "l", "(Z)V", "readable", "f", "h", "m", "zombie", "Lbc/c$b;", "Lbc/c$b;", "()Lbc/c$b;", "i", "(Lbc/c$b;)V", "currentEditor", "", "I", "()I", "k", "(I)V", "lockingSnapshotCount", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class C0161c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long[] lengths;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<f0> cleanFiles;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<f0> dirtyFiles;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean readable;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean zombie;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private b currentEditor;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private int lockingSnapshotCount;

        public C0161c(String str) {
            this.key = str;
            this.lengths = new long[c.this.valueCount];
            this.cleanFiles = new ArrayList<>(c.this.valueCount);
            this.dirtyFiles = new ArrayList<>(c.this.valueCount);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(h.f20778d);
            int length = sb2.length();
            int i11 = c.this.valueCount;
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(i12);
                this.cleanFiles.add(c.this.directory.m(sb2.toString()));
                sb2.append(".tmp");
                this.dirtyFiles.add(c.this.directory.m(sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final ArrayList<f0> a() {
            return this.cleanFiles;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getCurrentEditor() {
            return this.currentEditor;
        }

        public final ArrayList<f0> c() {
            return this.dirtyFiles;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long[] getLengths() {
            return this.lengths;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLockingSnapshotCount() {
            return this.lockingSnapshotCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getReadable() {
            return this.readable;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getZombie() {
            return this.zombie;
        }

        public final void i(b bVar) {
            this.currentEditor = bVar;
        }

        public final void j(List<String> strings) throws IOException {
            if (strings.size() != c.this.valueCount) {
                throw new IOException("unexpected journal line: " + strings);
            }
            try {
                int size = strings.size();
                for (int i11 = 0; i11 < size; i11++) {
                    this.lengths[i11] = Long.parseLong(strings.get(i11));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + strings);
            }
        }

        public final void k(int i11) {
            this.lockingSnapshotCount = i11;
        }

        public final void l(boolean z11) {
            this.readable = z11;
        }

        public final void m(boolean z11) {
            this.zombie = z11;
        }

        public final d n() {
            if (!this.readable || this.currentEditor != null || this.zombie) {
                return null;
            }
            ArrayList<f0> arrayList = this.cleanFiles;
            c cVar = c.this;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!cVar.fileSystem.I(arrayList.get(i11))) {
                    try {
                        cVar.b1(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.lockingSnapshotCount++;
            return c.this.new d(this);
        }

        public final void o(jf0.f writer) throws IOException {
            for (long j11 : this.lengths) {
                writer.writeByte(32).M0(j11);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0005\u001a\u00060\u0003R\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lbc/c$d;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lbc/c$c;", "Lbc/c;", "entry", "<init>", "(Lbc/c;Lbc/c$c;)V", "", "index", "Ljf0/f0;", "f", "(I)Ljf0/f0;", "Ll30/j0;", "close", "()V", "Lbc/c$b;", "e", "()Lbc/c$b;", "a", "Lbc/c$c;", "getEntry", "()Lbc/c$c;", "", "b", "Z", "closed", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class d implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C0161c entry;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public d(C0161c c0161c) {
            this.entry = c0161c;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    this.entry.k(r2.getLockingSnapshotCount() - 1);
                    if (this.entry.getLockingSnapshotCount() == 0 && this.entry.getZombie()) {
                        cVar.b1(this.entry);
                    }
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final b e() {
            b bVarP0;
            Object obj = c.this.lock;
            c cVar = c.this;
            synchronized (obj) {
                close();
                bVarP0 = cVar.p0(this.entry.getKey());
            }
            return bVarP0;
        }

        public final f0 f(int index) {
            if (this.closed) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.entry.a().get(index);
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"bc/c$e", "Ljf0/l;", "Ljf0/f0;", "file", "", "mustCreate", "Ljf0/m0;", "o0", "(Ljf0/f0;Z)Ljf0/m0;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends l {
        e(jf0.k kVar) {
            super(kVar);
        }

        @Override // jf0.l, jf0.k
        public m0 o0(f0 file, boolean mustCreate) throws IOException {
            f0 f0VarK = file.k();
            if (f0VarK != null) {
                k(f0VarK);
            }
            return super.o0(file, mustCreate);
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10080a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f10080a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Object obj2 = c.this.lock;
            c cVar = c.this;
            synchronized (obj2) {
                if (!cVar.initialized || cVar.closed) {
                    return j0.f45804a;
                }
                try {
                    cVar.d1();
                } catch (IOException unused) {
                    cVar.mostRecentTrimFailed = true;
                }
                try {
                    if (cVar.A0()) {
                        cVar.S1();
                    }
                } catch (IOException unused2) {
                    cVar.mostRecentRebuildFailed = true;
                    cVar.journalWriter = z.b(z.a());
                }
                return j0.f45804a;
            }
        }
    }

    public c(jf0.k kVar, f0 f0Var, p30.h hVar, long j11, int i11, int i12) {
        this.directory = f0Var;
        this.maxSize = j11;
        this.appVersion = i11;
        this.valueCount = i12;
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = f0Var.m("journal");
        this.journalFileTmp = f0Var.m("journal.tmp");
        this.journalFileBackup = f0Var.m("journal.bkp");
        this.lruEntries = sc.c.b(0, 0.0f, 3, null);
        p30.h hVarPlus = hVar.plus(w2.b(null, 1, null));
        k0 k0VarJ = g0.j(hVar);
        this.cleanupScope = p0.a(hVarPlus.plus(k0.W1(k0VarJ == null ? sc.e.a() : k0VarJ, 1, null, 2, null)));
        this.lock = new Object();
        this.fileSystem = new e(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A0() {
        return this.operationsSinceRewrite >= 2000;
    }

    private final void C0() {
        f70.k.d(this.cleanupScope, null, null, new f(null), 3, null);
    }

    private final jf0.f D0() {
        return z.b(new bc.d(this.fileSystem.e(this.journalFile), new z30.l() { // from class: bc.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.P0(this.f10043a, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P0(c cVar, IOException iOException) {
        cVar.hasJournalErrors = true;
        return j0.f45804a;
    }

    private final void R1(String key) {
        if (A.j(key)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + key + '\"').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S1() {
        Throwable th2;
        synchronized (this.lock) {
            try {
                jf0.f fVar = this.journalWriter;
                if (fVar != null) {
                    fVar.close();
                }
                jf0.f fVarB = z.b(this.fileSystem.o0(this.journalFileTmp, false));
                try {
                    fVarB.f0("libcore.io.DiskLruCache").writeByte(10);
                    fVarB.f0("1").writeByte(10);
                    fVarB.M0(this.appVersion).writeByte(10);
                    fVarB.M0(this.valueCount).writeByte(10);
                    fVarB.writeByte(10);
                    for (C0161c c0161c : this.lruEntries.values()) {
                        if (c0161c.getCurrentEditor() != null) {
                            fVarB.f0("DIRTY");
                            fVarB.writeByte(32);
                            fVarB.f0(c0161c.getKey());
                            fVarB.writeByte(10);
                        } else {
                            fVarB.f0("CLEAN");
                            fVarB.writeByte(32);
                            fVarB.f0(c0161c.getKey());
                            c0161c.o(fVarB);
                            fVarB.writeByte(10);
                        }
                    }
                    j0 j0Var = j0.f45804a;
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                            th2 = null;
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    } else {
                        th2 = null;
                    }
                } catch (Throwable th4) {
                    if (fVarB != null) {
                        try {
                            fVarB.close();
                        } catch (Throwable th5) {
                            l30.g.a(th4, th5);
                        }
                    }
                    th2 = th4;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (this.fileSystem.I(this.journalFile)) {
                    this.fileSystem.g(this.journalFile, this.journalFileBackup);
                    this.fileSystem.g(this.journalFileTmp, this.journalFile);
                    this.fileSystem.A(this.journalFileBackup);
                } else {
                    this.fileSystem.g(this.journalFileTmp, this.journalFile);
                }
                this.journalWriter = D0();
                this.operationsSinceRewrite = 0;
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
                j0 j0Var2 = j0.f45804a;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    private final void T0() throws IOException {
        Iterator<C0161c> it = this.lruEntries.values().iterator();
        long j11 = 0;
        while (it.hasNext()) {
            C0161c next = it.next();
            int i11 = 0;
            if (next.getCurrentEditor() == null) {
                int i12 = this.valueCount;
                while (i11 < i12) {
                    j11 += next.getLengths()[i11];
                    i11++;
                }
            } else {
                next.i(null);
                int i13 = this.valueCount;
                while (i11 < i13) {
                    this.fileSystem.A(next.a().get(i11));
                    this.fileSystem.A(next.c().get(i11));
                    i11++;
                }
                it.remove();
            }
        }
        this.size = j11;
    }

    private final void W0() throws Throwable {
        jf0.g gVarC = z.c(this.fileSystem.p0(this.journalFile));
        try {
            String strS0 = gVarC.s0();
            String strS02 = gVarC.s0();
            String strS03 = gVarC.s0();
            String strS04 = gVarC.s0();
            String strS05 = gVarC.s0();
            if (!s.e("libcore.io.DiskLruCache", strS0) || !s.e("1", strS02) || !s.e(String.valueOf(this.appVersion), strS03) || !s.e(String.valueOf(this.valueCount), strS04) || strS05.length() > 0) {
                throw new IOException("unexpected journal header: [" + strS0 + ", " + strS02 + ", " + strS03 + ", " + strS04 + ", " + strS05 + ']');
            }
            int i11 = 0;
            while (true) {
                try {
                    X0(gVarC.s0());
                    i11++;
                } catch (EOFException unused) {
                    this.operationsSinceRewrite = i11 - this.lruEntries.size();
                    if (gVarC.a1()) {
                        this.journalWriter = D0();
                    } else {
                        S1();
                    }
                    j0 j0Var = j0.f45804a;
                    if (gVarC != null) {
                        try {
                            gVarC.close();
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        th = null;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (gVarC != null) {
                try {
                    gVarC.close();
                } catch (Throwable th4) {
                    l30.g.a(th, th4);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    private final void X0(String line) throws IOException {
        String strSubstring;
        int iN0 = r.n0(line, ' ', 0, false, 6, null);
        if (iN0 == -1) {
            throw new IOException("unexpected journal line: " + line);
        }
        int i11 = iN0 + 1;
        int iN02 = r.n0(line, ' ', i11, false, 4, null);
        if (iN02 == -1) {
            strSubstring = line.substring(i11);
            s.h(strSubstring, "substring(...)");
            if (iN0 == 6 && r.V(line, "REMOVE", false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = line.substring(i11, iN02);
            s.h(strSubstring, "substring(...)");
        }
        Map<String, C0161c> map = this.lruEntries;
        C0161c c0161c = map.get(strSubstring);
        if (c0161c == null) {
            c0161c = new C0161c(strSubstring);
            map.put(strSubstring, c0161c);
        }
        C0161c c0161c2 = c0161c;
        if (iN02 != -1 && iN0 == 5 && r.V(line, "CLEAN", false, 2, null)) {
            String strSubstring2 = line.substring(iN02 + 1);
            s.h(strSubstring2, "substring(...)");
            List<String> listO0 = r.O0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            c0161c2.l(true);
            c0161c2.i(null);
            c0161c2.j(listO0);
            return;
        }
        if (iN02 == -1 && iN0 == 5 && r.V(line, "DIRTY", false, 2, null)) {
            c0161c2.i(new b(c0161c2));
            return;
        }
        if (iN02 == -1 && iN0 == 4 && r.V(line, "READ", false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + line);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b1(C0161c entry) throws IOException {
        jf0.f fVar;
        if (entry.getLockingSnapshotCount() > 0 && (fVar = this.journalWriter) != null) {
            fVar.f0("DIRTY");
            fVar.writeByte(32);
            fVar.f0(entry.getKey());
            fVar.writeByte(10);
            fVar.flush();
        }
        if (entry.getLockingSnapshotCount() > 0 || entry.getCurrentEditor() != null) {
            entry.m(true);
            return true;
        }
        int i11 = this.valueCount;
        for (int i12 = 0; i12 < i11; i12++) {
            this.fileSystem.A(entry.a().get(i12));
            this.size -= entry.getLengths()[i12];
            entry.getLengths()[i12] = 0;
        }
        this.operationsSinceRewrite++;
        jf0.f fVar2 = this.journalWriter;
        if (fVar2 != null) {
            fVar2.f0("REMOVE");
            fVar2.writeByte(32);
            fVar2.f0(entry.getKey());
            fVar2.writeByte(10);
            fVar2.flush();
        }
        this.lruEntries.remove(entry.getKey());
        if (A0()) {
            C0();
        }
        return true;
    }

    private final boolean c1() throws IOException {
        for (C0161c c0161c : this.lruEntries.values()) {
            if (!c0161c.getZombie()) {
                b1(c0161c);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d1() {
        while (this.size > this.maxSize) {
            if (!c1()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    private final void i0() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(b editor, boolean success) {
        synchronized (this.lock) {
            C0161c entry = editor.getEntry();
            if (!s.e(entry.getCurrentEditor(), editor)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!success || entry.getZombie()) {
                int i11 = this.valueCount;
                for (int i12 = 0; i12 < i11; i12++) {
                    this.fileSystem.A(entry.c().get(i12));
                }
            } else {
                int i13 = this.valueCount;
                for (int i14 = 0; i14 < i13; i14++) {
                    if (editor.getWritten()[i14] && !this.fileSystem.I(entry.c().get(i14))) {
                        editor.a();
                        return;
                    }
                }
                int i15 = this.valueCount;
                for (int i16 = 0; i16 < i15; i16++) {
                    f0 f0Var = entry.c().get(i16);
                    f0 f0Var2 = entry.a().get(i16);
                    if (this.fileSystem.I(f0Var)) {
                        this.fileSystem.g(f0Var, f0Var2);
                    } else {
                        k.b(this.fileSystem, entry.a().get(i16), false, 2, null);
                    }
                    long j11 = entry.getLengths()[i16];
                    Long size = this.fileSystem.a0(f0Var2).getSize();
                    long jLongValue = size != null ? size.longValue() : 0L;
                    entry.getLengths()[i16] = jLongValue;
                    this.size = (this.size - j11) + jLongValue;
                }
            }
            entry.i(null);
            if (entry.getZombie()) {
                b1(entry);
                return;
            }
            this.operationsSinceRewrite++;
            jf0.f fVar = this.journalWriter;
            s.f(fVar);
            if (success || entry.getReadable()) {
                entry.l(true);
                fVar.f0("CLEAN");
                fVar.writeByte(32);
                fVar.f0(entry.getKey());
                entry.o(fVar);
                fVar.writeByte(10);
            } else {
                this.lruEntries.remove(entry.getKey());
                fVar.f0("REMOVE");
                fVar.writeByte(32);
                fVar.f0(entry.getKey());
                fVar.writeByte(10);
            }
            fVar.flush();
            if (this.size > this.maxSize || A0()) {
                C0();
            }
            j0 j0Var = j0.f45804a;
        }
    }

    private final void o0() throws IOException {
        close();
        k.c(this.fileSystem, this.directory);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            try {
                if (this.initialized && !this.closed) {
                    for (C0161c c0161c : (C0161c[]) this.lruEntries.values().toArray(new C0161c[0])) {
                        b currentEditor = c0161c.getCurrentEditor();
                        if (currentEditor != null) {
                            currentEditor.e();
                        }
                    }
                    d1();
                    p0.e(this.cleanupScope, null, 1, null);
                    jf0.f fVar = this.journalWriter;
                    s.f(fVar);
                    fVar.close();
                    this.journalWriter = null;
                    this.closed = true;
                    j0 j0Var = j0.f45804a;
                    return;
                }
                this.closed = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final b p0(String key) {
        synchronized (this.lock) {
            i0();
            R1(key);
            v0();
            C0161c c0161c = this.lruEntries.get(key);
            if ((c0161c != null ? c0161c.getCurrentEditor() : null) != null) {
                return null;
            }
            if (c0161c != null && c0161c.getLockingSnapshotCount() != 0) {
                return null;
            }
            if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                jf0.f fVar = this.journalWriter;
                s.f(fVar);
                fVar.f0("DIRTY");
                fVar.writeByte(32);
                fVar.f0(key);
                fVar.writeByte(10);
                fVar.flush();
                if (this.hasJournalErrors) {
                    return null;
                }
                if (c0161c == null) {
                    c0161c = new C0161c(key);
                    this.lruEntries.put(key, c0161c);
                }
                b bVar = new b(c0161c);
                c0161c.i(bVar);
                return bVar;
            }
            C0();
            return null;
        }
    }

    public final d r0(String key) {
        d dVarN;
        synchronized (this.lock) {
            i0();
            R1(key);
            v0();
            C0161c c0161c = this.lruEntries.get(key);
            if (c0161c != null && (dVarN = c0161c.n()) != null) {
                this.operationsSinceRewrite++;
                jf0.f fVar = this.journalWriter;
                s.f(fVar);
                fVar.f0("READ");
                fVar.writeByte(32);
                fVar.f0(key);
                fVar.writeByte(10);
                fVar.flush();
                if (A0()) {
                    C0();
                }
                return dVarN;
            }
            return null;
        }
    }

    public final void v0() {
        synchronized (this.lock) {
            try {
                if (this.initialized) {
                    return;
                }
                this.fileSystem.A(this.journalFileTmp);
                if (this.fileSystem.I(this.journalFileBackup)) {
                    if (this.fileSystem.I(this.journalFile)) {
                        this.fileSystem.A(this.journalFileBackup);
                    } else {
                        this.fileSystem.g(this.journalFileBackup, this.journalFile);
                    }
                }
                if (this.fileSystem.I(this.journalFile)) {
                    try {
                        W0();
                        T0();
                        this.initialized = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            o0();
                            this.closed = false;
                            S1();
                            this.initialized = true;
                            j0 j0Var = j0.f45804a;
                        } catch (Throwable th2) {
                            this.closed = false;
                            throw th2;
                        }
                    }
                }
                S1();
                this.initialized = true;
                j0 j0Var2 = j0.f45804a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
