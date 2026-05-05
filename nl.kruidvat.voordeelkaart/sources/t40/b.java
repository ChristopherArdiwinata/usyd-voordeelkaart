package t40;

import kotlin.jvm.internal.s;
import p40.v1;
import p40.w1;

/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends w1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f71035c = new b();

    private b() {
        super("protected_and_package", true);
    }

    @Override // p40.w1
    public Integer a(w1 visibility) {
        s.i(visibility, "visibility");
        if (s.e(this, visibility)) {
            return 0;
        }
        if (visibility == v1.b.f60961c) {
            return null;
        }
        return v1.f60957a.b(visibility) ? 1 : -1;
    }

    @Override // p40.w1
    public String b() {
        return "protected/*protected and package*/";
    }

    @Override // p40.w1
    public w1 d() {
        return v1.g.f60966c;
    }
}
