package hm;

import android.content.Context;
import android.content.res.Resources;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, j0<f>> f35502a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<k0> f35503b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f35504c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f35505d = {31, -117, 8};

    public static j0<f> A(final String str, final String str2) {
        return l(str2, new Callable() { // from class: hm.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.B(str, str2);
            }
        }, null);
    }

    public static h0<f> B(String str, String str2) {
        return y(jf0.z.j(new ByteArrayInputStream(str.getBytes())), str2);
    }

    public static j0<f> C(Context context, int i11) {
        return D(context, i11, R(context, i11));
    }

    public static j0<f> D(Context context, final int i11, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return l(str, new Callable() { // from class: hm.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.d(weakReference, applicationContext, i11, str);
            }
        }, null);
    }

    public static h0<f> E(Context context, int i11, String str) {
        f fVarA = str == null ? null : om.g.b().a(str);
        if (fVarA != null) {
            return new h0<>(fVarA);
        }
        try {
            jf0.g gVarC = jf0.z.c(jf0.z.j(context.getResources().openRawResource(i11)));
            if (O(gVarC).booleanValue()) {
                return J(context, new ZipInputStream(gVarC.Q1()), str);
            }
            if (!M(gVarC).booleanValue()) {
                return v(um.c.a0(gVarC), str);
            }
            try {
                return t(new GZIPInputStream(gVarC.Q1()), str);
            } catch (IOException e11) {
                return new h0<>((Throwable) e11);
            }
        } catch (Resources.NotFoundException e12) {
            return new h0<>((Throwable) e12);
        }
    }

    public static j0<f> F(Context context, String str) {
        return G(context, str, "url_" + str);
    }

    public static j0<f> G(final Context context, final String str, final String str2) {
        return l(str2, new Callable() { // from class: hm.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.c(context, str, str2);
            }
        }, null);
    }

    public static j0<f> H(final Context context, final ZipInputStream zipInputStream, final String str) {
        return l(str, new Callable() { // from class: hm.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.J(context, zipInputStream, str);
            }
        }, new Runnable() { // from class: hm.o
            @Override // java.lang.Runnable
            public final void run() {
                vm.m.c(zipInputStream);
            }
        });
    }

    public static j0<f> I(ZipInputStream zipInputStream, String str) {
        return H(null, zipInputStream, str);
    }

    public static h0<f> J(Context context, ZipInputStream zipInputStream, String str) {
        return K(context, zipInputStream, str, true);
    }

    public static h0<f> K(Context context, ZipInputStream zipInputStream, String str, boolean z11) {
        try {
            return L(context, zipInputStream, str);
        } finally {
            if (z11) {
                vm.m.c(zipInputStream);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x014b A[Catch: IOException -> 0x02b0, TryCatch #4 {IOException -> 0x02b0, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:131:0x000f, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static hm.h0<hm.f> L(android.content.Context r13, java.util.zip.ZipInputStream r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hm.r.L(android.content.Context, java.util.zip.ZipInputStream, java.lang.String):hm.h0");
    }

    private static Boolean M(jf0.g gVar) {
        return P(gVar, f35505d);
    }

    private static boolean N(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean O(jf0.g gVar) {
        return P(gVar, f35504c);
    }

    private static Boolean P(jf0.g gVar, byte[] bArr) {
        try {
            jf0.g gVarPeek = gVar.peek();
            for (byte b11 : bArr) {
                if (gVarPeek.readByte() != b11) {
                    return Boolean.FALSE;
                }
            }
            gVarPeek.close();
            return Boolean.TRUE;
        } catch (Exception e11) {
            vm.e.b("Failed to check zip file header", e11);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    private static void Q(boolean z11) {
        ArrayList arrayList = new ArrayList(f35503b);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((k0) arrayList.get(i11)).a(z11);
        }
    }

    private static String R(Context context, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(N(context) ? "_night_" : "_day_");
        sb2.append(i11);
        return sb2.toString();
    }

    public static /* synthetic */ void b(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        Map<String, j0<f>> map = f35502a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            Q(true);
        }
    }

    public static /* synthetic */ h0 c(Context context, String str, String str2) {
        h0<f> h0VarC = e.j(context).c(context, str, str2);
        if (str2 != null && h0VarC.b() != null) {
            om.g.b().c(str2, h0VarC.b());
        }
        return h0VarC;
    }

    public static /* synthetic */ h0 d(WeakReference weakReference, Context context, int i11, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return E(context, i11, str);
    }

    public static /* synthetic */ void k(String str, AtomicBoolean atomicBoolean, f fVar) {
        Map<String, j0<f>> map = f35502a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            Q(true);
        }
    }

    private static j0<f> l(final String str, Callable<h0<f>> callable, Runnable runnable) {
        f fVarA = str == null ? null : om.g.b().a(str);
        j0<f> j0Var = fVarA != null ? new j0<>(fVarA) : null;
        if (str != null) {
            Map<String, j0<f>> map = f35502a;
            if (map.containsKey(str)) {
                j0Var = map.get(str);
            }
        }
        if (j0Var != null) {
            if (runnable != null) {
                runnable.run();
            }
            return j0Var;
        }
        j0<f> j0Var2 = new j0<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            j0Var2.d(new e0() { // from class: hm.q
                @Override // hm.e0
                public final void onResult(Object obj) {
                    r.k(str, atomicBoolean, (f) obj);
                }
            });
            j0Var2.c(new e0() { // from class: hm.h
                @Override // hm.e0
                public final void onResult(Object obj) {
                    r.b(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, j0<f>> map2 = f35502a;
                map2.put(str, j0Var2);
                if (map2.size() == 1) {
                    Q(false);
                }
            }
        }
        return j0Var2;
    }

    private static d0 m(f fVar, String str) {
        for (d0 d0Var : fVar.j().values()) {
            if (d0Var.c().equals(str)) {
                return d0Var;
            }
        }
        return null;
    }

    public static j0<f> n(Context context, String str) {
        return o(context, str, "asset_" + str);
    }

    public static j0<f> o(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return l(str2, new Callable() { // from class: hm.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.p(applicationContext, str, str2);
            }
        }, null);
    }

    public static h0<f> p(Context context, String str, String str2) {
        f fVarA = str2 == null ? null : om.g.b().a(str2);
        if (fVarA != null) {
            return new h0<>(fVarA);
        }
        try {
            return r(context, context.getAssets().open(str), str2);
        } catch (IOException e11) {
            return new h0<>((Throwable) e11);
        }
    }

    public static j0<f> q(Context context, final InputStream inputStream, final String str) {
        final Context applicationContext = context == null ? null : context.getApplicationContext();
        return l(str, new Callable() { // from class: hm.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.r(applicationContext, inputStream, str);
            }
        }, null);
    }

    public static h0<f> r(Context context, InputStream inputStream, String str) {
        f fVarA = str == null ? null : om.g.b().a(str);
        if (fVarA != null) {
            return new h0<>(fVarA);
        }
        try {
            jf0.g gVarC = jf0.z.c(jf0.z.j(inputStream));
            return O(gVarC).booleanValue() ? J(context, new ZipInputStream(gVarC.Q1()), str) : M(gVarC).booleanValue() ? t(new GZIPInputStream(gVarC.Q1()), str) : v(um.c.a0(gVarC), str);
        } catch (IOException e11) {
            return new h0<>((Throwable) e11);
        }
    }

    public static j0<f> s(final InputStream inputStream, final String str) {
        return l(str, new Callable() { // from class: hm.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.t(inputStream, str);
            }
        }, new Runnable() { // from class: hm.k
            @Override // java.lang.Runnable
            public final void run() {
                vm.m.c(inputStream);
            }
        });
    }

    public static h0<f> t(InputStream inputStream, String str) {
        return u(inputStream, str, true);
    }

    public static h0<f> u(InputStream inputStream, String str, boolean z11) {
        return z(jf0.z.j(inputStream), str, z11);
    }

    public static h0<f> v(um.c cVar, String str) {
        return w(cVar, str, true);
    }

    public static h0<f> w(um.c cVar, String str, boolean z11) {
        return x(cVar, str, z11);
    }

    private static h0<f> x(um.c cVar, String str, boolean z11) {
        f fVarA;
        try {
            if (str == null) {
                fVarA = null;
            } else {
                try {
                    fVarA = om.g.b().a(str);
                } catch (Exception e11) {
                    h0<f> h0Var = new h0<>(e11);
                    if (z11) {
                        vm.m.c(cVar);
                    }
                    return h0Var;
                }
            }
            if (fVarA != null) {
                h0<f> h0Var2 = new h0<>(fVarA);
                if (z11) {
                    vm.m.c(cVar);
                }
                return h0Var2;
            }
            f fVarA2 = tm.w.a(cVar);
            if (str != null) {
                om.g.b().c(str, fVarA2);
            }
            h0<f> h0Var3 = new h0<>(fVarA2);
            if (z11) {
                vm.m.c(cVar);
            }
            return h0Var3;
        } catch (Throwable th2) {
            if (z11) {
                vm.m.c(cVar);
            }
            throw th2;
        }
    }

    public static h0<f> y(jf0.n0 n0Var, String str) {
        return z(n0Var, str, true);
    }

    public static h0<f> z(jf0.n0 n0Var, String str, boolean z11) {
        return x(um.c.a0(jf0.z.c(n0Var)), str, z11);
    }
}
