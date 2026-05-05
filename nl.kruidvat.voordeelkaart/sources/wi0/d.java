package wi0;

import java.io.IOException;

/* JADX INFO: compiled from: StringDescription.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Appendable f84264a;

    public d() {
        this(new StringBuilder());
    }

    public static String k(c cVar) {
        return l(cVar);
    }

    public static String l(c cVar) {
        return new d().e(cVar).toString();
    }

    @Override // wi0.a
    protected void c(char c11) {
        try {
            this.f84264a.append(c11);
        } catch (IOException e11) {
            throw new RuntimeException("Could not write description", e11);
        }
    }

    @Override // wi0.a
    protected void d(String str) {
        try {
            this.f84264a.append(str);
        } catch (IOException e11) {
            throw new RuntimeException("Could not write description", e11);
        }
    }

    public String toString() {
        return this.f84264a.toString();
    }

    public d(Appendable appendable) {
        this.f84264a = appendable;
    }
}
