package k7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import b1.i0;
import com.adjust.sdk.Constants;
import e7.l;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f43351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f43352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f43353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f43354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f43355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f43356f;

        @Deprecated
        public b(Uri uri, int i11, int i12, boolean z11, int i13) {
            this(uri, i11, i12, z11, null, i13);
        }

        static b a(Uri uri, int i11, int i12, boolean z11, int i13) {
            return new b(uri, i11, i12, z11, i13);
        }

        public int b() {
            return this.f43356f;
        }

        public String c() {
            if (i()) {
                return this.f43351a.getAuthority();
            }
            return null;
        }

        public int d() {
            return this.f43352b;
        }

        public Uri e() {
            return this.f43351a;
        }

        public String f() {
            return this.f43355e;
        }

        public int g() {
            return this.f43353c;
        }

        public boolean h() {
            return this.f43354d;
        }

        public boolean i() {
            return Objects.equals(this.f43351a.getScheme(), "systemfont");
        }

        public b(Uri uri, int i11, int i12, boolean z11, String str, int i13) {
            this.f43351a = (Uri) n7.g.g(uri);
            this.f43352b = i11;
            this.f43353c = i12;
            this.f43354d = z11;
            this.f43355e = str;
            this.f43356f = i13;
        }

        public b(String str, String str2) {
            this.f43351a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f43352b = 0;
            this.f43353c = Constants.MINIMAL_ERROR_STATUS_CODE;
            this.f43354d = false;
            this.f43355e = str2;
            this.f43356f = 0;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class c {
        public void a(int i11) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return l.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) throws PackageManager.NameNotFoundException {
        return d.e(context, i0.a(new Object[]{eVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List<e> list, int i11, boolean z11, int i12, Handler handler, c cVar) {
        k7.a aVar = new k7.a(cVar, h.b(handler));
        if (!z11) {
            return f.d(context, list, i11, null, aVar);
        }
        if (list.size() <= 1) {
            return f.e(context, list.get(0), aVar, i11, i12);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f43349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b[]> f43350b;

        @Deprecated
        public a(int i11, b[] bVarArr) {
            this.f43349a = i11;
            this.f43350b = Collections.singletonList(bVarArr);
        }

        static a a(int i11, List<b[]> list) {
            return new a(i11, list);
        }

        static a b(int i11, b[] bVarArr) {
            return new a(i11, bVarArr);
        }

        public b[] c() {
            return this.f43350b.get(0);
        }

        public List<b[]> d() {
            return this.f43350b;
        }

        public int e() {
            return this.f43349a;
        }

        boolean f() {
            return this.f43350b.size() > 1;
        }

        a(int i11, List<b[]> list) {
            this.f43349a = i11;
            this.f43350b = list;
        }
    }
}
