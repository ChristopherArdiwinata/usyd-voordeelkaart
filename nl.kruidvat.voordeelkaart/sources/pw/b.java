package pw;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FlgTransport.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final kw.a f62004d = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f62005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b<np.j> f62006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private np.i<qw.i> f62007c;

    b(yv.b<np.j> bVar, String str) {
        this.f62005a = str;
        this.f62006b = bVar;
    }

    private boolean a() {
        if (this.f62007c == null) {
            np.j jVar = this.f62006b.get();
            if (jVar != null) {
                this.f62007c = jVar.a(this.f62005a, qw.i.class, np.c.b("proto"), new np.h() { // from class: pw.a
                    @Override // np.h
                    public final Object apply(Object obj) {
                        return ((qw.i) obj).toByteArray();
                    }
                });
            } else {
                f62004d.j("Flg TransportFactory is not available at the moment");
            }
        }
        return this.f62007c != null;
    }

    public void b(@NonNull qw.i iVar) {
        if (a()) {
            this.f62007c.a(np.d.f(iVar));
        } else {
            f62004d.j("Unable to dispatch event because Flg Transport is not available");
        }
    }
}
