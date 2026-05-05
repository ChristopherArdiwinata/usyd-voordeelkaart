package io.grpc;

/* JADX INFO: loaded from: classes5.dex */
public class StatusRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f38622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f38623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f38624c;

    public StatusRuntimeException(x xVar) {
        this(xVar, null);
    }

    public final x a() {
        return this.f38622a;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this.f38624c ? super.fillInStackTrace() : this;
    }

    public StatusRuntimeException(x xVar, r rVar) {
        this(xVar, rVar, true);
    }

    StatusRuntimeException(x xVar, r rVar, boolean z11) {
        super(x.g(xVar), xVar.l());
        this.f38622a = xVar;
        this.f38623b = rVar;
        this.f38624c = z11;
        fillInStackTrace();
    }
}
