package v60;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: addToStdlib.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<z30.a<?>, Object> f80239a = new ConcurrentHashMap<>();

    public static final Void a(String message) {
        s.i(message, "message");
        throw new IllegalStateException(message.toString());
    }

    public static /* synthetic */ Void b(String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "should not be called";
        }
        return a(str);
    }
}
