package com.google.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes4.dex */
final class j1 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0 f20397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f20399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20400d;

    j1(u0 u0Var, String str, Object[] objArr) {
        this.f20397a = u0Var;
        this.f20398b = str;
        this.f20399c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f20400d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f20400d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    Object[] a() {
        return this.f20399c;
    }

    String b() {
        return this.f20398b;
    }

    @Override // com.google.protobuf.s0
    public u0 getDefaultInstance() {
        return this.f20397a;
    }

    @Override // com.google.protobuf.s0
    public g1 getSyntax() {
        int i11 = this.f20400d;
        return (i11 & 1) != 0 ? g1.PROTO2 : (i11 & 4) == 4 ? g1.EDITIONS : g1.PROTO3;
    }

    @Override // com.google.protobuf.s0
    public boolean isMessageSetWireFormat() {
        return (this.f20400d & 2) == 2;
    }
}
