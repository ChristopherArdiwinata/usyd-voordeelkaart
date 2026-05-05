package jy;

/* JADX INFO: compiled from: Base256Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
final class b implements g {
    b() {
    }

    private static char c(char c11, int i11) {
        int i12 = c11 + ((i11 * 149) % 255) + 1;
        return i12 <= 255 ? (char) i12 : (char) (i12 - 256);
    }

    @Override // jy.g
    public void a(h hVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            if (!hVar.i()) {
                break;
            }
            sb2.append(hVar.c());
            hVar.f42864f++;
            int iN = j.n(hVar.d(), hVar.f42864f, b());
            if (iN != b()) {
                hVar.o(iN);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iA = hVar.a() + length + 1;
        hVar.q(iA);
        boolean z11 = hVar.g().a() - iA > 0;
        if (hVar.i() || z11) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb2.length();
        for (int i11 = 0; i11 < length2; i11++) {
            hVar.r(c(sb2.charAt(i11), hVar.a() + 1));
        }
    }

    public int b() {
        return 5;
    }
}
