package uu;

import com.adjust.sdk.Constants;
import com.adyen.checkout.components.core.Address;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import uu.h;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: classes4.dex */
class i implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f76531d = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f76532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f76534c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    class a implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f76535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f76536b;

        a(byte[] bArr, int[] iArr) {
            this.f76535a = bArr;
            this.f76536b = iArr;
        }

        @Override // uu.h.d
        public void a(InputStream inputStream, int i11) throws IOException {
            try {
                inputStream.read(this.f76535a, this.f76536b[0], i11);
                int[] iArr = this.f76536b;
                iArr[0] = iArr[0] + i11;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f76538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76539b;

        b(byte[] bArr, int i11) {
            this.f76538a = bArr;
            this.f76539b = i11;
        }
    }

    i(File file, int i11) {
        this.f76532a = file;
        this.f76533b = i11;
    }

    private void f(long j11, String str) {
        if (this.f76534c == null) {
            return;
        }
        if (str == null) {
            str = Address.ADDRESS_NULL_PLACEHOLDER;
        }
        try {
            int i11 = this.f76533b / 4;
            if (str.length() > i11) {
                str = "..." + str.substring(str.length() - i11);
            }
            this.f76534c.s(String.format(Locale.US, "%d %s%n", Long.valueOf(j11), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f76531d));
            while (!this.f76534c.S() && this.f76534c.A0() > this.f76533b) {
                this.f76534c.o0();
            }
        } catch (IOException e11) {
            pu.g.f().e("There was a problem writing to the Crashlytics log.", e11);
        }
    }

    private b g() {
        if (!this.f76532a.exists()) {
            return null;
        }
        h();
        h hVar = this.f76534c;
        if (hVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[hVar.A0()];
        try {
            this.f76534c.E(new a(bArr, iArr));
        } catch (IOException e11) {
            pu.g.f().e("A problem occurred while reading the Crashlytics log file.", e11);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f76534c == null) {
            try {
                this.f76534c = new h(this.f76532a);
            } catch (IOException e11) {
                pu.g.f().e("Could not open log file: " + this.f76532a, e11);
            }
        }
    }

    @Override // uu.d
    public void a() {
        su.i.f(this.f76534c, "There was a problem closing the Crashlytics log file.");
        this.f76534c = null;
    }

    @Override // uu.d
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, f76531d);
        }
        return null;
    }

    @Override // uu.d
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i11 = bVarG.f76539b;
        byte[] bArr = new byte[i11];
        System.arraycopy(bVarG.f76538a, 0, bArr, 0, i11);
        return bArr;
    }

    @Override // uu.d
    public void d() {
        a();
        this.f76532a.delete();
    }

    @Override // uu.d
    public void e(long j11, String str) {
        h();
        f(j11, str);
    }
}
