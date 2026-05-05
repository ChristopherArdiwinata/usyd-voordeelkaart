package hn;

import android.util.Log;
import androidx.annotation.NonNull;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f35544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f35545c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f35543a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35546d = 0;

    private boolean b() {
        return this.f35545c.f35531b != 0;
    }

    private int d() {
        try {
            return this.f35544b.get() & 255;
        } catch (Exception unused) {
            this.f35545c.f35531b = 1;
            return 0;
        }
    }

    private void e() {
        this.f35545c.f35533d.f35519a = n();
        this.f35545c.f35533d.f35520b = n();
        this.f35545c.f35533d.f35521c = n();
        this.f35545c.f35533d.f35522d = n();
        int iD = d();
        boolean z11 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f35545c.f35533d;
        bVar.f35523e = (iD & 64) != 0;
        if (z11) {
            bVar.f35529k = g(iPow);
        } else {
            bVar.f35529k = null;
        }
        this.f35545c.f35533d.f35528j = this.f35544b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f35545c;
        cVar.f35532c++;
        cVar.f35534e.add(cVar.f35533d);
    }

    private void f() {
        int iD = d();
        this.f35546d = iD;
        if (iD <= 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            try {
                i12 = this.f35546d;
                if (i11 >= i12) {
                    return;
                }
                i12 -= i11;
                this.f35544b.get(this.f35543a, i11, i12);
                i11 += i12;
            } catch (Exception e11) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i11 + " count: " + i12 + " blockSize: " + this.f35546d, e11);
                }
                this.f35545c.f35531b = 1;
                return;
            }
        }
    }

    private int[] g(int i11) {
        byte[] bArr = new byte[i11 * 3];
        int[] iArr = null;
        try {
            this.f35544b.get(bArr);
            iArr = new int[256];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = bArr[i13] & 255;
                int i15 = i13 + 2;
                int i16 = bArr[i13 + 1] & 255;
                i13 += 3;
                int i17 = i12 + 1;
                iArr[i12] = (i16 << 8) | (i14 << 16) | (-16777216) | (bArr[i15] & 255);
                i12 = i17;
            }
            return iArr;
        } catch (BufferUnderflowException e11) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e11);
            }
            this.f35545c.f35531b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i11) {
        boolean z11 = false;
        while (!z11 && !b() && this.f35545c.f35532c <= i11) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f35545c.f35533d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i12 = 0; i12 < 11; i12++) {
                        sb2.append((char) this.f35543a[i12]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f35545c;
                if (cVar.f35533d == null) {
                    cVar.f35533d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f35545c.f35531b = 1;
            } else {
                z11 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f35545c.f35533d;
        int i11 = (iD & 28) >> 2;
        bVar.f35525g = i11;
        if (i11 == 0) {
            bVar.f35525g = 1;
        }
        bVar.f35524f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f35545c.f35533d;
        bVar2.f35527i = iN * 10;
        bVar2.f35526h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 6; i11++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f35545c.f35531b = 1;
            return;
        }
        l();
        if (!this.f35545c.f35537h || b()) {
            return;
        }
        c cVar = this.f35545c;
        cVar.f35530a = g(cVar.f35538i);
        c cVar2 = this.f35545c;
        cVar2.f35541l = cVar2.f35530a[cVar2.f35539j];
    }

    private void l() {
        this.f35545c.f35535f = n();
        this.f35545c.f35536g = n();
        int iD = d();
        c cVar = this.f35545c;
        cVar.f35537h = (iD & 128) != 0;
        cVar.f35538i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f35545c.f35539j = d();
        this.f35545c.f35540k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f35543a;
            if (bArr[0] == 1) {
                this.f35545c.f35542m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f35546d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f35544b.getShort();
    }

    private void o() {
        this.f35544b = null;
        Arrays.fill(this.f35543a, (byte) 0);
        this.f35545c = new c();
        this.f35546d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f35544b.position(Math.min(this.f35544b.position() + iD, this.f35544b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f35544b = null;
        this.f35545c = null;
    }

    @NonNull
    public c c() {
        if (this.f35544b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f35545c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f35545c;
            if (cVar.f35532c < 0) {
                cVar.f35531b = 1;
            }
        }
        return this.f35545c;
    }

    public d p(@NonNull ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f35544b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f35544b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
