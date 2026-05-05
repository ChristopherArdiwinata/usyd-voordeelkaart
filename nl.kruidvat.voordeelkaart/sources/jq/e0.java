package jq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f42558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final hq.c f42559b;

    /* synthetic */ e0(b bVar, hq.c cVar, byte[] bArr) {
        this.f42558a = bVar;
        this.f42559b = cVar;
    }

    final /* synthetic */ b a() {
        return this.f42558a;
    }

    final /* synthetic */ hq.c b() {
        return this.f42559b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (kq.p.a(this.f42558a, e0Var.f42558a) && kq.p.a(this.f42559b, e0Var.f42559b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kq.p.b(this.f42558a, this.f42559b);
    }

    public final String toString() {
        return kq.p.c(this).a("key", this.f42558a).a("feature", this.f42559b).toString();
    }
}
