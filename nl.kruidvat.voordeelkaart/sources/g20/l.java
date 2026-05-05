package g20;

import java.io.IOException;

/* JADX INFO: compiled from: COSObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class l extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f31170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f31171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31173e = false;

    public l(b bVar) throws IOException {
        c1(bVar);
    }

    public void A0() {
        this.f31173e = false;
    }

    public void D0() {
        this.f31173e = true;
    }

    public int P0() {
        return this.f31172d;
    }

    public b W0() {
        return this.f31170b;
    }

    public long X0() {
        return this.f31171c;
    }

    public void b1(int i11) {
        this.f31172d = i11;
    }

    public final void c1(b bVar) throws IOException {
        this.f31170b = bVar;
    }

    public void d1(long j11) {
        this.f31171c = j11;
    }

    public boolean r0() {
        return this.f31173e;
    }

    public String toString() {
        return "COSObject{" + this.f31171c + ", " + this.f31172d + "}";
    }
}
