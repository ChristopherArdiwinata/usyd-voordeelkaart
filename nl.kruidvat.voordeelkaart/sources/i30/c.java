package i30;

import ct.t;
import io.grpc.b;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ClientCalls.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f36545a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f36546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final b.c<a> f36547c;

    /* JADX INFO: compiled from: ClientCalls.java */
    enum a {
        BLOCKING,
        FUTURE,
        ASYNC
    }

    static {
        f36546b = !t.a(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        f36547c = b.c.b("internal-stub-type");
    }

    private c() {
    }
}
