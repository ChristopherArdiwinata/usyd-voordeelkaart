package kt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import kt.q;

/* JADX INFO: compiled from: AesGcmKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends kt.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f45572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f45573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f45574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45575d;

    /* JADX INFO: compiled from: AesGcmKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f45576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private yt.b f45577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f45578c;

        private yt.a b() {
            if (this.f45576a.e() == q.c.f45590d) {
                return yt.a.a(new byte[0]);
            }
            if (this.f45576a.e() == q.c.f45589c) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f45578c.intValue()).array());
            }
            if (this.f45576a.e() == q.c.f45588b) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f45578c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f45576a.e());
        }

        public o a() throws GeneralSecurityException {
            q qVar = this.f45576a;
            if (qVar == null || this.f45577b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (qVar.c() != this.f45577b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f45576a.f() && this.f45578c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f45576a.f() && this.f45578c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new o(this.f45576a, this.f45577b, b(), this.f45578c);
        }

        public b c(Integer num) {
            this.f45578c = num;
            return this;
        }

        public b d(yt.b bVar) {
            this.f45577b = bVar;
            return this;
        }

        public b e(q qVar) {
            this.f45576a = qVar;
            return this;
        }

        private b() {
            this.f45576a = null;
            this.f45577b = null;
            this.f45578c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private o(q qVar, yt.b bVar, yt.a aVar, Integer num) {
        this.f45572a = qVar;
        this.f45573b = bVar;
        this.f45574c = aVar;
        this.f45575d = num;
    }
}
