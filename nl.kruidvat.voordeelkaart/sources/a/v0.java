package a;

import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v0 f415a = new v0();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f416a;

        /* JADX INFO: Incorrect field signature: Llong; */
        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f417b;

        a(String str, b bVar) {
            this.f416a = str;
            this.f417b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f416a;
            if (str != null) {
                this.f417b.c(str);
            } else {
                this.f417b.a();
            }
        }
    }

    public interface b {
        void a();

        void b(JSONObject jSONObject);

        void c(String str);
    }

    private String a(Application application, String str, int i11) {
        b1 b1Var = new b1(application, null);
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendPath(CircleProgressBar.h("Fgr"));
        builderBuildUpon.appendPath(CircleProgressBar.h("~`kP]H^JOR"));
        builderBuildUpon.encodedQuery(CircleProgressBar.h("m|oj\u0010") + e(i11));
        builderBuildUpon.appendQueryParameter(CircleProgressBar.h("jq~}Y]EFG"), b1Var.startTime());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.h("j|l{HDzNPRIph"), b1Var.systemVersion());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.h("tj{jA"), b1Var.model());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.h("}`ifNLdJPEW~tAvZZ\\"), b1Var.hardWareType());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.h("xuoFILB_KGIzt"), b1Var.appIdentifier());
        builderBuildUpon.appendQueryParameter(CircleProgressBar.h("}`ifNLeO"), b1Var.androidId());
        return builderBuildUpon.toString();
    }

    public static v0 b() {
        return f415a;
    }

    private void d(String str, b bVar) {
        new Handler(Looper.getMainLooper()).post(new a(str, bVar));
    }

    private String e(int i11) {
        String str;
        if (i11 == 0) {
            return CircleProgressBar.h("jat\"]F[");
        }
        if (i11 == 1) {
            str = "jat\"NJM";
        } else if (i11 == 2) {
            str = "jat\"IJE";
        } else if (i11 == 3) {
            str = "jat\"]F[\u0007QEK2bGK";
        } else {
            if (i11 != 4) {
                return CircleProgressBar.h("jat\"]F[");
            }
            str = "jat\"NJM\u0007QEK2bGK";
        }
        return CircleProgressBar.h(str);
    }

    public void c(Application application, String str, int i11, b bVar) {
        try {
            if (!w.b().booleanValue()) {
                d(null, bVar);
            } else {
                new a1(bVar).e(new URL(a(application, str, i11)));
            }
        } catch (Exception unused) {
            d(CircleProgressBar.h("PkinA@H\u000bpDQjcWV"), bVar);
        }
    }
}
