package pu;

import androidx.annotation.NonNull;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import vu.f0;
import vu.g0;
import yv.a;

/* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements pu.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f61922c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yv.a<pu.a> f61923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<pu.a> f61924b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    private static final class b implements h {
        private b() {
        }

        @Override // pu.h
        public File a() {
            return null;
        }

        @Override // pu.h
        public f0.a b() {
            return null;
        }

        @Override // pu.h
        public File c() {
            return null;
        }

        @Override // pu.h
        public File d() {
            return null;
        }

        @Override // pu.h
        public File e() {
            return null;
        }

        @Override // pu.h
        public File f() {
            return null;
        }

        @Override // pu.h
        public File g() {
            return null;
        }
    }

    public d(yv.a<pu.a> aVar) {
        this.f61923a = aVar;
        aVar.a(new a.InterfaceC1333a() { // from class: pu.b
            @Override // yv.a.InterfaceC1333a
            public final void a(yv.b bVar) {
                d.f(this.f61917a, bVar);
            }
        });
    }

    public static /* synthetic */ void f(d dVar, yv.b bVar) {
        dVar.getClass();
        g.f().b("Crashlytics native component now available.");
        dVar.f61924b.set((pu.a) bVar.get());
    }

    @Override // pu.a
    @NonNull
    public h a(@NonNull String str) {
        pu.a aVar = this.f61924b.get();
        return aVar == null ? f61922c : aVar.a(str);
    }

    @Override // pu.a
    public boolean b() {
        pu.a aVar = this.f61924b.get();
        return aVar != null && aVar.b();
    }

    @Override // pu.a
    public void c(@NonNull final String str, @NonNull final String str2, final long j11, @NonNull final g0 g0Var) {
        g.f().i("Deferring native open session: " + str);
        this.f61923a.a(new a.InterfaceC1333a() { // from class: pu.c
            @Override // yv.a.InterfaceC1333a
            public final void a(yv.b bVar) {
                ((a) bVar.get()).c(str, str2, j11, g0Var);
            }
        });
    }

    @Override // pu.a
    public boolean d(@NonNull String str) {
        pu.a aVar = this.f61924b.get();
        return aVar != null && aVar.d(str);
    }
}
