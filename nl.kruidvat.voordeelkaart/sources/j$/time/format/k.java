package j$.time.format;

import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f40647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f40649c;

    @Override // j$.time.format.e
    public final int D(u uVar, CharSequence charSequence, int i11) {
        boolean z11 = uVar.f40680c;
        if (i11 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == charSequence.length()) {
            return ~i11;
        }
        int length = this.f40648b + i11;
        if (length > charSequence.length()) {
            if (z11) {
                return ~i11;
            }
            length = charSequence.length();
        }
        int i12 = i11;
        while (i12 < length && uVar.a(charSequence.charAt(i12), this.f40649c)) {
            i12++;
        }
        int iD = this.f40647a.D(uVar, charSequence.subSequence(0, length), i12);
        return (iD == length || !z11) ? iD : ~(i11 + i12);
    }

    public k(e eVar, int i11, char c11) {
        this.f40647a = eVar;
        this.f40648b = i11;
        this.f40649c = c11;
    }

    @Override // j$.time.format.e
    public final boolean y(x xVar, StringBuilder sb2) {
        int length = sb2.length();
        if (!this.f40647a.y(xVar, sb2)) {
            return false;
        }
        int length2 = sb2.length() - length;
        int i11 = this.f40648b;
        if (length2 <= i11) {
            for (int i12 = 0; i12 < i11 - length2; i12++) {
                sb2.insert(length, this.f40649c);
            }
            return true;
        }
        throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + i11);
    }

    public final String toString() {
        String str;
        char c11 = this.f40649c;
        if (c11 == ' ') {
            str = ")";
        } else {
            str = ",'" + c11 + "')";
        }
        return "Pad(" + this.f40647a + "," + this.f40648b + str;
    }
}
