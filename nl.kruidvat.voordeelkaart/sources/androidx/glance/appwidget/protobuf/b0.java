package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f7351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f7352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile p0 f7353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile g f7354d;

    protected void a(p0 p0Var) {
        if (this.f7353c != null) {
            return;
        }
        synchronized (this) {
            if (this.f7353c != null) {
                return;
            }
            try {
                if (this.f7351a != null) {
                    this.f7353c = p0Var.getParserForType().b(this.f7351a, this.f7352b);
                    this.f7354d = this.f7351a;
                } else {
                    this.f7353c = p0Var;
                    this.f7354d = g.f7368b;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f7353c = p0Var;
                this.f7354d = g.f7368b;
            }
        }
    }

    public int b() {
        if (this.f7354d != null) {
            return this.f7354d.size();
        }
        g gVar = this.f7351a;
        if (gVar != null) {
            return gVar.size();
        }
        if (this.f7353c != null) {
            return this.f7353c.getSerializedSize();
        }
        return 0;
    }

    public p0 c(p0 p0Var) {
        a(p0Var);
        return this.f7353c;
    }

    public p0 d(p0 p0Var) {
        p0 p0Var2 = this.f7353c;
        this.f7351a = null;
        this.f7354d = null;
        this.f7353c = p0Var;
        return p0Var2;
    }

    public g e() {
        if (this.f7354d != null) {
            return this.f7354d;
        }
        g gVar = this.f7351a;
        if (gVar != null) {
            return gVar;
        }
        synchronized (this) {
            try {
                if (this.f7354d != null) {
                    return this.f7354d;
                }
                if (this.f7353c == null) {
                    this.f7354d = g.f7368b;
                } else {
                    this.f7354d = this.f7353c.toByteString();
                }
                return this.f7354d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
