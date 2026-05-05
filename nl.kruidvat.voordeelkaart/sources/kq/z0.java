package kq;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f45457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f45459c;

    public z0(c cVar, Object obj) {
        Objects.requireNonNull(cVar);
        this.f45459c = cVar;
        this.f45457a = obj;
        this.f45458b = false;
    }

    protected abstract void a(Object obj);

    public final void b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f45457a;
                if (this.f45458b) {
                    String string = toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f45458b = true;
        }
        c();
    }

    public final void c() {
        d();
        c cVar = this.f45459c;
        synchronized (cVar.d0()) {
            cVar.d0().remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.f45457a = null;
        }
    }
}
