package nn;

import java.io.File;
import nn.a;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements a.InterfaceC0862a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f54921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f54922b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j11) {
        this.f54921a = j11;
        this.f54922b = aVar;
    }

    @Override // nn.a.InterfaceC0862a
    public nn.a build() {
        File fileA = this.f54922b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f54921a);
        }
        return null;
    }
}
