package su;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: CrashlyticsFileMarker.java */
/* JADX INFO: loaded from: classes4.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yu.g f69606b;

    public y(String str, yu.g gVar) {
        this.f69605a = str;
        this.f69606b = gVar;
    }

    private File b() {
        return this.f69606b.g(this.f69605a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e11) {
            pu.g.f().e("Error creating marker: " + this.f69605a, e11);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
