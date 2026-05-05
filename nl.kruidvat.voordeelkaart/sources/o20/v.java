package o20;

import java.util.Arrays;

/* JADX INFO: compiled from: PDPanose.java */
/* JADX INFO: loaded from: classes5.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f55637a;

    public v(byte[] bArr) {
        this.f55637a = bArr;
    }

    public w a() {
        return new w(Arrays.copyOfRange(this.f55637a, 2, 12));
    }
}
