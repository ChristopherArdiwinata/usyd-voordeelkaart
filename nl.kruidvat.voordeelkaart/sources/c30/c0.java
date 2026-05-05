package c30;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: InternalLogId.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicLong f12164d = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12167c;

    c0(String str, String str2, long j11) {
        ct.o.o(str, "typeName");
        ct.o.e(!str.isEmpty(), "empty type");
        this.f12165a = str;
        this.f12166b = str2;
        this.f12167c = j11;
    }

    public static c0 a(Class<?> cls, String str) {
        return b(c(cls), str);
    }

    public static c0 b(String str, String str2) {
        return new c0(str, str2, e());
    }

    private static String c(Class<?> cls) {
        String simpleName = ((Class) ct.o.o(cls, "type")).getSimpleName();
        return !simpleName.isEmpty() ? simpleName : cls.getName().substring(cls.getPackage().getName().length() + 1);
    }

    static long e() {
        return f12164d.incrementAndGet();
    }

    public long d() {
        return this.f12167c;
    }

    public String f() {
        return this.f12165a + "<" + this.f12167c + ">";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f());
        if (this.f12166b != null) {
            sb2.append(": (");
            sb2.append(this.f12166b);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
