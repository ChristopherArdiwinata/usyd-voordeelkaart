package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a<\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0082@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Ljava/io/File;", "file", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "runFileDiagnosticsIfNotCorruption", "(Ljava/io/File;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core"}, k = 2, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class FileStorageKt {

    /* JADX INFO: renamed from: androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.FileStorageKt", f = "FileStorage.kt", l = {224}, m = "runFileDiagnosticsIfNotCorruption", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1<T> extends kotlin.coroutines.jvm.internal.d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileStorageKt.runFileDiagnosticsIfNotCorruption(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object runFileDiagnosticsIfNotCorruption(java.io.File r4, z30.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super T> r6) throws java.io.IOException {
        /*
            boolean r0 = r6 instanceof androidx.datastore.core.FileStorageKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1 r0 = (androidx.datastore.core.FileStorageKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1 r0 = new androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            java.io.File r4 = (java.io.File) r4
            l30.v.b(r6)     // Catch: java.io.IOException -> L2d
            return r6
        L2d:
            r5 = move-exception
            goto L46
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            l30.v.b(r6)
            r0.L$0 = r4     // Catch: java.io.IOException -> L2d
            r0.label = r3     // Catch: java.io.IOException -> L2d
            java.lang.Object r4 = r5.invoke(r0)     // Catch: java.io.IOException -> L2d
            if (r4 != r1) goto L45
            return r1
        L45:
            return r4
        L46:
            boolean r6 = r5 instanceof androidx.datastore.core.CorruptionException
            if (r6 == 0) goto L4b
            throw r5
        L4b:
            androidx.datastore.core.FileDiagnostics r6 = androidx.datastore.core.FileDiagnostics.INSTANCE
            java.io.IOException r4 = r6.attachFileDebugInfo(r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageKt.runFileDiagnosticsIfNotCorruption(java.io.File, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
