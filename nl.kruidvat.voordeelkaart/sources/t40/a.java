package t40;

import kotlin.jvm.internal.s;
import p40.v1;
import p40.w1;

/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends w1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f71034c = new a();

    private a() {
        super("package", false);
    }

    @Override // p40.w1
    public Integer a(w1 visibility) {
        s.i(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        return v1.f60957a.b(visibility) ? 1 : -1;
    }

    @Override // p40.w1
    public String b() {
        return "public/*package*/";
    }

    @Override // p40.w1
    public w1 d() {
        return v1.g.f60966c;
    }
}
