package nn;

import androidx.annotation.NonNull;
import fo.k;
import fo.l;
import go.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fo.h<jn.e, String> f54945a = new fo.h<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n7.d<b> f54946b = go.a.d(10, new a());

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements a.d<b> {
        a() {
        }

        @Override // go.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f54948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final go.c f54949b = go.c.a();

        b(MessageDigest messageDigest) {
            this.f54948a = messageDigest;
        }

        @Override // go.a.f
        @NonNull
        public go.c c() {
            return this.f54949b;
        }
    }

    private String a(jn.e eVar) {
        b bVar = (b) k.e(this.f54946b.b());
        try {
            eVar.b(bVar.f54948a);
            return l.z(bVar.f54948a.digest());
        } finally {
            this.f54946b.a(bVar);
        }
    }

    public String b(jn.e eVar) {
        String strG;
        synchronized (this.f54945a) {
            strG = this.f54945a.g(eVar);
        }
        if (strG == null) {
            strG = a(eVar);
        }
        synchronized (this.f54945a) {
            this.f54945a.k(eVar, strG);
        }
        return strG;
    }
}
