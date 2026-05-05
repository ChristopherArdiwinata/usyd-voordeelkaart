package ct;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: Joiner.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22727a;

    private h(String str) {
        this.f22727a = (String) o.n(str);
    }

    public static h e(char c11) {
        return new h(String.valueOf(c11));
    }

    public <A extends Appendable> A a(A a11, Iterator<?> it) throws IOException {
        o.n(a11);
        if (it.hasNext()) {
            a11.append(f(it.next()));
            while (it.hasNext()) {
                a11.append(this.f22727a);
                a11.append(f(it.next()));
            }
        }
        return a11;
    }

    public final StringBuilder b(StringBuilder sb2, Iterator<?> it) {
        try {
            a(sb2, it);
            return sb2;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    public String c(Iterable<?> iterable) {
        return d(iterable.iterator());
    }

    public final String d(Iterator<?> it) {
        return b(new StringBuilder(), it).toString();
    }

    CharSequence f(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
