package rx;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class m {
    private static final ar.i A;
    private static final ar.i B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public static final hq.c[] f66383a = new hq.c[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final hq.c f66384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final hq.c f66385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public static final hq.c f66386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final hq.c f66387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public static final hq.c f66388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public static final hq.c f66389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public static final hq.c f66390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public static final hq.c f66391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public static final hq.c f66392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public static final hq.c f66393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public static final hq.c f66394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public static final hq.c f66395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public static final hq.c f66396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public static final hq.c f66397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public static final hq.c f66398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public static final hq.c f66399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public static final hq.c f66400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public static final hq.c f66401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public static final hq.c f66402t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    public static final hq.c f66403u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public static final hq.c f66404v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public static final hq.c f66405w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public static final hq.c f66406x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public static final hq.c f66407y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public static final hq.c f66408z;

    static {
        hq.c cVar = new hq.c("vision.barcode", 1L);
        f66384b = cVar;
        hq.c cVar2 = new hq.c("vision.custom.ica", 1L);
        f66385c = cVar2;
        hq.c cVar3 = new hq.c("vision.face", 1L);
        f66386d = cVar3;
        hq.c cVar4 = new hq.c("vision.ica", 1L);
        f66387e = cVar4;
        hq.c cVar5 = new hq.c("vision.ocr", 1L);
        f66388f = cVar5;
        f66389g = new hq.c("mlkit.ocr.chinese", 1L);
        f66390h = new hq.c("mlkit.ocr.common", 1L);
        f66391i = new hq.c("mlkit.ocr.devanagari", 1L);
        f66392j = new hq.c("mlkit.ocr.japanese", 1L);
        f66393k = new hq.c("mlkit.ocr.korean", 1L);
        hq.c cVar6 = new hq.c("mlkit.langid", 1L);
        f66394l = cVar6;
        hq.c cVar7 = new hq.c("mlkit.nlclassifier", 1L);
        f66395m = cVar7;
        hq.c cVar8 = new hq.c("tflite_dynamite", 1L);
        f66396n = cVar8;
        hq.c cVar9 = new hq.c("mlkit.barcode.ui", 1L);
        f66397o = cVar9;
        hq.c cVar10 = new hq.c("mlkit.smartreply", 1L);
        f66398p = cVar10;
        f66399q = new hq.c("mlkit.image.caption", 1L);
        f66400r = new hq.c("mlkit.docscan.detect", 1L);
        f66401s = new hq.c("mlkit.docscan.crop", 1L);
        f66402t = new hq.c("mlkit.docscan.enhance", 1L);
        f66403u = new hq.c("mlkit.docscan.ui", 1L);
        f66404v = new hq.c("mlkit.docscan.stain", 1L);
        f66405w = new hq.c("mlkit.docscan.shadow", 1L);
        f66406x = new hq.c("mlkit.quality.aesthetic", 1L);
        f66407y = new hq.c("mlkit.quality.technical", 1L);
        f66408z = new hq.c("mlkit.segmentation.subject", 1L);
        ar.h hVar = new ar.h();
        hVar.a("barcode", cVar);
        hVar.a("custom_ica", cVar2);
        hVar.a("face", cVar3);
        hVar.a("ica", cVar4);
        hVar.a("ocr", cVar5);
        hVar.a("langid", cVar6);
        hVar.a("nlclassifier", cVar7);
        hVar.a("tflite_dynamite", cVar8);
        hVar.a("barcode_ui", cVar9);
        hVar.a("smart_reply", cVar10);
        A = hVar.b();
        ar.h hVar2 = new ar.h();
        hVar2.a("com.google.android.gms.vision.barcode", cVar);
        hVar2.a("com.google.android.gms.vision.custom.ica", cVar2);
        hVar2.a("com.google.android.gms.vision.face", cVar3);
        hVar2.a("com.google.android.gms.vision.ica", cVar4);
        hVar2.a("com.google.android.gms.vision.ocr", cVar5);
        hVar2.a("com.google.android.gms.mlkit.langid", cVar6);
        hVar2.a("com.google.android.gms.mlkit.nlclassifier", cVar7);
        hVar2.a("com.google.android.gms.tflite_dynamite", cVar8);
        hVar2.a("com.google.android.gms.mlkit_smartreply", cVar10);
        B = hVar2.b();
    }

    @Deprecated
    public static boolean a(@NonNull Context context, @NonNull List<String> list) {
        if (com.google.android.gms.common.b.f().a(context) >= 221500000) {
            return b(context, f(B, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.e(context, DynamiteModule.f15173b, it.next());
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    public static boolean b(@NonNull Context context, @NonNull final hq.c[] cVarArr) {
        try {
            return ((nq.b) sr.m.a(nq.c.a(context).f(new iq.b() { // from class: rx.d0
                @Override // iq.b
                public final hq.c[] e() {
                    hq.c[] cVarArr2 = m.f66383a;
                    return cVarArr;
                }
            }).f(new sr.f() { // from class: rx.e0
                @Override // sr.f
                public final void d(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).f();
        } catch (InterruptedException | ExecutionException e11) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e11);
            return false;
        }
    }

    @Deprecated
    public static void c(@NonNull Context context, @NonNull String str) {
        d(context, ar.f.h(str));
    }

    @Deprecated
    public static void d(@NonNull Context context, @NonNull List<String> list) {
        if (com.google.android.gms.common.b.f().a(context) >= 221500000) {
            e(context, f(A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void e(@NonNull Context context, @NonNull final hq.c[] cVarArr) {
        nq.c.a(context).b(nq.f.d().a(new iq.b() { // from class: rx.b0
            @Override // iq.b
            public final hq.c[] e() {
                hq.c[] cVarArr2 = m.f66383a;
                return cVarArr;
            }
        }).b()).f(new sr.f() { // from class: rx.c0
            @Override // sr.f
            public final void d(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static hq.c[] f(Map map, List list) {
        hq.c[] cVarArr = new hq.c[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            cVarArr[i11] = (hq.c) kq.q.l((hq.c) map.get(list.get(i11)));
        }
        return cVarArr;
    }
}
