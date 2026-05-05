package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class kb extends qb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f22171d;

    kb() {
    }

    @Override // cr.qb
    public final qb a(boolean z11) {
        this.f22169b = true;
        this.f22171d = (byte) (1 | this.f22171d);
        return this;
    }

    @Override // cr.qb
    public final qb b(int i11) {
        this.f22170c = 1;
        this.f22171d = (byte) (this.f22171d | 2);
        return this;
    }

    @Override // cr.qb
    public final rb c() {
        String str;
        if (this.f22171d == 3 && (str = this.f22168a) != null) {
            return new nb(str, this.f22169b, this.f22170c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f22168a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f22171d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f22171d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final qb d(String str) {
        this.f22168a = "vision-common";
        return this;
    }
}
