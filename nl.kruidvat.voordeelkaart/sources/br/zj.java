package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zj extends ek {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f11407d;

    zj() {
    }

    @Override // br.ek
    public final ek a(boolean z11) {
        this.f11405b = true;
        this.f11407d = (byte) (1 | this.f11407d);
        return this;
    }

    @Override // br.ek
    public final ek b(int i11) {
        this.f11406c = 1;
        this.f11407d = (byte) (this.f11407d | 2);
        return this;
    }

    @Override // br.ek
    public final fk c() {
        String str;
        if (this.f11407d == 3 && (str = this.f11404a) != null) {
            return new bk(str, this.f11405b, this.f11406c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f11404a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f11407d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f11407d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final ek d(String str) {
        this.f11404a = str;
        return this;
    }
}
