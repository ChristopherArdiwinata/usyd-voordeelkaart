package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f40611a;

    public c(char c11) {
        this.f40611a = c11;
    }

    @Override // j$.time.format.e
    public final boolean y(x xVar, StringBuilder sb2) {
        sb2.append(this.f40611a);
        return true;
    }

    @Override // j$.time.format.e
    public final int D(u uVar, CharSequence charSequence, int i11) {
        if (i11 == charSequence.length()) {
            return ~i11;
        }
        char cCharAt = charSequence.charAt(i11);
        char c11 = this.f40611a;
        return (cCharAt == c11 || (!uVar.f40679b && (Character.toUpperCase(cCharAt) == Character.toUpperCase(c11) || Character.toLowerCase(cCharAt) == Character.toLowerCase(c11)))) ? i11 + 1 : ~i11;
    }

    public final String toString() {
        char c11 = this.f40611a;
        if (c11 == '\'') {
            return "''";
        }
        return "'" + c11 + "'";
    }
}
