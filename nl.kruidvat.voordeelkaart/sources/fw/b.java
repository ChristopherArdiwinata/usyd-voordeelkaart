package fw;

import com.google.firebase.messaging.k0;
import jv.d;

/* JADX INFO: compiled from: MessagingClientEventExtension.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f30749b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fw.a f30750a;

    /* JADX INFO: compiled from: MessagingClientEventExtension.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private fw.a f30751a = null;

        a() {
        }

        public b a() {
            return new b(this.f30751a);
        }

        public a b(fw.a aVar) {
            this.f30751a = aVar;
            return this;
        }
    }

    b(fw.a aVar) {
        this.f30750a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public fw.a a() {
        return this.f30750a;
    }

    public byte[] c() {
        return k0.a(this);
    }
}
