package ou;

import android.os.Bundle;
import androidx.annotation.NonNull;
import cu.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import yv.a;

/* JADX INFO: compiled from: AnalyticsDeferredProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yv.a<cu.a> f59023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile qu.a f59024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile ru.b f59025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ru.a> f59026d;

    public d(yv.a<cu.a> aVar) {
        this(aVar, new ru.c(), new qu.f());
    }

    public static /* synthetic */ void a(d dVar, yv.b bVar) {
        dVar.getClass();
        pu.g.f().b("AnalyticsConnector now available.");
        cu.a aVar = (cu.a) bVar.get();
        qu.e eVar = new qu.e(aVar);
        e eVar2 = new e();
        if (g(aVar, eVar2) == null) {
            pu.g.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        pu.g.f().b("Registered Firebase Analytics listener.");
        qu.d dVar2 = new qu.d();
        qu.c cVar = new qu.c(eVar, 500, TimeUnit.MILLISECONDS);
        synchronized (dVar) {
            try {
                Iterator<ru.a> it = dVar.f59026d.iterator();
                while (it.hasNext()) {
                    dVar2.a(it.next());
                }
                eVar2.d(dVar2);
                eVar2.e(cVar);
                dVar.f59025c = dVar2;
                dVar.f59024b = cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void c(d dVar, ru.a aVar) {
        synchronized (dVar) {
            try {
                if (dVar.f59025c instanceof ru.c) {
                    dVar.f59026d.add(aVar);
                }
                dVar.f59025c.a(aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void f() {
        this.f59023a.a(new a.InterfaceC1333a() { // from class: ou.c
            @Override // yv.a.InterfaceC1333a
            public final void a(yv.b bVar) {
                d.a(this.f59022a, bVar);
            }
        });
    }

    private static a.InterfaceC0303a g(@NonNull cu.a aVar, @NonNull e eVar) {
        a.InterfaceC0303a interfaceC0303aF = aVar.f("clx", eVar);
        if (interfaceC0303aF != null) {
            return interfaceC0303aF;
        }
        pu.g.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        a.InterfaceC0303a interfaceC0303aF2 = aVar.f("crash", eVar);
        if (interfaceC0303aF2 != null) {
            pu.g.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC0303aF2;
    }

    public qu.a d() {
        return new qu.a() { // from class: ou.b
            @Override // qu.a
            public final void a(String str, Bundle bundle) {
                this.f59021a.f59024b.a(str, bundle);
            }
        };
    }

    public ru.b e() {
        return new ru.b() { // from class: ou.a
            @Override // ru.b
            public final void a(ru.a aVar) {
                d.c(this.f59020a, aVar);
            }
        };
    }

    public d(yv.a<cu.a> aVar, @NonNull ru.b bVar, @NonNull qu.a aVar2) {
        this.f59023a = aVar;
        this.f59025c = bVar;
        this.f59026d = new ArrayList();
        this.f59024b = aVar2;
        f();
    }
}
