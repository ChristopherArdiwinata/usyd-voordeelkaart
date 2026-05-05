package gh0;

import cg0.p;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import eg0.l;
import gh0.c;

/* JADX INFO: loaded from: classes6.dex */
public class d implements cg0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final short[] f32462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final short[] f32463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final short[] f32464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f32465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f32466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f32467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f32468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f32469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f32470o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f32476f;

    static {
        short[] sArr = {4643, 13363, 20579, 25843, 29227, 31145, 32103, 32525, 32689, 32745, 32762, 32766, Short.MAX_VALUE};
        f32462g = sArr;
        short[] sArr2 = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, Short.MAX_VALUE};
        f32463h = sArr2;
        short[] sArr3 = {9142, 23462, 30338, 32361, 32725, 32765, Short.MAX_VALUE};
        f32464i = sArr3;
        f32465j = new d("frodokem640aes", 640, 15, 2, sArr, new l(128), new c.a(640, 32768));
        f32466k = new d("frodokem640shake", 640, 15, 2, sArr, new l(128), new c.b(640, 32768));
        f32467l = new d("frodokem976aes", 976, 16, 3, sArr2, new l(256), new c.a(976, WXMediaMessage.THUMB_LENGTH_LIMIT));
        f32468m = new d("frodokem976shake", 976, 16, 3, sArr2, new l(256), new c.b(976, WXMediaMessage.THUMB_LENGTH_LIMIT));
        f32469n = new d("frodokem1344aes", 1344, 16, 4, sArr3, new l(256), new c.a(1344, WXMediaMessage.THUMB_LENGTH_LIMIT));
        f32470o = new d("frodokem1344shake", 1344, 16, 4, sArr3, new l(256), new c.b(1344, WXMediaMessage.THUMB_LENGTH_LIMIT));
    }

    private d(String str, int i11, int i12, int i13, short[] sArr, p pVar, c cVar) {
        this.f32471a = str;
        this.f32472b = i11;
        this.f32473c = i12;
        this.f32474d = i13;
        this.f32475e = i13 * 64;
        this.f32476f = new a(i11, i12, i13, sArr, pVar, cVar);
    }
}
