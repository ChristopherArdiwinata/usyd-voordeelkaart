package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f45211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f45212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f45213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile o f45214d;

    protected void a(o oVar) {
        if (this.f45214d != null) {
            return;
        }
        synchronized (this) {
            if (this.f45214d != null) {
                return;
            }
            try {
                if (this.f45211a != null) {
                    this.f45214d = oVar.getParserForType().b(this.f45211a, this.f45212b);
                } else {
                    this.f45214d = oVar;
                }
            } catch (IOException unused) {
            }
        }
    }

    public int b() {
        return this.f45213c ? this.f45214d.getSerializedSize() : this.f45211a.size();
    }

    public o c(o oVar) {
        a(oVar);
        return this.f45214d;
    }

    public o d(o oVar) {
        o oVar2 = this.f45214d;
        this.f45214d = oVar;
        this.f45211a = null;
        this.f45213c = true;
        return oVar2;
    }
}
