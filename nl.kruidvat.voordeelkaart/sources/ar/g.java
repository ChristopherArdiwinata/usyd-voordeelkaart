package ar;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9021c;

    g(Object obj, Object obj2, Object obj3) {
        this.f9019a = obj;
        this.f9020b = obj2;
        this.f9021c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f9021c;
        Object obj2 = this.f9020b;
        Object obj3 = this.f9019a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
