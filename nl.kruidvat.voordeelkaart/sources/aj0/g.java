package aj0;

import java.io.IOException;
import org.jsoup.SerializationException;

/* JADX INFO: compiled from: QuietAppendable.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: compiled from: QuietAppendable.java */
    static final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f2366a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: QuietAppendable.java */
        @FunctionalInterface
        interface a {
            void a() throws IOException;
        }

        private b j(a aVar) {
            try {
                aVar.a();
                return this;
            } catch (IOException e11) {
                throw new SerializationException(e11);
            }
        }

        @Override // aj0.g
        public g c(final char[] cArr, final int i11, final int i12) {
            return j(new a() { // from class: aj0.i
                @Override // aj0.g.b.a
                public final void a() throws IOException {
                    this.f2370a.f2366a.append(new String(cArr, i11, i12));
                }
            });
        }

        @Override // aj0.g
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b a(final char c11) {
            return j(new a() { // from class: aj0.h
                @Override // aj0.g.b.a
                public final void a() throws IOException {
                    this.f2368a.f2366a.append(c11);
                }
            });
        }

        @Override // aj0.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b b(final CharSequence charSequence) {
            return j(new a() { // from class: aj0.j
                @Override // aj0.g.b.a
                public final void a() throws IOException {
                    this.f2374a.f2366a.append(charSequence);
                }
            });
        }

        private b(Appendable appendable) {
            this.f2366a = appendable;
        }
    }

    /* JADX INFO: compiled from: QuietAppendable.java */
    static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StringBuilder f2367a;

        @Override // aj0.g
        public g c(char[] cArr, int i11, int i12) {
            this.f2367a.append(cArr, i11, i12);
            return this;
        }

        @Override // aj0.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c a(char c11) {
            this.f2367a.append(c11);
            return this;
        }

        @Override // aj0.g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c b(CharSequence charSequence) {
            this.f2367a.append(charSequence);
            return this;
        }

        public String toString() {
            return this.f2367a.toString();
        }

        private c(StringBuilder sb2) {
            this.f2367a = sb2;
        }
    }

    public static g d(Appendable appendable) {
        return appendable instanceof StringBuilder ? new c((StringBuilder) appendable) : new b(appendable);
    }

    public abstract g a(char c11);

    public abstract g b(CharSequence charSequence);

    public abstract g c(char[] cArr, int i11, int i12);
}
