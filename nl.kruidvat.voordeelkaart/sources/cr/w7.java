package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f22586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x7 f22587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r7 f22588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f22589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f22590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f22591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f22592g;

    public final w7 b(Long l11) {
        this.f22586a = Long.valueOf(l11.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final w7 c(Integer num) {
        this.f22589d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final w7 d(r7 r7Var) {
        this.f22588c = r7Var;
        return this;
    }

    public final w7 e(Integer num) {
        this.f22591f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final w7 f(x7 x7Var) {
        this.f22587b = x7Var;
        return this;
    }

    public final w7 g(Integer num) {
        this.f22590e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final w7 h(Integer num) {
        this.f22592g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final z7 j() {
        return new z7(this, null);
    }
}
