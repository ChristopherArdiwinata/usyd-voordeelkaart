package op;

import java.util.Arrays;
import op.q;

/* JADX INFO: compiled from: AutoValue_ExperimentIds.java */
/* JADX INFO: loaded from: classes4.dex */
final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f58434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f58435b;

    /* JADX INFO: compiled from: AutoValue_ExperimentIds.java */
    static final class b extends q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f58436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f58437b;

        b() {
        }

        @Override // op.q.a
        public q a() {
            return new g(this.f58436a, this.f58437b);
        }

        @Override // op.q.a
        public q.a b(byte[] bArr) {
            this.f58436a = bArr;
            return this;
        }

        @Override // op.q.a
        public q.a c(byte[] bArr) {
            this.f58437b = bArr;
            return this;
        }
    }

    @Override // op.q
    public byte[] b() {
        return this.f58434a;
    }

    @Override // op.q
    public byte[] c() {
        return this.f58435b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            boolean z11 = qVar instanceof g;
            if (Arrays.equals(this.f58434a, z11 ? ((g) qVar).f58434a : qVar.b())) {
                if (Arrays.equals(this.f58435b, z11 ? ((g) qVar).f58435b : qVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f58434a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f58435b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f58434a) + ", encryptedBlob=" + Arrays.toString(this.f58435b) + "}";
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f58434a = bArr;
        this.f58435b = bArr2;
    }
}
