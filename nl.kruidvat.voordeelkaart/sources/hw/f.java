package hw;

import com.google.firebase.perf.application.a;

/* JADX INFO: compiled from: FirebasePerformanceInitializer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements a.InterfaceC0268a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kw.a f35714a = kw.a.e();

    @Override // com.google.firebase.perf.application.a.InterfaceC0268a
    public void a() {
        try {
            e.c();
        } catch (IllegalStateException e11) {
            f35714a.k("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e11);
        }
    }
}
