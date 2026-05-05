package kt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import kt.v;

/* JADX INFO: compiled from: AesGcmSivKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends kt.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f45598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f45599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f45600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45601d;

    /* JADX INFO: compiled from: AesGcmSivKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v f45602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private yt.b f45603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f45604c;

        private yt.a b() {
            if (this.f45602a.c() == v.c.f45612d) {
                return yt.a.a(new byte[0]);
            }
            if (this.f45602a.c() == v.c.f45611c) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f45604c.intValue()).array());
            }
            if (this.f45602a.c() == v.c.f45610b) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f45604c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f45602a.c());
        }

        public t a() throws GeneralSecurityException {
            v vVar = this.f45602a;
            if (vVar == null || this.f45603b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (vVar.b() != this.f45603b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f45602a.d() && this.f45604c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f45602a.d() && this.f45604c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new t(this.f45602a, this.f45603b, b(), this.f45604c);
        }

        public b c(Integer num) {
            this.f45604c = num;
            return this;
        }

        public b d(yt.b bVar) {
            this.f45603b = bVar;
            return this;
        }

        public b e(v vVar) {
            this.f45602a = vVar;
            return this;
        }

        private b() {
            this.f45602a = null;
            this.f45603b = null;
            this.f45604c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private t(v vVar, yt.b bVar, yt.a aVar, Integer num) {
        this.f45598a = vVar;
        this.f45599b = bVar;
        this.f45600c = aVar;
        this.f45601d = num;
    }
}
