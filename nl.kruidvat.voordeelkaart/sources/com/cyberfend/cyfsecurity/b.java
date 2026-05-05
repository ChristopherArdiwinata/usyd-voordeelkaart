package com.cyberfend.cyfsecurity;

import Onw.Kxg;
import a.a0;
import a.b0;
import a.c0;
import a.d0;
import a.d1;
import a.e0;
import a.h0;
import a.j;
import a.j0;
import a.l;
import a.m;
import a.m0;
import a.p;
import a.q;
import a.r0;
import a.s0;
import a.t;
import a.t0;
import a.u;
import a.w0;
import a.x;
import a.z;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class b implements a.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14734q = 7263;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ArrayList f14735r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f14736s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f14737t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f14738u = false;

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f14739v = false;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f14752m;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m0 f14740a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f14741b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f14742c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f14743d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s0 f14744e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.g f14745f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p f14746g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private w0 f14747h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q f14748i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Kxg f14749j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f14750k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f14751l = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f14753n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Date f14754o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14755p = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SensorDataBuilder.a().encryptKeyN();
        }
    }

    /* JADX INFO: renamed from: com.cyberfend.cyfsecurity.b$b, reason: collision with other inner class name */
    class RunnableC0240b implements Runnable {
        RunnableC0240b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SensorDataBuilder.a().decryptN();
        }
    }

    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.this.t();
            b.this.f14749j.compareAndSet(true, false);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.cyberfend.cyfsecurity.c.o()) {
                b.this.H();
                b.this.I();
                b.this.c();
                b.this.F();
                b.this.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int i11 = this.f14753n + 1;
        this.f14753n = i11;
        if (i11 % 5 != 0) {
            return;
        }
        q();
    }

    private static long d(int i11, int i12, int i13) {
        return j0.c((((long) i12) & 4294967295L) | (((long) i11) << 32), i13);
    }

    private void e() {
        this.f14750k.post(new d());
    }

    private synchronized void f(Application application, String str, String str2) {
        if (application != null) {
            try {
                if (this.f14747h != null) {
                    this.f14754o = new Date();
                    this.f14747h.h(application, str, str2);
                }
            } catch (Exception e11) {
                e0.c(e11);
            }
        }
    }

    static synchronized boolean k(Window window) {
        int iHashCode = window.hashCode();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = f14735r;
            if (i11 >= arrayList.size()) {
                arrayList.add(Integer.valueOf(iHashCode));
                return false;
            }
            if (iHashCode == ((Integer) arrayList.get(i11)).intValue()) {
                return true;
            }
            i11++;
        }
    }

    private void o() {
        try {
            this.f14743d.k();
            this.f14742c.k();
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    private void z() {
        try {
            s0 s0Var = this.f14744e;
            if (s0Var != null) {
                s0Var.h();
            }
            m0 m0Var = this.f14740a;
            if (m0Var != null) {
                m0Var.p();
            }
            l lVar = this.f14741b;
            if (lVar != null) {
                lVar.e();
            }
            h0.a();
            z.a();
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    public void A(String str) {
        this.f14751l = str;
    }

    public synchronized void B(int i11) {
        this.f14752m = i11;
    }

    public void C(Activity activity) {
        try {
            if (this.f14740a != null) {
                if (this.f14741b == null) {
                    this.f14741b = new l();
                }
                activity.getWindow().getDecorView().getRootView().getViewTreeObserver().addOnGlobalFocusChangeListener(this.f14741b.d());
                this.f14740a.q(this.f14741b.d());
            }
        } catch (Exception e11) {
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&GPFKMQYI\u001dZTQDC\u000fZ\\GG\u007fGmu"), e11);
            e0.c(e11);
            r0.l().g(Boolean.FALSE);
        }
    }

    public void D(ViewGroup viewGroup, Context context) {
        try {
            ArrayList<View> arrayListA = a.c.a(viewGroup);
            for (int i11 = 0; i11 < arrayListA.size(); i11++) {
                View view = arrayListA.get(i11);
                if (view instanceof EditText) {
                    if (!this.f14755p) {
                        this.f14740a = new m0(context);
                        this.f14755p = true;
                    }
                    this.f14740a.o((EditText) view);
                }
            }
        } catch (Exception e11) {
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&GPFKMQYI\u001dH^JE\u0010C_F@VtLz"), e11);
            e0.c(e11);
            r0.l().g(Boolean.FALSE);
        }
    }

    public void E(Window window) {
        try {
            if (this.f14744e == null) {
                this.f14744e = new s0();
            }
            this.f14744e.g(window);
        } catch (Exception e11) {
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&GPFKMQYI\u001dHTGRX\u000f[TZR}Lz"), e11);
            e0.c(e11);
            r0.l().g(Boolean.FALSE);
        }
    }

    public synchronized void F() {
        try {
            this.f14742c.l();
            r0.l().e(Boolean.TRUE);
        } catch (Exception e11) {
            a(e11.getMessage(), h.MOTION_SENSOR_FAILURE);
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&WVBXMQYI\u001dQTFX_A\u0016XU]{Nmu"), e11);
            e0.c(e11);
            r0.l().e(Boolean.FALSE);
        }
    }

    public synchronized void G() {
        try {
            this.f14743d.l();
            r0.l().f(Boolean.TRUE);
        } catch (Exception e11) {
            a(e11.getMessage(), h.ORIENTATION_SENSOR_FAILURE);
            r0.l().f(Boolean.FALSE);
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&WVBXMQYI\u001dSI[T^[WA]\\t\tefSHknp"), e11);
            e0.c(e11);
        }
    }

    public synchronized void H() {
        try {
            this.f14742c.m();
        } catch (Exception e11) {
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&WVLZIQYI\u001dQTFX_A\u0016XU]{Nmu"), e11);
            e0.c(e11);
        }
    }

    public synchronized void I() {
        try {
            this.f14743d.m();
        } catch (Exception e11) {
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("\\}|j]]EDL\u0001Iq&WVLZIQYI\u001dSI[T^[WA]\\t\tefSHknp"), e11);
            e0.c(e11);
        }
    }

    @Override // a.b
    public void a(String str, h hVar) {
        int i11 = com.cyberfend.cyfsecurity.c.f14766g;
    }

    @Override // a.b
    public void b() {
        int i11 = com.cyberfend.cyfsecurity.c.f14766g;
    }

    String i() {
        String strP;
        String str;
        boolean zS;
        boolean zR;
        String str2;
        Pair<String, Long> pair;
        long jN;
        String str3;
        long jF;
        String str4;
        String strL;
        int i11;
        String str5;
        x.f(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("[pvcI@BL\u0002REquKP\u0003NXLV\u0014\u001d") + Thread.currentThread(), new Throwable[0]);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (h0.f184b.equals(CircleProgressBar.h("}`ynXEXtRDRyiVOBDZ]"))) {
            h0.f184b = j.b();
        }
        if (this.f14750k == null) {
            this.f14750k = new Handler(Looper.getMainLooper());
        }
        String strH = CircleProgressBar.h("44");
        String strH2 = CircleProgressBar.h("44");
        String strH3 = CircleProgressBar.h("44");
        String strH4 = CircleProgressBar.h("44");
        int i12 = com.cyberfend.cyfsecurity.c.f14766g;
        if (this.f14742c.h() < 16 && this.f14743d.h() < 16 && d0.f().k()) {
            String strE = d0.f().e();
            if (this.f14749j.compareAndSet(false, true)) {
                new Timer().schedule(new c(), 5000L);
            }
            String str6 = strE + "$" + c0.i().l() + "$" + t0.B().C() + "$" + d0.f().i();
            e();
            return str6;
        }
        q qVar = this.f14748i;
        if (qVar != null) {
            strH = qVar.q();
            strH2 = this.f14748i.o();
            strP = this.f14748i.p();
        } else {
            strP = "";
        }
        p pVar = this.f14746g;
        if (pVar != null) {
            try {
                strH3 = pVar.G() != null ? this.f14746g.G() : "";
            } catch (Exception unused) {
            }
            try {
                p pVar2 = this.f14746g;
                str = "}h@zC[";
                try {
                    Boolean bool = Boolean.TRUE;
                    strH4 = pVar2.F(bool) != null ? this.f14746g.F(bool) : "";
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                str = "}h@zC[";
            }
        } else {
            str = "}h@zC[";
        }
        String str7 = strH + "," + u.d(strH) + "," + String.valueOf(new Random().nextInt()) + "," + String.valueOf(z.f449a / 2);
        d1<Pair<String, String>, Long, Long> d1VarG = this.f14743d.g();
        d1<Pair<String, String>, Long, Long> d1VarG2 = this.f14742c.g();
        String strF = this.f14743d.f();
        String strF2 = this.f14742c.f();
        Pair<String, Long> pair2 = new Pair<>("", 0L);
        s0 s0Var = this.f14744e;
        Pair<String, Long> pairE = s0Var != null ? s0Var.e() : pair2;
        Pair<String, Long> pair3 = new Pair<>("", 0L);
        m0 m0Var = this.f14740a;
        if (m0Var != null) {
            pair3 = m0Var.m();
        }
        String str8 = (String) pair3.first;
        String str9 = (String) pairE.first;
        String strH5 = CircleProgressBar.h("44");
        String str10 = strH4;
        l lVar = this.f14741b;
        if (lVar != null) {
            strH5 = lVar.c();
        }
        String str11 = strH5;
        String str12 = strH3;
        a.g gVar = this.f14745f;
        String strB = gVar != null ? gVar.b() : "";
        String strH6 = CircleProgressBar.h("}j@jC");
        String str13 = strH2;
        try {
            if (this.f14743d.j()) {
                strH6 = CircleProgressBar.h("}j@zC[");
            } else if (!this.f14743d.i()) {
                strH6 = CircleProgressBar.h("}j@kDZ");
            }
        } catch (Exception unused4) {
            strH6 = CircleProgressBar.h("}j@zC[");
        }
        String str14 = strH6;
        String strH7 = CircleProgressBar.h("}h@jC");
        try {
            if (this.f14742c.j()) {
                strH7 = CircleProgressBar.h(str);
            } else if (!this.f14742c.i()) {
                strH7 = CircleProgressBar.h("}h@kDZ");
            }
        } catch (Exception unused5) {
            strH7 = CircleProgressBar.h(str);
        }
        String str15 = strH7;
        String strH8 = CircleProgressBar.h("mZza");
        String strH9 = CircleProgressBar.h("\u007fZza");
        String strH10 = CircleProgressBar.h("iZza");
        String str16 = strP;
        q qVar2 = this.f14748i;
        if (qVar2 != null) {
            zR = qVar2.r();
            zS = this.f14748i.s();
        } else {
            zS = false;
            zR = false;
        }
        String str17 = str14 + "," + str15 + "," + strH8;
        if (zR) {
            str17 = str17 + "," + strH9;
        }
        if (zS) {
            str17 = str17 + "," + strH10;
        }
        long jUptimeMillis2 = (SystemClock.uptimeMillis() - jUptimeMillis) * 1000;
        int i13 = Looper.myLooper() != Looper.getMainLooper() ? 1 : 0;
        boolean zD = a0.d();
        String str18 = strB;
        long jLongValue = ((Long) pair3.second).longValue() + ((Long) pairE.second).longValue() + d1VarG.f130b.longValue() + d1VarG2.f130b.longValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - z.f449a;
        m0 m0Var2 = this.f14740a;
        if (m0Var2 != null) {
            str2 = str17;
            pair = pairE;
            jN = m0Var2.n();
        } else {
            str2 = str17;
            pair = pairE;
            jN = 0;
        }
        s0 s0Var2 = this.f14744e;
        if (s0Var2 != null) {
            str3 = str7;
            jF = s0Var2.f();
        } else {
            str3 = str7;
            jF = 0;
        }
        String str19 = str2;
        String str20 = pair3.second + "," + pair.second + "," + d1VarG.f130b + "," + d1VarG2.f130b + "," + jLongValue + "," + jCurrentTimeMillis + "," + jN + "," + jF + "," + d1VarG.f131c + "," + d1VarG2.f131c + "," + (z.f454f * 1000) + "," + jUptimeMillis2 + "," + z.f455g + "," + d((int) jLongValue, (int) (jN + jF + d1VarG.f131c.longValue() + d1VarG2.f131c.longValue()), (int) jCurrentTimeMillis) + "," + z.f449a + "," + s();
        String str21 = str20 + CircleProgressBar.h("55");
        String str22 = str20 + CircleProgressBar.h("54");
        String str23 = i13 + "," + (zD ? 1 : 0);
        Pair<String, String> pair4 = d1VarG.f129a;
        String str24 = (String) pair4.first;
        String str25 = (String) pair4.second;
        Pair<String, String> pair5 = d1VarG2.f129a;
        String str26 = (String) pair5.first;
        String str27 = (String) pair5.second;
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair<>("", CircleProgressBar.h("-+/!\u0019")));
        w0 w0Var = this.f14747h;
        if (w0Var == null || w0Var.i() == null) {
            str4 = "-+/!\u0019";
        } else {
            str4 = "-+/!\u0019";
            arrayList.add(new Pair<>(CircleProgressBar.h("4</"), this.f14747h.i()));
        }
        if (r() == null || r().l() == null) {
            strL = "";
        } else {
            strL = r().l();
            if (!u.b(strL).equals(d0.f().g())) {
                B(12);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str28 = strL;
        linkedHashMap.put(CircleProgressBar.h("42/"), new Pair(CircleProgressBar.h("42/"), ""));
        linkedHashMap.put(CircleProgressBar.h("4=/"), new Pair(CircleProgressBar.h("4=/"), ""));
        linkedHashMap.put(CircleProgressBar.h("44->"), new Pair(CircleProgressBar.h("44->"), ""));
        linkedHashMap.put(CircleProgressBar.h("44/?"), new Pair(CircleProgressBar.h("44/?"), str3));
        linkedHashMap.put(CircleProgressBar.h("44/>"), new Pair(CircleProgressBar.h("44/>"), str19));
        linkedHashMap.put(CircleProgressBar.h("44/="), new Pair(CircleProgressBar.h("44/="), str11));
        linkedHashMap.put(CircleProgressBar.h("44/<"), new Pair(CircleProgressBar.h("44/<"), str18));
        linkedHashMap.put(CircleProgressBar.h("44/;"), new Pair(CircleProgressBar.h("44/;"), str16));
        linkedHashMap.put(CircleProgressBar.h("44/7"), new Pair(CircleProgressBar.h("44/7"), str8));
        linkedHashMap.put(CircleProgressBar.h("44.="), new Pair(CircleProgressBar.h("44.="), h0.f184b));
        linkedHashMap.put(CircleProgressBar.h("44.:"), new Pair(CircleProgressBar.h("44.:"), str21));
        linkedHashMap.put(CircleProgressBar.h("44.8"), new Pair(CircleProgressBar.h("44.8"), str9));
        linkedHashMap.put(CircleProgressBar.h("44-?"), new Pair(CircleProgressBar.h("44-?"), h0.f183a));
        linkedHashMap.put(CircleProgressBar.h("44+;"), new Pair(CircleProgressBar.h("44+;"), str25));
        linkedHashMap.put(CircleProgressBar.h("44)?"), new Pair(CircleProgressBar.h("44)?"), strF));
        linkedHashMap.put(CircleProgressBar.h("44+="), new Pair(CircleProgressBar.h("44+="), str24));
        linkedHashMap.put(CircleProgressBar.h("44+:"), new Pair(CircleProgressBar.h("44+:"), str27));
        linkedHashMap.put(CircleProgressBar.h("44)>"), new Pair(CircleProgressBar.h("44)>"), strF2));
        linkedHashMap.put(CircleProgressBar.h("44+<"), new Pair(CircleProgressBar.h("44+<"), str26));
        linkedHashMap.put(CircleProgressBar.h("44*?"), new Pair(CircleProgressBar.h("44*?"), str23));
        linkedHashMap.put(CircleProgressBar.h("44)<"), new Pair(CircleProgressBar.h("44)<"), str13));
        linkedHashMap.put(CircleProgressBar.h("44):"), new Pair(CircleProgressBar.h("44):"), str12));
        linkedHashMap.put(CircleProgressBar.h("44)9"), new Pair(CircleProgressBar.h("44)9"), str10));
        String strH11 = CircleProgressBar.h("44(>");
        String strH12 = CircleProgressBar.h("44(>");
        String str29 = this.f14751l;
        if (str29 == null) {
            str29 = "";
        }
        linkedHashMap.put(strH11, new Pair(strH12, str29));
        linkedHashMap.put(CircleProgressBar.h("47+?"), new Pair(CircleProgressBar.h("47+?"), com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2));
        linkedHashMap.put(CircleProgressBar.h("44(="), new Pair(CircleProgressBar.h("44(="), b0.o().p()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
        linkedHashMap3.put(CircleProgressBar.h("44.:"), new Pair(CircleProgressBar.h("44.:"), str22));
        w0 w0Var2 = this.f14747h;
        String[] strArrJ = (w0Var2 == null || w0Var2.j() == null) ? null : this.f14747h.j();
        if (strArrJ != null) {
            for (String str30 : strArrJ) {
                if (linkedHashMap2.containsKey(str30) && linkedHashMap2.get(str30) != null) {
                    arrayList.add((Pair) linkedHashMap2.get(str30));
                }
            }
        } else {
            Iterator it = linkedHashMap2.values().iterator();
            while (it.hasNext()) {
                arrayList.add((Pair) it.next());
            }
        }
        x.f(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("Ii~fC\u0004n^KMDLcJQLX}YCO\u0010hR_T\n\u000f") + (SystemClock.uptimeMillis() - jUptimeMillis) + CircleProgressBar.h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21726k), new Throwable[0]);
        if (SensorDataBuilder.f14729b) {
            return CircleProgressBar.h("}`ynXEX\u0006ONBvjA");
        }
        String strBuildN = SensorDataBuilder.a().buildN(arrayList);
        if (d1VarG.f131c.longValue() >= 16 || d1VarG2.f131c.longValue() >= 16) {
            ArrayList<Pair<String, String>> arrayList2 = new ArrayList<>();
            arrayList2.add(new Pair<>("", CircleProgressBar.h(str4)));
            w0 w0Var3 = this.f14747h;
            if (w0Var3 != null && w0Var3.i() != null) {
                arrayList2.add(new Pair<>(CircleProgressBar.h("4</"), this.f14747h.i()));
            }
            if (strArrJ != null) {
                for (String str31 : strArrJ) {
                    if (linkedHashMap3.containsKey(str31) && linkedHashMap3.get(str31) != null) {
                        arrayList2.add((Pair) linkedHashMap3.get(str31));
                    }
                }
            } else {
                Iterator it2 = linkedHashMap3.values().iterator();
                while (it2.hasNext()) {
                    arrayList2.add((Pair) it2.next());
                    if (f14734q <= 7262) {
                        while (true) {
                            i11 = f14734q;
                            int i14 = i11 + 650;
                            if (i14 != 31) {
                                if (i14 == 139) {
                                    break;
                                }
                                if (i14 == 204) {
                                    f14734q = ((f14734q + i11) * 27) >> 93;
                                    break;
                                }
                            } else {
                                while (true) {
                                    f14734q = ((f14734q * R.styleable.AppCompatTheme_windowMinWidthMinor) + i11) ^ 3042;
                                }
                            }
                        }
                        while (true) {
                            f14734q *= 14375;
                            f14734q = ((f14734q + i11) * 27) >> 93;
                        }
                    }
                }
            }
            str5 = str28;
            d0.f().l(SensorDataBuilder.f14729b ? null : SensorDataBuilder.a().buildN(arrayList2), str5);
        } else {
            str5 = str28;
        }
        String str32 = strBuildN + "$" + c0.i().l() + "$" + t0.B().C() + "$" + str5;
        z();
        if (d1VarG.f131c.longValue() >= 128 || d1VarG2.f131c.longValue() >= 128) {
            o();
        }
        e();
        return str32;
    }

    public synchronized Boolean j() {
        if (this.f14754o == null) {
            return Boolean.FALSE;
        }
        Date date = new Date();
        w0 w0Var = this.f14747h;
        return Boolean.valueOf((date.getTime() - this.f14754o.getTime()) / 1000 > ((long) ((w0Var == null || w0Var.k().intValue() <= 0) ? 3600 : this.f14747h.k().intValue())));
    }

    public synchronized void l(Application application) {
        if (this.f14742c != null) {
            return;
        }
        this.f14742c = new m(application, this);
    }

    public synchronized void m(Application application) {
        if (this.f14743d != null) {
            return;
        }
        this.f14743d = new t(application, this);
    }

    public void n() {
        try {
            new Thread(new RunnableC0240b()).start();
        } catch (Exception unused) {
        }
    }

    public void p() {
        a0.c();
    }

    public void q() {
        try {
            new Thread(new a()).start();
        } catch (Exception unused) {
        }
    }

    w0 r() {
        return this.f14747h;
    }

    public synchronized int s() {
        return this.f14752m;
    }

    synchronized String t() {
        try {
            x.f(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("^`k{DGK\u000bQDNliV\u0002GKMY"), new Throwable[0]);
            String strH = CircleProgressBar.h("}`ynXEX\u0006ONBvjA");
            try {
            } catch (Exception e11) {
                x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("_dvcHM\f_M\u0001Gzr\u0004QFDJWE\u000eY]OS"), e11);
                e0.c(e11);
                r0.l().i(Boolean.FALSE);
            }
            if (this.f14742c != null && this.f14743d != null) {
                strH = i();
                r0.l().h();
                x.f(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("J`q|B[\foCUA%&") + strH, new Throwable[0]);
                return strH;
            }
            x.c(CircleProgressBar.h("Z\\YBLGMLGS"), CircleProgressBar.h("Xn~bL@nfr\u0001s[M\u0004KP\nWWC\u000eTRRFXQC_OQW"), new Throwable[0]);
            return strH;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void u(Application application) {
        try {
        } catch (Exception e11) {
            r0.l().g(Boolean.FALSE);
            e0.c(e11);
            a(e11.getMessage(), h.COMMON_ADDITIONAL_DEVICE_INFO_FAILURE);
        }
        if (!f14738u && application != null) {
            this.f14746g = new p(application);
            f14738u = true;
            b();
        }
    }

    public synchronized void v(Application application) {
        if (!f14737t) {
            a.g gVar = new a.g();
            this.f14745f = gVar;
            application.registerActivityLifecycleCallbacks(gVar);
            f14737t = true;
            b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x000d, B:13:0x0024, B:15:0x0028), top: B:20:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void w(android.app.Application r2, java.lang.String r3, java.lang.String r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L24
            boolean r0 = com.cyberfend.cyfsecurity.b.f14739v     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L24
            a.w0 r0 = r1.f14747h     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto Ld
            monitor-exit(r1)
            return
        Ld:
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L22
            r0.<init>()     // Catch: java.lang.Throwable -> L22
            r1.f14754o = r0     // Catch: java.lang.Throwable -> L22
            a.w0 r0 = new a.w0     // Catch: java.lang.Throwable -> L22
            r0.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L22
            r1.f14747h = r0     // Catch: java.lang.Throwable -> L22
            r2 = 1
            com.cyberfend.cyfsecurity.b.f14739v = r2     // Catch: java.lang.Throwable -> L22
            r1.b()     // Catch: java.lang.Throwable -> L22
            goto L2b
        L22:
            r2 = move-exception
            goto L2d
        L24:
            boolean r0 = com.cyberfend.cyfsecurity.b.f14739v     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L2b
            r1.f(r2, r3, r4)     // Catch: java.lang.Throwable -> L22
        L2b:
            monitor-exit(r1)
            return
        L2d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cyberfend.cyfsecurity.b.w(android.app.Application, java.lang.String, java.lang.String):void");
    }

    public synchronized void x(Application application) {
        if (!f14736s && application != null) {
            try {
                q qVar = new q();
                this.f14748i = qVar;
                qVar.u(application);
                f14736s = true;
                b();
            } catch (Exception e11) {
                e0.c(e11);
                a(e11.getMessage(), h.SYSTEM_INFO_FAILURE);
                r0.l().g(Boolean.FALSE);
            }
        }
    }

    public synchronized Boolean y() {
        w0 w0Var;
        try {
            w0Var = this.f14747h;
        } catch (Throwable th2) {
            throw th2;
        }
        return Boolean.valueOf(w0Var != null ? w0Var.r().booleanValue() : false);
    }
}
