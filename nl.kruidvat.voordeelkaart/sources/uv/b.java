package uv;

import androidx.annotation.NonNull;
import io.grpc.r;

/* JADX INFO: compiled from: FirebaseClientGrpcMetadataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class b implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r.g<String> f76563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r.g<String> f76564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final r.g<String> f76565f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yv.b<wv.j> f76566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b<rw.i> f76567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.m f76568c;

    static {
        r.d<String> dVar = r.f39747e;
        f76563d = r.g.e("x-firebase-client-log-type", dVar);
        f76564e = r.g.e("x-firebase-client", dVar);
        f76565f = r.g.e("x-firebase-gmpid", dVar);
    }

    public b(@NonNull yv.b<rw.i> bVar, @NonNull yv.b<wv.j> bVar2, com.google.firebase.m mVar) {
        this.f76567b = bVar;
        this.f76566a = bVar2;
        this.f76568c = mVar;
    }

    private void b(@NonNull r rVar) {
        com.google.firebase.m mVar = this.f76568c;
        if (mVar == null) {
            return;
        }
        String strC = mVar.c();
        if (strC.length() != 0) {
            rVar.p(f76565f, strC);
        }
    }

    @Override // uv.k
    public void a(@NonNull r rVar) {
        if (this.f76566a.get() == null || this.f76567b.get() == null) {
            return;
        }
        int iB = this.f76566a.get().b("fire-fst").b();
        if (iB != 0) {
            rVar.p(f76563d, Integer.toString(iB));
        }
        rVar.p(f76564e, this.f76567b.get().a());
        b(rVar);
    }
}
