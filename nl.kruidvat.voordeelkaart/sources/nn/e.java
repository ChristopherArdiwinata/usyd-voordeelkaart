package nn;

import android.util.Log;
import gn.a;
import java.io.File;
import java.io.IOException;
import nn.a;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f54924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f54925c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gn.a f54927e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f54926d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f54923a = new j();

    @Deprecated
    protected e(File file, long j11) {
        this.f54924b = file;
        this.f54925c = j11;
    }

    public static a c(File file, long j11) {
        return new e(file, j11);
    }

    private synchronized gn.a d() throws IOException {
        try {
            if (this.f54927e == null) {
                this.f54927e = gn.a.p0(this.f54924b, 1, 1, this.f54925c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f54927e;
    }

    @Override // nn.a
    public void a(jn.e eVar, a.b bVar) {
        String strB = this.f54923a.b(eVar);
        this.f54926d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + eVar);
            }
            try {
                gn.a aVarD = d();
                if (aVarD.n0(strB) == null) {
                    a.c cVarD0 = aVarD.d0(strB);
                    if (cVarD0 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                    }
                    try {
                        if (bVar.a(cVarD0.f(0))) {
                            cVarD0.e();
                        }
                        cVarD0.b();
                    } catch (Throwable th2) {
                        cVarD0.b();
                        throw th2;
                    }
                }
            } catch (IOException e11) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e11);
                }
            }
        } finally {
            this.f54926d.b(strB);
        }
    }

    @Override // nn.a
    public File b(jn.e eVar) throws Throwable {
        String strB = this.f54923a.b(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + eVar);
        }
        try {
            a.e eVarN0 = d().n0(strB);
            if (eVarN0 != null) {
                return eVarN0.a(0);
            }
            return null;
        } catch (IOException e11) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e11);
            return null;
        }
    }
}
