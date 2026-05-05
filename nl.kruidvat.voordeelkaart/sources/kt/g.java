package kt;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import kt.i;

/* JADX INFO: compiled from: AesEaxKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends kt.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f45530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f45531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f45532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45533d;

    /* JADX INFO: compiled from: AesEaxKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f45534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private yt.b f45535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f45536c;

        private yt.a b() {
            if (this.f45534a.e() == i.c.f45553d) {
                return yt.a.a(new byte[0]);
            }
            if (this.f45534a.e() == i.c.f45552c) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f45536c.intValue()).array());
            }
            if (this.f45534a.e() == i.c.f45551b) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f45536c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f45534a.e());
        }

        public g a() throws GeneralSecurityException {
            i iVar = this.f45534a;
            if (iVar == null || this.f45535b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (iVar.c() != this.f45535b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f45534a.f() && this.f45536c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f45534a.f() && this.f45536c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new g(this.f45534a, this.f45535b, b(), this.f45536c);
        }

        public b c(Integer num) {
            this.f45536c = num;
            return this;
        }

        public b d(yt.b bVar) {
            this.f45535b = bVar;
            return this;
        }

        public b e(i iVar) {
            this.f45534a = iVar;
            return this;
        }

        private b() {
            this.f45534a = null;
            this.f45535b = null;
            this.f45536c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private g(i iVar, yt.b bVar, yt.a aVar, Integer num) {
        this.f45530a = iVar;
        this.f45531b = bVar;
        this.f45532c = aVar;
        this.f45533d = num;
    }
}
