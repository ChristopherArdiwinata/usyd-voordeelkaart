package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class c1 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f18728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f18730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18731d;

    c1(p0 p0Var, String str, Object[] objArr) {
        this.f18728a = p0Var;
        this.f18729b = str;
        this.f18730c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f18731d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f18731d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    Object[] a() {
        return this.f18730c;
    }

    String b() {
        return this.f18729b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public p0 getDefaultInstance() {
        return this.f18728a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public z0 getSyntax() {
        return (this.f18731d & 1) == 1 ? z0.PROTO2 : z0.PROTO3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n0
    public boolean isMessageSetWireFormat() {
        return (this.f18731d & 2) == 2;
    }
}
