package androidx.datastore.core;

import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/datastore/core/FileReadScope;", "T", "Landroidx/datastore/core/ReadScope;", "Ljava/io/File;", "file", "Landroidx/datastore/core/Serializer;", "serializer", "<init>", "(Ljava/io/File;Landroidx/datastore/core/Serializer;)V", "readData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "close", "()V", "checkNotClosed", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "Landroidx/datastore/core/Serializer;", "getSerializer", "()Landroidx/datastore/core/Serializer;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "datastore-core"}, k = 1, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public class FileReadScope<T> implements ReadScope<T> {
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final File file;
    private final Serializer<T> serializer;

    /* JADX INFO: renamed from: androidx.datastore.core.FileReadScope$readData$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.FileReadScope$readData$2", f = "FileStorage.kt", l = {162, 170}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super T>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ FileReadScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FileReadScope<T> fileReadScope, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.this$0 = fileReadScope;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        
            if (r7 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r0 = r6.L$0
                java.io.Closeable r0 = (java.io.Closeable) r0
                l30.v.b(r7)     // Catch: java.lang.Throwable -> L17
                goto L7f
            L17:
                r7 = move-exception
                goto L89
            L1a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L22:
                java.lang.Object r1 = r6.L$0
                java.io.Closeable r1 = (java.io.Closeable) r1
                l30.v.b(r7)     // Catch: java.lang.Throwable -> L2a
                goto L4b
            L2a:
                r7 = move-exception
                goto L4f
            L2c:
                l30.v.b(r7)
                java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L55
                androidx.datastore.core.FileReadScope<T> r7 = r6.this$0     // Catch: java.io.FileNotFoundException -> L55
                java.io.File r7 = r7.getFile()     // Catch: java.io.FileNotFoundException -> L55
                r1.<init>(r7)     // Catch: java.io.FileNotFoundException -> L55
                androidx.datastore.core.FileReadScope<T> r7 = r6.this$0     // Catch: java.io.FileNotFoundException -> L55
                androidx.datastore.core.Serializer r7 = r7.getSerializer()     // Catch: java.lang.Throwable -> L2a
                r6.L$0 = r1     // Catch: java.lang.Throwable -> L2a
                r6.label = r3     // Catch: java.lang.Throwable -> L2a
                java.lang.Object r7 = r7.readFrom(r1, r6)     // Catch: java.lang.Throwable -> L2a
                if (r7 != r0) goto L4b
                goto L7c
            L4b:
                v30.b.a(r1, r4)     // Catch: java.io.FileNotFoundException -> L55
                return r7
            L4f:
                throw r7     // Catch: java.lang.Throwable -> L50
            L50:
                r3 = move-exception
                v30.b.a(r1, r7)     // Catch: java.io.FileNotFoundException -> L55
                throw r3     // Catch: java.io.FileNotFoundException -> L55
            L55:
                androidx.datastore.core.FileReadScope<T> r7 = r6.this$0
                java.io.File r7 = r7.getFile()
                boolean r7 = r7.exists()
                if (r7 == 0) goto La2
                java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L83
                androidx.datastore.core.FileReadScope<T> r1 = r6.this$0     // Catch: java.lang.Exception -> L83
                java.io.File r1 = r1.getFile()     // Catch: java.lang.Exception -> L83
                r7.<init>(r1)     // Catch: java.lang.Exception -> L83
                androidx.datastore.core.FileReadScope<T> r1 = r6.this$0     // Catch: java.lang.Exception -> L83
                androidx.datastore.core.Serializer r1 = r1.getSerializer()     // Catch: java.lang.Throwable -> L85
                r6.L$0 = r7     // Catch: java.lang.Throwable -> L85
                r6.label = r2     // Catch: java.lang.Throwable -> L85
                java.lang.Object r1 = r1.readFrom(r7, r6)     // Catch: java.lang.Throwable -> L85
                if (r1 != r0) goto L7d
            L7c:
                return r0
            L7d:
                r0 = r7
                r7 = r1
            L7f:
                v30.b.a(r0, r4)     // Catch: java.lang.Exception -> L83
                goto Lac
            L83:
                r7 = move-exception
                goto L8f
            L85:
                r0 = move-exception
                r5 = r0
                r0 = r7
                r7 = r5
            L89:
                throw r7     // Catch: java.lang.Throwable -> L8a
            L8a:
                r1 = move-exception
                v30.b.a(r0, r7)     // Catch: java.lang.Exception -> L83
                throw r1     // Catch: java.lang.Exception -> L83
            L8f:
                boolean r0 = r7 instanceof java.io.FileNotFoundException
                if (r0 == 0) goto La1
                androidx.datastore.core.FileReadScope<T> r0 = r6.this$0
                java.io.File r0 = r0.getFile()
                java.lang.String r0 = r0.getParent()
                java.lang.Exception r7 = androidx.datastore.core.DirectBootExceptionUtilKt.wrapExceptionIfDueToDirectBoot(r0, r7)
            La1:
                throw r7
            La2:
                androidx.datastore.core.FileReadScope<T> r7 = r6.this$0
                androidx.datastore.core.Serializer r7 = r7.getSerializer()
                java.lang.Object r7 = r7.getDefaultValue()
            Lac:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileReadScope.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public FileReadScope(File file, Serializer<T> serializer) {
        s.i(file, "file");
        s.i(serializer, "serializer");
        this.file = file;
        this.serializer = serializer;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
    }

    static /* synthetic */ <T> Object readData$suspendImpl(FileReadScope<T> fileReadScope, Continuation<? super T> continuation) {
        fileReadScope.checkNotClosed();
        return FileStorageKt.runFileDiagnosticsIfNotCorruption(((FileReadScope) fileReadScope).file, new AnonymousClass2(fileReadScope, null), continuation);
    }

    protected final void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @Override // androidx.datastore.core.Closeable
    public void close() {
        this.closed.set(true);
    }

    protected final File getFile() {
        return this.file;
    }

    protected final Serializer<T> getSerializer() {
        return this.serializer;
    }

    @Override // androidx.datastore.core.ReadScope
    public Object readData(Continuation<? super T> continuation) {
        return readData$suspendImpl(this, continuation);
    }
}
