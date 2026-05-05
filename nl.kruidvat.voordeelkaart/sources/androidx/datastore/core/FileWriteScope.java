package androidx.datastore.core;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/datastore/core/FileWriteScope;", "T", "Landroidx/datastore/core/FileReadScope;", "Landroidx/datastore/core/WriteScope;", "Ljava/io/File;", "file", "Landroidx/datastore/core/Serializer;", "serializer", "<init>", "(Ljava/io/File;Landroidx/datastore/core/Serializer;)V", "value", "Ll30/j0;", "writeData", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class FileWriteScope<T> extends FileReadScope<T> implements WriteScope<T> {

    /* JADX INFO: renamed from: androidx.datastore.core.FileWriteScope$writeData$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.FileWriteScope$writeData$2", f = "FileStorage.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super j0>, Object> {
        final /* synthetic */ T $value;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FileWriteScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FileWriteScope<T> fileWriteScope, T t11, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.this$0 = fileWriteScope;
            this.$value = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Exception {
            java.io.Closeable closeable;
            Throwable th2;
            FileOutputStream fileOutputStream;
            Object objF = q30.b.f();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(this.this$0.getFile());
                    FileWriteScope<T> fileWriteScope = this.this$0;
                    T t11 = this.$value;
                    try {
                        Serializer<T> serializer = fileWriteScope.getSerializer();
                        UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream2);
                        this.L$0 = fileOutputStream2;
                        this.L$1 = fileOutputStream2;
                        this.label = 1;
                        if (serializer.writeTo(t11, uncloseableOutputStream, this) == objF) {
                            return objF;
                        }
                        fileOutputStream = fileOutputStream2;
                        closeable = fileOutputStream;
                    } catch (Throwable th3) {
                        closeable = fileOutputStream2;
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fileOutputStream = (FileOutputStream) this.L$1;
                    closeable = (java.io.Closeable) this.L$0;
                    try {
                        v.b(obj);
                    } catch (Throwable th4) {
                        th2 = th4;
                        try {
                            throw th2;
                        } catch (Throwable th5) {
                            v30.b.a(closeable, th2);
                            throw th5;
                        }
                    }
                }
                fileOutputStream.getFD().sync();
                j0 j0Var = j0.f45804a;
                v30.b.a(closeable, null);
                return j0.f45804a;
            } catch (Exception e11) {
                if (e11 instanceof FileNotFoundException) {
                    throw DirectBootExceptionUtilKt.wrapExceptionIfDueToDirectBoot(this.this$0.getFile().getParent(), e11);
                }
                throw e11;
            }
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileWriteScope(File file, Serializer<T> serializer) {
        super(file, serializer);
        s.i(file, "file");
        s.i(serializer, "serializer");
    }

    @Override // androidx.datastore.core.WriteScope
    public Object writeData(T t11, Continuation<? super j0> continuation) throws IOException {
        checkNotClosed();
        Object objRunFileDiagnosticsIfNotCorruption = FileStorageKt.runFileDiagnosticsIfNotCorruption(getFile(), new AnonymousClass2(this, t11, null), continuation);
        return objRunFileDiagnosticsIfNotCorruption == q30.b.f() ? objRunFileDiagnosticsIfNotCorruption : j0.f45804a;
    }
}
