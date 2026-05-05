package jy;

/* JADX INFO: compiled from: ASCIIEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class a implements g {
    a() {
    }

    private static char b(char c11, char c12) {
        if (j.f(c11) && j.f(c12)) {
            return (char) (((c11 - '0') * 10) + (c12 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c11 + c12);
    }

    @Override // jy.g
    public void a(h hVar) {
        if (j.a(hVar.d(), hVar.f42864f) >= 2) {
            hVar.r(b(hVar.d().charAt(hVar.f42864f), hVar.d().charAt(hVar.f42864f + 1)));
            hVar.f42864f += 2;
            return;
        }
        char c11 = hVar.c();
        int iN = j.n(hVar.d(), hVar.f42864f, c());
        if (iN == c()) {
            if (!j.g(c11)) {
                hVar.r((char) (c11 + 1));
                hVar.f42864f++;
                return;
            } else {
                hVar.r((char) 235);
                hVar.r((char) (c11 - 127));
                hVar.f42864f++;
                return;
            }
        }
        if (iN == 1) {
            hVar.r((char) 230);
            hVar.o(1);
            return;
        }
        if (iN == 2) {
            hVar.r((char) 239);
            hVar.o(2);
            return;
        }
        if (iN == 3) {
            hVar.r((char) 238);
            hVar.o(3);
        } else if (iN == 4) {
            hVar.r((char) 240);
            hVar.o(4);
        } else if (iN == 5) {
            hVar.r((char) 231);
            hVar.o(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iN);
        }
    }

    public int c() {
        return 0;
    }
}
