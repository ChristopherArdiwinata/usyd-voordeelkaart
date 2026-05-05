package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLParsingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5308c;

    public CLParsingException(String str, b bVar) {
        super(str);
        this.f5306a = str;
        if (bVar != null) {
            this.f5308c = bVar.j();
            this.f5307b = bVar.i();
        } else {
            this.f5308c = "unknown";
            this.f5307b = 0;
        }
    }

    public String a() {
        return this.f5306a + " (" + this.f5308c + " at line " + this.f5307b + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}
