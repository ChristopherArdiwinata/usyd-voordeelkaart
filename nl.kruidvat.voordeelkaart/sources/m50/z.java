package m50;

import i60.t0;
import p40.h1;

/* JADX INFO: compiled from: KotlinJvmBinarySourceElement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements i60.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f49448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g60.y<q50.c> f49449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t0 f49450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i60.r f49451e;

    public z(x binaryClass, g60.y<q50.c> yVar, t0 preReleaseInfo, i60.r abiStability) {
        kotlin.jvm.internal.s.i(binaryClass, "binaryClass");
        kotlin.jvm.internal.s.i(preReleaseInfo, "preReleaseInfo");
        kotlin.jvm.internal.s.i(abiStability, "abiStability");
        this.f49448b = binaryClass;
        this.f49449c = yVar;
        this.f49450d = preReleaseInfo;
        this.f49451e = abiStability;
    }

    @Override // i60.s
    public String a() {
        return "Class '" + this.f49448b.a().a().a() + '\'';
    }

    @Override // p40.g1
    public h1 b() {
        h1 NO_SOURCE_FILE = h1.f60916a;
        kotlin.jvm.internal.s.h(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public final x d() {
        return this.f49448b;
    }

    public String toString() {
        return z.class.getSimpleName() + ": " + this.f49448b;
    }
}
