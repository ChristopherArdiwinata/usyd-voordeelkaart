package com.google.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes4.dex */
public class h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p f20323e = p.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f20324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f20325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile u0 f20326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile i f20327d;

    protected void a(u0 u0Var) {
        if (this.f20326c != null) {
            return;
        }
        synchronized (this) {
            if (this.f20326c != null) {
                return;
            }
            try {
                if (this.f20324a != null) {
                    this.f20326c = u0Var.getParserForType().a(this.f20324a, this.f20325b);
                    this.f20327d = this.f20324a;
                } else {
                    this.f20326c = u0Var;
                    this.f20327d = i.f20331b;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f20326c = u0Var;
                this.f20327d = i.f20331b;
            }
        }
    }

    public int b() {
        if (this.f20327d != null) {
            return this.f20327d.size();
        }
        i iVar = this.f20324a;
        if (iVar != null) {
            return iVar.size();
        }
        if (this.f20326c != null) {
            return this.f20326c.getSerializedSize();
        }
        return 0;
    }

    public u0 c(u0 u0Var) {
        a(u0Var);
        return this.f20326c;
    }

    public u0 d(u0 u0Var) {
        u0 u0Var2 = this.f20326c;
        this.f20324a = null;
        this.f20327d = null;
        this.f20326c = u0Var;
        return u0Var2;
    }

    public i e() {
        if (this.f20327d != null) {
            return this.f20327d;
        }
        i iVar = this.f20324a;
        if (iVar != null) {
            return iVar;
        }
        synchronized (this) {
            try {
                if (this.f20327d != null) {
                    return this.f20327d;
                }
                if (this.f20326c == null) {
                    this.f20327d = i.f20331b;
                } else {
                    this.f20327d = this.f20326c.toByteString();
                }
                return this.f20327d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
