package a;

import NXm.Mus;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f223e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f224a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Mus f226c;

    private class a implements Observer {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static String f227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f228c;

        static {
            a(false);
        }

        private a() {
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f227b = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bt^SZE\u0015W[{Gob\u001dLznlu");
            f228c = CircleProgressBar.h("Z\\YIBJYXaIAqaAoBDX_R\\");
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            if (obj != null) {
                try {
                    if (obj instanceof i0) {
                        i0 i0Var = (i0) obj;
                        if (!l.this.f224a.containsKey(Integer.valueOf(i0Var.b())) && l.this.f224a.size() >= 15) {
                            return;
                        }
                        l.this.f224a.put(Integer.valueOf(i0Var.b()), new i0(i0Var.b(), i0Var.e(), i0Var.d(), i0Var.c(), i0Var.a()));
                    }
                } catch (Exception e11) {
                    x.h(f228c, f227b, e11);
                    e0.c(e11);
                }
            }
        }
    }

    static {
        a(false);
    }

    public l() {
        a aVar = new a();
        this.f225b = aVar;
        y yVar = new y();
        this.f226c = yVar;
        yVar.addObserver(aVar);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f222d = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&CGWhX[\\IOSN\\UuYS[@");
        f223e = CircleProgressBar.h("Z\\YIBJYXaIAqaAoBDX_R\\");
    }

    public String c() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (i0 i0Var : this.f224a.values()) {
                sb2.append(i0Var.b());
                sb2.append(",");
                sb2.append(i0Var.e());
                sb2.append(",");
                sb2.append(i0Var.d());
                sb2.append(",");
                sb2.append(i0Var.c());
                sb2.append(",");
                sb2.append(i0Var.a());
                sb2.append(";");
            }
            return sb2.toString();
        } catch (Exception e11) {
            x.c(f223e, f222d, e11);
            e0.c(e11);
            return "";
        }
    }

    public y d() {
        return this.f226c;
    }

    public void e() {
        this.f224a.clear();
    }
}
