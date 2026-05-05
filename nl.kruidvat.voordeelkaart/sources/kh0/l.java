package kh0;

/* JADX INFO: loaded from: classes6.dex */
class l {
    static int a(int i11) {
        return i11 + ((i11 >> 31) & 8380417);
    }

    static int b(long j11) {
        return (int) ((j11 - (((long) ((int) (58728449 * j11))) * 8380417)) >>> 32);
    }

    static int c(int i11) {
        return i11 - (((4194304 + i11) >> 23) * 8380417);
    }
}
