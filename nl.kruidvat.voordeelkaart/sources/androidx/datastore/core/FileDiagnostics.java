package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FileDiagnostics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¨\u0006\f"}, d2 = {"Landroidx/datastore/core/FileDiagnostics;", "", "<init>", "()V", "attachFileDebugInfo", "Ljava/io/IOException;", "file", "Ljava/io/File;", "cause", "attachParentStacktrace", "attachFileSystemMessage", "origException", "datastore-core"}, k = 1, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class FileDiagnostics {
    public static final FileDiagnostics INSTANCE = new FileDiagnostics();

    private FileDiagnostics() {
    }

    private final IOException attachFileSystemMessage(File file, IOException origException) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Inoperable file:");
        try {
            sb2.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb2.append(" failed to attach additional metadata");
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return new IOException(string, origException);
    }

    private final IOException attachParentStacktrace(File file, IOException cause) {
        File parentFile = file.getParentFile();
        return parentFile == null ? attachFileSystemMessage(file, cause) : parentFile.exists() ? parentFile.isFile() ? parentFile.canRead() ? parentFile.canWrite() ? attachFileSystemMessage(file, cause) : attachFileSystemMessage(file, cause) : parentFile.canWrite() ? attachFileSystemMessage(file, cause) : attachFileSystemMessage(file, cause) : parentFile.canRead() ? parentFile.canWrite() ? attachFileSystemMessage(file, cause) : attachFileSystemMessage(file, cause) : parentFile.canWrite() ? attachFileSystemMessage(file, cause) : attachFileSystemMessage(file, cause) : attachFileSystemMessage(file, cause);
    }

    public final IOException attachFileDebugInfo(File file, IOException cause) {
        s.i(file, "file");
        s.i(cause, "cause");
        return file.exists() ? file.isFile() ? file.canRead() ? file.canWrite() ? attachParentStacktrace(file, cause) : attachParentStacktrace(file, cause) : file.canWrite() ? attachParentStacktrace(file, cause) : attachParentStacktrace(file, cause) : file.canRead() ? file.canWrite() ? attachParentStacktrace(file, cause) : attachParentStacktrace(file, cause) : file.canWrite() ? attachParentStacktrace(file, cause) : attachParentStacktrace(file, cause) : attachParentStacktrace(file, cause);
    }
}
