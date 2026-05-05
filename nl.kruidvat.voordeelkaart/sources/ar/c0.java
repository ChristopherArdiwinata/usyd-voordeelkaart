package ar;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c0 extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f9009d;

    c0() {
    }

    @Override // ar.h0
    public final h0 a(boolean z11) {
        this.f9007b = true;
        this.f9009d = (byte) (1 | this.f9009d);
        return this;
    }

    @Override // ar.h0
    public final h0 b(int i11) {
        this.f9008c = 1;
        this.f9009d = (byte) (this.f9009d | 2);
        return this;
    }

    @Override // ar.h0
    public final i0 c() {
        String str;
        if (this.f9009d == 3 && (str = this.f9006a) != null) {
            return new e0(str, this.f9007b, this.f9008c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f9006a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f9009d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f9009d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final h0 d(String str) {
        this.f9006a = "common";
        return this;
    }
}
