package su;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: compiled from: CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0 {
    @NonNull
    public static a0 a(vu.f0 f0Var, String str, File file) {
        return new b(f0Var, str, file);
    }

    public abstract vu.f0 b();

    public abstract File c();

    public abstract String d();
}
