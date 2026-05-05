package jy;

/* JADX INFO: compiled from: X12Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class n extends c {
    n() {
    }

    @Override // jy.c, jy.g
    public void a(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!hVar.i()) {
                break;
            }
            char c11 = hVar.c();
            hVar.f42864f++;
            c(c11, sb2);
            if (sb2.length() % 3 == 0) {
                c.g(hVar, sb2);
                int iN = j.n(hVar.d(), hVar.f42864f, e());
                if (iN != e()) {
                    hVar.o(iN);
                    break;
                }
            }
        }
        f(hVar, sb2);
    }

    @Override // jy.c
    int c(char c11, StringBuilder sb2) {
        if (c11 == '\r') {
            sb2.append((char) 0);
        } else if (c11 == '*') {
            sb2.append((char) 1);
        } else if (c11 == '>') {
            sb2.append((char) 2);
        } else if (c11 == ' ') {
            sb2.append((char) 3);
        } else if (c11 >= '0' && c11 <= '9') {
            sb2.append((char) (c11 - ','));
        } else if (c11 < 'A' || c11 > 'Z') {
            j.e(c11);
        } else {
            sb2.append((char) (c11 - '3'));
        }
        return 1;
    }

    @Override // jy.c
    public int e() {
        return 3;
    }

    @Override // jy.c
    void f(h hVar, StringBuilder sb2) {
        hVar.p();
        int iA = hVar.g().a() - hVar.a();
        hVar.f42864f -= sb2.length();
        if (hVar.f() > 1 || iA > 1 || hVar.f() != iA) {
            hVar.r((char) 254);
        }
        if (hVar.e() < 0) {
            hVar.o(0);
        }
    }
}
