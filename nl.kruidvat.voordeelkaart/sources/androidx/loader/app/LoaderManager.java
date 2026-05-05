package androidx.loader.app;

import androidx.annotation.NonNull;
import androidx.view.LifecycleOwner;
import androidx.view.g1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LoaderManager {
    @NonNull
    public static <T extends LifecycleOwner & g1> LoaderManager b(@NonNull T t11) {
        return new a(t11, t11.getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void c();
}
