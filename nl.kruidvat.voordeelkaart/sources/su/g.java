package su;

import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import vu.f0;

/* JADX INFO: compiled from: BytesBackedNativeSessionFile.java */
/* JADX INFO: loaded from: classes4.dex */
class g implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f69491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final String f69492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final String f69493c;

    g(@NonNull String str, @NonNull String str2, byte[] bArr) {
        this.f69492b = str;
        this.f69493c = str2;
        this.f69491a = bArr;
    }

    private byte[] d() {
        if (e()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f69491a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private boolean e() {
        byte[] bArr = this.f69491a;
        return bArr == null || bArr.length == 0;
    }

    @Override // su.l0
    public f0.d.b a() {
        byte[] bArrD = d();
        if (bArrD == null) {
            return null;
        }
        return f0.d.b.a().b(bArrD).c(this.f69492b).a();
    }

    @Override // su.l0
    @NonNull
    public String b() {
        return this.f69493c;
    }

    @Override // su.l0
    public InputStream c() {
        if (e()) {
            return null;
        }
        return new ByteArrayInputStream(this.f69491a);
    }
}
