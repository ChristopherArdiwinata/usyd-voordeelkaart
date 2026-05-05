package t10;

import java.io.IOException;

/* JADX INFO: compiled from: CFFDataInput.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends r {
    public c(byte[] bArr) {
        super(bArr);
    }

    public int n() throws IOException {
        return l();
    }

    public int o() throws IOException {
        return k();
    }

    public int p() throws IOException {
        int iK = k();
        if (iK >= 1 && iK <= 4) {
            return iK;
        }
        throw new IOException("Illegal (< 1 or > 4) offSize value " + iK + " in CFF font at position " + (a() - 1));
    }

    public int q(int i11) throws IOException {
        int iK = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iK = (iK << 8) | k();
        }
        return iK;
    }

    public int r() throws IOException {
        return l();
    }
}
