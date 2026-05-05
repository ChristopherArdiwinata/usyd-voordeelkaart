package uu;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.File;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f76509c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yu.g f76510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f76511b;

    public f(yu.g gVar) {
        this.f76510a = gVar;
        this.f76511b = f76509c;
    }

    private File d(String str) {
        return this.f76510a.q(str, "userlog");
    }

    public void a() {
        this.f76511b.d();
    }

    public byte[] b() {
        return this.f76511b.c();
    }

    public String c() {
        return this.f76511b.b();
    }

    public final void e(String str) {
        this.f76511b.a();
        this.f76511b = f76509c;
        if (str == null) {
            return;
        }
        f(d(str), WXMediaMessage.THUMB_LENGTH_LIMIT);
    }

    void f(File file, int i11) {
        this.f76511b = new i(file, i11);
    }

    public void g(long j11, String str) {
        this.f76511b.e(j11, str);
    }

    public f(yu.g gVar, String str) {
        this(gVar);
        e(str);
    }

    /* JADX INFO: compiled from: LogFileManager.java */
    private static final class b implements d {
        private b() {
        }

        @Override // uu.d
        public String b() {
            return null;
        }

        @Override // uu.d
        public byte[] c() {
            return null;
        }

        @Override // uu.d
        public void a() {
        }

        @Override // uu.d
        public void d() {
        }

        @Override // uu.d
        public void e(long j11, String str) {
        }
    }
}
