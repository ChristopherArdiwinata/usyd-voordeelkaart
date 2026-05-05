package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class bk extends fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10689c;

    /* synthetic */ bk(String str, boolean z11, int i11, ak akVar) {
        this.f10687a = str;
        this.f10688b = z11;
        this.f10689c = i11;
    }

    @Override // br.fk
    public final int a() {
        return this.f10689c;
    }

    @Override // br.fk
    public final String b() {
        return this.f10687a;
    }

    @Override // br.fk
    public final boolean c() {
        return this.f10688b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fk) {
            fk fkVar = (fk) obj;
            if (this.f10687a.equals(fkVar.b()) && this.f10688b == fkVar.c() && this.f10689c == fkVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f10687a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f10688b ? 1237 : 1231)) * 1000003) ^ this.f10689c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f10687a + ", enableFirelog=" + this.f10688b + ", firelogEventType=" + this.f10689c + "}";
    }
}
