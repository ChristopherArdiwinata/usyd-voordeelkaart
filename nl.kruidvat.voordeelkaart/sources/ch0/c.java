package ch0;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: loaded from: classes6.dex */
public class c implements cg0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f13032j = new c("bike128", 12323, 142, 134, 256, 5, 3, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f13033k = new c("bike192", 24659, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, 199, 256, 5, 3, 192);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f13034l = new c("bike256", 40973, 274, 264, 256, 5, 3, 256);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f13035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f13042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f13043i;

    private c(String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f13035a = str;
        this.f13036b = i11;
        this.f13037c = i12;
        this.f13038d = i13;
        this.f13039e = i14;
        this.f13040f = i15;
        this.f13041g = i16;
        this.f13042h = i17;
        this.f13043i = new a(i11, i12, i13, i14, i15, i16);
    }

    public String a() {
        return this.f13035a;
    }

    public int b() {
        return (this.f13036b + 7) / 8;
    }
}
