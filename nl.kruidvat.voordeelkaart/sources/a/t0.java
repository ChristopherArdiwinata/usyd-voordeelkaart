package a;

import android.app.Application;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t0 extends c0 {
    public static int I = 6639;
    public static int J = 4966;
    private static final String K = "t0";
    private static final t0 L = new t0();
    private String C;
    private String D;
    private b E;
    private long F;
    private String G;

    /* JADX INFO: Incorrect field signature: Lint; */
    private String H;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            t0 t0Var = t0.this;
            t0Var.y(t0Var.k());
        }
    }

    interface b {
        void a();

        void b();

        void c(float f11);

        void d();

        void e(String str);
    }

    private t0() {
        int i11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (I > 6638) {
            this.F = jCurrentTimeMillis;
            this.H = "";
        } else {
            do {
                i11 = I + 13;
                if (i11 == 79) {
                    while (true) {
                        I = ((I % 109) >> 85) * 88;
                    }
                }
            } while (i11 != 121);
            while (true) {
                I = (I ^ 3771) * 434;
            }
        }
    }

    public static t0 B() {
        return L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0289, code lost:
    
        if (r0 == 286) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x028d, code lost:
    
        if (r0 == 476) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0290, code lost:
    
        a.t0.I = ((r13 >> 10) % 36) * com.adyen.threeds2.R.styleable.AppCompatTheme_windowNoTitle;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0298, code lost:
    
        r0 = ((a.t0.I + r13) + r13) + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x029e, code lost:
    
        a.t0.I = (a.t0.I % 71) + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02a5, code lost:
    
        r0 = (a.t0.I ^ 4355) * 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ab, code lost:
    
        a.t0.I = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02ab, code lost:
    
        r0 = (a.t0.I ^ 4355) * 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ee, code lost:
    
        if (a.t0.I <= 6638) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0212, code lost:
    
        if (a.t0.J <= 4965) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0214, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0235, code lost:
    
        if ((a.t0.J ^ 4966) != 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0255, code lost:
    
        if (a.t0.J <= 4965) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0279, code lost:
    
        if ((a.t0.I ^ 6639) != 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x027b, code lost:
    
        r13 = a.t0.I;
        r0 = r13 + 143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0281, code lost:
    
        if (r0 == 43) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0285, code lost:
    
        if (r0 == 241) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean y(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.t0.y(java.lang.String):boolean");
    }

    void A(b bVar, String str) {
        this.E = bVar;
        if (m() == 1 || m() == 3) {
            return;
        }
        this.G = str;
        j(100L, 1);
    }

    public synchronized String C() {
        if (this.C != null && System.currentTimeMillis() <= this.F) {
            return this.C;
        }
        return "";
    }

    void D() {
        int i11;
        if (m() == 1) {
            i11 = 2;
        } else if (m() != 3) {
            return;
        } else {
            i11 = 0;
        }
        x(i11);
    }

    @Override // a.c0
    String f() {
        StringBuilder sb2 = new StringBuilder(h() + CircleProgressBar.h("6Z}b\u0002NI_}QAmgIQ\u001c^@HR\u0013NXP\u001fRSN"));
        try {
            String str = this.G;
            if (str != null && !str.equals("")) {
                sb2.append(CircleProgressBar.h("?fpaYLT_\u001f"));
                sb2.append(URLEncoder.encode(this.G, CircleProgressBar.h("LQY\"\u0015")));
            }
            String str2 = this.H;
            if (str2 != null && !str2.equals("")) {
                sb2.append(CircleProgressBar.h("?u~vAFMO\u001f"));
                sb2.append(URLEncoder.encode(this.H, CircleProgressBar.h("LQY\"\u0015")));
            }
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        this.H = "";
        return sb2.toString();
    }

    @Override // a.c0
    public void q(Application application, String str, JSONObject jSONObject) {
        g(application, str);
    }

    @Override // a.c0
    protected void s(String str) {
        x.c(K, CircleProgressBar.h("\\wm`_\u0013\f") + str, new Throwable[0]);
        this.E.a();
        this.E.e(str);
    }

    @Override // a.c0
    protected void t() {
        super.t();
        this.E.a();
        this.E.b();
        x(0);
    }

    @Override // a.c0
    protected void u() {
        new Thread(new a()).start();
    }

    @Override // a.c0
    protected void v(int i11) {
        this.E.c(i11 / 10.0f);
    }
}
