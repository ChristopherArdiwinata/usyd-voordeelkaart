package a;

import GkD.Qiu;
import HsS.ELB;
import android.app.Application;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
class i extends Observable implements SensorEventListener {
    static Qiu A;
    static String B;
    static String C;
    static String D;
    static String E;
    static ELB F;
    static String H;

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static String f185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static String f186r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static String f187x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static String f188y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QVF f190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Sensor f191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Sensor f192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Nfz f193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HandlerThread f194f;

    /* JADX INFO: Incorrect field signature: LHvS; */
    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f195g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f196h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f197i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f198j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f199k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f200l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f201m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float[] f202n = new float[3];

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f203o = new float[3];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f204p = true;

    static {
        a(false);
    }

    i(Application application, b bVar) {
        this.f189a = bVar;
        try {
            this.f190b = (SensorManager) application.getSystemService(E);
        } catch (NullPointerException e11) {
            x.c(f185q, F, e11);
            e0.c(e11);
        }
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f185q = CircleProgressBar.h("VwvjC]M_KNNSoWVFD\\J");
        f186r = CircleProgressBar.h("Z\\Y@_@IEV@TviJnJYM]YKO");
        f187x = CircleProgressBar.h("LkmjA@MIND\u0000ptMGM^XL^AS\u001cHW_C@D\u0015PRnH&)\u0013");
        f188y = CircleProgressBar.h("VwvjC]M_KNN?jMQWOW]E\u000eSSO\u0012X^FB\\U_sSmc");
        A = CircleProgressBar.h("Tll|DGK\u000bo@GqcPMNOM]E");
        B = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b]CYJXAUGsFf'X_iev");
        C = CircleProgressBar.h("Tll|DGK\u000beSAioP[");
        D = CircleProgressBar.h("Tll|DGK\u000bcBCzjAPLG\\LR\\");
        E = CircleProgressBar.h("j`q|B[");
        F = CircleProgressBar.h("\\}|j]]EDL\u0001Oq&CGW^PVP\u000eNYUA^B\u000fEPFEsJm");
        H = CircleProgressBar.h("_dvcHM\f_M\u0001RzaMQWOK\u0018X\\TYUFPDFY[\u0014_sZ|bSL~");
    }

    public boolean b() {
        return this.f200l;
    }

    public boolean c() {
        this.f191c = this.f190b.getDefaultSensor(1);
        this.f192d = this.f190b.getDefaultSensor(2);
        HandlerThread handlerThread = new HandlerThread(f186r);
        this.f194f = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f194f.getLooper());
        this.f195g = this.f190b.registerListener(this, this.f191c, 1, handler);
        this.f196h = this.f190b.registerListener(this, this.f192d, 1, handler);
        Sensor defaultSensor = this.f190b.getDefaultSensor(9);
        this.f193e = defaultSensor;
        boolean zRegisterListener = this.f190b.registerListener(this, defaultSensor, 1, handler);
        this.f197i = zRegisterListener;
        if (zRegisterListener) {
            this.f190b.unregisterListener(this, this.f191c);
            this.f195g = false;
            z.f455g = 1;
        } else {
            z.f455g = 0;
        }
        this.f204p = true;
        this.f201m = SystemClock.uptimeMillis();
        if ((this.f195g || this.f197i) && this.f196h) {
            return true;
        }
        x.c(f185q, H, new Throwable[0]);
        if (!this.f195g) {
            x.c(f185q, D, new Throwable[0]);
        } else if (!this.f197i) {
            x.c(f185q, C, new Throwable[0]);
        }
        if (!this.f196h) {
            x.c(f185q, A, new Throwable[0]);
        }
        b bVar = this.f189a;
        if (bVar != null) {
            bVar.a(f188y, com.cyberfend.cyfsecurity.h.ORIENTATION_SENSOR_FAILURE);
        }
        d();
        return false;
    }

    public void d() {
        if (this.f196h) {
            this.f190b.unregisterListener(this, this.f192d);
            this.f196h = false;
        }
        if (this.f197i) {
            this.f190b.unregisterListener(this, this.f193e);
            this.f197i = false;
        }
        if (this.f195g) {
            this.f190b.unregisterListener(this, this.f191c);
            this.f195g = false;
        }
        this.f200l = false;
        HandlerThread handlerThread = this.f194f;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.f194f.quitSafely();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (!this.f200l && sensorEvent.accuracy == 0) {
                x.h(f185q, f187x, new Throwable[0]);
                this.f200l = true;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 9 || type == 1) {
                this.f202n = (float[]) sensorEvent.values.clone();
                this.f198j = true;
                if (this.f198j) {
                    return;
                } else {
                    return;
                }
            }
            if (type == 2) {
                this.f203o = (float[]) sensorEvent.values.clone();
                this.f199k = true;
            }
            if (this.f198j || !this.f199k) {
                return;
            }
            long j11 = this.f201m;
            if (jUptimeMillis - j11 >= 100 || z.f453e == 1) {
                long j12 = jUptimeMillis - j11;
                this.f201m = jUptimeMillis;
                boolean z11 = z.f453e != 0;
                z.f453e = 0;
                setChanged();
                notifyObservers(new k0(this.f202n, this.f203o, this.f201m, z11 ? 2 : 1, this.f204p, j12));
                this.f198j = false;
                this.f199k = false;
                this.f204p = false;
            }
        } catch (Exception e11) {
            x.h(f185q, B, e11);
            e0.c(e11);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
