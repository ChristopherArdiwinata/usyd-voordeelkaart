package androidx.test.internal.util;

import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.platform.ThreadChecker;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Checks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadChecker f8518a;

    static {
        List listA = ServiceLoaderWrapper.a(ThreadChecker.class);
        if (listA.isEmpty()) {
            f8518a = new ThreadChecker() { // from class: androidx.test.internal.util.Checks.1
            };
        } else {
            if (listA.size() != 1) {
                throw new IllegalStateException(String.format("Found more than one %s implementations.", ThreadChecker.class.getName()));
            }
            f8518a = (ThreadChecker) listA.get(0);
        }
    }

    public static <T> T a(T t11) {
        t11.getClass();
        return t11;
    }
}
