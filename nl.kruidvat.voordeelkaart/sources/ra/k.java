package ra;

import android.app.Notification;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f64898c;

    public k(int i11, Notification notification, int i12) {
        this.f64896a = i11;
        this.f64898c = notification;
        this.f64897b = i12;
    }

    public int a() {
        return this.f64897b;
    }

    public Notification b() {
        return this.f64898c;
    }

    public int c() {
        return this.f64896a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f64896a == kVar.f64896a && this.f64897b == kVar.f64897b) {
            return this.f64898c.equals(kVar.f64898c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f64896a * 31) + this.f64897b) * 31) + this.f64898c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f64896a + ", mForegroundServiceType=" + this.f64897b + ", mNotification=" + this.f64898c + '}';
    }
}
