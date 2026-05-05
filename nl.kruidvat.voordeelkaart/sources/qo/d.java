package qo;

import java.io.IOException;
import qo.e;

/* JADX INFO: compiled from: DefaultIndenter.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends e.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f63519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f63520f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f63521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f63522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f63523d;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f63519e = property;
        f63520f = new d("  ", property);
    }

    public d(String str, String str2) {
        this.f63522c = str.length();
        this.f63521b = new char[str.length() * 16];
        int length = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            str.getChars(0, str.length(), this.f63521b, length);
            length += str.length();
        }
        this.f63523d = str2;
    }

    @Override // qo.e.c, qo.e.b
    public void a(com.fasterxml.jackson.core.e eVar, int i11) throws IOException {
        eVar.j2(this.f63523d);
        if (i11 <= 0) {
            return;
        }
        int length = i11 * this.f63522c;
        while (true) {
            char[] cArr = this.f63521b;
            if (length <= cArr.length) {
                eVar.k2(cArr, 0, length);
                return;
            } else {
                eVar.k2(cArr, 0, cArr.length);
                length -= this.f63521b.length;
            }
        }
    }

    @Override // qo.e.c, qo.e.b
    public boolean h() {
        return false;
    }
}
