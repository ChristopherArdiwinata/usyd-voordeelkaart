package a;

import EAx.NLU.FZA.HLY;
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
class g0 extends Observable implements SensorEventListener {
    static HgV E;
    static String F;
    static String H;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String L;
    static String M;
    static String N;
    static String Q;
    static String X;
    static String Y;
    static String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HLY f150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SensorManager f151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Sensor f152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Sensor f153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerThread f154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f155f = 0;

    /* JADX INFO: Incorrect field signature: LQEf/OlA; */
    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f156g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f157h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f158i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f159j = false;

    /* JADX INFO: Incorrect field signature: LMZi; */
    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f160k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f161l = -1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f162m = -1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f163n = -1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f164o = -1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f165p = -1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f166q = -1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f167r = -1.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f168x = -1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f169y = -1.0f;
    private float A = 0.0f;
    private final float[] B = {0.0f, 0.0f, 0.0f};
    private int C = 0;
    private boolean D = true;

    static {
        a(false);
    }

    public g0(Application application, b bVar) {
        this.f150a = bVar;
        try {
            this.f151b = (SensorManager) application.getSystemService((String) E);
        } catch (Exception e11) {
            x.c(N, Y, e11);
            e0.c(e11);
        }
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        E = CircleProgressBar.h("j`q|B[");
        F = CircleProgressBar.h("9dqk\rhOHGMEmiIGWOK\u0018DZ\\HNA\u0011");
        H = CircleProgressBar.h("LkmjA@MIND\u0000riPKLD\u0019KR@NSIA\u0011TNBT\u001a\u001d4");
        L = CircleProgressBar.h("Z\\YBB]EDLmIlrALFX");
        M = CircleProgressBar.h("VwvjC]M_KNN?jMQWOW]E\u000eSSO\u0012X^FB\\U_sSmc");
        N = CircleProgressBar.h("TjkfBG`BQUEqcV");
        Q = CircleProgressBar.h("_dvcHM\f_M\u0001RzaMQWOK\u0018ZAIUT\\\u0011\\FEAQ]\u007f[");
        X = CircleProgressBar.h("^|m`~JC[G\u0001SkgPWP\n");
        Y = CircleProgressBar.h("\\}|j]]EDL\u0001Oq&CGW^PVP\u000eNYUA^B\u000fEPFEsJm");
        Z = CircleProgressBar.h("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001b_^DFY[\u0014VlLfs");
    }

    private float[] b(float[] fArr) {
        float fNanoTime = System.nanoTime();
        int i11 = this.C + 1;
        this.C = i11;
        float f11 = 1.0f / (i11 / ((fNanoTime - this.A) / 1.0E9f));
        if (Float.isNaN(f11) || Float.isInfinite(f11)) {
            f11 = 0.0f;
        }
        float f12 = 0.18f / (f11 + 0.18f);
        float[] fArr2 = this.B;
        float f13 = 1.0f - f12;
        fArr2[0] = (fArr2[0] * f12) + (fArr[0] * f13);
        fArr2[1] = (fArr2[1] * f12) + (fArr[1] * f13);
        fArr2[2] = (f12 * fArr2[2]) + (f13 * fArr[2]);
        float[] fArr3 = {0.0f, 0.0f, 0.0f};
        float f14 = fArr[0] - fArr2[0];
        fArr3[0] = f14;
        fArr3[1] = fArr[1] - fArr2[1];
        fArr3[2] = fArr[2] - fArr2[2];
        if (Float.isNaN(f14) || Float.isInfinite(fArr3[0])) {
            fArr3[0] = 0.0f;
        }
        if (Float.isNaN(fArr3[1]) || Float.isInfinite(fArr3[1])) {
            fArr3[1] = 0.0f;
        }
        if (!Float.isNaN(fArr3[2]) && !Float.isInfinite(fArr3[2])) {
            return fArr3;
        }
        fArr3[2] = 0.0f;
        return fArr3;
    }

    public boolean c() {
        return this.f160k;
    }

    boolean d() {
        this.f152c = this.f151b.getDefaultSensor(1);
        this.f153d = this.f151b.getDefaultSensor(4);
        HandlerThread handlerThread = new HandlerThread(L);
        this.f154e = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f154e.getLooper());
        this.f156g = this.f151b.registerListener(this, this.f152c, 1, handler);
        this.f157h = this.f151b.registerListener(this, this.f153d, 1, handler);
        x.f(N, X + this.f157h + F + this.f156g, new Throwable[0]);
        boolean z11 = this.f156g;
        if (!z11 && !this.f157h) {
            x.c(N, Q, new Throwable[0]);
            HLY hly = this.f150a;
            if (hly != null) {
                hly.a(M, com.cyberfend.cyfsecurity.h.MOTION_SENSOR_FAILURE);
            }
            e();
            return false;
        }
        this.f159j = !z11;
        this.f158i = !this.f157h;
        this.f155f = SystemClock.uptimeMillis();
        this.A = System.nanoTime();
        this.C = 0;
        this.D = true;
        return true;
    }

    public void e() {
        if (this.f157h) {
            this.f151b.unregisterListener(this, this.f153d);
            this.f157h = false;
        }
        if (this.f156g) {
            this.f151b.unregisterListener(this, this.f152c);
            this.f156g = false;
        }
        this.f160k = false;
        HandlerThread handlerThread = this.f154e;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.f154e.quitSafely();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (!this.f160k && sensorEvent.accuracy == 0) {
                x.h(N, H, new Throwable[0]);
                this.f160k = true;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 4) {
                if (this.f157h) {
                    float[] fArr = sensorEvent.values;
                    this.f167r = fArr[0];
                    this.f168x = fArr[1];
                    this.f169y = fArr[2];
                    this.f158i = true;
                }
            } else if (type == 1 && this.f156g) {
                float[] fArr2 = sensorEvent.values;
                this.f161l = fArr2[0];
                this.f162m = fArr2[1];
                this.f163n = fArr2[2];
                float[] fArrB = b(fArr2);
                float f11 = fArrB[0];
                this.f164o = f11;
                float f12 = fArrB[1];
                this.f165p = f12;
                float f13 = fArrB[2];
                this.f161l *= -1.0f;
                this.f162m *= -1.0f;
                this.f163n *= -1.0f;
                this.f164o = f11 * (-1.0f);
                this.f165p = f12 * (-1.0f);
                this.f166q = f13 * (-1.0f);
                this.f159j = true;
            }
            if (this.f158i && this.f159j) {
                long j11 = this.f155f;
                if (jUptimeMillis - j11 >= 100 || z.f452d == 1) {
                    long j12 = jUptimeMillis - j11;
                    this.f155f = jUptimeMillis;
                    boolean z11 = z.f452d != 0;
                    z.f452d = 0;
                    setChanged();
                    float f14 = this.f161l;
                    float f15 = this.f162m;
                    float f16 = this.f163n;
                    float f17 = this.f164o;
                    float f18 = this.f165p;
                    float f19 = this.f166q;
                    float f21 = this.f167r;
                    float f22 = this.f168x;
                    float f23 = this.f169y;
                    int i11 = 2;
                    long j13 = this.f155f;
                    if (!z11) {
                        i11 = 1;
                    }
                    notifyObservers(new h(f14, f15, f16, f17, f18, f19, f21, f22, f23, j13, i11, this.D, j12));
                    this.f158i = !this.f157h;
                    this.f159j = !this.f156g;
                    this.D = false;
                }
            }
        } catch (Exception e11) {
            x.h(N, Z, e11);
            e0.c(e11);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
