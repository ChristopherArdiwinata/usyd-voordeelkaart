package ne0;

import android.app.PendingIntent;
import android.location.Location;
import com.adyen.threeds2.R;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import f70.e1;
import f70.n;
import f70.t1;
import hr.g;
import hr.l;
import i70.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import ne0.a;
import nl.kruidvat.customer.location.LocationSettingsException;
import sr.j;
import z30.p;

/* JADX INFO: compiled from: LocationProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lne0/a;", "", "Lhr/b;", "client", "Lhr/l;", "settingsClient", "<init>", "(Lhr/b;Lhr/l;)V", "Li70/g;", "Landroid/location/Location;", "e", "()Li70/g;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "d", "a", "Lhr/b;", "b", "Lhr/l;", "Lcom/google/android/gms/location/LocationRequest;", "c", "Lcom/google/android/gms/location/LocationRequest;", "locationRequest", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final hr.b client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l settingsClient;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LocationRequest locationRequest;

    /* JADX INFO: renamed from: ne0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0812a implements z30.l<hr.h, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<j0> f52607a;

        /* JADX WARN: Multi-variable type inference failed */
        C0812a(n<? super j0> nVar) {
            this.f52607a = nVar;
        }

        public final void a(hr.h hVar) {
            if (this.f52607a.e()) {
                n<j0> nVar = this.f52607a;
                u.Companion companion = u.INSTANCE;
                nVar.resumeWith(u.b(j0.f45804a));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(hr.h hVar) {
            a(hVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements sr.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<j0> f52608a;

        /* JADX WARN: Multi-variable type inference failed */
        b(n<? super j0> nVar) {
            this.f52608a = nVar;
        }

        @Override // sr.d
        public final void b() {
            if (this.f52608a.e()) {
                n.a.a(this.f52608a, null, 1, null);
            }
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements sr.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<j0> f52609a;

        /* JADX WARN: Multi-variable type inference failed */
        c(n<? super j0> nVar) {
            this.f52609a = nVar;
        }

        @Override // sr.f
        public final void d(Exception it) {
            s.i(it, "it");
            if (this.f52609a.e()) {
                if (!(it instanceof ApiException)) {
                    n<j0> nVar = this.f52609a;
                    u.Companion companion = u.INSTANCE;
                    nVar.resumeWith(u.b(v.a(it)));
                    return;
                }
                ApiException apiException = (ApiException) it;
                if (apiException.b() == 6) {
                    ResolvableApiException resolvableApiException = it instanceof ResolvableApiException ? (ResolvableApiException) it : null;
                    PendingIntent pendingIntentC = resolvableApiException != null ? resolvableApiException.c() : null;
                    n<j0> nVar2 = this.f52609a;
                    u.Companion companion2 = u.INSTANCE;
                    nVar2.resumeWith(u.b(v.a(new LocationSettingsException(pendingIntentC))));
                    return;
                }
                if (apiException.b() == 8502) {
                    n<j0> nVar3 = this.f52609a;
                    u.Companion companion3 = u.INSTANCE;
                    nVar3.resumeWith(u.b(v.a(new LocationSettingsException(null))));
                } else {
                    n<j0> nVar4 = this.f52609a;
                    u.Companion companion4 = u.INSTANCE;
                    nVar4.resumeWith(u.b(v.a(it)));
                }
            }
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.location.LocationProviderImpl$createLocationsFlow$1", f = "LocationProvider.kt", l = {37}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh70/u;", "Landroid/location/Location;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends m implements p<h70.u<? super Location>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f52612c;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(h70.u uVar, Location location) {
            s.f(location);
            uVar.a(location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(a aVar, hr.e eVar) {
            aVar.client.i(eVar);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = a.this.new d(continuation);
            dVar.f52612c = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(h70.u<? super Location> uVar, Continuation<? super j0> continuation) {
            return ((d) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            final h70.u uVar = (h70.u) this.f52612c;
            Object objF = q30.b.f();
            int i11 = this.f52611b;
            if (i11 == 0) {
                v.b(obj);
                final hr.e eVar = new hr.e() { // from class: ne0.b
                    @Override // hr.e
                    public final void onLocationChanged(Location location) {
                        a.d.m(uVar, location);
                    }
                };
                a.this.client.d(a.this.locationRequest, t1.a(e1.a()), eVar);
                final a aVar = a.this;
                z30.a aVar2 = new z30.a() { // from class: ne0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return a.d.n(aVar, eVar);
                    }
                };
                this.f52612c = kotlin.coroutines.jvm.internal.l.a(uVar);
                this.f52610a = kotlin.coroutines.jvm.internal.l.a(eVar);
                this.f52611b = 1;
                if (h70.s.b(uVar, aVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<Location, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<Location> f52614a;

        /* JADX WARN: Multi-variable type inference failed */
        e(n<? super Location> nVar) {
            this.f52614a = nVar;
        }

        public final void a(Location location) {
            if (this.f52614a.e()) {
                this.f52614a.resumeWith(u.b(location));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Location location) {
            a(location);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements sr.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<Location> f52615a;

        /* JADX WARN: Multi-variable type inference failed */
        f(n<? super Location> nVar) {
            this.f52615a = nVar;
        }

        @Override // sr.f
        public final void d(Exception it) {
            s.i(it, "it");
            if (this.f52615a.e()) {
                this.f52615a.resumeWith(u.b(null));
            }
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements sr.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<Location> f52616a;

        /* JADX WARN: Multi-variable type inference failed */
        g(n<? super Location> nVar) {
            this.f52616a = nVar;
        }

        @Override // sr.d
        public final void b() {
            if (this.f52616a.e()) {
                this.f52616a.resumeWith(u.b(null));
            }
        }
    }

    /* JADX INFO: compiled from: LocationProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements sr.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ z30.l f52617a;

        h(z30.l function) {
            s.i(function, "function");
            this.f52617a = function;
        }

        @Override // sr.g
        public final /* synthetic */ void a(Object obj) {
            this.f52617a.invoke(obj);
        }
    }

    public a(hr.b client, l settingsClient) {
        s.i(client, "client");
        s.i(settingsClient, "settingsClient");
        this.client = client;
        this.settingsClient = settingsClient;
        LocationRequest locationRequestA = new LocationRequest.a(10000L).h(1000.0f).j(102).a();
        s.h(locationRequestA, "build(...)");
        this.locationRequest = locationRequestA;
    }

    public final Object d(Continuation<? super j0> continuation) {
        hr.g gVarB = new g.a().a(this.locationRequest).c(true).b();
        s.h(gVarB, "build(...)");
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        j<hr.h> jVarC = this.settingsClient.c(gVarB);
        jVarC.h(new h(new C0812a(pVar)));
        jVarC.b(new b(pVar));
        jVarC.f(new c(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : j0.f45804a;
    }

    public final i70.g<Location> e() {
        return i.e(new d(null));
    }

    public final Object f(Continuation<? super Location> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        j<Location> jVarG = this.client.g();
        jVarG.h(new h(new e(pVar)));
        jVarG.f(new f(pVar));
        jVarG.b(new g(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }
}
