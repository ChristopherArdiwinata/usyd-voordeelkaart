package e30;

import io.grpc.internal.v2;
import io.grpc.internal.w2;

/* JADX INFO: compiled from: OkHttpWritableBufferAllocator.java */
/* JADX INFO: loaded from: classes5.dex */
class q implements w2 {
    q() {
    }

    @Override // io.grpc.internal.w2
    public v2 a(int i11) {
        return new p(new jf0.e(), Math.min(1048576, Math.max(4096, i11)));
    }
}
