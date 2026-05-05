package st;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import st.d;

/* JADX INFO: compiled from: AesCmacKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f69376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f69377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f69378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f69379d;

    /* JADX INFO: compiled from: AesCmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f69380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private yt.b f69381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f69382c;

        private yt.a b() {
            if (this.f69380a.e() == d.c.f69394e) {
                return yt.a.a(new byte[0]);
            }
            if (this.f69380a.e() == d.c.f69393d || this.f69380a.e() == d.c.f69392c) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f69382c.intValue()).array());
            }
            if (this.f69380a.e() == d.c.f69391b) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f69382c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f69380a.e());
        }

        public a a() throws GeneralSecurityException {
            d dVar = this.f69380a;
            if (dVar == null || this.f69381b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (dVar.c() != this.f69381b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f69380a.f() && this.f69382c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f69380a.f() && this.f69382c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a(this.f69380a, this.f69381b, b(), this.f69382c);
        }

        public b c(yt.b bVar) throws GeneralSecurityException {
            this.f69381b = bVar;
            return this;
        }

        public b d(Integer num) {
            this.f69382c = num;
            return this;
        }

        public b e(d dVar) {
            this.f69380a = dVar;
            return this;
        }

        private b() {
            this.f69380a = null;
            this.f69381b = null;
            this.f69382c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // st.p
    public yt.a a() {
        return this.f69378c;
    }

    @Override // st.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d b() {
        return this.f69376a;
    }

    private a(d dVar, yt.b bVar, yt.a aVar, Integer num) {
        this.f69376a = dVar;
        this.f69377b = bVar;
        this.f69378c = aVar;
        this.f69379d = num;
    }
}
