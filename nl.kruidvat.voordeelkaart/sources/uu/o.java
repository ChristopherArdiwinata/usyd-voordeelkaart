package uu;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import uu.o;
import vu.f0;

/* JADX INFO: compiled from: UserMetadata.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f76550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final tu.i f76551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f76553d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f76554e = new a(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f76555f = new k(128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicMarkableReference<String> f76556g = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UserMetadata.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicMarkableReference<e> f76557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference<Runnable> f76558b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f76559c;

        public a(boolean z11) {
            this.f76559c = z11;
            this.f76557a = new AtomicMarkableReference<>(new e(64, z11 ? 8192 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT), false);
        }

        public static /* synthetic */ void a(a aVar) {
            aVar.f76558b.set(null);
            aVar.d();
        }

        private void c() {
            Runnable runnable = new Runnable() { // from class: uu.n
                @Override // java.lang.Runnable
                public final void run() {
                    o.a.a(this.f76549a);
                }
            };
            if (androidx.camera.view.i.a(this.f76558b, null, runnable)) {
                o.this.f76551b.diskWrite.d(runnable);
            }
        }

        private void d() {
            Map<String, String> mapA;
            synchronized (this) {
                try {
                    if (this.f76557a.isMarked()) {
                        mapA = this.f76557a.getReference().a();
                        AtomicMarkableReference<e> atomicMarkableReference = this.f76557a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    } else {
                        mapA = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (mapA != null) {
                o.this.f76550a.r(o.this.f76552c, mapA, this.f76559c);
            }
        }

        public Map<String, String> b() {
            return this.f76557a.getReference().a();
        }

        public boolean e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.f76557a.getReference().d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<e> atomicMarkableReference = this.f76557a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public o(String str, yu.g gVar, tu.i iVar) {
        this.f76552c = str;
        this.f76550a = new g(gVar);
        this.f76551b = iVar;
    }

    public static /* synthetic */ void b(o oVar, String str, Map map, List list) {
        if (oVar.i() != null) {
            oVar.f76550a.t(str, oVar.i());
        }
        if (!map.isEmpty()) {
            oVar.f76550a.q(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        oVar.f76550a.s(str, list);
    }

    public static o j(String str, yu.g gVar, tu.i iVar) {
        g gVar2 = new g(gVar);
        o oVar = new o(str, gVar, iVar);
        oVar.f76553d.f76557a.getReference().e(gVar2.i(str, false));
        oVar.f76554e.f76557a.getReference().e(gVar2.i(str, true));
        oVar.f76556g.set(gVar2.k(str), false);
        oVar.f76555f.c(gVar2.j(str));
        return oVar;
    }

    public static String k(String str, yu.g gVar) {
        return new g(gVar).k(str);
    }

    public Map<String, String> f(Map<String, String> map) {
        if (map.isEmpty()) {
            return this.f76553d.b();
        }
        HashMap map2 = new HashMap(this.f76553d.b());
        int i11 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strC = e.c(entry.getKey(), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (map2.size() < 64 || map2.containsKey(strC)) {
                map2.put(strC, e.c(entry.getValue(), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
            } else {
                i11++;
            }
        }
        if (i11 > 0) {
            pu.g.f().k("Ignored " + i11 + " keys when adding event specific keys. Maximum allowable: " + WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        }
        return Collections.unmodifiableMap(map2);
    }

    public Map<String, String> g() {
        return this.f76554e.b();
    }

    public List<f0.e.d.AbstractC1223e> h() {
        return this.f76555f.a();
    }

    public String i() {
        return this.f76556g.getReference();
    }

    public boolean l(String str, String str2) {
        return this.f76554e.e(str, str2);
    }

    public void m(final String str) {
        synchronized (this.f76552c) {
            this.f76552c = str;
            final Map<String, String> mapB = this.f76553d.b();
            final List<j> listB = this.f76555f.b();
            this.f76551b.diskWrite.d(new Runnable() { // from class: uu.l
                @Override // java.lang.Runnable
                public final void run() {
                    o.b(this.f76543a, str, mapB, listB);
                }
            });
        }
    }

    public boolean n(List<j> list) {
        synchronized (this.f76555f) {
            try {
                if (!this.f76555f.c(list)) {
                    return false;
                }
                final List<j> listB = this.f76555f.b();
                this.f76551b.diskWrite.d(new Runnable() { // from class: uu.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        o oVar = this.f76547a;
                        oVar.f76550a.s(oVar.f76552c, listB);
                    }
                });
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
