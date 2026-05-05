package xq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f87812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f87813b;

    private r(Class cls, Object obj) {
        this.f87812a = cls;
        this.f87813b = obj;
    }

    public static r a(Class cls, Object obj) {
        return new r(cls, obj);
    }

    public final Class b() {
        return this.f87812a;
    }

    public final Object c() {
        return this.f87813b;
    }

    /* synthetic */ r(Class cls, Object obj, byte[] bArr) {
        this(cls, obj);
    }
}
