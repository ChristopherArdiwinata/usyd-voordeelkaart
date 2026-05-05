package u10;

/* JADX INFO: compiled from: CIDRange.java */
/* JADX INFO: loaded from: classes5.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f74968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char f74969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74970c;

    a(char c11, char c12, int i11) {
        this.f74968a = c11;
        this.f74969b = c12;
        this.f74970c = i11;
    }

    public boolean a(char c11, char c12, int i11) {
        char c13 = this.f74969b;
        if (c11 != c13 + 1 || i11 != ((this.f74970c + c13) - this.f74968a) + 1) {
            return false;
        }
        this.f74969b = c12;
        return true;
    }

    public int b(char c11) {
        char c12 = this.f74968a;
        if (c12 > c11 || c11 > this.f74969b) {
            return -1;
        }
        return this.f74970c + (c11 - c12);
    }
}
