package u40;

import g60.w;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: RuntimeErrorReporter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f75093b = new j();

    private j() {
    }

    @Override // g60.w
    public void a(p40.e descriptor, List<String> unresolvedSuperClasses) {
        s.i(descriptor, "descriptor");
        s.i(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // g60.w
    public void b(p40.b descriptor) {
        s.i(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
