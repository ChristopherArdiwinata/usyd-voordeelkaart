package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes4.dex */
public class c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final o f18723e = o.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f18724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f18725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile p0 f18726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile h f18727d;

    protected void a(p0 p0Var) {
        if (this.f18726c != null) {
            return;
        }
        synchronized (this) {
            if (this.f18726c != null) {
                return;
            }
            try {
                if (this.f18724a != null) {
                    this.f18726c = p0Var.getParserForType().b(this.f18724a, this.f18725b);
                    this.f18727d = this.f18724a;
                } else {
                    this.f18726c = p0Var;
                    this.f18727d = h.f18756b;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f18726c = p0Var;
                this.f18727d = h.f18756b;
            }
        }
    }

    public int b() {
        if (this.f18727d != null) {
            return this.f18727d.size();
        }
        h hVar = this.f18724a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.f18726c != null) {
            return this.f18726c.getSerializedSize();
        }
        return 0;
    }

    public p0 c(p0 p0Var) {
        a(p0Var);
        return this.f18726c;
    }

    public p0 d(p0 p0Var) {
        p0 p0Var2 = this.f18726c;
        this.f18724a = null;
        this.f18727d = null;
        this.f18726c = p0Var;
        return p0Var2;
    }

    public h e() {
        if (this.f18727d != null) {
            return this.f18727d;
        }
        h hVar = this.f18724a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            try {
                if (this.f18727d != null) {
                    return this.f18727d;
                }
                if (this.f18726c == null) {
                    this.f18727d = h.f18756b;
                } else {
                    this.f18727d = this.f18726c.toByteString();
                }
                return this.f18727d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
