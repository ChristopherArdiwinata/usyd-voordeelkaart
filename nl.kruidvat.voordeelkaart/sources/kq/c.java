package kq;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c<T extends IInterface> {
    private final a A;
    private final b B;
    private final int C;
    private final String D;
    private volatile String E;
    private volatile rq.a F;
    private ConnectionResult H;
    private boolean L;
    private volatile e1 M;

    @NonNull
    protected AtomicInteger N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f45298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f45300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f45301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    n1 f45302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f45303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f45304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f45305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.common.b f45306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f45307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f45308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f45309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f45310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    protected InterfaceC0651c f45311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IInterface f45312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f45313r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b1 f45314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f45315y;
    private static final hq.c[] X = new hq.c[0];

    @NonNull
    public static final String[] Q = {"service_esmobile", "service_googleme"};

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface a {
        void A(int i11);

        void w(Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface b {
        void C(@NonNull ConnectionResult connectionResult);
    }

    /* JADX INFO: renamed from: kq.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface InterfaceC0651c {
        void a(@NonNull ConnectionResult connectionResult);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    protected class d implements InterfaceC0651c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f45316a;

        public d(c cVar) {
            Objects.requireNonNull(cVar);
            this.f45316a = cVar;
        }

        @Override // kq.c.InterfaceC0651c
        public final void a(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.A()) {
                c cVar = this.f45316a;
                cVar.d(null, cVar.C());
            } else {
                c cVar2 = this.f45316a;
                if (cVar2.f0() != null) {
                    cVar2.f0().C(connectionResult);
                }
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected c(@NonNull Context context, @NonNull Looper looper, int i11, a aVar, b bVar, String str) {
        i iVarA = i.a(context);
        com.google.android.gms.common.b bVarF = com.google.android.gms.common.b.f();
        q.l(aVar);
        q.l(bVar);
        this(context, looper, iVarA, bVarF, i11, aVar, bVar, str);
    }

    private final void j0(int i11, IInterface iInterface) {
        n1 n1Var;
        q.a((i11 == 4) == (iInterface != null));
        synchronized (this.f45308m) {
            try {
                this.f45315y = i11;
                this.f45312q = iInterface;
                Bundle bundle = null;
                if (i11 == 1) {
                    b1 b1Var = this.f45314x;
                    if (b1Var != null) {
                        i iVar = this.f45305j;
                        String strA = this.f45302g.a();
                        q.l(strA);
                        iVar.d(strA, this.f45302g.b(), 4225, b1Var, U(), this.f45302g.c());
                        this.f45314x = null;
                    }
                } else if (i11 == 2 || i11 == 3) {
                    b1 b1Var2 = this.f45314x;
                    if (b1Var2 != null && (n1Var = this.f45302g) != null) {
                        String strA2 = n1Var.a();
                        String strB = n1Var.b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strA2).length() + 70 + String.valueOf(strB).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(strA2);
                        sb2.append(" on ");
                        sb2.append(strB);
                        Log.e("GmsClient", sb2.toString());
                        i iVar2 = this.f45305j;
                        String strA3 = this.f45302g.a();
                        q.l(strA3);
                        iVar2.d(strA3, this.f45302g.b(), 4225, b1Var2, U(), this.f45302g.c());
                        this.N.incrementAndGet();
                    }
                    b1 b1Var3 = new b1(this, this.N.get());
                    this.f45314x = b1Var3;
                    n1 n1Var2 = (this.f45315y != 3 || B() == null) ? new n1(G(), F(), false, 4225, I()) : new n1(y().getPackageName(), B(), true, 4225, false);
                    this.f45302g = n1Var2;
                    if (n1Var2.c() && m() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f45302g.a())));
                    }
                    i iVar3 = this.f45305j;
                    String strA4 = this.f45302g.a();
                    q.l(strA4);
                    ConnectionResult connectionResultC = iVar3.c(new i1(strA4, this.f45302g.b(), 4225, this.f45302g.c()), b1Var3, U(), w());
                    if (!connectionResultC.A()) {
                        String strA5 = this.f45302g.a();
                        String strB2 = this.f45302g.b();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strA5).length() + 34 + String.valueOf(strB2).length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(strA5);
                        sb3.append(" on ");
                        sb3.append(strB2);
                        Log.w("GmsClient", sb3.toString());
                        int iG = connectionResultC.g() == -1 ? 16 : connectionResultC.g();
                        if (connectionResultC.w() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", connectionResultC.w());
                        }
                        V(iG, bundle, this.N.get());
                    }
                } else if (i11 == 4) {
                    q.l(iInterface);
                    K(iInterface);
                }
            } finally {
            }
        }
    }

    @NonNull
    protected Bundle A() {
        return new Bundle();
    }

    protected String B() {
        return null;
    }

    @NonNull
    protected Set<Scope> C() {
        return Collections.EMPTY_SET;
    }

    @NonNull
    public final T D() throws DeadObjectException {
        T t11;
        synchronized (this.f45308m) {
            try {
                if (this.f45315y == 5) {
                    throw new DeadObjectException();
                }
                r();
                t11 = (T) this.f45312q;
                q.m(t11, "Client is connected but service is null");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }

    @NonNull
    protected abstract String E();

    @NonNull
    protected abstract String F();

    @NonNull
    protected String G() {
        return "com.google.android.gms";
    }

    public f H() {
        e1 e1Var = this.M;
        if (e1Var == null) {
            return null;
        }
        return e1Var.f45343d;
    }

    protected boolean I() {
        return m() >= 211700000;
    }

    public boolean J() {
        return this.M != null;
    }

    protected void K(@NonNull T t11) {
        this.f45298c = System.currentTimeMillis();
    }

    protected void L(@NonNull ConnectionResult connectionResult) {
        this.f45299d = connectionResult.g();
        this.f45300e = System.currentTimeMillis();
    }

    protected void M(int i11) {
        this.f45296a = i11;
        this.f45297b = System.currentTimeMillis();
    }

    protected void N(int i11, IBinder iBinder, Bundle bundle, int i12) {
        c1 c1Var = new c1(this, i11, iBinder, bundle);
        Handler handler = this.f45307l;
        handler.sendMessage(handler.obtainMessage(1, i12, -1, c1Var));
    }

    public boolean O() {
        return false;
    }

    public void P(@NonNull rq.a aVar) {
        this.F = aVar;
    }

    public void Q(@NonNull String str) {
        this.E = str;
    }

    public void R(int i11) {
        int i12 = this.N.get();
        Handler handler = this.f45307l;
        handler.sendMessage(handler.obtainMessage(6, i12, i11));
    }

    protected void S(@NonNull InterfaceC0651c interfaceC0651c, int i11, PendingIntent pendingIntent) {
        q.m(interfaceC0651c, "Connection progress callbacks cannot be null.");
        this.f45311p = interfaceC0651c;
        int i12 = this.N.get();
        Handler handler = this.f45307l;
        handler.sendMessage(handler.obtainMessage(3, i12, i11, pendingIntent));
    }

    public boolean T() {
        return false;
    }

    @NonNull
    protected final String U() {
        String str = this.D;
        return str == null ? this.f45303h.getClass().getName() : str;
    }

    protected final void V(int i11, Bundle bundle, int i12) {
        d1 d1Var = new d1(this, i11, bundle);
        Handler handler = this.f45307l;
        handler.sendMessage(handler.obtainMessage(7, i12, -1, d1Var));
    }

    final /* synthetic */ void W(e1 e1Var) {
        this.M = e1Var;
        if (T()) {
            f fVar = e1Var.f45343d;
            r.b().c(fVar == null ? null : fVar.A());
        }
    }

    final /* synthetic */ void X(int i11, IInterface iInterface) {
        j0(i11, null);
    }

    final /* synthetic */ boolean Y(int i11, int i12, IInterface iInterface) {
        synchronized (this.f45308m) {
            try {
                if (this.f45315y != i11) {
                    return false;
                }
                j0(i12, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final /* synthetic */ void Z(int i11) {
        int i12;
        int i13;
        synchronized (this.f45308m) {
            i12 = this.f45315y;
        }
        if (i12 == 3) {
            this.L = true;
            i13 = 5;
        } else {
            i13 = 4;
        }
        Handler handler = this.f45307l;
        handler.sendMessage(handler.obtainMessage(i13, this.N.get(), 16));
    }

    public void a(@NonNull String str) {
        this.f45301f = str;
        k();
    }

    final /* synthetic */ boolean a0() {
        if (this.L || TextUtils.isEmpty(E()) || TextUtils.isEmpty(B())) {
            return false;
        }
        try {
            Class.forName(E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean b() {
        boolean z11;
        synchronized (this.f45308m) {
            int i11 = this.f45315y;
            z11 = true;
            if (i11 != 2 && i11 != 3) {
                z11 = false;
            }
        }
        return z11;
    }

    final /* synthetic */ Object b0() {
        return this.f45309n;
    }

    @NonNull
    public String c() {
        n1 n1Var;
        if (!l() || (n1Var = this.f45302g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return n1Var.b();
    }

    final /* synthetic */ void c0(m mVar) {
        this.f45310o = mVar;
    }

    public void d(k kVar, @NonNull Set<Scope> set) {
        AttributionSource attributionSourceA;
        Bundle bundleA = A();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.F == null || (attributionSourceA = this.F.a()) == null || attributionSourceA.getAttributionTag() == null) ? this.E : attributionSourceA.getAttributionTag();
        String str = attributionTag;
        int i11 = this.C;
        int i12 = com.google.android.gms.common.b.f15098a;
        Scope[] scopeArr = g.f45353o;
        Bundle bundle = new Bundle();
        hq.c[] cVarArr = g.f45354p;
        g gVar = new g(6, i11, i12, null, null, scopeArr, bundle, null, cVarArr, cVarArr, true, 0, false, str);
        gVar.f45358d = this.f45303h.getPackageName();
        gVar.f45361g = bundleA;
        if (set != null) {
            gVar.f45360f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (g()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            gVar.f45362h = accountU;
            if (kVar != null) {
                gVar.f45359e = kVar.asBinder();
            }
        } else if (O()) {
            gVar.f45362h = u();
        }
        gVar.f45363i = X;
        gVar.f45364j = v();
        if (T()) {
            gVar.f45367m = true;
        }
        try {
            synchronized (this.f45309n) {
                try {
                    m mVar = this.f45310o;
                    if (mVar != null) {
                        mVar.z2(new a1(this, this.N.get()), gVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e11) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e11);
            R(3);
        } catch (RemoteException e12) {
            e = e12;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.N.get());
        } catch (SecurityException e13) {
            throw e13;
        } catch (RuntimeException e14) {
            e = e14;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.N.get());
        }
    }

    final /* synthetic */ ArrayList d0() {
        return this.f45313r;
    }

    public boolean e() {
        return true;
    }

    final /* synthetic */ a e0() {
        return this.A;
    }

    final /* synthetic */ b f0() {
        return this.B;
    }

    public boolean g() {
        return false;
    }

    final /* synthetic */ ConnectionResult g0() {
        return this.H;
    }

    public void h(@NonNull e eVar) {
        eVar.a();
    }

    final /* synthetic */ void h0(ConnectionResult connectionResult) {
        this.H = connectionResult;
    }

    public void i(@NonNull InterfaceC0651c interfaceC0651c) {
        q.m(interfaceC0651c, "Connection progress callbacks cannot be null.");
        this.f45311p = interfaceC0651c;
        j0(2, null);
    }

    final /* synthetic */ boolean i0() {
        return this.L;
    }

    public void k() {
        this.N.incrementAndGet();
        ArrayList arrayList = this.f45313r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((z0) arrayList.get(i11)).d();
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f45309n) {
            this.f45310o = null;
        }
        j0(1, null);
    }

    public boolean l() {
        boolean z11;
        synchronized (this.f45308m) {
            z11 = this.f45315y == 4;
        }
        return z11;
    }

    public int m() {
        return com.google.android.gms.common.b.f15098a;
    }

    public final hq.c[] n() {
        e1 e1Var = this.M;
        if (e1Var == null) {
            return null;
        }
        return e1Var.f45341b;
    }

    public String o() {
        return this.f45301f;
    }

    public void q() {
        int iH = this.f45306k.h(this.f45303h, m());
        if (iH == 0) {
            i(new d(this));
        } else {
            j0(1, null);
            S(new d(this), iH, null);
        }
    }

    protected final void r() {
        if (!l()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract T s(@NonNull IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    @NonNull
    public hq.c[] v() {
        return X;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    @NonNull
    public final Context y() {
        return this.f45303h;
    }

    public int z() {
        return this.C;
    }

    protected c(@NonNull Context context, @NonNull Looper looper, @NonNull i iVar, @NonNull com.google.android.gms.common.b bVar, int i11, a aVar, b bVar2, String str) {
        this.f45301f = null;
        this.f45308m = new Object();
        this.f45309n = new Object();
        this.f45313r = new ArrayList();
        this.f45315y = 1;
        this.H = null;
        this.L = false;
        this.M = null;
        this.N = new AtomicInteger(0);
        q.m(context, "Context must not be null");
        this.f45303h = context;
        q.m(looper, "Looper must not be null");
        this.f45304i = looper;
        q.m(iVar, "Supervisor must not be null");
        this.f45305j = iVar;
        q.m(bVar, "API availability must not be null");
        this.f45306k = bVar;
        this.f45307l = new y0(this, looper);
        this.C = i11;
        this.A = aVar;
        this.B = bVar2;
        this.D = str;
    }
}
