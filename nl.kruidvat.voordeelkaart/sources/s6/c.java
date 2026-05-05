package s6;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CLString.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.constraintlayout.core.parser.b {
    public c(char[] cArr) {
        super(cArr);
    }

    @NonNull
    public static c p(@NonNull String str) {
        c cVar = new c(str.toCharArray());
        cVar.o(0L);
        cVar.n(str.length() - 1);
        return cVar;
    }

    @Override // androidx.constraintlayout.core.parser.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && b().equals(((c) obj).b())) {
            return true;
        }
        return super.equals(obj);
    }

    @Override // androidx.constraintlayout.core.parser.b
    public int hashCode() {
        return super.hashCode();
    }
}
