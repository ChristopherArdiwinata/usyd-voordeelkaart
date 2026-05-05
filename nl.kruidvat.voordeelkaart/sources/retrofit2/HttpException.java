package retrofit2;

import gk0.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class HttpException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f65726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f65727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient y<?> f65728c;

    public HttpException(y<?> yVar) {
        super(a(yVar));
        this.f65726a = yVar.b();
        this.f65727b = yVar.h();
        this.f65728c = yVar;
    }

    private static String a(y<?> yVar) {
        Objects.requireNonNull(yVar, "response == null");
        return "HTTP " + yVar.b() + " " + yVar.h();
    }
}
