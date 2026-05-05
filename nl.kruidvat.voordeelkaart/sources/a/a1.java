package a;

import IHb.ESu.JTq;
import OHh.LHT;
import QzW.Niz.PMm;
import a.v0;
import android.os.Handler;
import android.os.Looper;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Lhw f12d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f13e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JTq f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f15b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f16c = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f17c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LHT f18a;

        static {
            a(false);
        }

        a(JSONObject jSONObject) {
            this.f18a = jSONObject;
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f17c = CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004fB^X");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f18a != null) {
                a1.this.f14a.b(this.f18a);
            } else {
                a1.this.f14a.c(f17c);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f20c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static PMm f21d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static String f22e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static String f23f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static String f24g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static String f25h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ URL f26a;

        static {
            a(false);
        }

        b(URL url) {
            this.f26a = url;
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f20c = CircleProgressBar.h("\\}|j]]EDL\u001b");
            f21d = CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004rL}\u0019hV\\\\QH\u001e\u0011x{be\u0014A\u007fZxhSZi+and[\u001e!");
            f22e = CircleProgressBar.h("^@K");
            f23f = CircleProgressBar.h("Z\\YAH][DPJsztRK@OmYDE");
            f24g = CircleProgressBar.h("SVPAhQONRUIph\u001e");
            f25h = CircleProgressBar.h("Lvz}\u0000hKNLU");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00b0 A[PHI: r2
          0x00b0: PHI (r2v6 java.net.HttpURLConnection) = (r2v5 java.net.HttpURLConnection), (r2v7 java.net.HttpURLConnection) binds: [B:29:0x00ae, B:33:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: a.a1.b.run():void");
        }
    }

    static {
        a(false);
    }

    a1(v0.b bVar) {
        this.f14a = bVar;
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f12d = CircleProgressBar.h("Z\\YAH][DPJsztRK@OmYDE");
        f13e = CircleProgressBar.h("\\}|j]]EDL\u001b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(JSONObject jSONObject) {
        this.f16c.post(new a(jSONObject));
    }

    public void e(URL url) {
        try {
            this.f15b.execute(new b(url));
        } catch (Exception e11) {
            x.c(f12d, f13e + e11, new Throwable[0]);
            d(null);
        }
    }
}
