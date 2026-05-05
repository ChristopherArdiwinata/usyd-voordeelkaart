package fy;

/* JADX INFO: compiled from: BinaryShiftToken.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f30779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f30780d;

    b(g gVar, int i11, int i12) {
        super(gVar);
        this.f30779c = (short) i11;
        this.f30780d = (short) i12;
    }

    @Override // fy.g
    public void c(gy.a aVar, byte[] bArr) {
        int i11 = 0;
        while (true) {
            short s11 = this.f30780d;
            if (i11 >= s11) {
                return;
            }
            if (i11 == 0 || (i11 == 31 && s11 <= 62)) {
                aVar.c(31, 5);
                short s12 = this.f30780d;
                if (s12 > 62) {
                    aVar.c(s12 - 31, 16);
                } else if (i11 == 0) {
                    aVar.c(Math.min((int) s12, 31), 5);
                } else {
                    aVar.c(s12 - 31, 5);
                }
            }
            aVar.c(bArr[this.f30779c + i11], 8);
            i11++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f30779c);
        sb2.append("::");
        sb2.append((this.f30779c + this.f30780d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
