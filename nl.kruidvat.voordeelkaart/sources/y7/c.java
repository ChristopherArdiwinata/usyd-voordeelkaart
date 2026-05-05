package y7;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f90107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f90108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f90111e = d.a();

    protected int a(int i11) {
        return i11 + this.f90108b.getInt(i11);
    }

    protected int b(int i11) {
        if (i11 < this.f90110d) {
            return this.f90108b.getShort(this.f90109c + i11);
        }
        return 0;
    }

    protected void c(int i11, ByteBuffer byteBuffer) {
        this.f90108b = byteBuffer;
        if (byteBuffer == null) {
            this.f90107a = 0;
            this.f90109c = 0;
            this.f90110d = 0;
        } else {
            this.f90107a = i11;
            int i12 = i11 - byteBuffer.getInt(i11);
            this.f90109c = i12;
            this.f90110d = this.f90108b.getShort(i12);
        }
    }

    protected int d(int i11) {
        int i12 = i11 + this.f90107a;
        return i12 + this.f90108b.getInt(i12) + 4;
    }

    protected int e(int i11) {
        int i12 = i11 + this.f90107a;
        return this.f90108b.getInt(i12 + this.f90108b.getInt(i12));
    }
}
