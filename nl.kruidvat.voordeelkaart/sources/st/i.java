package st;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import st.l;

/* JADX INFO: compiled from: HmacKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f69404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yt.b f69405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yt.a f69406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f69407d;

    /* JADX INFO: compiled from: HmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l f69408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private yt.b f69409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f69410c;

        private yt.a b() {
            if (this.f69408a.f() == l.d.f69431e) {
                return yt.a.a(new byte[0]);
            }
            if (this.f69408a.f() == l.d.f69430d || this.f69408a.f() == l.d.f69429c) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f69410c.intValue()).array());
            }
            if (this.f69408a.f() == l.d.f69428b) {
                return yt.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f69410c.intValue()).array());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f69408a.f());
        }

        public i a() throws GeneralSecurityException {
            l lVar = this.f69408a;
            if (lVar == null || this.f69409b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (lVar.d() != this.f69409b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f69408a.g() && this.f69410c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f69408a.g() && this.f69410c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new i(this.f69408a, this.f69409b, b(), this.f69410c);
        }

        public b c(Integer num) {
            this.f69410c = num;
            return this;
        }

        public b d(yt.b bVar) {
            this.f69409b = bVar;
            return this;
        }

        public b e(l lVar) {
            this.f69408a = lVar;
            return this;
        }

        private b() {
            this.f69408a = null;
            this.f69409b = null;
            this.f69410c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // st.p
    public yt.a a() {
        return this.f69406c;
    }

    @Override // st.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l b() {
        return this.f69404a;
    }

    private i(l lVar, yt.b bVar, yt.a aVar, Integer num) {
        this.f69404a = lVar;
        this.f69405b = bVar;
        this.f69406c = aVar;
        this.f69407d = num;
    }
}
