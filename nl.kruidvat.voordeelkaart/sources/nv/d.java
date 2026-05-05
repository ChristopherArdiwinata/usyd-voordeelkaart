package nv;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.firestore.local.s3;
import com.google.firebase.firestore.local.y0;

/* JADX INFO: compiled from: ComponentProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.firebase.firestore.l f55253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.firestore.remote.w f55254b = new com.google.firebase.firestore.remote.w();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private y0 f55255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.firebase.firestore.local.a0 f55256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g0 f55257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.firebase.firestore.remote.z f55258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f55259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.firebase.firestore.local.l f55260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s3 f55261i;

    /* JADX INFO: compiled from: ComponentProvider.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f55262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final vv.e f55263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f55264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final lv.j f55265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final lv.a<lv.j> f55267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final lv.a<String> f55268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final uv.k f55269h;

        public a(Context context, vv.e eVar, f fVar, lv.j jVar, int i11, lv.a<lv.j> aVar, lv.a<String> aVar2, uv.k kVar) {
            this.f55262a = context;
            this.f55263b = eVar;
            this.f55264c = fVar;
            this.f55265d = jVar;
            this.f55266e = i11;
            this.f55267f = aVar;
            this.f55268g = aVar2;
            this.f55269h = kVar;
        }
    }

    public d(com.google.firebase.firestore.l lVar) {
        this.f55253a = lVar;
    }

    @NonNull
    public static d h(@NonNull com.google.firebase.firestore.l lVar) {
        return lVar.d() ? new f0(lVar) : new v(lVar);
    }

    protected abstract h a(a aVar);

    protected abstract s3 b(a aVar);

    protected abstract com.google.firebase.firestore.local.l c(a aVar);

    protected abstract com.google.firebase.firestore.local.a0 d(a aVar);

    protected abstract y0 e(a aVar);

    protected abstract com.google.firebase.firestore.remote.z f(a aVar);

    protected abstract g0 g(a aVar);

    protected com.google.firebase.firestore.remote.m i() {
        return this.f55254b.f();
    }

    public com.google.firebase.firestore.remote.n j() {
        return this.f55254b.g();
    }

    public h k() {
        return (h) vv.b.d(this.f55259g, "eventManager not initialized yet", new Object[0]);
    }

    public s3 l() {
        return this.f55261i;
    }

    public com.google.firebase.firestore.local.l m() {
        return this.f55260h;
    }

    public com.google.firebase.firestore.local.a0 n() {
        return (com.google.firebase.firestore.local.a0) vv.b.d(this.f55256d, "localStore not initialized yet", new Object[0]);
    }

    public y0 o() {
        return (y0) vv.b.d(this.f55255c, "persistence not initialized yet", new Object[0]);
    }

    public com.google.firebase.firestore.remote.x p() {
        return this.f55254b.j();
    }

    public com.google.firebase.firestore.remote.z q() {
        return (com.google.firebase.firestore.remote.z) vv.b.d(this.f55258f, "remoteStore not initialized yet", new Object[0]);
    }

    public g0 r() {
        return (g0) vv.b.d(this.f55257e, "syncEngine not initialized yet", new Object[0]);
    }

    public void s(a aVar) {
        this.f55254b.k(aVar);
        y0 y0VarE = e(aVar);
        this.f55255c = y0VarE;
        y0VarE.m();
        this.f55256d = d(aVar);
        this.f55258f = f(aVar);
        this.f55257e = g(aVar);
        this.f55259g = a(aVar);
        this.f55256d.C();
        this.f55258f.J();
        this.f55261i = b(aVar);
        this.f55260h = c(aVar);
    }
}
