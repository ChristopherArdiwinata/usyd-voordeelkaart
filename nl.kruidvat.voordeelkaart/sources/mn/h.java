package mn;

/* JADX INFO: compiled from: IntegerArrayAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements a<int[]> {
    @Override // mn.a
    public int a() {
        return 4;
    }

    @Override // mn.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(int[] iArr) {
        return iArr.length;
    }

    @Override // mn.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i11) {
        return new int[i11];
    }

    @Override // mn.a
    public String getTag() {
        return "IntegerArrayPool";
    }
}
