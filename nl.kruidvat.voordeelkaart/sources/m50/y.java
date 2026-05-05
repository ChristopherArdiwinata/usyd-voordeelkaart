package m50;

import p40.g1;
import p40.h1;

/* JADX INFO: compiled from: KotlinJvmBinaryPackageSourceElement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h50.d0 f49447b;

    public y(h50.d0 packageFragment) {
        kotlin.jvm.internal.s.i(packageFragment, "packageFragment");
        this.f49447b = packageFragment;
    }

    @Override // p40.g1
    public h1 b() {
        h1 NO_SOURCE_FILE = h1.f60916a;
        kotlin.jvm.internal.s.h(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public String toString() {
        return this.f49447b + ": " + this.f49447b.N0().keySet();
    }
}
