package kq;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r f45435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f45436c = new s(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f45437a;

    private r() {
    }

    @NonNull
    public static synchronized r b() {
        try {
            if (f45435b == null) {
                f45435b = new r();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45435b;
    }

    public s a() {
        return this.f45437a;
    }

    public final synchronized void c(s sVar) {
        if (sVar == null) {
            this.f45437a = f45436c;
            return;
        }
        s sVar2 = this.f45437a;
        if (sVar2 == null || sVar2.y() < sVar.y()) {
            this.f45437a = sVar;
        }
    }
}
