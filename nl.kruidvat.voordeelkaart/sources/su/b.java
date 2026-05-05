package su;

import java.io.File;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vu.f0 f69458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f69460c;

    b(vu.f0 f0Var, String str, File file) {
        if (f0Var == null) {
            throw new NullPointerException("Null report");
        }
        this.f69458a = f0Var;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f69459b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f69460c = file;
    }

    @Override // su.a0
    public vu.f0 b() {
        return this.f69458a;
    }

    @Override // su.a0
    public File c() {
        return this.f69460c;
    }

    @Override // su.a0
    public String d() {
        return this.f69459b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.f69458a.equals(a0Var.b()) && this.f69459b.equals(a0Var.d()) && this.f69460c.equals(a0Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f69458a.hashCode() ^ 1000003) * 1000003) ^ this.f69459b.hashCode()) * 1000003) ^ this.f69460c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f69458a + ", sessionId=" + this.f69459b + ", reportFile=" + this.f69460c + "}";
    }
}
