package io.grpc;

/* JADX INFO: loaded from: classes5.dex */
public class StatusException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f38619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f38620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38621c;

    public StatusException(x xVar) {
        this(xVar, null);
    }

    public final x a() {
        return this.f38619a;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this.f38621c ? super.fillInStackTrace() : this;
    }

    public StatusException(x xVar, r rVar) {
        this(xVar, rVar, true);
    }

    StatusException(x xVar, r rVar, boolean z11) {
        super(x.g(xVar), xVar.l());
        this.f38619a = xVar;
        this.f38620b = rVar;
        this.f38621c = z11;
        fillInStackTrace();
    }
}
