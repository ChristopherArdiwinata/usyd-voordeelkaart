package av;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import av.g;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import su.c0;
import su.d0;
import su.e0;
import su.i0;
import su.s0;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: classes4.dex */
public class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f9283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f9284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c0 f9285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final av.a f9286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f9287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f9288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicReference<d> f9289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicReference<sr.k<d>> f9290i;

    /* JADX INFO: compiled from: SettingsController.java */
    class a implements sr.i<Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tu.i f9291a;

        a(tu.i iVar) {
            this.f9291a = iVar;
        }

        @Override // sr.i
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public sr.j<Void> a(Void r52) throws Exception {
            JSONObject jSONObject = (JSONObject) this.f9291a.network.c().submit(new Callable() { // from class: av.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    g.a aVar = this.f9281a;
                    return g.this.f9287f.a(g.this.f9283b, true);
                }
            }).get();
            if (jSONObject != null) {
                d dVarB = g.this.f9284c.b(jSONObject);
                g.this.f9286e.c(dVarB.f9270c, jSONObject);
                g.this.q(jSONObject, "Loaded settings: ");
                g gVar = g.this;
                gVar.r(gVar.f9283b.f9299f);
                g.this.f9289h.set(dVarB);
                ((sr.k) g.this.f9290i.get()).e(dVarB);
            }
            return sr.m.f(null);
        }
    }

    g(Context context, k kVar, c0 c0Var, h hVar, av.a aVar, l lVar, d0 d0Var) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.f9289h = atomicReference;
        this.f9290i = new AtomicReference<>(new sr.k());
        this.f9282a = context;
        this.f9283b = kVar;
        this.f9285d = c0Var;
        this.f9284c = hVar;
        this.f9286e = aVar;
        this.f9287f = lVar;
        this.f9288g = d0Var;
        atomicReference.set(b.b(c0Var));
    }

    public static g l(Context context, String str, i0 i0Var, xu.b bVar, String str2, String str3, yu.g gVar, d0 d0Var) {
        String strG = i0Var.g();
        s0 s0Var = new s0();
        return new g(context, new k(str, i0Var.h(), i0Var.i(), i0Var.j(), i0Var, su.i.h(su.i.m(context), str, str3, str2), str3, str2, e0.b(strG).c()), s0Var, new h(s0Var), new av.a(gVar), new c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), d0Var);
    }

    private d m(e eVar) throws Throwable {
        d dVar = null;
        try {
            if (!e.SKIP_CACHE_LOOKUP.equals(eVar)) {
                JSONObject jSONObjectB = this.f9286e.b();
                if (jSONObjectB != null) {
                    d dVarB = this.f9284c.b(jSONObjectB);
                    if (dVarB == null) {
                        pu.g.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.f9285d.a();
                    if (!e.IGNORE_CACHE_EXPIRATION.equals(eVar) && dVarB.a(jA)) {
                        pu.g.f().i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        pu.g.f().i("Returning cached settings.");
                        return dVarB;
                    } catch (Exception e11) {
                        e = e11;
                        dVar = dVarB;
                        pu.g.f().e("Failed to get cached settings", e);
                        return dVar;
                    }
                }
                pu.g.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e12) {
            e = e12;
        }
    }

    private String n() {
        return su.i.q(this.f9282a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) {
        pu.g.f().b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(String str) {
        SharedPreferences.Editor editorEdit = su.i.q(this.f9282a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // av.j
    public sr.j<d> a() {
        return this.f9290i.get().a();
    }

    @Override // av.j
    public d b() {
        return this.f9289h.get();
    }

    boolean k() {
        return !n().equals(this.f9283b.f9299f);
    }

    public sr.j<Void> o(e eVar, tu.i iVar) throws Throwable {
        d dVarM;
        if (!k() && (dVarM = m(eVar)) != null) {
            this.f9289h.set(dVarM);
            this.f9290i.get().e(dVarM);
            return sr.m.f(null);
        }
        d dVarM2 = m(e.IGNORE_CACHE_EXPIRATION);
        if (dVarM2 != null) {
            this.f9289h.set(dVarM2);
            this.f9290i.get().e(dVarM2);
        }
        return this.f9288g.k().q(iVar.common, new a(iVar));
    }

    public sr.j<Void> p(tu.i iVar) {
        return o(e.USE_CACHE, iVar);
    }
}
