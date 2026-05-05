package ov;

import java.util.Arrays;
import pv.k;

/* JADX INFO: compiled from: AutoValue_IndexEntry.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f59030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f59031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f59032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f59033d;

    a(int i11, k kVar, byte[] bArr, byte[] bArr2) {
        this.f59030a = i11;
        if (kVar == null) {
            throw new NullPointerException("Null documentKey");
        }
        this.f59031b = kVar;
        if (bArr == null) {
            throw new NullPointerException("Null arrayValue");
        }
        this.f59032c = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("Null directionalValue");
        }
        this.f59033d = bArr2;
    }

    @Override // ov.e
    public byte[] c() {
        return this.f59032c;
    }

    @Override // ov.e
    public byte[] d() {
        return this.f59033d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f59030a == eVar.i() && this.f59031b.equals(eVar.h())) {
                boolean z11 = eVar instanceof a;
                if (Arrays.equals(this.f59032c, z11 ? ((a) eVar).f59032c : eVar.c())) {
                    if (Arrays.equals(this.f59033d, z11 ? ((a) eVar).f59033d : eVar.d())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // ov.e
    public k h() {
        return this.f59031b;
    }

    public int hashCode() {
        return ((((((this.f59030a ^ 1000003) * 1000003) ^ this.f59031b.hashCode()) * 1000003) ^ Arrays.hashCode(this.f59032c)) * 1000003) ^ Arrays.hashCode(this.f59033d);
    }

    @Override // ov.e
    public int i() {
        return this.f59030a;
    }

    public String toString() {
        return "IndexEntry{indexId=" + this.f59030a + ", documentKey=" + this.f59031b + ", arrayValue=" + Arrays.toString(this.f59032c) + ", directionalValue=" + Arrays.toString(this.f59033d) + "}";
    }
}
