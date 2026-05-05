package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import java.util.Collections;
import java.util.Set;
import jq.d0;
import jq.j;
import jq.j0;
import jq.l;
import jq.o;
import jq.q;
import jq.r;
import jq.t;
import jq.v;
import jq.y0;
import kq.e;
import sr.j;
import sr.k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rq.a f15068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f15069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.d f15070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jq.b f15071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Looper f15072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f15074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final q f15075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    protected final jq.e f15076k;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public static final a f15077c = new C0246a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final q f15078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final Looper f15079b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public static class C0246a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private q f15080a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f15081b;

            /* JADX WARN: Multi-variable type inference failed */
            @NonNull
            public a a() {
                if (this.f15080a == null) {
                    this.f15080a = new jq.a();
                }
                if (this.f15081b == null) {
                    this.f15081b = Looper.getMainLooper();
                }
                return new a(this.f15080a, null, this.f15081b, 0 == true ? 1 : 0);
            }
        }

        private a(q qVar, Account account, Looper looper) {
            this.f15078a = qVar;
            this.f15079b = looper;
        }

        /* synthetic */ a(q qVar, Account account, Looper looper, byte[] bArr) {
            this(qVar, null, looper);
        }
    }

    public b(@NonNull Activity activity, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o11, @NonNull a aVar2) {
        this(activity, activity, aVar, o11, aVar2);
    }

    private final j v(int i11, @NonNull r rVar) {
        k kVar = new k();
        this.f15076k.t(this, i11, rVar, kVar, this.f15075j);
        return kVar.a();
    }

    @NonNull
    protected e.a j() {
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        e.a aVar = new e.a();
        a.d dVar = this.f15070e;
        boolean z11 = dVar instanceof a.d.b;
        aVar.c((!z11 || (googleSignInAccountA2 = ((a.d.b) dVar).a()) == null) ? dVar instanceof a.d.InterfaceC0244a ? ((a.d.InterfaceC0244a) dVar).b() : null : googleSignInAccountA2.f());
        Set<Scope> setH = (!z11 || (googleSignInAccountA = ((a.d.b) dVar).a()) == null) ? Collections.EMPTY_SET : googleSignInAccountA.H();
        aVar.d(setH);
        Context context = this.f15066a;
        aVar.e(context.getClass().getName());
        aVar.b(context.getPackageName());
        return aVar;
    }

    @NonNull
    public <TResult, A extends a.b> j<TResult> k(@NonNull r<A, TResult> rVar) {
        return v(2, rVar);
    }

    @NonNull
    public <TResult, A extends a.b> j<TResult> l(@NonNull r<A, TResult> rVar) {
        return v(0, rVar);
    }

    @NonNull
    public <A extends a.b> j<Void> m(@NonNull o<A, ?> oVar) {
        kq.q.l(oVar);
        kq.q.m(oVar.f42616a.b(), "Listener has already been released.");
        t tVar = oVar.f42617b;
        kq.q.m(tVar.a(), "Listener has already been released.");
        return this.f15076k.v(this, oVar.f42616a, tVar, oVar.f42618c);
    }

    @NonNull
    public j<Boolean> n(@NonNull j.a<?> aVar, int i11) {
        kq.q.m(aVar, "Listener key cannot be null.");
        return this.f15076k.w(this, aVar, i11);
    }

    @NonNull
    public <TResult, A extends a.b> sr.j<TResult> o(@NonNull r<A, TResult> rVar) {
        return v(1, rVar);
    }

    protected String p(@NonNull Context context) {
        return null;
    }

    @NonNull
    public final jq.b<O> q() {
        return this.f15071f;
    }

    protected String r() {
        return this.f15067b;
    }

    @NonNull
    public <L> jq.j<L> s(@NonNull L l11, @NonNull String str) {
        return jq.k.a(l11, this.f15072g, str);
    }

    public final int t() {
        return this.f15073h;
    }

    public final y0 u(Context context, Handler handler) {
        return new y0(context, handler, j().a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a.f w(Looper looper, d0 d0Var) {
        kq.e eVarA = j().a();
        a.f fVarA = ((a.AbstractC0243a) kq.q.l(this.f15069d.a())).a(this.f15066a, looper, eVarA, this.f15070e, d0Var, d0Var);
        rq.a aVar = this.f15068c;
        if (aVar != null && (fVarA instanceof kq.c)) {
            ((kq.c) fVarA).P(aVar);
            return fVarA;
        }
        if (aVar != null && (fVarA instanceof l)) {
            ((l) fVarA).r(aVar);
            return fVarA;
        }
        String strR = r();
        if (strR != null && (fVarA instanceof kq.c)) {
            ((kq.c) fVarA).Q(strR);
        }
        if (strR != null && (fVarA instanceof l)) {
            ((l) fVarA).q(strR);
        }
        return fVarA;
    }

    private b(@NonNull Context context, Activity activity, com.google.android.gms.common.api.a aVar, a.d dVar, a aVar2) {
        kq.q.m(context, "Null context is not permitted.");
        kq.q.m(aVar, "Api must not be null.");
        kq.q.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) kq.q.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f15066a = context2;
        int i11 = Build.VERSION.SDK_INT;
        String strC = i11 >= 30 ? b7.a.c(context) : p(context);
        this.f15067b = strC;
        this.f15068c = i11 >= 31 ? new rq.a(context.getAttributionSource()) : null;
        this.f15069d = aVar;
        this.f15070e = dVar;
        this.f15072g = aVar2.f15079b;
        jq.b bVarA = jq.b.a(aVar, dVar, strC);
        this.f15071f = bVarA;
        this.f15074i = new j0(this);
        jq.e eVarM = jq.e.m(context2);
        this.f15076k = eVarM;
        this.f15073h = eVarM.n();
        this.f15075j = aVar2.f15078a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            v.t(activity, eVarM, bVarA);
        }
        eVarM.o(this);
    }

    public b(@NonNull Context context, @NonNull com.google.android.gms.common.api.a<O> aVar, @NonNull O o11, @NonNull a aVar2) {
        this(context, null, aVar, o11, aVar2);
    }
}
