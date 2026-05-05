package sm;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import hm.h0;
import hm.r;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f69261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final f f69262b;

    /* JADX INFO: compiled from: NetworkFetcher.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69263a;

        static {
            int[] iArr = new int[c.values().length];
            f69263a = iArr;
            try {
                iArr[c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69263a[c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public h(g gVar, @NonNull f fVar) {
        this.f69261a = gVar;
        this.f69262b = fVar;
    }

    private hm.f a(Context context, @NonNull String str, String str2) {
        g gVar;
        Pair<c, InputStream> pairA;
        h0<hm.f> h0VarJ;
        if (str2 == null || (gVar = this.f69261a) == null || (pairA = gVar.a(str)) == null) {
            return null;
        }
        c cVar = (c) pairA.first;
        InputStream inputStream = (InputStream) pairA.second;
        int i11 = a.f69263a[cVar.ordinal()];
        if (i11 == 1) {
            h0VarJ = r.J(context, new ZipInputStream(inputStream), str2);
        } else if (i11 != 2) {
            h0VarJ = r.t(inputStream, str2);
        } else {
            try {
                h0VarJ = r.t(new GZIPInputStream(inputStream), str2);
            } catch (IOException e11) {
                h0VarJ = new h0<>(e11);
            }
        }
        if (h0VarJ.b() != null) {
            return h0VarJ.b();
        }
        return null;
    }

    @NonNull
    private h0<hm.f> b(Context context, @NonNull String str, String str2) {
        h0<hm.f> h0Var;
        vm.e.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                d dVarA = this.f69262b.a(str);
                if (dVarA.x0()) {
                    h0Var = e(context, str, dVarA.k0(), dVarA.e0(), str2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(h0Var.b() != null);
                    vm.e.a(sb2.toString());
                } else {
                    h0Var = new h0<>(new IllegalArgumentException(dVarA.m1()));
                }
                try {
                    dVarA.close();
                    return h0Var;
                } catch (IOException e11) {
                    vm.e.d("LottieFetchResult close failed ", e11);
                    return h0Var;
                }
            } catch (Exception e12) {
                h0<hm.f> h0Var2 = new h0<>(e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        vm.e.d("LottieFetchResult close failed ", e13);
                    }
                }
                return h0Var2;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            try {
                closeable.close();
                throw th2;
            } catch (IOException e14) {
                vm.e.d("LottieFetchResult close failed ", e14);
                throw th2;
            }
        }
    }

    @NonNull
    private h0<hm.f> d(@NonNull String str, @NonNull InputStream inputStream, String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.f69261a) == null) ? r.t(new GZIPInputStream(inputStream), null) : r.t(new GZIPInputStream(new FileInputStream(gVar.g(str, inputStream, c.GZIP))), str);
    }

    @NonNull
    private h0<hm.f> e(Context context, @NonNull String str, @NonNull InputStream inputStream, String str2, String str3) throws IOException {
        h0<hm.f> h0VarG;
        c cVar;
        g gVar;
        if (str2 == null) {
            str2 = AppHeadersInterceptor.ACCEPT_HEADER_VALUE;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            vm.e.a("Handling zip response.");
            c cVar2 = c.ZIP;
            h0VarG = g(context, str, inputStream, str3);
            cVar = cVar2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            vm.e.a("Handling gzip response.");
            cVar = c.GZIP;
            h0VarG = d(str, inputStream, str3);
        } else {
            vm.e.a("Received json response.");
            cVar = c.JSON;
            h0VarG = f(str, inputStream, str3);
        }
        if (str3 != null && h0VarG.b() != null && (gVar = this.f69261a) != null) {
            gVar.f(str, cVar);
        }
        return h0VarG;
    }

    @NonNull
    private h0<hm.f> f(@NonNull String str, @NonNull InputStream inputStream, String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.f69261a) == null) ? r.t(inputStream, null) : r.t(new FileInputStream(gVar.g(str, inputStream, c.JSON).getAbsolutePath()), str);
    }

    @NonNull
    private h0<hm.f> g(Context context, @NonNull String str, @NonNull InputStream inputStream, String str2) throws IOException {
        g gVar;
        return (str2 == null || (gVar = this.f69261a) == null) ? r.J(context, new ZipInputStream(inputStream), null) : r.J(context, new ZipInputStream(new FileInputStream(gVar.g(str, inputStream, c.ZIP))), str);
    }

    @NonNull
    public h0<hm.f> c(Context context, @NonNull String str, String str2) {
        hm.f fVarA = a(context, str, str2);
        if (fVarA != null) {
            return new h0<>(fVarA);
        }
        vm.e.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }
}
