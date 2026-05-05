package a;

import HwE.Kii.Esn.JsM;
import LZT.Gsr;
import NFA.Grm.NiS.QEY;
import SbM.Mzq;
import Stv.ERk.MEp;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.util.Patterns;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class r0 {
    static String A = null;
    static String B = null;
    static Mzq C = null;
    static String D = null;
    static String E = null;
    static String F = null;
    static String G = null;
    static QEY H = null;
    static String I = null;
    static String J = null;
    static IXX K = null;
    static String L = null;
    static String M = null;
    static TSO N = null;
    static String O = null;
    static JsM P = null;
    static String Q = null;
    static String R = null;
    static String S = null;
    static IQJ T = null;
    static String U = null;
    static String V = null;
    static String W = null;
    static String X = null;
    static String Y = null;
    static String Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static QAQ f333a0 = null;

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    static String f334b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    static String f335c0 = null;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    static String f336d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    static String f337e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static String f338f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static String f339g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    static String f340h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static MEp f341i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static String f342j0 = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f343k = 4678;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static NfT f344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static String f345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static String f347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f348p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static Gsr f349q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static String f350r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static String f351s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static String f352t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static String f353u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static String f354v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static String f355w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static String f356x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static String f357y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static String f358z;

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f359a;

    /* JADX INFO: Incorrect field signature: LQmd/SXV; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f362d;

    /* JADX INFO: Incorrect field signature: LKXf/Izq; */
    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TZV f368j;

    /* JADX INFO: loaded from: classes3.dex */
    public enum a {
        NONE,
        DEFAULT,
        CCA,
        POW_WITH_CCA;

        public static int YuP = 1788;
        public static int lxq = 8878;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        INITIALIZATION_BACKGROUND_THREAD,
        INITIALIZATION_INVALID_URL,
        INITIALIZATION_FAILED,
        INITIALIZATION_NO_NETWORK,
        INITIALIZATION_VALIDATED,
        CONFIG_FAILED,
        CONFIG_VALIDATED,
        EVENT_LISTENER_VALIDATED,
        DEVICE_MOTION_VALIDATED,
        DEVICE_ORIENTATION_VALIDATED,
        SENSOR_DATA_VALIDATED,
        EVENT_LISTENER_FAILED,
        DEVICE_MOTION_FAILED,
        CCA_FAILED,
        DEVICE_ORIENTATION_FAILED,
        SENSOR_DATA_FAILED,
        JS_FETCH_FAILED,
        JS_FETCH_SUCCESS;

        public static int WLW = 8612;
        public static int blI = 4169;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum c {
        NONE,
        CONSOLE,
        EXCEPTION;

        public static int WUN = 1199;
        public static int pCb = 8968;
    }

    static {
        b(false);
    }

    private r0(Application application) {
        a aVar = a.NONE;
        this.f364f = aVar;
        c cVar = c.CONSOLE;
        this.f365g = cVar;
        this.f367i = new ArrayList();
        if (application != null) {
            try {
                p(application);
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
        if (o()) {
            this.f364f = a.DEFAULT;
        } else {
            this.f364f = aVar;
        }
        this.f365g = cVar;
    }

    private boolean a() {
        try {
            return w.b().booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ void b(boolean z11) {
        if (z11) {
            b(false);
        }
        f345m = CircleProgressBar.h("ZjqiDNYYCUIph\u0004qJMWY[\u000e[YOQY\u0010IW\\XV~");
        f346n = CircleProgressBar.h("Pkv{DH@BX@TviJ\u0002NOMPXJ\u001dZZ[]UK");
        f347o = CircleProgressBar.h("[HO/~mg\u000bkotZAvkws\u0019{\u007fk~w");
        f348p = CircleProgressBar.h("Lk~mAL\f_M\u0001Rzg@\u0002EXVU\u0017ZUY\u001bVTFFUP\u0014^u]ahS\t\u007fnlroL\n");
        f349q = CircleProgressBar.h("Wj?FC]IYLDT?eKLMOZL^AS\u001c_WEULBPP\u001d");
        f350r = CircleProgressBar.h("PkkjJ[E_[\u0001CwcGI\u0003YL[TKNO");
        f351s = CircleProgressBar.h("Lk~mAL\f_M\u0001RzaMQWOK\u0018CFX\u001c^DT^[\u0016Y]@nLfbOZ\"");
        f352t = CircleProgressBar.h("Wj?FC]IYLDT?EKLMOZL^AS");
        f353u = CircleProgressBar.h("TjkfBG\fGKRTzhAP\u0003K]\\^ZTSU\u0012WQFZPP");
        f354v = CircleProgressBar.h("]`ifNL\fDPHEqrEVJEW\u0018AOQU_SEY@X\u0015RRsEmc");
        f355w = CircleProgressBar.h("N`?n_L\fYGLOioJE\u0003^QQD\u000e[YZFDBJ\u0016F[\\t\u0007(WQLmxg!uMA!mmcmqvbtf~AU['Wed\u007fShI\\@EE\u0000\u0005uSZHLD\r\rSeSGQ_\u001c\\XDLTSW\u001a");
        f356x = CircleProgressBar.h("PkinA@H\u000bwsl?ELG@A\u0019~VGQY_");
        f357y = CircleProgressBar.h("PkkjJ[E_[\u0001CwcGI\u000bY\u0010\u0018QOTP^V\u001f\u0010\u007fZPU@\u007f\tkoXJg+kot[Csmws9{\u007fk~w;\u007ftc|wrq`\u001abF\b]BN\fFII[NNF\n");
        f358z = CircleProgressBar.h("Pkv{DH@BX@TviJ\u0002nOMPXJ\u001d\u007fSWR[\u000fpT]_\u007fM");
        A = CircleProgressBar.h("5%");
        B = CircleProgressBar.h("ZjqiDNYYCUIph\u0004csc\u0019^VGQY_");
        C = CircleProgressBar.h("ZjqiDNYYCUIph\u0004csc\u0019NVBTXZFTT");
        D = CircleProgressBar.h("Pkv{DH@BX@TviJ\u0002NOMPXJ\u001dJZ^XTNBPP");
        E = CircleProgressBar.h("PkinA@H\u000bwsl?bQPJD^\u0018^@THRS]YUWA]\\t");
        F = CircleProgressBar.h("Mmz/x{`\u000bDNRrgP\u0002JY\u0019QYMRNIWRD\u0001\u0016x[A\u007f\tlbIHegq; VPutp067ck~t\u007f}rc!w~u~[b\u0006KFG\u0004BDRN^D\u000fBT]\u0013tUNX]UV\u001bGJ^FVWi\u0003|tr\u0005ocfu(aovfc\u007f\u007fkE$tzh|`r5pbc9IbVd{bN\u0000[{a");
        G = CircleProgressBar.h("Pkv{DH@BX@TviJ\u0002LD\u0019Y\u0017L\\_PUC_ZXQ\u0014Gr[mfY");
        H = CircleProgressBar.h("Pkv{DH@BX@TviJ\u0002`B\\[\\\u000e{]R^TT");
        I = CircleProgressBar.h("Mmz/NFBMKFUmgPKLD\u0019ygg\u001dZ^FRX\u000fPT]_\u007fM&'mEijqd [Jrqqo9l\u007fk=\u007ft`culb5vrIn\b}{f\u000bEV\u0006WZNTJ@HZ;\u0007@JSYGA^KT\u001e\u0013Y|D`b9Nnx`esanl#bxp|T`uu}y\u007fca1\u007frm\u001d~Xv=|B_C1*mMUC\u0005TBFHUWM\u0007\u0018GNED@\f\u001a\u000fBE[Bkan{\u0010Ijengl>d}d3u\u007fiqy\u007f<ucf8ueb\u007fkBL\u0003[VFVBKQ\u000b@Hi\u0006YS^M\u0014]WFR_GWW^\u0006dndtXn)hrw%qtrjGc|\r~zp");
        J = CircleProgressBar.h("Lk~mAL\f_M\u0001Rzg@\u0002EXVU\u0017ZUY\u001bVTFFUP\u0014\\h@miIHxbmo MAowlx7");
        K = CircleProgressBar.h("ZF^/DZ\fEMU\u0000zhE@OO]\u0018^@\u001dHSW\u0011YABPSA{]ahS\tocgbkM\n!Me*`wb.j}uf1d`6|zpV~LM\t^CI\u0005edi\u0001ROALMe\u0007L_WP\u0015B_QB\u0012^QiF`t9X~bLhsmfpbpdqqca\u007fxwfA~lyQPUx~V`qnI\u0005\u0001?~O\u0002TCQ\u0010RB\t\u007fx\u007f\u001d^@H\u0011]]BPGDALC``-kVMbo-&H\u007fuw)x~j|qci+4{baqd96\"_JMC@FAT\u0006DMRAc@\u0013_RS\u0014ZXF^NP\u001bBK['{b|Hmmj/wzjrvoU'lDf1\u007f{za8q{baGhjEX<Pl\\KUO\u0004IWF\u0018@ASWVF]\u0010O_Q");
        L = CircleProgressBar.h("\\szaY\t@BQUEqcV\u0002BN]]S\u000eNIXQTC\\P@X_c");
        M = CircleProgressBar.h("\\szaY\t`BQUEqcV\u0002qO^QDZO]O[^^\u000fpT]_\u007fM");
        N = CircleProgressBar.h("]`ifNL\fdPHEqrEVJEW\u0018tFX_P\u0012wQFZPP");
        O = CircleProgressBar.h("]`ifNL\fFMUIph\u0004NJYM]YKO\u001cZVUUK\u0016FAPyL{t[\\`g{");
        P = CircleProgressBar.h("_lqnA\teEVDGmoP[\u0003iQ]TE\u001dzZ[]UK");
        Q = CircleProgressBar.h("]`ifNL\ffMUIph\u0004aKOZS\u0017h\\UWWU");
        R = CircleProgressBar.h("9lq{HN^BVX\u0000|nAAH\u0002J\u0011\u0017H\\UWWU\u0010\u0002\u0016");
        S = CircleProgressBar.h("Lk~mAL\f_M\u0001GzhAPB^\\\u0018CFX\u001cHW_C@D\u0015PRnH&");
        T = CircleProgressBar.h("#%");
        U = CircleProgressBar.h("J`q|B[\foCUA?EVGB^PWY\u000e~T^QZ\u0010iW\\XV~");
        V = CircleProgressBar.h("\\szaY\t@BQUEqcV\u0002BN]QCGRR\u001bTPYCSQ");
        W = CircleProgressBar.h("Wj?aH][DPJ\u0000{sVKMM\u0019QYGIUZ^XJNB\\[]");
        X = CircleProgressBar.h("ZF^/KHEGGE");
        Y = CircleProgressBar.h("SV?iH]OC\u0002RU|eAGGO]");
        Z = CircleProgressBar.h("J`q|B[\fOCUA?pENJNXL^AS\u001c]SX\\JR");
        f333a0 = CircleProgressBar.h("Tdva\r}DYG@D?ELG@A\u0019~VGQY_");
        f334b0 = CircleProgressBar.h("ZjqiDNYYCUIph\u0004csc\u0019~RZ^T\u001b|^D\u000fuZYCvL|bY");
        f335c0 = CircleProgressBar.h("]`ifNL\fDPHEqrEVJEW\u0018AOQU_SEUK");
        f336d0 = CircleProgressBar.h("ZF^/DZ\fEMU\u0000zhE@OO]\u0016\u0017cRN^\u0012UU[W\\X@ \t`sIY\u007f1-.t[Gi`lij6ve|qz{?s`{:zrNb^M\u0004K[\\\bRUIGDJG\u0000NrH[[XH\u0018ESS\u001eV\\Wn\u0001f~mOl~drb%ocwm{{2Ayj6hgwq~xq>gY{");
        f337e0 = CircleProgressBar.h("ZjqiDNYYCUIph\u0004csc\u0019~RZ^T\u001btPYCSQ");
        f338f0 = CircleProgressBar.h("7%OcHH_N\u0002BHzeO\u0002JDM]P\\THB\u0012RXJU^\u0014^\u007fZ{fZL\u007f+ko JLd$`ewkxbx2");
        f339g0 = CircleProgressBar.h("Iizn^L\fBLHTvgHKYO\u0019L_K\u001do\u007fy\u0011YA\u0016A\\V:DinS\txcpdaZ\n");
        f340h0 = CircleProgressBar.h("J`q|B[\fOCUA?pENJNXL^AS\u001cHGRSJSQQW");
        f341i0 = CircleProgressBar.h("Mmz/NFBMKFUmgPKLD\u0019ygg\u001dZ^FRX\u000fXZ@\u0013yFewQLxnf/ sEkkq*}}ck~hr}\u007f0ic{wgSdFIEC_U\u0005KFQ\u0001LLP\rIoUD");
        f342j0 = CircleProgressBar.h("LktaB^B\u000bGSRpt");
    }

    private String c(b bVar) {
        switch (q0.f319a[bVar.ordinal()]) {
            case 1:
                return G;
            case 2:
                return E;
            case 3:
                return f346n;
            case 4:
                return W;
            case 5:
                return D;
            case 6:
                return B;
            case 7:
                return C;
            case 8:
                return L;
            case 9:
                return O;
            case 10:
                return f335c0;
            case 11:
                return f340h0;
            case 12:
                return V;
            case 13:
                return f353u;
            case 14:
                return X;
            case 15:
                return f354v;
            case 16:
                return Z;
            case 17:
                return f345m;
            case 18:
                return Y;
            default:
                return f342j0;
        }
    }

    public static synchronized r0 l() {
        try {
            if (f344l == null) {
                f344l = new r0(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f344l;
    }

    public static synchronized r0 m(Application application) {
        try {
            if (f344l == null) {
                f344l = new r0(application);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f344l;
    }

    private boolean n(String str) {
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    new URL(str);
                    return Patterns.WEB_URL.matcher(str).matches();
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private boolean o() {
        try {
            TZV tzv = this.f368j;
            if (tzv == null || tzv.get() == null) {
                return false;
            }
            return (((Context) this.f368j.get()).getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean q() {
        try {
            return !this.f367i.isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        r0 = (a.r0.f343k ^ 1368) % 38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r() {
        /*
            r3 = this;
            r0 = 0
            r3.f360b = r0
            r3.f361c = r0
            int r1 = a.r0.f343k
            r2 = 4677(0x1245, float:6.554E-42)
            if (r1 > r2) goto L3b
        Lb:
            int r0 = a.r0.f343k
            int r1 = r0 + 13
            r2 = 62
            if (r1 == r2) goto L2c
            r2 = 113(0x71, float:1.58E-43)
            if (r1 == r2) goto L34
            r2 = 222(0xde, float:3.11E-43)
            if (r1 == r2) goto L27
            r2 = 270(0x10e, float:3.78E-43)
            if (r1 == r2) goto L20
            goto Lb
        L20:
            int r0 = r0 * 12221
            int r0 = r0 % 52
            a.r0.f343k = r0
            goto Lb
        L27:
            int r0 = r0 + r0
            int r0 = r0 * 123
            a.r0.f343k = r0
        L2c:
            int r0 = a.r0.f343k
            int r0 = r0 % 36
            r0 = r0 ^ 540(0x21c, float:7.57E-43)
        L32:
            a.r0.f343k = r0
        L34:
            int r0 = a.r0.f343k
            r0 = r0 ^ 1368(0x558, float:1.917E-42)
            int r0 = r0 % 38
            goto L32
        L3b:
            r3.f362d = r0
            r3.f363e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.r0.r():void");
    }

    private void s(String str, String str2) {
        try {
            if (this.f365g == c.NONE) {
                return;
            }
            if (str2.equals(f357y)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f367i.iterator();
                while (it.hasNext()) {
                    arrayList.add(c((b) it.next()));
                }
                str2 = this.f367i.size() + R + p0.a(A, arrayList) + f338f0;
            }
            if (this.f365g == c.CONSOLE) {
                Log.e(f347o, str + ((String) T) + str2);
            }
            if (this.f365g != c.EXCEPTION) {
                return;
            }
            throw new RuntimeException(str + ":" + str2);
        } catch (Exception unused) {
        }
    }

    public void d(boolean z11) {
        try {
            if (this.f364f == a.NONE) {
                return;
            }
            if (z11) {
                this.f367i.remove(b.CONFIG_FAILED);
                this.f367i.remove(b.INITIALIZATION_NO_NETWORK);
                if (q()) {
                    return;
                }
                this.f366h = b.CONFIG_VALIDATED;
                return;
            }
            b bVar = b.CONFIG_FAILED;
            this.f366h = bVar;
            if (!this.f367i.contains(bVar)) {
                this.f367i.add(bVar);
            }
            s(f337e0, I);
        } catch (Exception unused) {
        }
    }

    public void e(Boolean bool) {
        try {
            if (this.f364f != a.NONE && !this.f361c) {
                this.f361c = true;
                if (!bool.booleanValue()) {
                    b bVar = b.DEVICE_MOTION_FAILED;
                    this.f366h = bVar;
                    this.f367i.add(bVar);
                    s(Q, f348p);
                }
                if (q()) {
                    return;
                }
                this.f366h = b.DEVICE_MOTION_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void f(Boolean bool) {
        try {
            if (this.f364f != a.NONE && !this.f362d) {
                this.f362d = true;
                if (!bool.booleanValue()) {
                    b bVar = b.DEVICE_ORIENTATION_FAILED;
                    this.f366h = bVar;
                    this.f367i.add(bVar);
                    s(N, J);
                }
                if (q()) {
                    return;
                }
                this.f366h = b.DEVICE_ORIENTATION_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void g(Boolean bool) {
        try {
            if (this.f364f != a.NONE && !this.f360b) {
                this.f360b = true;
                if (!bool.booleanValue()) {
                    b bVar = b.EVENT_LISTENER_FAILED;
                    this.f366h = bVar;
                    this.f367i.add(bVar);
                    s(M, f351s);
                }
                if (q()) {
                    return;
                }
                this.f366h = b.EVENT_LISTENER_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void h() {
        a aVar;
        try {
            a aVar2 = this.f364f;
            if (aVar2 == a.NONE) {
                return;
            }
            a aVar3 = a.POW_WITH_CCA;
            if ((aVar2 == aVar3 || aVar2 == a.CCA) && !this.f359a) {
                List list = this.f367i;
                b bVar = b.CCA_FAILED;
                if (!list.contains(bVar)) {
                    this.f367i.add(bVar);
                }
                s(H, f336d0);
            }
            if (this.f359a && (aVar = this.f364f) != aVar3 && aVar != a.CCA) {
                List list2 = this.f367i;
                b bVar2 = b.CCA_FAILED;
                if (!list2.contains(bVar2)) {
                    this.f367i.add(bVar2);
                }
                s(H, K);
            }
            if (!this.f363e) {
                List list3 = this.f367i;
                b bVar3 = b.JS_FETCH_FAILED;
                if (!list3.contains(bVar3)) {
                    this.f367i.add(bVar3);
                    s(f334b0, f341i0);
                }
            }
            if (q()) {
                s(P, f357y);
            } else {
                Log.e(f347o, f350r);
            }
        } catch (Exception unused) {
        }
    }

    public void i(Boolean bool) {
        try {
            if (this.f364f == a.NONE) {
                return;
            }
            if (!bool.booleanValue()) {
                b bVar = b.SENSOR_DATA_FAILED;
                this.f366h = bVar;
                if (!this.f367i.contains(bVar)) {
                    this.f367i.add(bVar);
                }
                s(U, S);
            }
            this.f367i.remove(b.SENSOR_DATA_FAILED);
            if (q()) {
                return;
            }
            this.f366h = b.SENSOR_DATA_VALIDATED;
        } catch (Exception unused) {
        }
    }

    public void j(String str, boolean z11) {
        QAQ qaq;
        String str2;
        try {
            if (this.f364f == a.NONE) {
                return;
            }
            r();
            this.f367i.clear();
            this.f359a = false;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                b bVar = b.INITIALIZATION_BACKGROUND_THREAD;
                this.f366h = bVar;
                this.f367i.add(bVar);
                qaq = f333a0;
                str2 = f339g0;
            } else if (!n(str)) {
                b bVar2 = b.INITIALIZATION_INVALID_URL;
                this.f366h = bVar2;
                this.f367i.add(bVar2);
                qaq = f356x;
                str2 = F;
            } else if (z11) {
                b bVar3 = b.INITIALIZATION_FAILED;
                this.f366h = bVar3;
                this.f367i.add(bVar3);
                qaq = f358z;
                str2 = f355w;
            } else {
                if (a()) {
                    this.f366h = b.INITIALIZATION_VALIDATED;
                    return;
                }
                b bVar4 = b.INITIALIZATION_NO_NETWORK;
                this.f366h = bVar4;
                this.f367i.add(bVar4);
                qaq = f352t;
                str2 = f349q;
            }
            s(qaq, str2);
        } catch (Exception unused) {
        }
    }

    public void k(Boolean bool) {
        try {
            if (this.f364f == a.NONE) {
                return;
            }
            if (bool.booleanValue()) {
                this.f367i.remove(b.JS_FETCH_FAILED);
                if (!q()) {
                    this.f366h = b.JS_FETCH_SUCCESS;
                }
                this.f363e = true;
                return;
            }
            b bVar = b.JS_FETCH_FAILED;
            this.f366h = bVar;
            if (!this.f367i.contains(bVar)) {
                this.f367i.add(bVar);
            }
            s(f337e0, I);
        } catch (Exception unused) {
        }
    }

    public void p(Application application) {
        try {
            this.f368j = new WeakReference(application);
        } catch (Exception unused) {
        }
    }
}
