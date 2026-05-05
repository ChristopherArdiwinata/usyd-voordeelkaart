package jn;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f42414e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f42415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f42416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f42418d;

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t11, @NonNull MessageDigest messageDigest);
    }

    private f(@NonNull String str, T t11, @NonNull b<T> bVar) {
        this.f42417c = fo.k.c(str);
        this.f42415a = t11;
        this.f42416b = (b) fo.k.e(bVar);
    }

    @NonNull
    public static <T> f<T> a(@NonNull String str, T t11, @NonNull b<T> bVar) {
        return new f<>(str, t11, bVar);
    }

    @NonNull
    private static <T> b<T> b() {
        return (b<T>) f42414e;
    }

    @NonNull
    private byte[] d() {
        if (this.f42418d == null) {
            this.f42418d = this.f42417c.getBytes(e.f42413a);
        }
        return this.f42418d;
    }

    @NonNull
    public static <T> f<T> e(@NonNull String str) {
        return new f<>(str, null, b());
    }

    @NonNull
    public static <T> f<T> f(@NonNull String str, @NonNull T t11) {
        return new f<>(str, t11, b());
    }

    public T c() {
        return this.f42415a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f42417c.equals(((f) obj).f42417c);
        }
        return false;
    }

    public void g(@NonNull T t11, @NonNull MessageDigest messageDigest) {
        this.f42416b.a(d(), t11, messageDigest);
    }

    public int hashCode() {
        return this.f42417c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f42417c + "'}";
    }

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // jn.f.b
        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
