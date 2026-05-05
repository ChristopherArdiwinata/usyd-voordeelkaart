package n20;

/* JADX INFO: compiled from: AccessPermission.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f50867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f50868b;

    public a() {
        this.f50868b = false;
        this.f50867a = -4;
    }

    public static a a() {
        a aVar = new a();
        aVar.b(true);
        aVar.c(true);
        aVar.d(true);
        aVar.e(true);
        aVar.f(true);
        aVar.g(true);
        aVar.h(true);
        aVar.i(true);
        return aVar;
    }

    private boolean j(int i11, boolean z11) {
        int i12 = this.f50867a;
        int i13 = z11 ? (1 << (i11 - 1)) | i12 : (~(1 << (i11 - 1))) & i12;
        this.f50867a = i13;
        return ((1 << (i11 - 1)) & i13) != 0;
    }

    public void b(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(11, z11);
    }

    public void c(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(5, z11);
    }

    public void d(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(10, z11);
    }

    public void e(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(9, z11);
    }

    public void f(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(4, z11);
    }

    public void g(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(6, z11);
    }

    public void h(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(3, z11);
    }

    public void i(boolean z11) {
        if (this.f50868b) {
            return;
        }
        j(12, z11);
    }

    public void k() {
        this.f50868b = true;
    }

    public a(byte[] bArr) {
        this.f50868b = false;
        this.f50867a = 0;
        int i11 = (bArr[0] & 255) << 8;
        this.f50867a = i11;
        int i12 = (i11 | (bArr[1] & 255)) << 8;
        this.f50867a = i12;
        int i13 = (i12 | (bArr[2] & 255)) << 8;
        this.f50867a = i13;
        this.f50867a = (bArr[3] & 255) | i13;
    }

    public a(int i11) {
        this.f50868b = false;
        this.f50867a = i11;
    }
}
