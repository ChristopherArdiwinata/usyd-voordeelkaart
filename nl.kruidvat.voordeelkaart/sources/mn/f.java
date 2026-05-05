package mn;

/* JADX INFO: compiled from: ByteArrayAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements a<byte[]> {
    @Override // mn.a
    public int a() {
        return 1;
    }

    @Override // mn.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // mn.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i11) {
        return new byte[i11];
    }

    @Override // mn.a
    public String getTag() {
        return "ByteArrayPool";
    }
}
