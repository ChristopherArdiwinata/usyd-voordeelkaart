package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes3.dex */
final class c1 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f7359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f7361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7362d;

    c1(p0 p0Var, String str, Object[] objArr) {
        this.f7359a = p0Var;
        this.f7360b = str;
        this.f7361c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f7362d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f7362d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    Object[] a() {
        return this.f7361c;
    }

    String b() {
        return this.f7360b;
    }

    @Override // androidx.glance.appwidget.protobuf.n0
    public p0 getDefaultInstance() {
        return this.f7359a;
    }

    @Override // androidx.glance.appwidget.protobuf.n0
    public z0 getSyntax() {
        int i11 = this.f7362d;
        return (i11 & 1) != 0 ? z0.PROTO2 : (i11 & 4) == 4 ? z0.EDITIONS : z0.PROTO3;
    }

    @Override // androidx.glance.appwidget.protobuf.n0
    public boolean isMessageSetWireFormat() {
        return (this.f7362d & 2) == 2;
    }
}
