package eh0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import eg0.l;
import eh0.f;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecureRandom f26562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f26563b = new l(256);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f26567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f26568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f26569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f26570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f26571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f26572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f26573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f26574m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f26575n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f26576o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f26577p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26578q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f26579r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f26580s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f26581t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final f f26582u;

    a(int i11, SecureRandom secureRandom, boolean z11) {
        int i12;
        int i13;
        int i14;
        this.f26568g = i11;
        if (i11 != 2) {
            if (i11 == 3) {
                this.f26569h = 6;
                this.f26570i = 5;
                this.f26571j = 4;
                this.f26572k = 49;
                this.f26573l = 196;
                this.f26574m = 524288;
                this.f26575n = 261888;
                this.f26576o = 55;
                this.f26565d = 640;
                this.f26566e = 128;
                this.f26567f = 128;
                i14 = 48;
            } else {
                if (i11 != 5) {
                    throw new IllegalArgumentException("The mode " + i11 + "is not supported by Crystals Dilithium!");
                }
                this.f26569h = 8;
                this.f26570i = 7;
                this.f26571j = 2;
                this.f26572k = 60;
                this.f26573l = R.styleable.AppCompatTheme_windowFixedHeightMajor;
                this.f26574m = 524288;
                this.f26575n = 261888;
                this.f26576o = 75;
                this.f26565d = 640;
                this.f26566e = 128;
                this.f26567f = 96;
                i14 = 64;
            }
            this.f26577p = i14;
        } else {
            this.f26569h = 4;
            this.f26570i = 4;
            this.f26571j = 2;
            this.f26572k = 39;
            this.f26573l = 78;
            this.f26574m = WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
            this.f26575n = 95232;
            this.f26576o = 80;
            this.f26565d = 576;
            this.f26566e = 192;
            this.f26567f = 96;
            this.f26577p = 32;
        }
        this.f26582u = z11 ? new f.a() : new f.b();
        this.f26562a = secureRandom;
        int i15 = this.f26576o;
        int i16 = this.f26569h;
        int i17 = i15 + i16;
        this.f26564c = i17;
        this.f26578q = (i16 * 320) + 32;
        int i18 = this.f26570i;
        int i19 = this.f26567f;
        this.f26579r = (i18 * i19) + 128 + (i19 * i16) + (i16 * 416);
        this.f26580s = this.f26577p + (i18 * this.f26565d) + i17;
        int i21 = this.f26574m;
        if (i21 == 131072) {
            i12 = this.f26582u.f26600b;
            i13 = i12 + 575;
        } else {
            if (i21 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            i12 = this.f26582u.f26600b;
            i13 = i12 + 639;
        }
        this.f26581t = i13 / i12;
    }

    int a() {
        return this.f26569h;
    }

    int b() {
        return this.f26570i;
    }

    int c() {
        return this.f26567f;
    }
}
