package xs;

import android.app.PendingIntent;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f88303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f88304b;

    d(PendingIntent pendingIntent, boolean z11) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f88303a = pendingIntent;
        this.f88304b = z11;
    }

    @Override // xs.a
    final PendingIntent a() {
        return this.f88303a;
    }

    @Override // xs.a
    final boolean e() {
        return this.f88304b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f88303a.equals(aVar.a()) && this.f88304b == aVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f88303a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f88304b ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f88303a.toString() + ", isNoOp=" + this.f88304b + "}";
    }
}
